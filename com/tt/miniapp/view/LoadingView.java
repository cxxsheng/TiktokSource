package com.tt.miniapp.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import defpackage.v2;

/* loaded from: classes4.dex */
public class LoadingView extends FrameLayout {
    public NewMiniappRefreshHeaderView newMiniappRefreshHeaderView;

    public boolean com_tt_miniapp_view_LoadingView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_LoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void startLoading() {
        this.newMiniappRefreshHeaderView.startAnimation(0);
    }

    public void stopLoading() {
        this.newMiniappRefreshHeaderView.pauseAnimation();
    }

    public LoadingView(Context context) {
        super(context);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d24ac, this);
        setBackgroundColor(-1);
        this.newMiniappRefreshHeaderView = (NewMiniappRefreshHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.noc);
    }

    public static boolean com_tt_miniapp_view_LoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LoadingView loadingView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(loadingView.com_tt_miniapp_view_LoadingView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, loadingView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.LoadingView", "com_tt_miniapp_view_LoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
