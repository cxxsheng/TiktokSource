package com.ss.android.ugc.aweme.search.service.topic.module;

import X.C890670Yq6;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchTopicBottomBarConfigFactory implements IModule.IFactory {
    public static volatile SearchTopicBottomBarConfigFactory LIZ;

    public static SearchTopicBottomBarConfigFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchTopicBottomBarConfigFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchTopicBottomBarConfigFactory();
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
        return "SearchTopicBottomBarConfigModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C890670Yq6();
    }
}
