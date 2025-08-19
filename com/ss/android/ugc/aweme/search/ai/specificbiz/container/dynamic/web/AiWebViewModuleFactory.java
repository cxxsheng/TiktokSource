package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.web;

import X.C778002u7;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiWebViewModuleFactory implements IModule.IFactory {
    public static volatile AiWebViewModuleFactory LIZ;

    public static AiWebViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiWebViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiWebViewModuleFactory();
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
        return "WebViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C778002u7 c778002u7;
        if (obj instanceof C778002u7) {
            c778002u7 = (C778002u7) obj;
        } else {
            c778002u7 = null;
        }
        return new AiWebViewModule(c778002u7);
    }
}
