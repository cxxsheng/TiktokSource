package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.coupon;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PoiCouponPopupModuleFactory implements IModule.IFactory {
    public static volatile PoiCouponPopupModuleFactory LIZ;

    public static PoiCouponPopupModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiCouponPopupModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiCouponPopupModuleFactory();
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
        return "PoiCouponModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new PoiCouponPopupModule();
    }
}
