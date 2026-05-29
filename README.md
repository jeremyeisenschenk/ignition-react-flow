# React Flow Perspective Component

Ignition Perspective module example using `react-flow-renderer` to render a configurable process flow diagram.

## Namespace

Java packages and module identifiers use `com.jeremyeisenschenk`.

## Component

Component id: `com.jeremyeisenschenk.display.processflow`

Designer-configurable props include:

- `nodes`: array of node objects with `id`, `label`, `x`, `y`, `type`, `draggable`, and `className`
- `connections`: array of connection objects with `id`, `source`, `target`, handles, `label`, `type`, `animated`, and `className`
- `fitView`, `showControls`, `showMiniMap`, `showBackground`, `nodesDraggable`, `nodesConnectable`, `elementsSelectable`

## Build

```powershell
.\gradlew.bat build
```

Signing is enabled. Add a real `sign.props` file in the project root or in your user home directory before running
the build. Use `sign.props.example` as the field template. The file must define:

- `ignition.signing.keystoreFile`
- `ignition.signing.keystorePassword`
- `ignition.signing.certFile`
- `ignition.signing.certAlias`
- `ignition.signing.certPassword`

The signed module is emitted at:

```text
build\ReactFlowComponents.modl
```
