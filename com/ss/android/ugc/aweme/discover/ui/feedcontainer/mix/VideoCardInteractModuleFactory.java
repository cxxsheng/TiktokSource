package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VideoCardInteractModuleFactory implements IModule.IFactory {
    public static volatile VideoCardInteractModuleFactory LIZ;

    public static VideoCardInteractModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoCardInteractModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoCardInteractModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "CardInteract";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MixCardInteractModule() { // from class: X.02oy
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixCardInteractModule, X.InterfaceC1073290dvY
            public final String getEnterFrom(boolean z) {
                return "search_result";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixCardInteractModule, X.InterfaceC1073290dvY
            public final String getEventType() {
                return "search_result";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixCardInteractModule, X.InterfaceC1073290dvY
            public final String o2() {
                return "search_result";
            }
        };
    }
}
