package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.vos;

import X.C0ZCD;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VosResModuleFactory implements IModule.IFactory {
    public static volatile VosResModuleFactory LIZ;

    public static VosResModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VosResModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VosResModuleFactory();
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
        return "VosResTriggerModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0ZCD();
    }
}
