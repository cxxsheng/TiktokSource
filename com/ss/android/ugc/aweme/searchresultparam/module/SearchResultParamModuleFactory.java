package com.ss.android.ugc.aweme.searchresultparam.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchResultParamModuleFactory implements IModule.IFactory {
    public static volatile SearchResultParamModuleFactory LIZ;

    public static SearchResultParamModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchResultParamModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchResultParamModuleFactory();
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
        return "searchResultParamModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchResultParamModule();
    }
}
