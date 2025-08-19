package com.ss.android.ugc.aweme.discover.commodity.model;

import X.C879940YXd;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class GoodsSearchHistoryModuleFactory implements IModule.IFactory {
    public static volatile GoodsSearchHistoryModuleFactory LIZ;

    public static GoodsSearchHistoryModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (GoodsSearchHistoryModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new GoodsSearchHistoryModuleFactory();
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
        return "GoodsSearchHistoryModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C879940YXd();
    }
}
