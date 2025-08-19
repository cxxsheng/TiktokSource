package com.ss.android.ugc.aweme.pinch.quick.presenter;

import X.C1025120cfr;
import X.C2002107m4;
import Y.AObjectS170S0100000_33;
import Y.AObjectS96S0200000_46;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ShrinkPinchPresenter extends FeedKtAsyncPresenter {
    public IPinchViewModel q;
    public float r = 1.0f;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11578t;
    public final TransmitHandler u;
    public final Lazy v;
    public final Lazy w;
    public Boolean x;
    public final Lazy y;

    public final boolean LJJJJLI() {
        FragmentActivity activity;
        String aid;
        Fragment fragment = LJJIZ().fragment;
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return false;
        }
        Aweme awemeAl1 = C2002107m4.al1(activity);
        String aid2 = null;
        if (awemeAl1 != null) {
            aid = awemeAl1.getAid();
        } else {
            aid = null;
        }
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            return false;
        }
        return true;
    }

    public final void LJJJJLL() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putString("parentTabId", "homepage_hot_container");
            bundle.putString("enterType", EnterMethod.PINCH_ZOOM_OUT.getMethod());
            bundle.putString("enter_from", this.h);
            bundle.putString("route_cid", "ShrinkPinchPresenter_switchTab");
            topTabAbility.switchToTab("homepage_square", bundle);
        }
    }

    public ShrinkPinchPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShrinkPinchPresenter_<init>_handler");
        this.u = transmitHandler;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 886));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 885));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 940));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        FragmentActivity activity;
        Fragment fragment = LJJIZ().fragment;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            this.q = FeedPinchService.INSTANCE.getPinchViewModel(activity, LJJIZ().getEventType());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        IPinchViewModel iPinchViewModel = this.q;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(fragment, new AObjectS96S0200000_46(this, (C1025120cfr) fragment, 8));
        }
        IPinchViewModel iPinchViewModel2 = this.q;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.tK(fragment, new AObjectS170S0100000_33(this, 349));
        }
        IPinchViewModel iPinchViewModel3 = this.q;
        if (iPinchViewModel3 != null) {
            iPinchViewModel3.CM0(fragment, new AObjectS170S0100000_33(this, 350));
        }
    }
}
