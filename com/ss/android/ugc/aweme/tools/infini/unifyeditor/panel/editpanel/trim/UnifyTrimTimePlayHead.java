package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C0SW1;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UnifyTrimTimePlayHead extends View {
    public final Paint a;
    public float b;
    public Function2<? super Float, ? super Float, Unit> c;
    public Function1<? super Float, Unit> d;
    public Function1<? super Float, Unit> e;
    public boolean f;
    public float g;
    public float h;

    public final Function1<Float, Unit> getOnMoveDownListener() {
        return this.e;
    }

    public final Function2<Float, Float, Unit> getOnMoveListener() {
        return this.c;
    }

    public final Function1<Float, Unit> getOnMoveUpListener() {
        return this.d;
    }

    public final void setOnMoveDownListener(Function1<? super Float, Unit> function1) {
        this.e = function1;
    }

    public final void setOnMoveListener(Function2<? super Float, ? super Float, Unit> function2) {
        this.c = function2;
    }

    public final void setOnMoveUpListener(Function1<? super Float, Unit> function1) {
        this.d = function1;
    }

    public final void setTouchAble(boolean z) {
        this.f = z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.setStrokeWidth((getWidth() - getPaddingLeft()) - getPaddingRight());
        float width = getWidth() / 2.0f;
        float f = 2;
        canvas.drawLine(width, getPaddingTop() + (this.a.getStrokeWidth() / f), width, (getHeight() - getPaddingBottom()) - (this.a.getStrokeWidth() / f), this.a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Integer numValueOf;
        if (!this.f) {
            z = false;
        } else {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    this.g = motionEvent.getRawX();
                    this.b = motionEvent.getX();
                    this.h = motionEvent.getRawX();
                    Function1<? super Float, Unit> function1 = this.e;
                    if (function1 != null) {
                        function1.invoke(Float.valueOf(this.b));
                    }
                } else if (numValueOf.intValue() == 2) {
                    Function2<? super Float, ? super Float, Unit> function2 = this.c;
                    if (function2 != null) {
                        function2.invoke(Float.valueOf(motionEvent.getRawX() - this.h), Float.valueOf(motionEvent.getRawX()));
                    }
                    this.h = motionEvent.getRawX();
                } else if (numValueOf.intValue() == 1) {
                    float rawX = motionEvent.getRawX();
                    Function1<? super Float, Unit> function12 = this.d;
                    if (function12 != null) {
                        function12.invoke(Float.valueOf(rawX - this.g));
                    }
                }
            }
            z = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.UnifyTrimTimePlayHead", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_trim_UnifyTrimTimePlayHead_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public UnifyTrimTimePlayHead(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.a = paint;
        this.f = true;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint.setShadowLayer(C0SW1.LIZ(4.0f), 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
    }
}
