package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import X.C747002p7;
import X.C899100Z8v;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PullRefreshModuleFactory implements IModule.IFactory {
    public static volatile PullRefreshModuleFactory LIZ;

    public static PullRefreshModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PullRefreshModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PullRefreshModuleFactory();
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
        return "PullRefreshModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C747002p7 c747002p7;
        if (obj instanceof C747002p7) {
            c747002p7 = (C747002p7) obj;
        } else {
            c747002p7 = null;
        }
        return new C899100Z8v(c747002p7);
    }
}
