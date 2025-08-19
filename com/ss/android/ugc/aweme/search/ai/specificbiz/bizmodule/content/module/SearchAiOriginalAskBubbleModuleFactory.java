package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C0Z9X;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOriginalAskBubbleModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOriginalAskBubbleModuleFactory LIZ;

    public static SearchAiOriginalAskBubbleModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalAskBubbleModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalAskBubbleModuleFactory();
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
        return "SearchAiContentAskBubbleModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0Z9X c0z9x;
        if (obj instanceof C0Z9X) {
            c0z9x = (C0Z9X) obj;
        } else {
            c0z9x = null;
        }
        return new SearchAiOriginalAskBubbleModule(c0z9x);
    }
}
