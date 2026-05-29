package com.jeremyeisenschenk.designer.component;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.inductiveautomation.perspective.designer.api.ComponentDesignDelegate;
import com.inductiveautomation.perspective.designer.workspace.ComponentSelection;
import net.miginfocom.swing.MigLayout;

public class ProcessFlowDesignDelegate implements ComponentDesignDelegate {

    @Override
    public JComponent createSelectionEditor(ComponentSelection selection) {
        return new ProcessFlowConfigPanel();
    }

    private static class ProcessFlowConfigPanel extends JPanel {
        private ProcessFlowConfigPanel() {
            super(new MigLayout("fill, ins 0"));

            add(new JLabel("Process Flow Configuration"), "wrap");
            add(new JLabel("Use props.nodes[] and props.connections[] to define the diagram."), "wrap");
        }
    }
}
