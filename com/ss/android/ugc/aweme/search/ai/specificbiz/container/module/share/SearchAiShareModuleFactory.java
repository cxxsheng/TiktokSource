package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.share;

import X.C2022007pH;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class SearchAiShareModuleFactory implements IModule.IFactory {
    public static volatile SearchAiShareModuleFactory LIZ;

    public static SearchAiShareModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiShareModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiShareModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "SearchAiShareModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C2022007pH c2022007pH;
        if (!(obj instanceof C2022007pH) || (c2022007pH = (C2022007pH) obj) == null) {
            c2022007pH = new C2022007pH(null);
        }
        return new SearchAiShareModule(c2022007pH);
    }
}
