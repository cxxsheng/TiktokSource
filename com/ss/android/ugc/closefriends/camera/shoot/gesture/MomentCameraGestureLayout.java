package com.ss.android.ugc.closefriends.camera.shoot.gesture;

import X.AnonymousClass0430;
import X.C0XNL;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentCameraGestureLayout extends FrameLayout {
    public final float a;
    public boolean b;
    public final PointF c;
    public final PointF d;
    public AnonymousClass0430 e;

    public final AnonymousClass0430 getGestureListener() {
        return this.e;
    }

    public final void setGestureListener(AnonymousClass0430 anonymousClass0430) {
        this.e = anonymousClass0430;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.sho34.ges.mom29", "com_ss_android_ugc_closefriends_camera_shoot_gesture_MomentCameraGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent;
        AnonymousClass0430 anonymousClass0430;
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.sho34.ges.mom29", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            zDispatchTouchEvent = false;
        }
        float x = ev.getX();
        float y = ev.getY();
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.b = false;
                        this.d.set(0.0f, 0.0f);
                        this.c.set(0.0f, 0.0f);
                    }
                    return zDispatchTouchEvent;
                }
                if (!this.b) {
                    PointF pointF = this.d;
                    float f = pointF.x - x;
                    float f2 = pointF.y - y;
                    if ((f * f) + (f2 * f2) >= this.a) {
                        this.b = true;
                    }
                }
                PointF pointF2 = this.d;
                pointF2.x = ev.getX();
                pointF2.y = ev.getY();
                return zDispatchTouchEvent;
            }
            if (!this.b) {
                PointF pointF3 = this.c;
                float f3 = pointF3.x - x;
                float f4 = pointF3.y - y;
                if ((f3 * f3) + (f4 * f4) <= this.a && (anonymousClass0430 = this.e) != null) {
                    anonymousClass0430.onSingleTap(x, y);
                }
            }
            this.b = false;
            this.d.set(0.0f, 0.0f);
            this.c.set(0.0f, 0.0f);
            return zDispatchTouchEvent;
        }
        this.b = false;
        PointF pointF4 = this.c;
        pointF4.x = ev.getX();
        pointF4.y = ev.getY();
        PointF pointF5 = this.d;
        pointF5.x = ev.getX();
        pointF5.y = ev.getY();
        return zDispatchTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentCameraGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = 2;
        this.a = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.c = new PointF();
        this.d = new PointF();
    }
}
