package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C1204000hKN;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class SearchAiStatusViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiStatusViewModuleFactory LIZ;

    public static SearchAiStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiStatusViewModuleFactory();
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
        return "SearchAiStatusViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C1204000hKN c1204000hKN;
        if (!(obj instanceof C1204000hKN) || (c1204000hKN = (C1204000hKN) obj) == null) {
            c1204000hKN = new C1204000hKN(false, false, false, false, false, false, false, null, null, null, null, null, 4095);
        }
        return new SearchAiStatusViewModule(c1204000hKN);
    }
}
