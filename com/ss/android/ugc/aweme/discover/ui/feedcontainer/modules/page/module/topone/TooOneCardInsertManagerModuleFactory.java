package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class TooOneCardInsertManagerModuleFactory implements IModule.IFactory {
    public static volatile TooOneCardInsertManagerModuleFactory LIZ;

    public static TooOneCardInsertManagerModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (TooOneCardInsertManagerModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new TooOneCardInsertManagerModuleFactory();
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
        return "TopOneCardInsertManagerModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new TopOneCardInsertManagerModule();
    }
}
