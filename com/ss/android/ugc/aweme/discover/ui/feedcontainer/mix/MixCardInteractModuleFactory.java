package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class MixCardInteractModuleFactory implements IModule.IFactory {
    public static volatile MixCardInteractModuleFactory LIZ;

    public static MixCardInteractModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixCardInteractModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixCardInteractModuleFactory();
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
        return "CardInteract";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MixCardInteractModule();
    }
}
