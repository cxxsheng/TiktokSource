package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.dynamic;

import X.C1210310hUY;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class WebViewModuleFactory implements IModule.IFactory {
    public static volatile WebViewModuleFactory LIZ;

    public static WebViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (WebViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new WebViewModuleFactory();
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
        return "WebViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1210310hUY();
    }
}
