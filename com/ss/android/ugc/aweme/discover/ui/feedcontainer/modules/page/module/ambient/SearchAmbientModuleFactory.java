package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAmbientModuleFactory implements IModule.IFactory {
    public static volatile SearchAmbientModuleFactory LIZ;

    public static SearchAmbientModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAmbientModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAmbientModuleFactory();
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
        return "ambient";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        SearchAmbientConfig searchAmbientConfig;
        if (obj instanceof SearchAmbientConfig) {
            searchAmbientConfig = (SearchAmbientConfig) obj;
        } else {
            searchAmbientConfig = null;
        }
        return new SearchAmbientModule(searchAmbientConfig);
    }
}
