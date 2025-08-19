package com.ss.android.ugc.aweme.search.visualsearch.net;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsConfig;

/* loaded from: classes12.dex */
public class DeconstructRequestParamsModuleFactory implements IModule.IFactory {
    public static volatile DeconstructRequestParamsModuleFactory LIZ;

    public static DeconstructRequestParamsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DeconstructRequestParamsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DeconstructRequestParamsModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "deconstruct";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DeconstructRequestParamsModule((RequestParamsConfig) obj);
    }
}
