package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class PoiDataFetchFactory implements IModule.IFactory {
    public static volatile PoiDataFetchFactory LIZ;

    public static PoiDataFetchFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiDataFetchFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiDataFetchFactory();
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
        return "dataFetchModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new PoiDataFetchModule();
    }
}
