package com.ss.android.ugc.aweme.search.component.ui.input.outer;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiV2InnerModuleFactory implements IModule.IFactory {
    public static volatile AiV2InnerModuleFactory LIZ;

    public static AiV2InnerModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiV2InnerModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiV2InnerModuleFactory();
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
        return "AiV2InnerModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiV2InnerModule();
    }
}
