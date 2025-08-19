package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import X.C896660Yzl;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchSseDataAppendModuleFactory implements IModule.IFactory {
    public static volatile SearchSseDataAppendModuleFactory LIZ;

    public static SearchSseDataAppendModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchSseDataAppendModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchSseDataAppendModuleFactory();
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
        return "SearchSseDataModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchSseDataAppendModule((C896660Yzl) obj);
    }
}
