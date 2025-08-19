package com.ss.android.ugc.aweme.detail.layer;

import X.C0LMC;
import X.C1024360ced;
import X.C1229530hzY;
import X.C554160Lhb;
import android.app.Activity;
import android.content.Intent;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommonFeedLayerMaskRecommendRelatedVideoDetailFragmentPanel extends C0LMC {
    public final Lazy C2;
    public final Lazy G2;
    public final Lazy H2;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC
    public final void g() {
        if (Intrinsics.areEqual(ClickDescLayerMaskRelatedCommendExp.LJIIIIZZ.getValue(), Boolean.TRUE)) {
            LLLZI(false);
        } else {
            super.g();
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        Intent intent;
        super.onResume();
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("extra_disable_vertical_view_pager_scroll", false)) {
            getFeedContext();
            feedViewPagerContext().LJIILLIIL(true);
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Integer> qLiveData3;
        Intent intent;
        super.onPageSelected();
        Activity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("extra_disable_vertical_view_pager_scroll", false)) {
            return;
        }
        C1229530hzY c1229530hzY = (C1229530hzY) this.G2.getValue();
        if (c1229530hzY != null && (qLiveData3 = c1229530hzY.j) != null) {
            qLiveData3.setValue(Integer.valueOf(getCurIndex()));
        }
        C1229530hzY c1229530hzY2 = (C1229530hzY) this.C2.getValue();
        if (c1229530hzY2 != null && (qLiveData2 = c1229530hzY2.j) != null) {
            qLiveData2.setValue(Integer.valueOf(getCurIndex()));
        }
        C554160Lhb c554160Lhb = (C554160Lhb) this.H2.getValue();
        if (c554160Lhb != null && (qLiveData = c554160Lhb.c) != null) {
            qLiveData.setValue(Integer.valueOf(getCurIndex()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonFeedLayerMaskRecommendRelatedVideoDetailFragmentPanel(FeedParam params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.C2 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, BuildConfig.VERSION_CODE));
        this.G2 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 191));
        this.H2 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 189));
    }
}
