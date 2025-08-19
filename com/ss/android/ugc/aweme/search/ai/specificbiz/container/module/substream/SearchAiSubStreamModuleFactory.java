package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.substream;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiSubStreamModuleFactory implements IModule.IFactory {
    public static volatile SearchAiSubStreamModuleFactory LIZ;

    public static SearchAiSubStreamModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiSubStreamModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiSubStreamModuleFactory();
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
        return "sub_stream";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiSubStreamModule();
    }
}
