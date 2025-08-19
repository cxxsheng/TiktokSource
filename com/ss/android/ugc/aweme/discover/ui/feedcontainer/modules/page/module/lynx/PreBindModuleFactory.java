package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx;

import X.C896340YzF;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PreBindModuleFactory implements IModule.IFactory {
    public static volatile PreBindModuleFactory LIZ;

    public static PreBindModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PreBindModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PreBindModuleFactory();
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
        return "PreBindModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C896340YzF();
    }
}
