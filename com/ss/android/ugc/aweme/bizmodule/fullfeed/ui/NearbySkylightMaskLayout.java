package com.ss.android.ugc.aweme.bizmodule.fullfeed.ui;

import X.C0O9G;
import X.C0XNL;
import X.InterfaceC999930c1E;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NearbySkylightMaskLayout extends FrameLayout implements InterfaceC999930c1E {
    public C0O9G a;
    public int b;
    public final Path c;
    public boolean d;

    public final void setChildClickable(boolean z) {
        this.d = z;
    }

    @Override // X.InterfaceC999930c1E
    public void setOnInterceptListener(C0O9G c0o9g) {
        this.a = c0o9g;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    public final void setVisibleHeight(int i) {
        if (i >= 0 && this.b != i) {
            this.b = i;
            invalidate();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b >= 0) {
            canvas.clipRect(0.0f, 0.0f, getWidth(), this.b);
        }
        super.draw(canvas);
        this.c.reset();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C0O9G c0o9g = this.a;
        if (c0o9g != null) {
            c0o9g.onInterceptTouchEvent(this, motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(!this.d);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbySkylightMaskLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbySkylightMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbySkylightMaskLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbySkylightMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbySkylightMaskLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
        this.b = -1;
        new RectF();
        new Paint();
        this.c = new Path();
        this.d = true;
    }
}
