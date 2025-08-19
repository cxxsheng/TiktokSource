package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C833970Wgq;
import X.InterfaceC834780Wi9;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class PublicScreenEdgeTransparentView extends LinearLayout implements InterfaceC834780Wi9 {
    public Paint a;
    public int b;
    public float c;
    public float d;
    public int e;
    public int f;
    public boolean g;
    public InterfaceC834780Wi9 h;
    public int[] i;
    public float[] j;

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    public void reset() {
        LIZ(null, null);
    }

    @Override // X.InterfaceC834780Wi9
    public final boolean LJIJJLI() {
        InterfaceC834780Wi9 interfaceC834780Wi9 = this.h;
        if (interfaceC834780Wi9 != null && interfaceC834780Wi9.LJIJJLI()) {
            return true;
        }
        return false;
    }

    private float getVerticalStart() {
        if (this.d > 0.0f) {
            float f = this.c;
            if (f > 0.0f && this.b == 1) {
                return f;
            }
        }
        return 0.0f;
    }

    public final void LIZLLL() {
        this.a.setShader(new LinearGradient(0.0f, getVerticalStart(), 0.0f, this.d + getVerticalStart(), this.i, this.j, Shader.TileMode.CLAMP));
    }

    public void setPublicScreenTouchInterceptor(InterfaceC834780Wi9 interfaceC834780Wi9) {
        this.h = interfaceC834780Wi9;
    }

    @Override // X.InterfaceC834780Wi9
    public final boolean LIZIZ(MotionEvent motionEvent) {
        InterfaceC834780Wi9 interfaceC834780Wi9 = this.h;
        if (interfaceC834780Wi9 != null && interfaceC834780Wi9.LIZIZ(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC834780Wi9 interfaceC834780Wi9 = this.h;
        if (interfaceC834780Wi9 != null && interfaceC834780Wi9.LIZIZ(motionEvent)) {
            return false;
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.pub54", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "PublicScreenEdgeTransparentView");
            return false;
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.pub54", "com_bytedance_android_livesdk_widget_PublicScreenEdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Context context, AttributeSet attributeSet) {
        this.d = 0.0f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public PublicScreenEdgeTransparentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = true;
        this.i = new int[]{-1, 0};
        this.j = new float[]{0.0f, 1.0f};
        LIZ(context, attributeSet);
    }

    public final void LIZJ(float f, float f2, int i) {
        this.g = C833970Wgq.LIZ.getValue().booleanValue();
        this.b = i;
        this.d = f;
        this.c = f2;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int iSaveLayer;
        if (this.d == 0.0f) {
            return super.drawChild(canvas, view, j);
        }
        if (this.g) {
            iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        } else {
            iSaveLayer = 0;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        int i = this.b;
        if (i == 1) {
            canvas.drawRect(0.0f, getVerticalStart(), this.e, getVerticalStart() + this.d, this.a);
        } else if (i == 2) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.e / 2.0f, this.f / 2.0f);
            canvas.drawRect(0.0f, 0.0f, this.e, this.d, this.a);
            canvas.restoreToCount(iSave);
        }
        if (this.g) {
            canvas.restoreToCount(iSaveLayer);
        }
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZLLL();
        this.e = getWidth();
        this.f = getHeight();
    }
}
