package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ad;

import X.C890700Yq9;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAdModuleFactory implements IModule.IFactory {
    public static volatile SearchAdModuleFactory LIZ;

    public static SearchAdModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAdModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAdModuleFactory();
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
        return "SearchAdModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C890700Yq9();
    }
}
