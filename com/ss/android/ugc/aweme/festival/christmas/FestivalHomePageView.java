package com.ss.android.ugc.aweme.festival.christmas;

import X.C0XNL;
import X.InterfaceC1050503wy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizactivity.AnimateDraweeView;
import defpackage.v2;

/* loaded from: classes12.dex */
public class FestivalHomePageView extends FrameLayout {
    public View a;
    public AnimateDraweeView b;

    public void setCloseClickListener(InterfaceC1050503wy interfaceC1050503wy) {
    }

    public AnimateDraweeView getHomePageIconView() {
        return this.b;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fes.chr1.FestivalHomePageView", "com_ss_android_ugc_aweme_festival_christmas_FestivalHomePageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FestivalHomePageView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d05e2, this, false);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
        this.b = (AnimateDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.m5k);
        addView(this.a);
    }
}
