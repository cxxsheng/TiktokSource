package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.lynx;

import X.C0ZGD;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class LynxEnvModuleFactory implements IModule.IFactory {
    public static volatile LynxEnvModuleFactory LIZ;

    public static LynxEnvModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (LynxEnvModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LynxEnvModuleFactory();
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
        return "LynxEnvModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0ZGD c0zgd;
        if (obj instanceof C0ZGD) {
            c0zgd = (C0ZGD) obj;
        } else {
            c0zgd = null;
        }
        return new LynxEnvModule(c0zgd);
    }
}
