package com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ExpJumpDataModuleFactory implements IModule.IFactory {
    public static volatile ExpJumpDataModuleFactory LIZ;

    public static ExpJumpDataModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpJumpDataModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpJumpDataModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "experience";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "jumpDetail";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ExpJumpModule();
    }
}
