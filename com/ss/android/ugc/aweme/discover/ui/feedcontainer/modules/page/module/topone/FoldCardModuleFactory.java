package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import X.C1214810hbo;
import X.C1214890hbw;
import X.C938603ev;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.FoldableData;

/* loaded from: classes20.dex */
public final class FoldCardModuleFactory implements IModule.IFactory {
    public static volatile FoldCardModuleFactory LIZ;

    public static FoldCardModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (FoldCardModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new FoldCardModuleFactory();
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
        return "fold_card_module";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C1214890hbw c1214890hbw;
        if (!(obj instanceof C1214890hbw) || (c1214890hbw = (C1214890hbw) obj) == null) {
            FoldableData foldableData = new FoldableData();
            foldableData.setFold(false);
            foldableData.setScrollPause(false);
            foldableData.setFoldHeight(0);
            foldableData.setInitHeight(0);
            foldableData.setScrollThreshold((int) C938603ev.LIZ(100));
            foldableData.setFoldButtonText("展开全部");
            c1214890hbw = new C1214890hbw(foldableData);
        }
        return new C1214810hbo(c1214890hbw);
    }
}
