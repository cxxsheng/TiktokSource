package com.ss.android.ugc.aweme.search.visualsearch.container.mix;

import X.C880130YXw;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class WebViewPrerenderModuleFactory implements IModule.IFactory {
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
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "WebViewPrerenderModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        boolean z = obj instanceof LinkedTreeMap;
        return new C880130YXw();
    }
}
