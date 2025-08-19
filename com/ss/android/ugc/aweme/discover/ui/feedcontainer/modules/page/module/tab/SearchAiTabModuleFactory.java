package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab;

import X.C1186090grU;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiTabModuleFactory implements IModule.IFactory {
    public static volatile SearchAiTabModuleFactory LIZ;

    public static SearchAiTabModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiTabModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiTabModuleFactory();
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
        return "search_ai_tab";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1186090grU();
    }
}
