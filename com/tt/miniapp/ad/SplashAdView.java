package com.tt.miniapp.ad;

import X.C0XNL;
import android.app.Dialog;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes4.dex */
public class SplashAdView extends FrameLayout {
    public long loadTimestamp;
    public Dialog parentDialog;
    public long renderTimestamp;

    public boolean com_tt_miniapp_ad_SplashAdView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_ad_SplashAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void onViewAdded() {
        BdpLogger.i("SplashAdView", "onViewAdded");
    }

    public void showSplashAdIfNeed() {
        BdpLogger.i("SplashAdView", "showSplashAdIfNeed");
    }

    public void onRenderTimeout(TimeOutType timeOutType) {
        BdpLogger.i("SplashAdView", "onRenderTimeout");
    }

    public SplashAdView(BdpAppContext bdpAppContext) {
        super(bdpAppContext.getApplicationContext());
        this.parentDialog = null;
        this.loadTimestamp = 0L;
        this.renderTimestamp = 0L;
    }

    public static boolean com_tt_miniapp_ad_SplashAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SplashAdView splashAdView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(splashAdView.com_tt_miniapp_ad_SplashAdView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, splashAdView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ad.SplashAdView", "com_tt_miniapp_ad_SplashAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
