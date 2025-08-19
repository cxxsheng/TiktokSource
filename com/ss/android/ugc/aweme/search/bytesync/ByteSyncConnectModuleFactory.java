package com.ss.android.ugc.aweme.search.bytesync;

import X.C778102u8;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ByteSyncConnectModuleFactory implements IModule.IFactory {
    public static volatile ByteSyncConnectModuleFactory LIZ;

    public static ByteSyncConnectModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ByteSyncConnectModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ByteSyncConnectModuleFactory();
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
        return "ByteSyncConnectModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C778102u8 c778102u8;
        if (obj instanceof C778102u8) {
            c778102u8 = (C778102u8) obj;
        } else {
            c778102u8 = null;
        }
        return new ByteSyncConnectModule(c778102u8);
    }
}
