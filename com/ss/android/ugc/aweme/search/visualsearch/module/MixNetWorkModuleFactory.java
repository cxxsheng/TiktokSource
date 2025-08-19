package com.ss.android.ugc.aweme.search.visualsearch.module;

import X.C1194810h5Y;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class MixNetWorkModuleFactory implements IModule.IFactory {
    public static volatile MixNetWorkModuleFactory LIZ;

    public static MixNetWorkModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixNetWorkModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixNetWorkModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general_vision_ai";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "network";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1194810h5Y();
    }
}
