import {ComponentMeta, ComponentRegistry} from '@inductiveautomation/perspective-client';
import { ProcessFlow, ProcessFlowMeta } from './components/ProcessFlow';

export { ProcessFlow };

import '../scss/main';

const components: Array<ComponentMeta> = [
    new ProcessFlowMeta()
];

components.forEach((c: ComponentMeta) => ComponentRegistry.register(c));