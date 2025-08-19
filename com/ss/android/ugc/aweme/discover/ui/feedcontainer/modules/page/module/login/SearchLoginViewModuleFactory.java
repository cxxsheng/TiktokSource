package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.login;

import X.C0YZ7;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchLoginViewModuleFactory implements IModule.IFactory {
    public static volatile SearchLoginViewModuleFactory LIZ;

    public static SearchLoginViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchLoginViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchLoginViewModuleFactory();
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
        return "SearchLoginViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0YZ7();
    }
}
