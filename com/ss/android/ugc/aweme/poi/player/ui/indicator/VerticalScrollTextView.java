package com.ss.android.ugc.aweme.poi.player.ui.indicator;

import X.C0XNL;
import X.C10926048z;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VerticalScrollTextView extends View {
    public final int a;
    public float b;
    public final Paint c;
    public int d;
    public int e;
    public final Rect f;
    public final Rect g;
    public String h;
    public String i;
    public float j;
    public int k;

    public final int LIZ() {
        float fMax = Math.max(this.f.height() * 3, this.g.height() * 3);
        this.b = fMax;
        return (int) (fMax + getPaddingTop() + getPaddingBottom());
    }

    public final int LIZIZ() {
        return Math.max(this.f.width() + this.a, this.g.width() + this.a) + getPaddingLeft() + getPaddingRight();
    }

    private final void setMOuterMoveHeight(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
    }

    private final void setMPositionOffset(float f) {
        if (this.j == f) {
            return;
        }
        this.j = f;
    }

    private final void setMNewText(String str) {
        if (Intrinsics.areEqual(this.h, str)) {
            return;
        }
        this.h = str;
        this.c.getTextBounds(str, 0, str.length(), this.f);
    }

    private final void setMOldText(String str) {
        if (Intrinsics.areEqual(this.i, str)) {
            return;
        }
        this.i = str;
        this.c.getTextBounds(str, 0, str.length(), this.g);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.ind1.ver20", "com_ss_android_ugc_aweme_poi_player_ui_indicator_VerticalScrollTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 255;
        this.c.setAlpha((int) (this.j * f));
        canvas.drawText(this.h, (getMeasuredWidth() / 2.0f) - (this.f.width() / 2.0f), (this.k * (1.0f - this.j)) + (getMeasuredHeight() / 2.0f) + (this.f.height() / 2.0f), this.c);
        this.c.setAlpha((int) (f * (1 - this.j)));
        canvas.drawText(this.i, (getMeasuredWidth() / 2.0f) - (this.g.width() / 2.0f), (this.k * (-this.j)) + (getMeasuredHeight() / 2.0f) + (this.g.height() / 2.0f), this.c);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d = LIZIZ();
        this.e = LIZ();
        setMeasuredDimension(View.resolveSize(this.d, i), View.resolveSize(this.e, i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalScrollTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (int) UIUtils.dip2Px(context, 1.0f);
        this.b = UIUtils.sp2px(context, 42.0f);
        Paint paint = new Paint(5);
        paint.setColor(-1);
        paint.setTextSize(UIUtils.sp2px(context, 14.0f));
        try {
            paint.setTypeface(C10926048z.LIZ(context));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.ui.ind1.ver20", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.c = paint;
        this.f = new Rect();
        this.g = new Rect();
        this.h = "";
        this.i = "";
        this.k = (int) this.b;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409eb, R.attr.__res_0x7f0409ec});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int color = typedArrayObtainStyledAttributes.getColor(0, -1);
            float dimension = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.sp2px(context, 14.0f));
            typedArrayObtainStyledAttributes.recycle();
            paint.setColor(color);
            paint.setTextSize(dimension);
            setMOuterMoveHeight((int) dimension);
        }
    }

    public final void LIZJ(String position, float f, String nextPosition) {
        boolean z;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(nextPosition, "nextPosition");
        setMOldText(position);
        setMNewText(nextPosition);
        setMPositionOffset(f);
        boolean z2 = true;
        if (this.d != LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (this.e == LIZ()) {
            z2 = false;
        }
        if (z || z2) {
            requestLayout();
        }
        invalidate();
    }
}
