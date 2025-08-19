package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.partshow;

import X.C1206250hO0;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiPartShowStateModuleFactory implements IModule.IFactory {
    public static volatile SearchAiPartShowStateModuleFactory LIZ;

    public static SearchAiPartShowStateModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiPartShowStateModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiPartShowStateModuleFactory();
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
        return "AiPartShowStateModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1206250hO0();
    }
}
