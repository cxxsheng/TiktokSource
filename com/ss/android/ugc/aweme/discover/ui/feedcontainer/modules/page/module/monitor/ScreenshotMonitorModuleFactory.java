package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ScreenshotMonitorModuleFactory implements IModule.IFactory {
    public static volatile ScreenshotMonitorModuleFactory LIZJ;
    public final String LIZ = "ScreenShootMonitor";
    public final String LIZIZ = "";

    public static ScreenshotMonitorModuleFactory LIZ() {
        if (LIZJ == null) {
            synchronized (ScreenshotMonitorModuleFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new ScreenshotMonitorModuleFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ScreenshotMonitorModule();
    }
}
