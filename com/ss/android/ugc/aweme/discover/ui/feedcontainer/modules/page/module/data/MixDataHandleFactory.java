package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;

/* loaded from: classes15.dex */
public final class MixDataHandleFactory implements IModule.IFactory {
    public static volatile MixDataHandleFactory LIZ;

    public static MixDataHandleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixDataHandleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixDataHandleFactory();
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
        return "dataHandleModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        MixDataHandleModuleConfig mixDataHandleModuleConfig = null;
        if (((Boolean) SearchPerformanceHelper.LIZ.getValue()).booleanValue()) {
            if (obj instanceof MixDataHandleModuleConfig) {
                mixDataHandleModuleConfig = (MixDataHandleModuleConfig) obj;
            }
            return new MixChunkDataHandleModule(mixDataHandleModuleConfig);
        }
        if (obj instanceof MixDataHandleModuleConfig) {
            mixDataHandleModuleConfig = (MixDataHandleModuleConfig) obj;
        }
        return new MixDataHandleModule(mixDataHandleModuleConfig);
    }
}
