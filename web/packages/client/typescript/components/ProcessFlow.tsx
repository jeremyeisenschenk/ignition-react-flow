import * as React from 'react';
import ReactFlow, {
    Background,
    Connection,
    Controls,
    Edge,
    Elements,
    FlowElement,
    MiniMap,
    Node,
    OnLoadParams,
    addEdge,
    isEdge,
    isNode
} from 'react-flow-renderer';
import {
    Component,
    ComponentMeta,
    ComponentProps,
    PComponent,
    PropertyTree,
    SizeObject
} from '@inductiveautomation/perspective-client';

export const COMPONENT_TYPE = "com.jeremyeisenschenk.display.processflow";

export interface ProcessFlowNodeConfig {
    id: string;
    label: string;
    x: number;
    y: number;
    type: "default" | "input" | "output";
    draggable: boolean;
    className: string;
}

export interface ProcessFlowConnectionConfig {
    id: string;
    source: string;
    target: string;
    sourceHandle: string;
    targetHandle: string;
    label: string;
    type: "default" | "straight" | "step" | "smoothstep";
    animated: boolean;
    className: string;
}

export interface ProcessFlowProps {
    nodes: ProcessFlowNodeConfig[];
    connections: ProcessFlowConnectionConfig[];
    fitView: boolean;
    showControls: boolean;
    showMiniMap: boolean;
    showBackground: boolean;
    nodesDraggable: boolean;
    nodesConnectable: boolean;
    elementsSelectable: boolean;
}

interface ProcessFlowState {
    elements: Elements;
}

const DEFAULT_NODES: ProcessFlowNodeConfig[] = [
    { id: "source", label: "Source", x: 60, y: 80, type: "input", draggable: true, className: "" },
    { id: "target", label: "Target", x: 320, y: 80, type: "output", draggable: true, className: "" }
];

const DEFAULT_CONNECTIONS: ProcessFlowConnectionConfig[] = [
    {
        id: "source-to-target",
        source: "source",
        target: "target",
        sourceHandle: "",
        targetHandle: "",
        label: "",
        type: "smoothstep",
        animated: true,
        className: ""
    }
];

function configuredNodes(nodes: ProcessFlowNodeConfig[]): Node[] {
    return nodes
        .filter((node) => node && node.id)
        .map((node) => ({
            id: node.id,
            type: node.type || "default",
            data: { label: node.label || node.id },
            position: {
                x: typeof node.x === "number" ? node.x : 0,
                y: typeof node.y === "number" ? node.y : 0
            },
            draggable: node.draggable !== false,
            className: node.className || undefined
        }));
}

function configuredEdges(connections: ProcessFlowConnectionConfig[]): Edge[] {
    return connections
        .filter((connection) => connection && connection.source && connection.target)
        .map((connection, index) => {
            const id = connection.id || `${connection.source}-${connection.target}-${index}`;

            return {
                id,
                source: connection.source,
                target: connection.target,
                sourceHandle: connection.sourceHandle || null,
                targetHandle: connection.targetHandle || null,
                label: connection.label || undefined,
                type: connection.type || "smoothstep",
                animated: connection.animated === true,
                className: connection.className || undefined
            };
        });
}

function configuredElements(nodes: ProcessFlowNodeConfig[], connections: ProcessFlowConnectionConfig[]): Elements {
    return [
        ...configuredNodes(nodes),
        ...configuredEdges(connections)
    ];
}

export class ProcessFlow extends Component<ComponentProps<any>, ProcessFlowState> {
    private flow?: OnLoadParams;

    constructor(props: ComponentProps<any>) {
        super(props);

        this.state = {
            elements: configuredElements(props.props.nodes, props.props.connections)
        };
    }

    componentDidUpdate(prevProps: ComponentProps<any>) {
        if (
            prevProps.props.nodes !== this.props.props.nodes ||
            prevProps.props.connections !== this.props.props.connections
        ) {
            this.setState({
                elements: configuredElements(this.props.props.nodes, this.props.props.connections)
            }, this.fitView);
        }
    }

    private onLoad = (flow: OnLoadParams) => {
        this.flow = flow;
        this.fitView();
    };

    private fitView = () => {
        if (this.props.props.fitView && this.flow) {
            this.flow.fitView({ padding: 0.18 });
        }
    };

    private onNodeDragStop = (_event: React.MouseEvent, node: Node) => {
        this.setState((state) => ({
            elements: state.elements.map((element) => {
                if (isNode(element) && element.id === node.id) {
                    return {
                        ...element,
                        position: node.position
                    };
                }

                return element;
            })
        }));
    };

    private onConnect = (connection: Edge | Connection) => {
        const source = connection.source || "";
        const target = connection.target || "";
        const id = `${source}-${target}-${this.state.elements.length}`;
        const edge: Edge = {
            id,
            source,
            target,
            sourceHandle: connection.sourceHandle,
            targetHandle: connection.targetHandle,
            type: "smoothstep"
        };

        this.setState((state) => ({
            elements: addEdge(edge, state.elements)
        }));

        this.props.componentEvents.fireComponentEvent("onConnectionCreated", {
            id,
            source: edge.source,
            target: edge.target
        });
    };

    private onElementClick = (_event: React.MouseEvent, element: FlowElement) => {
        if (isNode(element)) {
            this.props.componentEvents.fireComponentEvent("onNodeClicked", { id: element.id });
        } else if (isEdge(element)) {
            this.props.componentEvents.fireComponentEvent("onConnectionClicked", {
                id: element.id,
                source: element.source,
                target: element.target
            });
        }
    };

    render() {
        const { props, emit } = this.props;

        return (
            <div {...emit({ classes: ["rad-process-flow"] })}>
                <ReactFlow
                    elements={this.state.elements}
                    nodesDraggable={props.nodesDraggable}
                    nodesConnectable={props.nodesConnectable}
                    elementsSelectable={props.elementsSelectable}
                    onLoad={this.onLoad}
                    onNodeDragStop={this.onNodeDragStop}
                    onConnect={this.onConnect}
                    onElementClick={this.onElementClick}
                >
                    {props.showBackground && <Background />}
                    {props.showMiniMap && <MiniMap />}
                    {props.showControls && <Controls />}
                </ReactFlow>
            </div>
        );
    }
}

export class ProcessFlowMeta implements ComponentMeta {
    getComponentType(): string {
        return COMPONENT_TYPE;
    }

    getViewComponent(): PComponent {
        return ProcessFlow;
    }

    getDefaultSize(): SizeObject {
        return {
            width: 640,
            height: 420
        };
    }

    getPropsReducer(tree: PropertyTree): ProcessFlowProps {
        return {
            nodes: tree.read("nodes", DEFAULT_NODES) as ProcessFlowNodeConfig[],
            connections: tree.read("connections", DEFAULT_CONNECTIONS) as ProcessFlowConnectionConfig[],
            fitView: tree.readBoolean("fitView", true),
            showControls: tree.readBoolean("showControls", true),
            showMiniMap: tree.readBoolean("showMiniMap", false),
            showBackground: tree.readBoolean("showBackground", true),
            nodesDraggable: tree.readBoolean("nodesDraggable", true),
            nodesConnectable: tree.readBoolean("nodesConnectable", true),
            elementsSelectable: tree.readBoolean("elementsSelectable", true)
        };
    }
}
