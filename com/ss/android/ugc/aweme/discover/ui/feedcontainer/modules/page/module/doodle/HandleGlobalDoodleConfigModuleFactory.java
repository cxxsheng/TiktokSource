package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.doodle;

import X.C0YSN;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class HandleGlobalDoodleConfigModuleFactory implements IModule.IFactory {
    public static volatile HandleGlobalDoodleConfigModuleFactory LIZ;

    public static HandleGlobalDoodleConfigModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (HandleGlobalDoodleConfigModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new HandleGlobalDoodleConfigModuleFactory();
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
        return "HandleGlobalDoodle";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0YSN();
    }
}
