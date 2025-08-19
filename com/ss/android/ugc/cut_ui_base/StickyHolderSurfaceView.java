package com.ss.android.ugc.cut_ui_base;

import X.C0XNL;
import X.SurfaceHolderC1115140f13;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class StickyHolderSurfaceView extends SurfaceView {
    public SurfaceHolderC1115140f13 a;

    @Override // android.view.SurfaceView
    public SurfaceHolder getHolder() {
        return this.a;
    }

    public StickyHolderSurfaceView(Context context) {
        super(context);
        this.a = new SurfaceHolderC1115140f13(super.getHolder());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cut13.StickyHolderSurfaceView", "com_ss_android_ugc_cut_ui_base_StickyHolderSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public StickyHolderSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new SurfaceHolderC1115140f13(super.getHolder());
    }
}
