package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location;

import X.C896320YzD;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AIRequestLocationModuleFactory implements IModule.IFactory {
    public static volatile AIRequestLocationModuleFactory LIZ;

    public static AIRequestLocationModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AIRequestLocationModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AIRequestLocationModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "PoiLocationModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C896320YzD();
    }
}
