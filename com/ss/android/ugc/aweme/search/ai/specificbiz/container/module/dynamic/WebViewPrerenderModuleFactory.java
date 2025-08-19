package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class WebViewPrerenderModuleFactory implements IModule.IFactory {
    public static volatile WebViewPrerenderModuleFactory LIZ;

    public static WebViewPrerenderModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (WebViewPrerenderModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new WebViewPrerenderModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "WebViewPrerenderModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiWebViewPrerenderModule();
    }
}
