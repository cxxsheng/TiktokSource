package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl;

import X.C0ZHW;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class PullRefreshModuleFactory implements IModule.IFactory {
    public static volatile PullRefreshModuleFactory LIZ;

    public static PullRefreshModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PullRefreshModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PullRefreshModuleFactory();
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
        return "ViewLayoutModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        ViewLayoutModuleConfig viewLayoutModuleConfig;
        if (obj instanceof ViewLayoutModuleConfig) {
            viewLayoutModuleConfig = (ViewLayoutModuleConfig) obj;
        } else {
            viewLayoutModuleConfig = null;
        }
        return new C0ZHW(viewLayoutModuleConfig);
    }
}
