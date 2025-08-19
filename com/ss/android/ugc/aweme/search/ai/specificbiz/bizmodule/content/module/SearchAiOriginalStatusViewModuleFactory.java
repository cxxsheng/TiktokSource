package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C897060Z0z;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOriginalStatusViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOriginalStatusViewModuleFactory LIZ;

    public static SearchAiOriginalStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat_original_page";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "ai_original_status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C897060Z0z c897060Z0z;
        if (obj instanceof C897060Z0z) {
            c897060Z0z = (C897060Z0z) obj;
        } else {
            c897060Z0z = null;
        }
        return new SearchAiOriginalStatusViewModule(c897060Z0z);
    }
}
