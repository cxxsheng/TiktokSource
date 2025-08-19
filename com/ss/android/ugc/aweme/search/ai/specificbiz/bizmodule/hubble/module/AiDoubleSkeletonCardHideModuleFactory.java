package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.hubble.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiDoubleSkeletonCardHideModuleFactory implements IModule.IFactory {
    public static volatile AiDoubleSkeletonCardHideModuleFactory LIZ;

    public static AiDoubleSkeletonCardHideModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiDoubleSkeletonCardHideModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiDoubleSkeletonCardHideModuleFactory();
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
        return "AiDoubleSkeletonCardHideModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiDoubleSkeletonCardHideModule();
    }
}
