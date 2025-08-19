package com.ss.android.ugc.aweme.discover.hotspot_ai;

import X.C0ZCM;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class HotSpotDynamicTabModuleFactory implements IModule.IFactory {
    public static volatile HotSpotDynamicTabModuleFactory LIZ;

    public static HotSpotDynamicTabModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (HotSpotDynamicTabModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new HotSpotDynamicTabModuleFactory();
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
        return "HotSpotDynamicTabModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0ZCM();
    }
}
