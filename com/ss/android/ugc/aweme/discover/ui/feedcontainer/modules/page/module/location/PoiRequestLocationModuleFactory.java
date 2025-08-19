package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location;

import X.C883780Yez;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PoiRequestLocationModuleFactory implements IModule.IFactory {
    public static volatile PoiRequestLocationModuleFactory LIZ;

    public static PoiRequestLocationModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiRequestLocationModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiRequestLocationModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "poi";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "PoiLocationModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C883780Yez();
    }
}
