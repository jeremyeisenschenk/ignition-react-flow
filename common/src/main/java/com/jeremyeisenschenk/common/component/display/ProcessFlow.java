package com.jeremyeisenschenk.common.component.display;

import java.util.List;

import com.inductiveautomation.ignition.common.gson.JsonObject;
import com.inductiveautomation.ignition.common.jsonschema.JsonSchema;
import com.inductiveautomation.perspective.common.api.ComponentDescriptor;
import com.inductiveautomation.perspective.common.api.ComponentDescriptorImpl;
import com.inductiveautomation.perspective.common.api.ComponentEventDescriptor;
import com.jeremyeisenschenk.common.ReactFlowComponents;

public class ProcessFlow {
    public static final String COMPONENT_ID = "com.jeremyeisenschenk.display.processflow";

    public static final JsonSchema SCHEMA =
        JsonSchema.parse(ReactFlowComponents.class.getResourceAsStream("/processflow.props.json"));

    public static final JsonSchema NODE_EVENT_SCHEMA;
    public static final JsonSchema CONNECTION_EVENT_SCHEMA;

    static {
        JsonObject nodeRoot = new JsonObject();
        JsonObject nodeProperties = new JsonObject();
        JsonObject nodeId = new JsonObject();
        nodeId.addProperty("type", "string");
        nodeProperties.add("id", nodeId);
        nodeRoot.add("properties", nodeProperties);
        NODE_EVENT_SCHEMA = new JsonSchema(nodeRoot);

        JsonObject connectionRoot = new JsonObject();
        JsonObject connectionProperties = new JsonObject();
        JsonObject connectionId = new JsonObject();
        connectionId.addProperty("type", "string");
        connectionProperties.add("id", connectionId);
        JsonObject source = new JsonObject();
        source.addProperty("type", "string");
        connectionProperties.add("source", source);
        JsonObject target = new JsonObject();
        target.addProperty("type", "string");
        connectionProperties.add("target", target);
        connectionRoot.add("properties", connectionProperties);
        CONNECTION_EVENT_SCHEMA = new JsonSchema(connectionRoot);
    }

    public static ComponentDescriptor DESCRIPTOR = ComponentDescriptorImpl.ComponentBuilder.newBuilder()
        .setPaletteCategory(ReactFlowComponents.COMPONENT_CATEGORY)
        .setId(COMPONENT_ID)
        .setModuleId(ReactFlowComponents.MODULE_ID)
        .setSchema(SCHEMA)
        .setName("Process Flow")
        .setDefaultMetaName("ProcessFlow")
        .addPaletteEntry("", "Process Flow", "A React Flow diagram component for node and connection visualizations.", null, null)
        .setEvents(List.of(
            new ComponentEventDescriptor("onNodeClicked", "Fired when a node is clicked.", NODE_EVENT_SCHEMA),
            new ComponentEventDescriptor("onConnectionClicked", "Fired when a connection is clicked.", CONNECTION_EVENT_SCHEMA),
            new ComponentEventDescriptor("onConnectionCreated", "Fired when a connection is drawn in the diagram.", CONNECTION_EVENT_SCHEMA)
        ))
        .setResources(ReactFlowComponents.BROWSER_RESOURCES)
        .build();
}
