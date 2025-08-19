package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;

/* loaded from: classes12.dex */
public class ExpStatusViewModuleFactory implements IModule.IFactory {
    public static volatile ExpStatusViewModuleFactory LIZ;

    public static ExpStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "experience";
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
        return new ExpStatusViewModule(statusViewConfig);
    }
}
