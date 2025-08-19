package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity;

import X.C07NN;
import X.C07PL;
import X.C07UP;
import X.C0XNL;
import X.C1621630sBy;
import X.C1750406mZ;
import X.C21642819gF;
import X.C442650HHg;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class PaidRoomTempWatchEndView extends FrameLayout implements C07PL {
    public final IPaidSceneScope a;
    public final String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public C07UP j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6928m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public long q;

    public void bo0() {
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d42b7;
    }

    public void logTempMaskShow() {
    }

    @Override // X.C07PL
    public final void onEnter() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final boolean getHasInitRootView() {
        return this.p;
    }

    public final boolean getHasRender() {
        return this.f6928m;
    }

    public String getLogT() {
        return this.b;
    }

    public final boolean getNeedAlphaAnimation() {
        return this.k;
    }

    public final IPaidSceneScope getScope() {
        return this.a;
    }

    public final C07UP getTempWatchEndViewUiInfo() {
        return this.j;
    }

    @Override // X.C07PL
    public View getView() {
        if (!this.p) {
            LIZ();
        }
        return this;
    }

    private final ValueAnimator getAlphaAnimator() {
        return (ValueAnimator) this.o.getValue();
    }

    private final View getMLlPaidLiveWatchEndTip() {
        return (View) this.d.getValue();
    }

    private final TextView getMTvPayPerformWatchEndDesc() {
        return (TextView) this.h.getValue();
    }

    private final TextView getMTvPayPerformWatchEndTitle() {
        return (TextView) this.g.getValue();
    }

    public final C21642819gF getConfig() {
        return (C21642819gF) this.n.getValue();
    }

    public final TextView getMBtPaidLiveGoBuyTicket() {
        return (TextView) this.i.getValue();
    }

    public final View getMFlPaidLiveWatchEndTipContainer() {
        return (View) this.c.getValue();
    }

    public final BlurImageView getMIvPayPerformWatchEndBlurStream() {
        return (BlurImageView) this.e.getValue();
    }

    public final HSImageView getMIvPayPerformWatchEndBlurStream2() {
        return (HSImageView) this.f.getValue();
    }

    private final ILivePlayerClient getClient() {
        return this.a.getPaidScopeDataProvider().getPlayerClient().invoke();
    }

    public final void LIZ() {
        try {
            LayoutInflater.from(this.a.getPaidScopeDataProvider().getActivityContext()).inflate(getLayoutId(), this);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.pai7", "inroov", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            LayoutInflater.from(C442650HHg.LIZ()).inflate(getLayoutId(), this);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.pai.abl.pai7", "inroov", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHereOrThrow("PaidRoomTempWatchEndView_load_error", null, e2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setVisibility(8);
        setAlpha(0.0f);
        this.p = true;
        LIZIZ("init root view complete");
    }

    public final void LIZJ() {
        int width;
        int[] iArr = new int[2];
        TextView mBtPaidLiveGoBuyTicket = getMBtPaidLiveGoBuyTicket();
        if (mBtPaidLiveGoBuyTicket != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(mBtPaidLiveGoBuyTicket, iArr);
        }
        int height = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        TextView mBtPaidLiveGoBuyTicket2 = getMBtPaidLiveGoBuyTicket();
        if (mBtPaidLiveGoBuyTicket2 != null) {
            width = mBtPaidLiveGoBuyTicket2.getWidth();
        } else {
            width = 0;
        }
        int i3 = width + i;
        int i4 = iArr[1];
        TextView mBtPaidLiveGoBuyTicket3 = getMBtPaidLiveGoBuyTicket();
        if (mBtPaidLiveGoBuyTicket3 != null) {
            height = mBtPaidLiveGoBuyTicket3.getHeight();
        }
        Rect rect = new Rect(i, i2, i3, i4 + height);
        this.a.getSceneContext().gl1().setValue(new C1750406mZ(this.a.getSceneEnum(), true, rect));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLayerShowed  type : ");
        sb.append(this.j.LIZ);
        sb.append(" , btn Rect : ");
        sb.append(rect);
        LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LIZLLL() {
        String str;
        String str2;
        if (getVisibility() != 0) {
            return;
        }
        if (getGlobalVisibleRect(new Rect())) {
            str = "true";
        } else {
            str = "false";
        }
        if (this.j.LIZ == 1) {
            str2 = "temp_end_mask";
        } else {
            str2 = "delivery_tips_mask";
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_MASK_VIEW_VISIBLE_CHECK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mask_view_visibility", str), TuplesKt.to("mask_type", str2)), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.07UD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL();
            }
        }, this.q);
        this.q *= 2;
    }

    @Override // X.C07PL
    public final void uM() {
        C1750406mZ c1750406mZ = new C1750406mZ(this.a.getSceneEnum(), false, null);
        this.f6928m = false;
        this.l = false;
        this.a.getSceneContext().gl1().setValue(c1750406mZ);
        if (this.a.getSceneContext().el1().getValue().longValue() > 0) {
            InterfaceC1162204Zt<Long> interfaceC1162204ZtKl1 = this.a.getSceneContext().kl1();
            interfaceC1162204ZtKl1.setValue(Long.valueOf(interfaceC1162204ZtKl1.getValue().longValue() + (System.currentTimeMillis() - this.a.getSceneContext().el1().getValue().longValue())));
            this.a.getSceneContext().el1().setValue(-1L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLayerHide  type : ");
        sb.append(this.j.LIZ);
        LIZIZ(StringBuilderCache.release(sb));
    }

    public final void setHasInitRootView(boolean z) {
        this.p = z;
    }

    public final void setHasRender(boolean z) {
        this.f6928m = z;
    }

    public final void setNeedAlphaAnimation(boolean z) {
        this.k = z;
    }

    public final void setTempWatchEndViewUiInfo(C07UP c07up) {
        Intrinsics.checkNotNullParameter(c07up, "<set-?>");
        this.j = c07up;
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.d(getLogT(), msg);
    }

    public void setUIInfo(C07UP uiInfo) {
        Intrinsics.checkNotNullParameter(uiInfo, "uiInfo");
        if (!Intrinsics.areEqual(this.j, uiInfo)) {
            this.f6928m = false;
            LIZIZ("setUIInfo differrent ,set hasRedner = false");
        }
        this.j = uiInfo;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.pai7", "com_bytedance_android_livesdk_vscore_impl_paidlive_ablity_PaidRoomTempWatchEndView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidRoomTempWatchEndView(IPaidSceneScope scope) {
        super(scope.getPaidScopeDataProvider().getActivityContext());
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomTempWatchEndView[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getSceneEnum());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 399));
        this.d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 402));
        this.e = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 400));
        this.f = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 401));
        this.g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 404));
        this.h = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 403));
        this.i = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 398));
        this.j = new C07UP();
        this.k = true;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(376));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 397));
        this.q = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.p = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void aL0(com.bytedance.android.livesdkapi.view.IRenderView r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView.aL0(com.bytedance.android.livesdkapi.view.IRenderView, boolean):void");
    }

    @Override // X.C07PL
    public final void ya(int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams;
        int i4 = -1;
        if (i == 0) {
            i = -1;
        }
        int i5 = 0;
        if (i2 == 0) {
            i2 = -1;
            i3 = 0;
        }
        if (C07NN.LIZLLL(this.a.getPaidScopeDataProvider().getDataCenter()).LIZJ().LJI(this.a.getPaidScopeDataProvider().getDataCenter())) {
            i2 = -1;
        } else {
            i4 = i;
            i5 = i3;
        }
        if (!this.p) {
            LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustLayoutParams width : ");
        sb.append(i4);
        sb.append(" , height : ");
        sb.append(i2);
        sb.append(" , topMargin : ");
        sb.append(i5);
        LIZIZ(StringBuilderCache.release(sb));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i4, i2);
        layoutParams2.topMargin = i5;
        layoutParams2.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
        if (i4 < i2) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            layoutParams.topMargin = C1621630sBy.LIZJ(240.0f);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
        }
        View mLlPaidLiveWatchEndTip = getMLlPaidLiveWatchEndTip();
        if (mLlPaidLiveWatchEndTip != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mLlPaidLiveWatchEndTip, layoutParams);
        }
        if (getVisibility() == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.07UC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ();
                }
            });
        }
    }
}
