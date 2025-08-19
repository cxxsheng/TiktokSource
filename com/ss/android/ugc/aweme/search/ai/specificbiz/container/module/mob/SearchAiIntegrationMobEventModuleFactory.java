package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob;

import X.C1205440hMh;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiIntegrationMobEventModuleFactory implements IModule.IFactory {
    public static volatile SearchAiIntegrationMobEventModuleFactory LIZ;

    public static SearchAiIntegrationMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiIntegrationMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiIntegrationMobEventModuleFactory();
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
        return "SearchAiIntegrationMobEventModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1205440hMh();
    }
}
