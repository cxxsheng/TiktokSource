package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.lucky;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiLuckyTaskModuleFactory implements IModule.IFactory {
    public static volatile SearchAiLuckyTaskModuleFactory LIZ;

    public static SearchAiLuckyTaskModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiLuckyTaskModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiLuckyTaskModuleFactory();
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
        return "SearchAiLuckModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiLuckyTaskModule();
    }
}
