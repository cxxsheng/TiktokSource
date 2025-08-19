package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.hubble.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AutoExpandingSearchModuleFactory implements IModule.IFactory {
    public static volatile AutoExpandingSearchModuleFactory LIZ;

    public static AutoExpandingSearchModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AutoExpandingSearchModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AutoExpandingSearchModuleFactory();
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
        return "AiAutoAdsorbKeyboardModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiAutoAdsorbKeyboardModule();
    }
}
