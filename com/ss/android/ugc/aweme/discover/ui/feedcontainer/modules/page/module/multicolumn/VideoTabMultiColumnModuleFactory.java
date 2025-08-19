package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VideoTabMultiColumnModuleFactory implements IModule.IFactory {
    public static volatile VideoTabMultiColumnModuleFactory LIZ;

    public static VideoTabMultiColumnModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoTabMultiColumnModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoTabMultiColumnModuleFactory();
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
        return "VideoTabMultiColumnModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new VideoTabMultiColumnModule();
    }
}
