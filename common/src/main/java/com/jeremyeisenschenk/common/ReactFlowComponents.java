package com.jeremyeisenschenk.common;

import java.util.Set;

import com.inductiveautomation.perspective.common.api.BrowserResource;

public class ReactFlowComponents {

    public static final String MODULE_ID = "com.jeremyeisenschenk.reactflowcomponents";
    public static final String URL_ALIAS = "reactflowcomponents";
    public static final String COMPONENT_CATEGORY = "React Flow";
    public static final Set<BrowserResource> BROWSER_RESOURCES =
        Set.of(
            new BrowserResource(
                "react-flow-components-js",
                String.format("/res/%s/ReactFlowComponents.js", URL_ALIAS),
                BrowserResource.ResourceType.JS
            ),
            new BrowserResource(
                "react-flow-components-css",
                String.format("/res/%s/ReactFlowComponents.css", URL_ALIAS),
                BrowserResource.ResourceType.CSS
            )
        );
}