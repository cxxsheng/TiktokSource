package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOriginalFakeModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOriginalFakeModuleFactory LIZ;

    public static SearchAiOriginalFakeModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalFakeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalFakeModuleFactory();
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
        return "SearchAiContentLoadModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiOriginalLoadModule();
    }
}
