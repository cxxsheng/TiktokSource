package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiBottomEntranceModuleFactory implements IModule.IFactory {
    public static volatile SearchAiBottomEntranceModuleFactory LIZ;

    public static SearchAiBottomEntranceModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiBottomEntranceModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiBottomEntranceModuleFactory();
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
        return "SearchAiBottomEntranceModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiBottomEntranceModule();
    }
}
