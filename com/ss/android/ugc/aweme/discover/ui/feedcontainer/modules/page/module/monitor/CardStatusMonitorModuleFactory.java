package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class CardStatusMonitorModuleFactory implements IModule.IFactory {
    public static volatile CardStatusMonitorModuleFactory LIZ;

    public static CardStatusMonitorModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (CardStatusMonitorModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new CardStatusMonitorModuleFactory();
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
        return "activity_monitor";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CardStatusMonitorModule();
    }
}
