package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class DataFetchFactory implements IModule.IFactory {
    public static volatile DataFetchFactory LIZ;

    public static DataFetchFactory LIZ() {
        if (LIZ == null) {
            synchronized (DataFetchFactory.class) {
                if (LIZ == null) {
                    LIZ = new DataFetchFactory();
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
        return "dataFetchModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DataFetchModule();
    }
}
