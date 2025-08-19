package com.ss.android.ugc.aweme.search.visualsearch.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;

/* loaded from: classes12.dex */
public class MixStatusViewModuleV3Factory implements IModule.IFactory {
    public static volatile MixStatusViewModuleV3Factory LIZ;

    public static MixStatusViewModuleV3Factory LIZ() {
        if (LIZ == null) {
            synchronized (MixStatusViewModuleV3Factory.class) {
                if (LIZ == null) {
                    LIZ = new MixStatusViewModuleV3Factory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "general_vision_ai";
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
        return new MixStatusViewModuleV3(statusViewConfig);
    }
}
