package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.config;

import X.C0ZHC;
import X.C1185980grJ;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOperationConfigModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOperationConfigModuleFactory LIZ;

    public static SearchAiOperationConfigModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOperationConfigModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOperationConfigModuleFactory();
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
        return "SearchAiOperationConfigModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0ZHC c0zhc;
        if (obj instanceof C0ZHC) {
            c0zhc = (C0ZHC) obj;
        } else {
            c0zhc = null;
        }
        return new C1185980grJ(c0zhc);
    }
}
