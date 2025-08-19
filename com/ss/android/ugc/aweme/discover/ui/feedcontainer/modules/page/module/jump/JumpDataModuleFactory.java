package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.jump;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class JumpDataModuleFactory implements IModule.IFactory {
    public static volatile JumpDataModuleFactory LIZ;

    public static JumpDataModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (JumpDataModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new JumpDataModuleFactory();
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
        return "jumpDetail";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MixDetailJumpModule();
    }
}
