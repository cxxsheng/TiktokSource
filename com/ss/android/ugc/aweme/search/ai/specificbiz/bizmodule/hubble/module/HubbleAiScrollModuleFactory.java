package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.hubble.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class HubbleAiScrollModuleFactory implements IModule.IFactory {
    public static volatile HubbleAiScrollModuleFactory LIZ;

    public static HubbleAiScrollModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (HubbleAiScrollModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new HubbleAiScrollModuleFactory();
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
        return "HubbleAiCardHelperModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new HubbleAiCardHelperModule();
    }
}
