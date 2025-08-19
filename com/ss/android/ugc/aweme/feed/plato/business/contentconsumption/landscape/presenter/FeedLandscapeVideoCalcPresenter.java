package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter;

import X.C09AM;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C1655810t56;
import X.C1669950tRu;
import X.C1670020tS1;
import X.C1670100tS9;
import X.C1670630tT0;
import X.C1672480tVz;
import X.C1692800u2l;
import X.C1692850u2q;
import X.C1693080u3D;
import X.C1CZ5;
import X.C2002107m4;
import X.C2284708qY;
import X.C818150VwQ;
import X.InterfaceC1685090tqK;
import X.InterfaceC816100Vt7;
import X.RunnableC1669970tRw;
import X.ViewTreeObserverOnGlobalLayoutListenerC1669920tRr;
import X.ViewTreeObserverOnGlobalLayoutListenerC1669930tRs;
import Y.AObjectS170S0100000_33;
import Y.AObserverS238S0100000_4;
import Y.AObserverS263S0100000_33;
import android.content.res.Configuration;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeVideoCalcPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLandscapeVideoCalcPresenter extends C818150VwQ {
    public final InterfaceC816100Vt7 a;
    public final View b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final C1670100tS9 k;
    public ViewTreeObserverOnGlobalLayoutListenerC1669930tRs l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1669970tRw f9966m;
    public boolean n;
    public boolean o;
    public final ViewTreeObserverOnGlobalLayoutListenerC1669920tRr p;
    public boolean q;
    public boolean r;
    public final C1669950tRu s;

    public final FeedItemFragmentVM Y() {
        return (FeedItemFragmentVM) this.i.getValue();
    }

    public final boolean Z() {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        if (Build.VERSION.SDK_INT < 24 || (videoItemParams = this.videoItemParams) == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (activity = c1025120cfr.getActivity()) == null || !activity.isInMultiWindowMode()) {
            return false;
        }
        return true;
    }

    public final void f0() {
        T(false);
        U(false);
        InterfaceC1685090tqK interfaceC1685090tqKE0 = e0();
        if (interfaceC1685090tqKE0 != null) {
            interfaceC1685090tqKE0.LJJII(this.k);
        }
    }

    public final View getVideoView() {
        this.videoItemParams.mBaseFeedPlayerView.getVideoView();
        this.a.getVideoView();
        return this.a.getVideoView();
    }

    public final boolean a0() {
        VideoItemParams videoItemParams;
        Aweme aweme;
        VideoItemParams videoItemParams2;
        Aweme aweme2;
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZJ() && (videoItemParams = this.videoItemParams) != null && (aweme = videoItemParams.getAweme()) != null && C1693080u3D.LJIIZILJ(aweme) && (videoItemParams2 = this.videoItemParams) != null && (aweme2 = videoItemParams2.getAweme()) != null && C1692800u2l.LJ(aweme2)) {
            return true;
        }
        return false;
    }

    public final boolean b0() {
        if ((this.videoItemParams.getAweme().isStory() && this.videoItemParams.LJJJLL()) || this.videoItemParams.getAweme().isFamiliarGroup()) {
            return false;
        }
        return true;
    }

    public final InterfaceC1685090tqK e0() {
        Aweme aweme;
        String paymentEntranceKey = this.videoItemParams.LJJ().getPaymentEntranceKey();
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        String aid = null;
        if (iPaymentServiceLJIILJJIL == null) {
            return null;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        }
        Intrinsics.checkNotNull(paymentEntranceKey);
        return iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        Aweme aweme;
        super.unBindSafe();
        reset();
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme)) {
            EventBusWrapper.unregister(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBindSafe, this = ");
        sb.append(this);
        d0(this, StringBuilderCache.release(sb));
    }

    public final void W() {
        FeedItemFragmentVM feedItemFragmentVMY;
        QLiveData<Boolean> qLiveData;
        if (this.b.getTop() != this.c && (feedItemFragmentVMY = Y()) != null && (qLiveData = feedItemFragmentVMY.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            if (!this.r) {
                d0(this, "mLandscapeObserver: onFragmentResume = false");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("landscapeContainerPosition: mLandscapeEnterTop = ");
            sb.append(this.c);
            sb.append(", top = ");
            sb.append(this.b.getTop());
            d0(this, StringBuilderCache.release(sb));
            this.c = this.b.getTop();
            V();
        }
    }

    public final void c0() {
        Aweme aweme;
        String eventType;
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        View view = getView();
        c1670630tT0.getClass();
        if (aweme != null && C1670630tT0.LIZJ(aweme) && view != null && view.getVisibility() == 0) {
            C1670630tT0.LIZLLL(aweme, eventType, false);
        }
        T(true);
        U(true);
        d0(this, "addVideoViewTreeObserver = onPageSelect");
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0tRy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W();
            }
        });
        X(null);
    }

    public final void reset() {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Integer> qLiveData3;
        Aweme aweme;
        if (a0()) {
            C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            c1670630tT0.getClass();
            if (!C1670630tT0.LIZJ(aweme)) {
                return;
            }
        }
        this.g = 0;
        this.d = 0;
        this.e = 0;
        this.c = 0;
        this.f = 0;
        FeedItemFragmentVM feedItemFragmentVMY = Y();
        if (feedItemFragmentVMY != null && (qLiveData3 = feedItemFragmentVMY.p6) != null) {
            qLiveData3.postValue(0);
        }
        if (!Z()) {
            C1670630tT0.LIZ.getClass();
            if (!C1670630tT0.LIZ(null)) {
                FeedItemFragmentVM feedItemFragmentVMY2 = Y();
                if (feedItemFragmentVMY2 != null && (qLiveData2 = feedItemFragmentVMY2.r6) != null) {
                    qLiveData2.setValue(Boolean.TRUE);
                }
                this.q = false;
                return;
            }
        }
        FeedItemFragmentVM feedItemFragmentVMY3 = Y();
        if (feedItemFragmentVMY3 != null && (qLiveData = feedItemFragmentVMY3.r6) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        this.q = true;
    }

    public final void V() {
        Aweme aweme;
        QLiveData<Boolean> qLiveData;
        int i;
        QLiveData<Integer> qLiveData2;
        QLiveData<Integer> qLiveData3;
        QLiveData<Integer> qLiveData4;
        Integer value;
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculate, noNeedShow = ");
            sb.append(Log.getStackTraceString(new Throwable()));
            d0(this, StringBuilderCache.release(sb));
            return;
        }
        if (this.c > 0 && this.d > 0) {
            FeedItemFragmentVM feedItemFragmentVMY = Y();
            int iIntValue = 0;
            if (feedItemFragmentVMY == null || (qLiveData = feedItemFragmentVMY.r6) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) || this.videoItemParams.feedShareComponent.o3()) {
                return;
            }
            int iIntValue2 = ((this.c - ((Number) this.h.getValue()).intValue()) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - this.d;
            int i2 = C1672480tVz.LIZ;
            Aweme aweme2 = this.videoItemParams.getAweme();
            if (C1672480tVz.LIZ(aweme2, this.videoItemParams.getEventType()) && C1672480tVz.LIZIZ(aweme2)) {
                i = C1672480tVz.LIZ;
            } else {
                i = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("diff: ");
            sb2.append(iIntValue2);
            sb2.append(", boundaryValue: ");
            sb2.append(i);
            d0(this, StringBuilderCache.release(sb2));
            if (iIntValue2 > i) {
                i0(0);
                return;
            }
            if (iIntValue2 < i) {
                int i3 = i - iIntValue2;
                if (this.videoItemParams.LJJJJIZL()) {
                    int iDp2px = UnitUtils.dp2px(120.0d);
                    FeedItemFragmentVM feedItemFragmentVMY2 = Y();
                    if (feedItemFragmentVMY2 != null && (qLiveData4 = feedItemFragmentVMY2.p6) != null && (value = qLiveData4.getValue()) != null) {
                        iIntValue = value.intValue();
                    }
                    int i4 = i3 + iIntValue;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("realUpY = ");
                    sb3.append(i4);
                    sb3.append(", minDiff = ");
                    sb3.append(iDp2px);
                    sb3.append(", upY = ");
                    sb3.append(i3);
                    sb3.append(", currentDiff = ");
                    sb3.append(iIntValue);
                    d0(this, StringBuilderCache.release(sb3));
                    if (i4 > iDp2px) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("距离过小，上移");
                        int i5 = i4 - iDp2px;
                        sb4.append(i5);
                        sb4.append(", 并压缩气泡高度: ");
                        sb4.append(iDp2px);
                        d0(this, StringBuilderCache.release(sb4));
                        FeedItemFragmentVM feedItemFragmentVMY3 = Y();
                        if (feedItemFragmentVMY3 != null && (qLiveData3 = feedItemFragmentVMY3.p6) != null) {
                            qLiveData3.postValue(Integer.valueOf(iDp2px));
                        }
                        i0(i5);
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("距离过小, 压缩气泡高度: ");
                    sb5.append(i4);
                    d0(this, StringBuilderCache.release(sb5));
                    FeedItemFragmentVM feedItemFragmentVMY4 = Y();
                    if (feedItemFragmentVMY4 != null && (qLiveData2 = feedItemFragmentVMY4.p6) != null) {
                        qLiveData2.postValue(Integer.valueOf(i4));
                        return;
                    }
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("距离过小，上移VideoView: ");
                sb6.append(i3);
                d0(this, StringBuilderCache.release(sb6));
                i0(i3);
                return;
            }
            i0(0);
        }
    }

    @Subscribe
    public final void onChapterSeekBarEvent(C09AM event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme) || !Intrinsics.areEqual(event.LIZ, this.videoItemParams.getAweme().getAid())) {
            return;
        }
        U(true);
        d0(this, "addVideoViewTreeObserver = onChapterSeekBarEvent");
    }

    public final void T(boolean z) {
        if (z) {
            if (!this.n) {
                ViewTreeObserverOnGlobalLayoutListenerC1669930tRs viewTreeObserverOnGlobalLayoutListenerC1669930tRs = this.l;
                if (viewTreeObserverOnGlobalLayoutListenerC1669930tRs != null) {
                    viewTreeObserverOnGlobalLayoutListenerC1669930tRs.LIZ();
                }
                View view = getView();
                RunnableC1669970tRw runnable = this.f9966m;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                ViewTreeObserverOnGlobalLayoutListenerC1669930tRs viewTreeObserverOnGlobalLayoutListenerC1669930tRs2 = new ViewTreeObserverOnGlobalLayoutListenerC1669930tRs(view, runnable);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1669930tRs2);
                view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1669930tRs2);
                this.l = viewTreeObserverOnGlobalLayoutListenerC1669930tRs2;
                this.n = true;
                return;
            }
            return;
        }
        if (!this.n) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1669930tRs viewTreeObserverOnGlobalLayoutListenerC1669930tRs3 = this.l;
        if (viewTreeObserverOnGlobalLayoutListenerC1669930tRs3 != null) {
            viewTreeObserverOnGlobalLayoutListenerC1669930tRs3.LIZ();
        }
        this.l = null;
        this.n = false;
    }

    public final void U(final boolean z) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (this.videoItemParams.LJJJLL() && this.videoItemParams.getAweme().isStory() && getVideoView() == null) {
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0t2b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.U(z);
                    FeedLandscapeVideoCalcPresenter.d0(this.a, "addVideoViewTreeObserver = isStoryListPlayer");
                }
            });
            return;
        }
        if (z) {
            if (!this.o) {
                View videoView = getVideoView();
                if (videoView != null && (viewTreeObserver2 = videoView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.p);
                }
                this.o = true;
                return;
            }
            return;
        }
        if (!this.o) {
            return;
        }
        View videoView2 = getVideoView();
        if (videoView2 != null && (viewTreeObserver = videoView2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.p);
        }
        this.o = false;
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Aweme aweme;
        FeedItemFragmentVM feedItemFragmentVMY;
        QLiveData<Boolean> qLiveData;
        super.onBindSafe(qModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindSafe, this = ");
        sb.append(this);
        d0(this, StringBuilderCache.release(sb));
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme) && (feedItemFragmentVMY = Y()) != null && (qLiveData = feedItemFragmentVMY.r6) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        if (b0()) {
            reset();
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        if (C1670630tT0.LIZJ(aweme2)) {
            EventBusWrapper.register(this);
        }
    }

    @Subscribe
    public final void onLandscapeCalculateEvent(C1670020tS1 event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme)) {
            return;
        }
        String aid2 = this.videoItemParams.getAweme().getAid();
        Aweme awemeAl1 = C2002107m4.al1(QPresenterKt.getActivity(this));
        if (awemeAl1 != null) {
            aid = awemeAl1.getAid();
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            U(true);
            d0(this, "addVideoViewTreeObserver = onLandscapeCalculateEvent");
        }
    }

    public final void X(Configuration configuration) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Aweme aweme;
        if (a0()) {
            C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            c1670630tT0.getClass();
            if (!C1670630tT0.LIZJ(aweme)) {
                return;
            }
        }
        if (!Z()) {
            C1670630tT0.LIZ.getClass();
            if (!C1670630tT0.LIZ(configuration)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkLandscapeEnterVisibility, isHideLandscapeEnter = ");
                sb.append(this.q);
                d0(this, StringBuilderCache.release(sb));
                if (this.q) {
                    FeedItemFragmentVM feedItemFragmentVMY = Y();
                    if (feedItemFragmentVMY != null && (qLiveData2 = feedItemFragmentVMY.r6) != null) {
                        qLiveData2.setValue(Boolean.TRUE);
                    }
                    V();
                    this.q = false;
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fold checkLandscapeEnterVisibility, isHideLandscapeEnter = ");
        sb2.append(this.q);
        d0(this, StringBuilderCache.release(sb2));
        if (this.q) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVMY2 = Y();
        if (feedItemFragmentVMY2 != null && (qLiveData = feedItemFragmentVMY2.r6) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        this.g = 0;
        i0(0);
        this.q = true;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Integer> doAdaptation;
        QLiveData<Configuration> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.videoItemParams.feedItemFragment.getLifecycle().addObserver(this.s);
        FeedItemFragmentVM feedItemFragmentVMY = Y();
        if (feedItemFragmentVMY != null && (qLiveData3 = feedItemFragmentVMY.S4) != null) {
            qLiveData3.observe(fragment, new AObserverS238S0100000_4(this, 43));
        }
        FeedItemFragmentVM feedItemFragmentVMY2 = Y();
        if (feedItemFragmentVMY2 != null && (doAdaptation = feedItemFragmentVMY2.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS263S0100000_33(this, 110));
        }
        FeedItemFragmentVM feedItemFragmentVMY3 = Y();
        if (feedItemFragmentVMY3 != null && (qLiveData2 = feedItemFragmentVMY3.c) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 111));
        }
        FeedItemFragmentVM feedItemFragmentVMY4 = Y();
        if (feedItemFragmentVMY4 != null && (qLiveData = feedItemFragmentVMY4.b) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 194), true);
        }
        C1655810t56 c1655810t56 = (C1655810t56) this.j.getValue();
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new C2284708qY(new ALambdaS917S0100000_33(this, 280)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i0(int r9) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeVideoCalcPresenter.i0(int):void");
    }

    public static void d0(FeedLandscapeVideoCalcPresenter feedLandscapeVideoCalcPresenter, String str) {
        String nickname;
        Aweme aweme;
        User author;
        feedLandscapeVideoCalcPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" -- ");
        VideoItemParams videoItemParams = feedLandscapeVideoCalcPresenter.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("");
        ALog.i("FeedLandscapeEntranceV2", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tS9] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tRw] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tRr] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0tRu] */
    public FeedLandscapeVideoCalcPresenter(InterfaceC816100Vt7 mFeedLandscapeCallBack, View mLandscapeEnterContainer) {
        Intrinsics.checkNotNullParameter(mFeedLandscapeCallBack, "mFeedLandscapeCallBack");
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainer, "mLandscapeEnterContainer");
        this.a = mFeedLandscapeCallBack;
        this.b = mLandscapeEnterContainer;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(335));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 256));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 438));
        this.k = new C1CZ5() { // from class: X.0tS9
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                String aid;
                String aid2;
                QLiveData<Boolean> qLiveData;
                Aweme aweme;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZ) {
                    VideoItemParams videoItemParams = this.a.videoItemParams;
                    Aweme aweme3 = null;
                    if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!TextUtils.isEmpty(aid)) {
                        String str = params.LIZIZ;
                        VideoItemParams videoItemParams2 = this.a.videoItemParams;
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (TextUtils.equals(str, aid2)) {
                            C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                            VideoItemParams videoItemParams3 = this.a.videoItemParams;
                            if (videoItemParams3 != null) {
                                aweme3 = videoItemParams3.getAweme();
                            }
                            c1670630tT0.getClass();
                            if (C1670630tT0.LIZJ(aweme3)) {
                                if (this.a.b0()) {
                                    this.a.reset();
                                }
                                FeedItemFragmentVM feedItemFragmentVMY = this.a.Y();
                                if (feedItemFragmentVMY != null && (qLiveData = feedItemFragmentVMY.r6) != null) {
                                    qLiveData.setValue(Boolean.TRUE);
                                }
                                this.a.c0();
                                EventBusWrapper.register(this);
                            }
                        }
                    }
                }
            }
        };
        this.f9966m = new Runnable() { // from class: X.0tRw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W();
            }
        };
        this.p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tRr
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewGroup.LayoutParams layoutParams;
                FrameLayout.LayoutParams layoutParams2;
                Object parent;
                int height;
                int height2;
                String eventType;
                Aweme aweme;
                int iLIZ;
                Aweme aweme2;
                int iRoundToInt;
                Aweme aweme3;
                Integer numValueOf;
                double d;
                View view;
                View videoView = this.a.getVideoView();
                Integer numValueOf2 = null;
                if (videoView != null) {
                    layoutParams = videoView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 != null && (layoutParams2.gravity & 48) == 48) {
                    return;
                }
                FeedLandscapeVideoCalcPresenter feedLandscapeVideoCalcPresenter = this.a;
                View videoView2 = feedLandscapeVideoCalcPresenter.getVideoView();
                if (videoView2 != null) {
                    parent = videoView2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    height = view.getHeight();
                } else {
                    height = 0;
                }
                View videoView3 = feedLandscapeVideoCalcPresenter.getVideoView();
                if (videoView3 != null) {
                    height2 = videoView3.getHeight();
                } else {
                    height2 = 0;
                }
                View videoView4 = feedLandscapeVideoCalcPresenter.getVideoView();
                VideoItemParams videoItemParams = feedLandscapeVideoCalcPresenter.videoItemParams;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                VideoItemParams videoItemParams2 = feedLandscapeVideoCalcPresenter.videoItemParams;
                if (videoItemParams2 != null) {
                    aweme = videoItemParams2.getAweme();
                } else {
                    aweme = null;
                }
                if (((Boolean) JxLandscapeMoveUpOptExp.LIZIZ.getValue()).booleanValue() && !LongerVideoSizeUtils.LIZ(aweme)) {
                    iLIZ = C2266381DgX.LJ(height2, height, videoView4, aweme, eventType);
                } else {
                    iLIZ = C2266381DgX.LIZ(eventType, height2, height, aweme);
                }
                if (iLIZ <= 0) {
                    iLIZ = (int) ((height / 2.0f) - (height2 / 2.0f));
                }
                feedLandscapeVideoCalcPresenter.g = iLIZ;
                feedLandscapeVideoCalcPresenter.e = height - iLIZ;
                VideoItemParams videoItemParams3 = feedLandscapeVideoCalcPresenter.videoItemParams;
                if (videoItemParams3 != null) {
                    aweme2 = videoItemParams3.getAweme();
                } else {
                    aweme2 = null;
                }
                if (LongerVideoSizeUtils.LIZ(aweme2)) {
                    VideoItemParams videoItemParams4 = feedLandscapeVideoCalcPresenter.videoItemParams;
                    if (videoItemParams4 != null) {
                        aweme3 = videoItemParams4.getAweme();
                    } else {
                        aweme3 = null;
                    }
                    iRoundToInt = feedLandscapeVideoCalcPresenter.e;
                    if (aweme3 != null) {
                        Video video = aweme3.getVideo();
                        if (video != null) {
                            numValueOf = Integer.valueOf(video.getHeight());
                        } else {
                            numValueOf = null;
                        }
                        C0G0D.LJI(numValueOf);
                        Video video2 = aweme3.getVideo();
                        if (video2 != null) {
                            numValueOf2 = Integer.valueOf(video2.getHeight());
                        }
                        double dLJI = C0G0D.LJI(numValueOf2);
                        FakeHorizontalStruct fakeHorizontalStruct = aweme3.fakeHorizontalInfo;
                        if (fakeHorizontalStruct != null) {
                            d = fakeHorizontalStruct.bottom;
                        } else {
                            d = 0.0d;
                        }
                        float f = (float) (dLJI * d);
                        Video video3 = aweme3.getVideo();
                        if (video3 != null) {
                            if (Integer.valueOf(video3.getHeight()).intValue() > 0) {
                                iRoundToInt = (iRoundToInt - height2) + MathKt__MathJVMKt.roundToInt(f * (height2 / r1.intValue()));
                            }
                        }
                    }
                } else {
                    iRoundToInt = feedLandscapeVideoCalcPresenter.e;
                }
                feedLandscapeVideoCalcPresenter.d = iRoundToInt;
                feedLandscapeVideoCalcPresenter.f = C2266381DgX.LIZIZ(height2, height);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("calVideoLocation: bottom=");
                sb.append(feedLandscapeVideoCalcPresenter.d);
                sb.append(", viewbottom = ");
                sb.append(feedLandscapeVideoCalcPresenter.e);
                sb.append(", mVideoViewMinBottomMargin = ");
                sb.append(feedLandscapeVideoCalcPresenter.g);
                sb.append(", mVideoViewMaxBottomMargin = ");
                sb.append(feedLandscapeVideoCalcPresenter.f);
                FeedLandscapeVideoCalcPresenter.d0(feedLandscapeVideoCalcPresenter, StringBuilderCache.release(sb));
                this.a.V();
                this.a.U(false);
            }
        };
        this.r = true;
        this.s = new ByteXGenericLifecycleObserver() { // from class: X.0tRu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.r = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.r = true;
            }
        };
    }
}
