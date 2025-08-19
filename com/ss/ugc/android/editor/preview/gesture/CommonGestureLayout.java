package com.ss.ugc.android.editor.preview.gesture;

import X.C0XNL;
import X.C1H2O;
import X.InterfaceC728950Sbq;
import X.InterfaceC730220Sdt;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CommonGestureLayout extends FrameLayout {
    public InterfaceC728950Sbq a;
    public InterfaceC730220Sdt b;
    public C1H2O c;
    public boolean d;
    public boolean e;
    public boolean f;
    public GestureScene g;

    public final InterfaceC728950Sbq getCurrVideoGestureListener() {
        return this.a;
    }

    public final boolean getEnableTouchEvent() {
        return this.f;
    }

    public final void setViewStateChange(InterfaceC730220Sdt interfaceC730220Sdt) {
        this.b = interfaceC730220Sdt;
    }

    public final void setEnableTouchEvent(boolean z) {
        if (this.g == GestureScene.ADV) {
            z = false;
        }
        this.f = z;
    }

    public final void setScene(GestureScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.g = scene;
        if (scene == GestureScene.ADV) {
            setEnableTouchEvent(false);
        }
    }

    public final void setOnGestureListener(InterfaceC728950Sbq onTouchGestureListener) {
        Intrinsics.checkNotNullParameter(onTouchGestureListener, "onTouchGestureListener");
        this.a = onTouchGestureListener;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.c = new C1H2O(context, this, onTouchGestureListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        InterfaceC730220Sdt interfaceC730220Sdt = this.b;
        if (interfaceC730220Sdt != null) {
            interfaceC730220Sdt.LIZ(canvas);
        }
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.pre2.ges.com343", "dis2dra", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C1H2O c1h2o;
        boolean z = false;
        if (this.f && motionEvent != null) {
            InterfaceC728950Sbq interfaceC728950Sbq = this.a;
            if (interfaceC728950Sbq != null && interfaceC728950Sbq.onInterceptTouchEvent(motionEvent)) {
                z = true;
            }
            this.e = z;
            if (motionEvent.getActionMasked() == 0 && (c1h2o = this.c) != null) {
                c1h2o.LIZ(motionEvent);
            }
            z = this.e;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.pre2.ges.com343", "com_ss_ugc_android_editor_preview_gesture_CommonGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC728950Sbq interfaceC728950Sbq;
        boolean z = false;
        if (this.f && motionEvent != null) {
            if (motionEvent.getActionMasked() == 0 || ((interfaceC728950Sbq = this.a) != null && interfaceC728950Sbq.onInterceptTouchEvent(motionEvent))) {
                z = true;
            }
            this.e = z;
            C1H2O c1h2o = this.c;
            if (c1h2o != null) {
                c1h2o.LIZ(motionEvent);
            }
            z = this.e;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.pre2.ges.com343", "com_ss_ugc_android_editor_preview_gesture_CommonGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        this.g = GestureScene.DEFAULT;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC730220Sdt interfaceC730220Sdt;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.d && (interfaceC730220Sdt = this.b) != null) {
            interfaceC730220Sdt.LIZIZ();
            this.d = true;
        }
    }
}
