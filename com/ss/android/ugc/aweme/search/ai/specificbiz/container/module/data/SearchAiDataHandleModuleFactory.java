package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data;

import X.C896720Yzr;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public final class SearchAiDataHandleModuleFactory implements IModule.IFactory {
    public static volatile SearchAiDataHandleModuleFactory LIZ;

    public static SearchAiDataHandleModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiDataHandleModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiDataHandleModuleFactory();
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
        return "SearchAiSseDataHandleModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C896720Yzr c896720Yzr;
        if (!(obj instanceof C896720Yzr) || (c896720Yzr = (C896720Yzr) obj) == null) {
            c896720Yzr = new C896720Yzr(false);
        }
        return new SearchAiSseDataHandleModule(c896720Yzr);
    }
}
