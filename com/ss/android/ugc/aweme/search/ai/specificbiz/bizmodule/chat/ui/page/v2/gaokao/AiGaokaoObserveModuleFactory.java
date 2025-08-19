package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.gaokao;

import X.C1209860hTp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiGaokaoObserveModuleFactory implements IModule.IFactory {
    public static volatile AiGaokaoObserveModuleFactory LIZ;

    public static AiGaokaoObserveModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiGaokaoObserveModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiGaokaoObserveModuleFactory();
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
        return "AiGaokaoObserveModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1209860hTp();
    }
}
