package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.tts;

import X.C1200490hEi;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.services.NitaOptAB;

/* loaded from: classes15.dex */
public class SearchAiTTSModuleFactory implements IModule.IFactory {
    public static volatile SearchAiTTSModuleFactory LIZ;

    public static SearchAiTTSModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiTTSModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiTTSModuleFactory();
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
        return "SearchAiTTSModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C1200490hEi c1200490hEi;
        if (!(obj instanceof C1200490hEi) || (c1200490hEi = (C1200490hEi) obj) == null) {
            c1200490hEi = new C1200490hEi(false, false, false, false, NitaOptAB.OPEN_ALL);
        }
        return new AiTTSModule(c1200490hEi);
    }
}
