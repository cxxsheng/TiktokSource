package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impression;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchImpressionCollectModuleFactory implements IModule.IFactory {
    public static volatile SearchImpressionCollectModuleFactory LIZ;

    public static SearchImpressionCollectModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchImpressionCollectModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchImpressionCollectModuleFactory();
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
        return "SearchImpressionCollectModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchImpressionCollectModule();
    }
}
