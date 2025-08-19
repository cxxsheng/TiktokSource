package com.bytedance.android.livesdk.livecommerce.view;

import X.C046L;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ECHostLiveNoPromotionLayoutImpl extends C046L {
    @Override // X.C046L
    public final void LIZIZ() {
    }

    @Override // X.C046L
    public final TextView LIZ(View view) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1mg_res_0x7f0ab3b7);
    }

    @Override // X.C046L
    public final TextView LIZJ(View view) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2so_res_0x7f0abafc);
    }

    @Override // X.C046L, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.ECHostLiveNoPromotionLayoutImpl", "com_bytedance_android_livesdk_livecommerce_view_ECHostLiveNoPromotionLayoutImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECHostLiveNoPromotionLayoutImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
