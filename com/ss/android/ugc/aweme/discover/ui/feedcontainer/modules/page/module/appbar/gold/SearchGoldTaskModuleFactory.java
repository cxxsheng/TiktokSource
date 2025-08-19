package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.gold;

import X.C770802sx;
import X.C882350Ycg;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchGoldTaskModuleFactory implements IModule.IFactory {
    public static volatile SearchGoldTaskModuleFactory LIZ;

    public static SearchGoldTaskModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoldTaskModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoldTaskModuleFactory();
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
        return "gold_task";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        boolean z = obj instanceof C770802sx;
        return new C882350Ycg();
    }
}
