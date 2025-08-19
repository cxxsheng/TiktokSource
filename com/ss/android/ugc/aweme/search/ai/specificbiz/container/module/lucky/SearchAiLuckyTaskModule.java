package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.lucky;

import X.C0KIM;
import X.C0ZHL;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202560hI3;
import X.C517580KBl;
import X.C849403Dl;
import X.C895680YyB;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.app.service.DefaultSearchLuckyImpl;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.deeplink.ISearchLuckyService;
import com.ss.android.ugc.aweme.deeplink.Task;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiLuckyTaskModule extends BaseModule {
    public SearchAiViewModel d;
    public C1200530hEm e;
    public C1201570hGS f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        FragmentActivity fragmentActivity;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        ISearchLuckyService iSearchLuckyServiceLIZ = DefaultSearchLuckyImpl.LIZ();
        Task task = Task.SEARCH_AI_TASK;
        iSearchLuckyServiceLIZ.stopTimingPendant(task);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        iSearchLuckyServiceLIZ.hidePendant(task, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        String enterFrom;
        MutableLiveData<C1201590hGU> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        SearchAIInputEditBar searchAIInputEditBar;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.d = C517580KBl.LIZ(moduleContext.LIZJ);
        this.e = C895680YyB.LIZ(moduleContext.LIZJ);
        this.f = C0KIM.LIZ(moduleContext.LIZJ);
        ISearchLuckyService iSearchLuckyServiceLIZ = DefaultSearchLuckyImpl.LIZ();
        String queryWord = iSearchLuckyServiceLIZ.getQueryWord();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前活动状态");
        sb.append(iSearchLuckyServiceLIZ.getCounterTaskStatus());
        sb.append(", enterFrom:");
        C1200530hEm c1200530hEm = this.e;
        if (c1200530hEm != null && (c1202560hI3Yk1 = c1200530hEm.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        sb.append(enterFrom);
        sb.append(", luckyQueryWord:");
        sb.append(queryWord);
        C1200500hEj.LIZIZ("SearchAiLuckModule", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(iSearchLuckyServiceLIZ.getTimerTaskStatus(), "0") && LoaderUtil.INSTANCE.isNotNullOrEmpty(queryWord) && iSearchLuckyServiceLIZ.isSearchAITask()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("展示活动气泡 luckyQueryWord:");
            sb2.append(queryWord);
            C1200500hEj.LIZIZ("SearchAiLuckModule", StringBuilderCache.release(sb2));
            SearchAiViewModel searchAiViewModel = this.d;
            if (searchAiViewModel != null && (searchAIInputEditBar = searchAiViewModel.E) != null) {
                Intrinsics.checkNotNull(queryWord);
                searchAIInputEditBar.LJIL(queryWord, true);
            }
            SearchAiViewModel searchAiViewModel2 = this.d;
            if (searchAiViewModel2 != null) {
                searchAiViewModel2.el1(InputMode.MANUAL, false);
            }
            SearchAiViewModel searchAiViewModel3 = this.d;
            if (searchAiViewModel3 != null && (nextLiveData = searchAiViewModel3.u) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
        }
        if (Intrinsics.areEqual(iSearchLuckyServiceLIZ.getTimerTaskStatus(), ProfileManager.VERSION)) {
            C1200500hEj.LIZIZ("SearchAiLuckModule", "活动进行中");
            Task task = Task.SEARCH_AI_TASK;
            iSearchLuckyServiceLIZ.showPendant(task, moduleContext.LIZJ);
            iSearchLuckyServiceLIZ.startTimingPendant(task);
        }
        C1201570hGS c1201570hGS = this.f;
        if (c1201570hGS != null && (mutableLiveData = c1201570hGS.a) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C849403Dl(new ALambdaS499S0200000_26(iSearchLuckyServiceLIZ, moduleContext, 64)));
        }
    }
}
