package com.bytedance.bdp.app.miniapp.bdpservice.bottom.bar;

import X.C0XNL;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class BdpBottomBar extends FrameLayout {
    public final BdpAppContext getAppContext() {
        return null;
    }

    public int getContentViewBottomMargin() {
        return 0;
    }

    public final long getGid() {
        return 0L;
    }

    public final String getPageUrl() {
        return null;
    }

    public final String getSchema() {
        return null;
    }

    @Override // android.view.View
    public final String getTag() {
        return null;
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bdp26.bot.bar6.BdpBottomBar", "com_bytedance_bdp_app_miniapp_bdpservice_bottom_bar_BdpBottomBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
