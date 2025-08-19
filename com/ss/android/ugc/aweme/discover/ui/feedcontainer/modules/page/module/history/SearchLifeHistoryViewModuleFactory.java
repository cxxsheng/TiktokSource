package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.history;

import X.C886460YjJ;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchLifeHistoryViewModuleFactory implements IModule.IFactory {
    public static volatile SearchLifeHistoryViewModuleFactory LIZ;

    public static SearchLifeHistoryViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchLifeHistoryViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchLifeHistoryViewModuleFactory();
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
        return "SearchLifeHistoryModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C886460YjJ();
    }
}
