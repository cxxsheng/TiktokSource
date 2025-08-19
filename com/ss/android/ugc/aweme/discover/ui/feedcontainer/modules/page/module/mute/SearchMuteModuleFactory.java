package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mute;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMuteModuleFactory implements IModule.IFactory {
    public static volatile SearchMuteModuleFactory LIZ;

    public static SearchMuteModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMuteModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMuteModuleFactory();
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
        return "SearchMuteModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchMuteModule();
    }
}
