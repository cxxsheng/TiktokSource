package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.pop;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class MixPopModuleFactory implements IModule.IFactory {
    public static volatile MixPopModuleFactory LIZ;

    public static MixPopModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixPopModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixPopModuleFactory();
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
        return "MixPopModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MixPopModule();
    }
}
