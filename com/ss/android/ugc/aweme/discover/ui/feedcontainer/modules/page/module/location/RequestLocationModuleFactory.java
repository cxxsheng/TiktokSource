package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location;

import X.C883800Yf1;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class RequestLocationModuleFactory implements IModule.IFactory {
    public static volatile RequestLocationModuleFactory LIZ;

    public static RequestLocationModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (RequestLocationModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new RequestLocationModuleFactory();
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
        return "PoiLocationModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C883800Yf1();
    }
}
