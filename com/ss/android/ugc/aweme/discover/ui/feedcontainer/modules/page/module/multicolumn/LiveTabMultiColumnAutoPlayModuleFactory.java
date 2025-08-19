package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class LiveTabMultiColumnAutoPlayModuleFactory implements IModule.IFactory {
    public static volatile LiveTabMultiColumnAutoPlayModuleFactory LIZ;

    public static LiveTabMultiColumnAutoPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (LiveTabMultiColumnAutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LiveTabMultiColumnAutoPlayModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "LiveTabMultiColumnAutoPlayModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new LiveTabMultiColumnAutoPlayModule();
    }
}
