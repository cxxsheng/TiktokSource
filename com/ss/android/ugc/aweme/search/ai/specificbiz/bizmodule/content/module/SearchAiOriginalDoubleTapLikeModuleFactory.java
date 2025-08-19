package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C8186031p;
import X.C899280Z9n;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOriginalDoubleTapLikeModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOriginalDoubleTapLikeModuleFactory LIZ;

    public static SearchAiOriginalDoubleTapLikeModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalDoubleTapLikeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalDoubleTapLikeModuleFactory();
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
        return "SearchAiOriginalDoubleTapLikeModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        boolean z = obj instanceof C8186031p;
        return new C899280Z9n();
    }
}
