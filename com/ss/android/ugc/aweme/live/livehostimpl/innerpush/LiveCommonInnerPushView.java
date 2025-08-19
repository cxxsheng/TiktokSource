package com.ss.android.ugc.aweme.live.livehostimpl.innerpush;

import X.C0XNL;
import X.InterfaceC1621590sBu;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.live.livehostimpl.innerpush.InnerPushManager;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveCommonInnerPushView extends BaseBannerView {
    public final LiveCommonInnerPushView$env$1 env;
    public final Lazy iPushView$delegate;
    public final LivePushInfo pushInfo;
    public final Lazy root$delegate;

    public boolean com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveCommonInnerPushView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveCommonInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    public final LivePushInfo getPushInfo() {
        return this.pushInfo;
    }

    private final View getRoot() {
        return (View) this.root$delegate.getValue();
    }

    public final InterfaceC1621590sBu getIPushView() {
        return (InterfaceC1621590sBu) this.iPushView$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        Function1<? super LivePushInfo.Env, Unit> function1 = this.pushInfo.LIZJ.LJFF;
        if (function1 != null) {
            function1.invoke(this.env);
        }
    }

    public final void onInit(LivePushInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        addView(getRoot());
        getIPushView().setActionCallback(new ALambdaS505S0200000_32(info, this, 265));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        Function2<? super LivePushInfo.Env, ? super Boolean, Unit> function2 = this.pushInfo.LIZJ.LJII;
        if (function2 != null) {
            function2.invoke(this.env, Boolean.valueOf(z));
        }
        getIPushView().onRelease();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo bannerInfo) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        if (!(bannerInfo instanceof InnerPushManager.LiveCommonPushInfo)) {
            return;
        }
        this.pushInfo.getClass();
        getIPushView().LLLLZLLLI(this.env);
    }

    public LiveCommonInnerPushView(LivePushInfo pushInfo) {
        Intrinsics.checkNotNullParameter(pushInfo, "pushInfo");
        this.pushInfo = pushInfo;
        this.env = new LiveCommonInnerPushView$env$1(this);
        this.iPushView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 522));
        this.root$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 384));
    }

    public static boolean com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveCommonInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveCommonInnerPushView liveCommonInnerPushView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveCommonInnerPushView.com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveCommonInnerPushView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveCommonInnerPushView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.inn.LiveCommonInnerPushView", "com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveCommonInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
