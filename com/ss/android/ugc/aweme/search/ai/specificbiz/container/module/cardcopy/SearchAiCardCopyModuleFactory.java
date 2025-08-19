package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardcopy;

import X.C1204900hLp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiCardCopyModuleFactory implements IModule.IFactory {
    public static volatile SearchAiCardCopyModuleFactory LIZ;

    public static SearchAiCardCopyModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiCardCopyModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiCardCopyModuleFactory();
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
        return "card_copy";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1204900hLp();
    }
}
