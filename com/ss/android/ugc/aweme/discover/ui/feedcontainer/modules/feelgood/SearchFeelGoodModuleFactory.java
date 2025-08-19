package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feelgood;

import X.C1195910h7K;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchFeelGoodModuleFactory implements IModule.IFactory {
    public static volatile SearchFeelGoodModuleFactory LIZ;

    public static SearchFeelGoodModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchFeelGoodModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchFeelGoodModuleFactory();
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
        return "SearchFeelGood";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1195910h7K();
    }
}
