package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar;

import X.C0ZB2;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class CorrectViewModuleFactory implements IModule.IFactory {
    public static volatile CorrectViewModuleFactory LIZ;

    public static CorrectViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (CorrectViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new CorrectViewModuleFactory();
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
        return "CorrectViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0ZB2();
    }
}
