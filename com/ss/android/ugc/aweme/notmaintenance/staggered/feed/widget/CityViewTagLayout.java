package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.widget;

import X.C0X28;
import X.C0XNL;
import Y.ARunnableS157S0200000_20;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import defpackage.v2;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class CityViewTagLayout extends LinearLayout {
    public static final /* synthetic */ int b = 0;
    public C0X28 a;

    public void setListener(C0X28 c0x28) {
        this.a = c0x28;
    }

    public void setData(List<NearbyCities.CityBean> list) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        TimonTransmit.android_view_View_post(this, new ARunnableS157S0200000_20(this, list, 10));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.w.CityViewTagLayout", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_widget_CityViewTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CityViewTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
    }
}
