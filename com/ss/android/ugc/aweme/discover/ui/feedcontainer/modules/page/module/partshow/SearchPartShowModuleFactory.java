package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.partshow;

import X.C0ZA3;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchPartShowModuleFactory implements IModule.IFactory {
    public static volatile SearchPartShowModuleFactory LIZ;

    public static SearchPartShowModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchPartShowModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchPartShowModuleFactory();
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
        return "SearchPartShowModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0ZA3();
    }
}
