package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1024530ceu;
import X.C1655810t56;
import Y.AObserverS253S0100000_23;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class QuicklySwipeGuidePresenter extends C1024530ceu {

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10054t = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 390));

    @Override // X.C1024530ceu
    public final String Y() {
        return "fast_slide";
    }

    @Override // X.C1024530ceu
    public final int a0() {
        return 1;
    }

    @Override // X.C1024530ceu
    public final void V(boolean z) {
        QLiveData<Aweme> qLiveData;
        super.V(z);
        C1655810t56 c1655810t56 = (C1655810t56) this.f10054t.getValue();
        if (c1655810t56 != null && (qLiveData = c1655810t56.C) != null) {
            qLiveData.setValue(null);
        }
    }

    @Override // X.C1024530ceu
    public final void Z(boolean z) {
        QArchLiveData<Boolean> qArchLiveData;
        super.Z(z);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.H1) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.C1024530ceu, X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.n_f_res_0x7f0a5f32);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
    }

    @Override // X.C1024530ceu, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Aweme> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = (C1655810t56) this.f10054t.getValue();
        if (c1655810t56 != null && (qLiveData = c1655810t56.C) != null) {
            qLiveData.observe(fragment, new AObserverS253S0100000_23(this, 16));
        }
    }
}
