package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar;

import X.C0Z8Y;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchHotSpotBottomBarConfigFactory implements IModule.IFactory {
    public static volatile SearchHotSpotBottomBarConfigFactory LIZ;

    public static SearchHotSpotBottomBarConfigFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchHotSpotBottomBarConfigFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchHotSpotBottomBarConfigFactory();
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
        return "SearchHotSpotBottomBarConfigModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0Z8Y();
    }
}
