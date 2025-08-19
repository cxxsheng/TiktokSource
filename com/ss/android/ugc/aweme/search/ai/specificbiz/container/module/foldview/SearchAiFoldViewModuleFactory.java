package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.foldview;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiFoldViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiFoldViewModuleFactory LIZ;

    public static SearchAiFoldViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiFoldViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiFoldViewModuleFactory();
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
        return "AiExperienceOfflineCard";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiFoldViewModule();
    }
}
