package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.music;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMusicPlayModuleFactory implements IModule.IFactory {
    public static volatile SearchMusicPlayModuleFactory LIZ;

    public static SearchMusicPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMusicPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMusicPlayModuleFactory();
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
        return "music_play";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchMusicPlayModule();
    }
}
