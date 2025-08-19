package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class MultiColumnModuleFactory implements IModule.IFactory {
    public static volatile MultiColumnModuleFactory LIZ;

    public static MultiColumnModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MultiColumnModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MultiColumnModuleFactory();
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
        return "MultiColumnModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MultiColumnModule();
    }
}
