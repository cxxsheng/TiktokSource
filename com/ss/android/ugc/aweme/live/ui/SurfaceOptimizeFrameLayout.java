package com.ss.android.ugc.aweme.live.ui;

import X.C0B13;
import X.C0XNL;
import X.C1EWD;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.ILiveCheckDraw;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class SurfaceOptimizeFrameLayout extends FrameLayout {
    public int a;
    public C0B13 b;

    public void setOutterControl(C0B13 c0b13) {
        this.b = c0b13;
    }

    public SurfaceOptimizeFrameLayout(Context context) {
        super(context);
        this.a = -1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ui.SurfaceOptimizeFrameLayout", "com_ss_android_ugc_aweme_live_ui_SurfaceOptimizeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        int i;
        C0B13 c0b13 = this.b;
        if (c0b13 != null) {
            if (c0b13.LIZ()) {
                C1EWD.LIZJ(4, "LiveSurfaceOpt", "out control direct return");
                return true;
            }
            return super.gatherTransparentRegion(region);
        }
        if (this.a == -1) {
            if (TTLiveService.getLiveService() != null && ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_surface_gather_transparent_region", Boolean.FALSE)).booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
            this.a = i;
        }
        if (this.a == 1) {
            C1EWD.LIZJ(3, "LiveSurfaceOpt", "direct return");
            return true;
        }
        return super.gatherTransparentRegion(region);
    }

    public SurfaceOptimizeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (ILiveCheckDraw.LIZ(view) && super.drawChild(canvas, view, j)) {
            return true;
        }
        return false;
    }
}
