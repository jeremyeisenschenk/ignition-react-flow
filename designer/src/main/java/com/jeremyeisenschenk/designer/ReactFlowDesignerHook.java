package com.jeremyeisenschenk.designer;

import com.inductiveautomation.ignition.common.BundleUtil;
import com.inductiveautomation.ignition.common.licensing.LicenseState;
import com.inductiveautomation.ignition.common.util.LoggerEx;
import com.inductiveautomation.ignition.designer.model.AbstractDesignerModuleHook;
import com.inductiveautomation.ignition.designer.model.DesignerContext;
import com.inductiveautomation.perspective.designer.DesignerComponentRegistry;
import com.inductiveautomation.perspective.designer.api.ComponentDesignDelegateRegistry;
import com.inductiveautomation.perspective.designer.api.PerspectiveDesignerInterface;
import com.jeremyeisenschenk.common.component.display.ProcessFlow;
import com.jeremyeisenschenk.designer.component.ProcessFlowDesignDelegate;

public class ReactFlowDesignerHook extends AbstractDesignerModuleHook {
    private static final LoggerEx logger = LoggerEx.newBuilder().build("ReactFlowComponents.Designer");

    private DesignerComponentRegistry registry;
    private ComponentDesignDelegateRegistry delegateRegistry;

    static {
        BundleUtil.get().addBundle("reactflowcomponents", ReactFlowDesignerHook.class.getClassLoader(), "reactflowcomponents");
    }

    @Override
    public void startup(DesignerContext context, LicenseState activationState) {
        logger.info("Registering React Flow components in Designer.");

        PerspectiveDesignerInterface pdi = PerspectiveDesignerInterface.get(context);
        registry = pdi.getDesignerComponentRegistry();
        delegateRegistry = pdi.getComponentDesignDelegateRegistry();

        registry.registerComponent(ProcessFlow.DESCRIPTOR);
        delegateRegistry.register(ProcessFlow.COMPONENT_ID, new ProcessFlowDesignDelegate());
    }

    @Override
    public void shutdown() {
        if (registry != null) {
            registry.removeComponent(ProcessFlow.COMPONENT_ID);
        }
        if (delegateRegistry != null) {
            delegateRegistry.remove(ProcessFlow.COMPONENT_ID);
        }
    }

    public boolean isFreeModule() {
        return true;
    }

    public boolean isMakerEditionCompatible() {
        return true;
    }
}

