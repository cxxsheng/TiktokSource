package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import X.C895740YyH;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class ExpDataFetchFactory implements IModule.IFactory {
    public static volatile ExpDataFetchFactory LIZ;

    public static ExpDataFetchFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpDataFetchFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpDataFetchFactory();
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
        return "dataFetchModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C895740YyH();
    }
}
