package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold;

import X.C897600Z3b;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiCardFoldModuleFactory implements IModule.IFactory {
    public static volatile SearchAiCardFoldModuleFactory LIZ;

    public static SearchAiCardFoldModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiCardFoldModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiCardFoldModuleFactory();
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
        return "card_fold";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiCardFoldModule((C897600Z3b) obj);
    }
}
