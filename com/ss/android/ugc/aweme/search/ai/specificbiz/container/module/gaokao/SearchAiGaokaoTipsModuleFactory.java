package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao.SearchAiGaokaoTips;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchAiGaokaoTipsModuleFactory implements IModule.IFactory {
    public static volatile SearchAiGaokaoTipsModuleFactory LIZ;

    public static SearchAiGaokaoTipsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiGaokaoTipsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiGaokaoTipsModuleFactory();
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
        return "SearchAiGaokaoTipsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseModule() { // from class: X.0hLS
            public SearchAiGaokaoTips d;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onDestroy() {
                boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
                super.onDestroy();
                SceneContextTracker.pop(zPush);
                SearchAiGaokaoTips searchAiGaokaoTips = this.d;
                if (searchAiGaokaoTips != null) {
                    searchAiGaokaoTips.LJII();
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onPause() {
                boolean zPush = SceneContextTracker.push(this, "onPause", "business");
                super.onPause();
                SceneContextTracker.pop(zPush);
                SearchAiGaokaoTips searchAiGaokaoTips = this.d;
                if (searchAiGaokaoTips != null) {
                    searchAiGaokaoTips.LJIIIIZZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
            public final void onResume() {
                boolean zPush = SceneContextTracker.push(this, "onResume", "business");
                super.onResume();
                SceneContextTracker.pop(zPush);
                SearchAiGaokaoTips searchAiGaokaoTips = this.d;
                if (searchAiGaokaoTips != null) {
                    searchAiGaokaoTips.LJIIIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void LLLLLLLZIL(C0ZHL moduleContext) {
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.LLLLLLLZIL(moduleContext);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
            public final void u(C0ZHL moduleContext) {
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                super.u(moduleContext);
                this.d = new SearchAiGaokaoTips((ConstraintLayout) moduleContext.LIZJ.findViewById(R.id.w2i), moduleContext.LIZJ, moduleContext.LIZIZ);
            }
        };
    }
}
