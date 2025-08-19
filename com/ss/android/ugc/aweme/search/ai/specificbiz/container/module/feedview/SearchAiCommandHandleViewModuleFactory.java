package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C897600Z3b;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class SearchAiCommandHandleViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiCommandHandleViewModuleFactory LIZ;

    public static SearchAiCommandHandleViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiCommandHandleViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiCommandHandleViewModuleFactory();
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
        return "SearchAiCommandHandleViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C897600Z3b c897600Z3b;
        if (!(obj instanceof C897600Z3b) || (c897600Z3b = (C897600Z3b) obj) == null) {
            c897600Z3b = new C897600Z3b(0, false, false, 0, null, 0, 0, null, null, 0, null, false, false, 16383);
        }
        return new SearchAiCommandHandleViewModule(c897600Z3b);
    }
}
