package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar;

import X.C1190760gz1;
import X.C770602sv;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AppbarLayoutModuleFactory implements IModule.IFactory {
    public static volatile AppbarLayoutModuleFactory LIZ;

    public static AppbarLayoutModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AppbarLayoutModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AppbarLayoutModuleFactory();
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
        return "AppbarLayoutModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C770602sv c770602sv;
        if (obj instanceof C770602sv) {
            c770602sv = (C770602sv) obj;
        } else {
            c770602sv = null;
        }
        return new C1190760gz1(c770602sv);
    }
}
