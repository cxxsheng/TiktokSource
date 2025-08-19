package com.ss.android.ugc.aweme.feed.uimodule;

import X.C19420210rd;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.FollowActionBtnPriorityExperiment;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class RecommendMateVideoButtonModule extends FeedBottomActionClientModule {
    public final String c;
    public final C19420210rd d;

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d109d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RecommendMateVideoButtonModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.d;
    }

    public RecommendMateVideoButtonModule() {
        this("");
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        if (((Boolean) FollowActionBtnPriorityExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(this.c, "homepage_hot")) {
            return ((Number) BottomActionViewPriority.BottomBtnActionPriority.LIZ.getValue()).intValue();
        }
        return BottomActionViewPriority.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
    }

    public RecommendMateVideoButtonModule(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.c = enterFrom;
        this.d = new C19420210rd();
    }
}
