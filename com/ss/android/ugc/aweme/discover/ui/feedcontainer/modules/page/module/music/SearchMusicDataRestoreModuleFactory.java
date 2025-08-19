package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.music;

import X.C0Z2F;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMusicDataRestoreModuleFactory implements IModule.IFactory {
    public static volatile SearchMusicDataRestoreModuleFactory LIZ;

    public static SearchMusicDataRestoreModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMusicDataRestoreModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMusicDataRestoreModuleFactory();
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
        return "music_data_restore";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0Z2F();
    }
}
