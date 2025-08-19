package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module;

import X.C895350Yxe;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiEntityMobEventModuleFactory implements IModule.IFactory {
    public static volatile SearchAiEntityMobEventModuleFactory LIZ;

    public static SearchAiEntityMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiEntityMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiEntityMobEventModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_entity";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "SearchMobEvent";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C895350Yxe();
    }
}
