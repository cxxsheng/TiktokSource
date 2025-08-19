package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C901160ZGt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class AiQueryViewModuleFactory implements IModule.IFactory {
    public static volatile AiQueryViewModuleFactory LIZ;

    public static AiQueryViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiQueryViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiQueryViewModuleFactory();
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
        return "SearchAiSendQueryModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C901160ZGt c901160ZGt;
        if (!(obj instanceof C901160ZGt) || (c901160ZGt = (C901160ZGt) obj) == null) {
            c901160ZGt = new C901160ZGt(false);
        }
        return new AiQueryViewModule(c901160ZGt);
    }
}
