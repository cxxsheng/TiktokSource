package com.tt.miniapphost.ad.splash;

import X.C0XNL;
import X.C18YM;
import X.InterfaceC496350JRu;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.ad.TimeOutType;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import com.tt.miniapphost.ad.splash.SplashAdManager;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.process.callback.IpcCallback;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SplashAdViewExpand extends SplashAdView implements SplashAdManager.Callback {
    public static final Companion Companion = new Companion();
    public BdpAppContext mAppContext;
    public final SplashAdManager mSplashAdViewManager;
    public TextView skipBtnContentText;

    public static final class Companion {
    }

    public boolean com_tt_miniapphost_ad_splash_SplashAdViewExpand__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return true;
    }

    @Override // com.tt.miniapp.ad.SplashAdView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapphost_ad_splash_SplashAdViewExpand_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.ad.context.AdContext
    public BdpAppContext getAppContext() {
        return this.mAppContext;
    }

    public final BdpAppContext getMAppContext() {
        return this.mAppContext;
    }

    @Override // com.tt.miniapp.ad.SplashAdView
    public void onViewAdded() {
        SplashAdManager splashAdManager = this.mSplashAdViewManager;
        if (splashAdManager != null) {
            splashAdManager.onViewAdded();
        }
    }

    @Override // com.tt.miniapp.ad.SplashAdView
    public void showSplashAdIfNeed() {
        SplashAdManager splashAdManager;
        BdpLogger.d("SplashAdViewExpand", "addView");
        if (SplashAdHelper.INSTANCE.canShowSplashAd(this.mAppContext) && (splashAdManager = this.mSplashAdViewManager) != null) {
            splashAdManager.addSplashAdViewAsync(new SplashAdManager.LoadSplashAdCallback() { // from class: com.tt.miniapphost.ad.splash.SplashAdViewExpand.showSplashAdIfNeed.1
                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onRenderStart() {
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback
                public void onResponse(int i) {
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onSplashTimeout() {
                    SplashAdViewExpand.this.mSplashAdViewManager.onSplashTimeout();
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onClick(C18YM urlInfo) {
                    Intrinsics.checkNotNullParameter(urlInfo, "urlInfo");
                    BdpAppContext mAppContext = SplashAdViewExpand.this.getMAppContext();
                    final SplashAdViewExpand splashAdViewExpand = SplashAdViewExpand.this;
                    AdIpcActivity.splashAdJump(mAppContext, urlInfo, new IpcCallback() { // from class: com.tt.miniapphost.ad.splash.SplashAdViewExpand$showSplashAdIfNeed$1$onClick$1
                        @Override // com.tt.miniapphost.process.callback.IpcCallback
                        public void onIpcCallback(Bundle bundle) {
                            splashAdViewExpand.mSplashAdViewManager.onAdClick();
                        }
                    });
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback, X.C18Z3
                public void onRenderFinish(long j, boolean z) {
                    CountDownTimer.INSTANCE.startCountDown(j, new ALambdaS895S0100000_11(SplashAdViewExpand.this, 164), AFLambdaS307S0000000_11.get$arr$(643));
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback
                public void onSuccess(View view, InterfaceC496350JRu task) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(task, "task");
                    SplashAdViewExpand.this.doAddView(view);
                }

                @Override // com.tt.miniapphost.ad.splash.SplashAdManager.LoadSplashAdCallback
                public void onFailure(int i, String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showSplashAdIfNeed error, code=");
                    sb.append(i);
                    sb.append(", message=");
                    sb.append(message);
                    BdpLogger.e("SplashAdViewExpand", StringBuilderCache.release(sb));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.titlebar.BdpTitleBar initTitleBar() {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.splash.SplashAdViewExpand.initTitleBar():com.bytedance.bdp.appbase.titlebar.BdpTitleBar");
    }

    public final void setMAppContext(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "<set-?>");
        this.mAppContext = bdpAppContext;
    }

    public final void doAddView(View view) {
        BdpPool.runOnMain(new ALambdaS536S0200000_11(view, this, BalanceExecutionNormalLow.ID));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashAdViewExpand(BdpAppContext mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        this.mSplashAdViewManager = new SplashAdManager(this, this);
        setClickable(true);
    }

    @Override // com.tt.miniapp.ad.SplashAdView
    public void onRenderTimeout(TimeOutType timeOutType) {
        Intrinsics.checkNotNullParameter(timeOutType, "timeOutType");
        SplashAdManager splashAdManager = this.mSplashAdViewManager;
        if (splashAdManager != null) {
            splashAdManager.onRenderTimeout();
        }
        if (timeOutType == TimeOutType.TIME2) {
            AdEventServiceImpl.splashAdRenderFail(getAppContext(), System.currentTimeMillis() - this.renderTimestamp, timeOutType.type, timeOutType.msg);
        }
    }

    public static boolean com_tt_miniapphost_ad_splash_SplashAdViewExpand_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SplashAdViewExpand splashAdViewExpand, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(splashAdViewExpand.com_tt_miniapphost_ad_splash_SplashAdViewExpand__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, splashAdViewExpand);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.spl.SplashAdViewExpand", "com_tt_miniapphost_ad_splash_SplashAdViewExpand_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
