package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter;

import X.C094Z;
import X.C09AM;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C14HE;
import X.C1655810t56;
import X.C1669940tRt;
import X.C1670020tS1;
import X.C1670110tSA;
import X.C1670630tT0;
import X.C1672480tVz;
import X.C1692800u2l;
import X.C1692850u2q;
import X.C1693080u3D;
import X.C1CZ5;
import X.C2002107m4;
import X.C2266381DgX;
import X.C2284608qX;
import X.C818150VwQ;
import X.InterfaceC1685090tqK;
import X.InterfaceC816100Vt7;
import X.ViewOnLayoutChangeListenerC1654240t2Z;
import X.ViewTreeObserverOnGlobalLayoutListenerC1669910tRq;
import X.ViewTreeObserverOnGlobalLayoutListenerC1670000tRz;
import Y.AObjectS170S0100000_33;
import Y.AObserverS238S0100000_4;
import Y.AObserverS263S0100000_33;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLandscapeEntranceBottomStylePresenterV2 extends C818150VwQ {
    public final InterfaceC816100Vt7 a;
    public final View b;
    public final View c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public View k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9964m;
    public final C1670110tSA n;
    public final Lazy o;
    public final Lazy p;
    public boolean q;
    public final ViewOnLayoutChangeListenerC1654240t2Z r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1670000tRz f9965t;
    public boolean u;
    public final ViewTreeObserverOnGlobalLayoutListenerC1669910tRq v;
    public boolean w;
    public boolean x;
    public final C1669940tRt y;

    public final FeedItemFragmentVM Z() {
        return (FeedItemFragmentVM) this.o.getValue();
    }

    public final boolean a0() {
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
        V(false);
        InterfaceC1685090tqK interfaceC1685090tqKE0 = e0();
        if (interfaceC1685090tqKE0 != null) {
            interfaceC1685090tqKE0.LJJII(this.n);
        }
    }

    public final View getVideoView() {
        this.videoItemParams.mBaseFeedPlayerView.getVideoView();
        this.a.getVideoView();
        return this.a.getVideoView();
    }

    public final boolean b0() {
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
        i0();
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

    public final void X() throws Resources.NotFoundException {
        FeedItemFragmentVM feedItemFragmentVMZ;
        QLiveData<Boolean> qLiveData;
        if (this.b.getTop() != this.d && (feedItemFragmentVMZ = Z()) != null && (qLiveData = feedItemFragmentVMZ.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            if (!this.x) {
                d0(this, "mLandscapeObserver: onFragmentResume = false");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("landscapeContainerPosition: mLandscapeEnterTop = ");
            sb.append(this.d);
            sb.append(", top = ");
            sb.append(this.b.getTop());
            d0(this, StringBuilderCache.release(sb));
            this.d = this.b.getTop();
            W();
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
        View view = this.k;
        c1670630tT0.getClass();
        if (aweme != null && C1670630tT0.LIZJ(aweme) && view != null && view.getVisibility() == 0) {
            C1670630tT0.LIZLLL(aweme, eventType, false);
        }
        T(true);
        V(true);
        d0(this, "addVideoViewTreeObserver = onPageSelect");
        U(true);
        View view2 = this.k;
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0tRx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.X();
                }
            });
        }
        Y(null);
    }

    public final void i0() {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Integer> qLiveData3;
        Aweme aweme;
        if (b0()) {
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
        this.j = 0;
        k0(this, 0, 0, 3);
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.d = 0;
        this.i = UserPublishActiveness.INVALID_VALUE;
        FeedItemFragmentVM feedItemFragmentVMZ = Z();
        if (feedItemFragmentVMZ != null && (qLiveData3 = feedItemFragmentVMZ.p6) != null) {
            qLiveData3.postValue(0);
        }
        if (!a0()) {
            C1670630tT0.LIZ.getClass();
            if (!C1670630tT0.LIZ(null)) {
                this.b.setVisibility(0);
                FeedItemFragmentVM feedItemFragmentVMZ2 = Z();
                if (feedItemFragmentVMZ2 != null && (qLiveData2 = feedItemFragmentVMZ2.r6) != null) {
                    qLiveData2.postValue(Boolean.TRUE);
                }
                this.w = false;
                return;
            }
        }
        this.b.setVisibility(4);
        FeedItemFragmentVM feedItemFragmentVMZ3 = Z();
        if (feedItemFragmentVMZ3 != null && (qLiveData = feedItemFragmentVMZ3.r6) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
        this.w = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v90, types: [T, java.lang.Integer] */
    public final void W() throws Resources.NotFoundException {
        Aweme aweme;
        String eventType;
        int i;
        String eventType2;
        int iIntValue;
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<Integer> qLiveData3;
        Integer value;
        MutableLiveData<Boolean> mutableLiveData;
        String eventType3;
        int i2;
        Object parent;
        int height;
        float f;
        float fLIZLLL;
        View view;
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        Aweme aweme2 = null;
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
        if (this.d == 0 || this.e == 0 || this.b.getVisibility() != 0 || this.videoItemParams.feedShareComponent.o3()) {
            return;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        if (C2266381DgX.LIZJ(this.videoItemParams.getAweme(), eventType) && this.j == 0) {
            int iDp2px = UnitUtils.dp2px(44.0d);
            if (C14HE.LJIIJJI() == 0) {
                i2 = this.h - iDp2px;
                iDp2px = ScreenUtils.getStatusBarHeight();
            } else {
                i2 = this.h;
            }
            int iDp2px2 = (i2 - iDp2px) - UnitUtils.dp2px(12.0d);
            View videoView = getVideoView();
            if (videoView != null) {
                parent = videoView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                height = view.getHeight();
            } else {
                height = 0;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LIZIZ(this.videoItemParams.getAweme())) {
                    fLIZLLL = ILongVideoPlusService.Companion.LIZ().LJ().LIZLLL();
                    f = height;
                } else {
                    f = height;
                    fLIZLLL = C2266381DgX.LIZLLL(this.videoItemParams.getAweme());
                }
                callResult.value = Integer.valueOf((int) ((f * fLIZLLL) / 100));
            }
            int iIntValue2 = ((Number) callScope.getCallResult().value).intValue();
            if (iIntValue2 <= iDp2px2) {
                iDp2px2 = iIntValue2;
            }
            this.j = (height - this.f) + iDp2px2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("视频最小上移距离: ");
            sb2.append(iDp2px2);
            sb2.append(", 对应margin: ");
            sb2.append(this.j);
            d0(this, StringBuilderCache.release(sb2));
        }
        int i3 = this.d - this.e;
        int i4 = C1672480tVz.LIZ;
        Aweme aweme3 = this.videoItemParams.getAweme();
        if (C1672480tVz.LIZ(aweme3, this.videoItemParams.getEventType()) && C1672480tVz.LIZIZ(aweme3) && !ChapterSeekBarOptExperiment.LIZ()) {
            i = C1672480tVz.LIZ;
        } else {
            i = 0;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("diff: ");
        sb3.append(i3);
        sb3.append(", boundaryValue: ");
        sb3.append(i);
        d0(this, StringBuilderCache.release(sb3));
        if (i3 > i) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("距离过大，上移landscape: ");
            int i5 = i3 - i;
            sb4.append(i5);
            d0(this, StringBuilderCache.release(sb4));
            VideoItemParams videoItemParams3 = this.videoItemParams;
            if (videoItemParams3 != null) {
                eventType3 = videoItemParams3.getEventType();
            } else {
                eventType3 = null;
            }
            VideoItemParams videoItemParams4 = this.videoItemParams;
            if (videoItemParams4 != null) {
                aweme2 = videoItemParams4.getAweme();
            }
            if (!C2266381DgX.LIZJ(aweme2, eventType3)) {
                this.b.setTranslationY(-i5);
            } else {
                k0(this, 0, i5, 1);
            }
        } else if (i3 < i) {
            int i6 = i - i3;
            if (this.videoItemParams.LJJJJIZL()) {
                int iDp2px3 = UnitUtils.dp2px(120.0d);
                FeedItemFragmentVM feedItemFragmentVMZ = Z();
                if (feedItemFragmentVMZ != null && (qLiveData3 = feedItemFragmentVMZ.p6) != null && (value = qLiveData3.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                int i7 = i6 + iIntValue;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("realUpY = ");
                sb5.append(i7);
                sb5.append(", upY = ");
                sb5.append(i6);
                sb5.append(", currentDiff = ");
                sb5.append(iIntValue);
                d0(this, StringBuilderCache.release(sb5));
                if (i7 > iDp2px3) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("距离过小，上移");
                    int i8 = i7 - iDp2px3;
                    sb6.append(i8);
                    sb6.append(", 并压缩气泡高度: ");
                    sb6.append(iDp2px3);
                    d0(this, StringBuilderCache.release(sb6));
                    FeedItemFragmentVM feedItemFragmentVMZ2 = Z();
                    if (feedItemFragmentVMZ2 != null && (qLiveData2 = feedItemFragmentVMZ2.p6) != null) {
                        qLiveData2.postValue(Integer.valueOf(iDp2px3));
                    }
                    k0(this, i8, 0, 2);
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("距离过小, 压缩气泡高度: ");
                    sb7.append(i7);
                    d0(this, StringBuilderCache.release(sb7));
                    FeedItemFragmentVM feedItemFragmentVMZ3 = Z();
                    if (feedItemFragmentVMZ3 != null && (qLiveData = feedItemFragmentVMZ3.p6) != null) {
                        qLiveData.postValue(Integer.valueOf(i7));
                    }
                }
            } else {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("距离过小，上移VideoView: ");
                sb8.append(i6);
                d0(this, StringBuilderCache.release(sb8));
                k0(this, i6, 0, 2);
            }
        } else {
            VideoItemParams videoItemParams5 = this.videoItemParams;
            if (videoItemParams5 != null) {
                eventType2 = videoItemParams5.getEventType();
            } else {
                eventType2 = null;
            }
            VideoItemParams videoItemParams6 = this.videoItemParams;
            if (videoItemParams6 != null) {
                aweme2 = videoItemParams6.getAweme();
            }
            if (C2266381DgX.LIZJ(aweme2, eventType2)) {
                k0(this, 0, 0, 1);
            } else {
                this.b.setTranslationY(-0);
            }
        }
        FeedItemFragmentVM feedItemFragmentVMZ4 = Z();
        if (feedItemFragmentVMZ4 != null && (mutableLiveData = feedItemFragmentVMZ4.R6) != null) {
            C094Z.LJFF(mutableLiveData, Boolean.TRUE);
        }
    }

    public final void U(boolean z) {
        if (z) {
            if (!this.q) {
                this.c.addOnLayoutChangeListener(this.r);
                this.q = true;
                return;
            }
            return;
        }
        if (!this.q) {
            return;
        }
        this.c.removeOnLayoutChangeListener(this.r);
        this.q = false;
    }

    public final void T(boolean z) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (z) {
            if (!this.s) {
                View view = this.k;
                if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.f9965t);
                }
                this.s = true;
                return;
            }
            return;
        }
        if (!this.s) {
            return;
        }
        View view2 = this.k;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.f9965t);
        }
        this.s = false;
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
        V(true);
        d0(this, "addVideoViewTreeObserver = onChapterSeekBarEvent");
    }

    public final void V(final boolean z) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (this.videoItemParams.LJJJLL() && this.videoItemParams.getAweme().isStory() && getVideoView() == null) {
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0t2a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V(z);
                    FeedLandscapeEntranceBottomStylePresenterV2.d0(this.a, "addVideoViewTreeObserver = isStoryListPlayer");
                }
            });
            return;
        }
        if (z) {
            if (!this.u) {
                View videoView = getVideoView();
                if (videoView != null && (viewTreeObserver2 = videoView.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.v);
                }
                this.u = true;
                return;
            }
            return;
        }
        if (!this.u) {
            return;
        }
        View videoView2 = getVideoView();
        if (videoView2 != null && (viewTreeObserver = videoView2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.v);
        }
        this.u = false;
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Aweme aweme;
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
        if (!C1670630tT0.LIZJ(aweme)) {
            this.b.setVisibility(8);
        }
        if ((!this.videoItemParams.getAweme().isStory() || !this.videoItemParams.LJJJLL()) && !this.videoItemParams.getAweme().isFamiliarGroup()) {
            i0();
        }
        this.k = getView();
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
            V(true);
            d0(this, "addVideoViewTreeObserver = onLandscapeCalculateEvent");
        }
    }

    public final void Y(Configuration configuration) throws Resources.NotFoundException {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Aweme aweme;
        if (b0()) {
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
        if (!a0()) {
            C1670630tT0.LIZ.getClass();
            if (!C1670630tT0.LIZ(configuration)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkLandscapeEnterVisibility, isHideLandscapeEnter = ");
                sb.append(this.w);
                d0(this, StringBuilderCache.release(sb));
                if (this.w) {
                    this.b.setVisibility(0);
                    FeedItemFragmentVM feedItemFragmentVMZ = Z();
                    if (feedItemFragmentVMZ != null && (qLiveData2 = feedItemFragmentVMZ.r6) != null) {
                        qLiveData2.postValue(Boolean.TRUE);
                    }
                    W();
                    this.w = false;
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fold checkLandscapeEnterVisibility, isHideLandscapeEnter = ");
        sb2.append(this.w);
        d0(this, StringBuilderCache.release(sb2));
        if (this.w) {
            return;
        }
        this.b.setVisibility(4);
        FeedItemFragmentVM feedItemFragmentVMZ2 = Z();
        if (feedItemFragmentVMZ2 != null && (qLiveData = feedItemFragmentVMZ2.r6) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
        this.j = 0;
        k0(this, 0, 0, 3);
        this.w = true;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        MutableLiveData<Boolean> mutableLiveDataYk1;
        QLiveData<Boolean> qLiveData;
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Integer> doAdaptation;
        QLiveData<Configuration> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.videoItemParams.feedItemFragment.getLifecycle().addObserver(this.y);
        FeedItemFragmentVM feedItemFragmentVMZ = Z();
        if (feedItemFragmentVMZ != null && (qLiveData4 = feedItemFragmentVMZ.S4) != null) {
            qLiveData4.observe(fragment, new AObserverS238S0100000_4(this, 42));
        }
        FeedItemFragmentVM feedItemFragmentVMZ2 = Z();
        if (feedItemFragmentVMZ2 != null && (doAdaptation = feedItemFragmentVMZ2.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS263S0100000_33(this, 107));
        }
        FeedItemFragmentVM feedItemFragmentVMZ3 = Z();
        if (feedItemFragmentVMZ3 != null && (qLiveData3 = feedItemFragmentVMZ3.c) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 192), true);
        }
        FeedItemFragmentVM feedItemFragmentVMZ4 = Z();
        if (feedItemFragmentVMZ4 != null && (qLiveData2 = feedItemFragmentVMZ4.b) != null) {
            qLiveData2.observe(fragment, new AObjectS170S0100000_33(this, 193), true);
        }
        C1655810t56 c1655810t56 = (C1655810t56) this.p.getValue();
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new C2284608qX(new ALambdaS917S0100000_33(this, 278)));
        }
        FeedItemFragmentVM feedItemFragmentVMZ5 = Z();
        if (feedItemFragmentVMZ5 != null && (qLiveData = feedItemFragmentVMZ5.T5) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS263S0100000_33(this, 108));
        }
        FeedItemFragmentVM feedItemFragmentVMZ6 = Z();
        if (feedItemFragmentVMZ6 != null && (mutableLiveDataYk1 = feedItemFragmentVMZ6.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C2284608qX(new ALambdaS917S0100000_33(this, 279)));
        }
    }

    public static void d0(FeedLandscapeEntranceBottomStylePresenterV2 feedLandscapeEntranceBottomStylePresenterV2, String str) {
        String nickname;
        Aweme aweme;
        User author;
        feedLandscapeEntranceBottomStylePresenterV2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" -- ");
        VideoItemParams videoItemParams = feedLandscapeEntranceBottomStylePresenterV2.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("");
        ALog.i("FeedLandscapeEntranceV2", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tSA] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0t2Z] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0tRz] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0tRq] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0tRt] */
    public FeedLandscapeEntranceBottomStylePresenterV2(InterfaceC816100Vt7 mFeedLandscapeCallBack, View mLandscapeEnterContainer, View mLeftAboveContainer) {
        Intrinsics.checkNotNullParameter(mFeedLandscapeCallBack, "mFeedLandscapeCallBack");
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainer, "mLandscapeEnterContainer");
        Intrinsics.checkNotNullParameter(mLeftAboveContainer, "mLeftAboveContainer");
        this.a = mFeedLandscapeCallBack;
        this.b = mLandscapeEnterContainer;
        this.c = mLeftAboveContainer;
        this.i = UserPublishActiveness.INVALID_VALUE;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(411));
        this.f9964m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(334));
        this.n = new C1CZ5() { // from class: X.0tSA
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
                                this.a.b.setVisibility(0);
                                this.a.c0();
                                EventBusWrapper.register(this);
                            }
                        }
                    }
                }
            }
        };
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 254));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 437));
        this.r = new View.OnLayoutChangeListener() { // from class: X.0t2Z
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Aweme aweme;
                QLiveData<Boolean> qLiveData;
                FeedLandscapeEntranceBottomStylePresenterV2 feedLandscapeEntranceBottomStylePresenterV2 = this.a;
                feedLandscapeEntranceBottomStylePresenterV2.getClass();
                C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                VideoItemParams videoItemParams = feedLandscapeEntranceBottomStylePresenterV2.videoItemParams;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                c1670630tT0.getClass();
                if (C1670630tT0.LIZJ(aweme) && feedLandscapeEntranceBottomStylePresenterV2.b.getVisibility() == 0) {
                    FeedItemFragmentVM feedItemFragmentVMZ = feedLandscapeEntranceBottomStylePresenterV2.Z();
                    if (feedItemFragmentVMZ != null && (qLiveData = feedItemFragmentVMZ.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                        return;
                    }
                    FeedLandscapeEntranceBottomStylePresenterV2.d0(feedLandscapeEntranceBottomStylePresenterV2, "mLeftAboveObserver: resetVideoViewAndLandscapePosition");
                    feedLandscapeEntranceBottomStylePresenterV2.i0();
                    feedLandscapeEntranceBottomStylePresenterV2.U(false);
                }
            }
        };
        this.f9965t = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tRz
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws Resources.NotFoundException {
                this.a.X();
            }
        };
        this.v = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tRq
            /* JADX WARN: Removed duplicated region for block: B:57:0x0111  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0128  */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onGlobalLayout() throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC1669910tRq.onGlobalLayout():void");
            }
        };
        this.x = true;
        this.y = new ByteXGenericLifecycleObserver() { // from class: X.0tRt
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
                this.a.x = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.x = true;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0168 A[PHI: r2 r11
      0x0168: PHI (r2v7 int) = (r2v3 int), (r2v6 int), (r2v10 int) binds: [B:102:0x01be, B:88:0x0167, B:27:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r11v3 int) = (r11v1 int), (r11v1 int), (r11v5 int) binds: [B:102:0x01be, B:88:0x0167, B:27:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k0(com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2 r9, int r10, int r11, int r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2.k0(com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2, int, int, int):void");
    }
}
