package com.ss.android.ugc.aweme.search.visualsearch.cachalot;

import X.C1195510h6g;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VSearchFeelGoodModuleFactory implements IModule.IFactory {
    public static volatile VSearchFeelGoodModuleFactory LIZ;

    public static VSearchFeelGoodModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VSearchFeelGoodModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VSearchFeelGoodModuleFactory();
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
        return "VisualSearchFeelGoodV2";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1195510h6g();
    }
}
