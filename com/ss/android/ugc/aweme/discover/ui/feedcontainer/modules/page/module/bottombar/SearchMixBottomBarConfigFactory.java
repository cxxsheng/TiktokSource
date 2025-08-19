package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar;

import X.C884020YfN;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMixBottomBarConfigFactory implements IModule.IFactory {
    public static volatile SearchMixBottomBarConfigFactory LIZ;

    public static SearchMixBottomBarConfigFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixBottomBarConfigFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixBottomBarConfigFactory();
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
        return "SearchMixBottomBarConfigModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C884020YfN();
    }
}
