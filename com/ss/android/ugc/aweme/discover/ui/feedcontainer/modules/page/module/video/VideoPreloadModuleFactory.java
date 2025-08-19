package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.video;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VideoPreloadModuleFactory implements IModule.IFactory {
    public static volatile VideoPreloadModuleFactory LIZ;

    public static VideoPreloadModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoPreloadModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoPreloadModuleFactory();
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
        return "video_preload";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new VideoPreloadModule();
    }
}
