package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchWebViewModuleFactory implements IModule.IFactory {
    public static volatile SearchWebViewModuleFactory LIZ;

    public static SearchWebViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchWebViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchWebViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "WebViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        if (obj instanceof SearchWebViewModuleConfig) {
            return new SearchWebViewModule((SearchWebViewModuleConfig) obj);
        }
        return new SearchWebViewModule(null);
    }
}
