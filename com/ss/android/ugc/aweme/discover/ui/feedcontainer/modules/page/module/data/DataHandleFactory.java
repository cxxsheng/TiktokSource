package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class DataHandleFactory implements IModule.IFactory {
    public static volatile DataHandleFactory LIZ;

    public static DataHandleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DataHandleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DataHandleFactory();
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
        return "dataHandleModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CachalotDataHandleModule();
    }
}
