package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data;

import X.C0ZHB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class SearchAiDataHolderModuleFactory implements IModule.IFactory {
    public static volatile SearchAiDataHolderModuleFactory LIZ;

    public static SearchAiDataHolderModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiDataHolderModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiDataHolderModuleFactory();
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
        return "SearchAiDataHolderModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0ZHB c0zhb;
        if (!(obj instanceof C0ZHB) || (c0zhb = (C0ZHB) obj) == null) {
            c0zhb = new C0ZHB(false);
        }
        return new SearchAiDataHolderModule(c0zhb);
    }
}
