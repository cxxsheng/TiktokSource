package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C0Z9V;
import X.C0Z9X;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOriginalHeaderModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOriginalHeaderModuleFactory LIZ;

    public static SearchAiOriginalHeaderModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalHeaderModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalHeaderModuleFactory();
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
        return "SearchAiContentHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0Z9X c0z9x;
        if (obj instanceof C0Z9X) {
            c0z9x = (C0Z9X) obj;
        } else {
            c0z9x = null;
        }
        return new C0Z9V(c0z9x);
    }
}
