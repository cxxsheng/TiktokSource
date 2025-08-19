package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import X.C0ZAQ;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;

/* loaded from: classes12.dex */
public class StatusViewModuleFactory implements IModule.IFactory {
    public static volatile StatusViewModuleFactory LIZ;

    public static StatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (StatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new StatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general";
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
        return new C0ZAQ(statusViewConfig);
    }
}
