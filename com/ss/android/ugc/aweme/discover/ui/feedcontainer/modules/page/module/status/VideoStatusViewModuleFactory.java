package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import X.C0ZAP;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;

/* loaded from: classes12.dex */
public class VideoStatusViewModuleFactory implements IModule.IFactory {
    public static volatile VideoStatusViewModuleFactory LIZ;

    public static VideoStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoStatusViewModuleFactory();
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
        return "status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        StatusViewConfig statusViewConfig;
        if (obj instanceof StatusViewConfig) {
            statusViewConfig = (StatusViewConfig) obj;
        } else {
            statusViewConfig = null;
        }
        return new C0ZAP(statusViewConfig);
    }
}
