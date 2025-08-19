package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class GeneralRequestParamsFactory implements IModule.IFactory {
    public static volatile GeneralRequestParamsFactory LIZ;

    public static GeneralRequestParamsFactory LIZ() {
        if (LIZ == null) {
            synchronized (GeneralRequestParamsFactory.class) {
                if (LIZ == null) {
                    LIZ = new GeneralRequestParamsFactory();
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
        return "RequestParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new RequestParamsModule((RequestParamsConfig) obj);
    }
}
