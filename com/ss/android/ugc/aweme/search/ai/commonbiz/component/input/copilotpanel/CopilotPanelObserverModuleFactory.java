package com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class CopilotPanelObserverModuleFactory implements IModule.IFactory {
    public static volatile CopilotPanelObserverModuleFactory LIZ;

    public static CopilotPanelObserverModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (CopilotPanelObserverModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new CopilotPanelObserverModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "CopilotPanelObserveModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CopilotPanelObserverModule();
    }
}
