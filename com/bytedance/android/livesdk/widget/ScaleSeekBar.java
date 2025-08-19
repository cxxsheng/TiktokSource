package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C1639130seC;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class ScaleSeekBar extends AppCompatSeekBar {
    public final Paint a;
    public final float b;
    public final String c;
    public final String d;
    public final int e;
    public final float f;
    public final float g;
    public final int h;

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ScaleSeekBar", "com_bytedance_android_livesdk_widget_ScaleSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        int bottom = getBottom();
        int top = getTop();
        setBottom((int) (bottom - ((this.b + getPaddingTop()) + this.g)));
        setTop((int) (top + this.b + getPaddingTop() + this.g));
        canvas.save();
        canvas.translate(0.0f, this.b + getPaddingTop() + this.g);
        super.onDraw(canvas);
        canvas.restore();
        setBottom(bottom);
        setTop(top);
        int progress = getProgress();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append(String.valueOf(progress));
        sb.append(this.c);
        String strRelease = StringBuilderCache.release(sb);
        if (C1639130seC.LIZ(getContext())) {
            canvas.drawText(strRelease, ((getWidth() - getPaddingLeft()) - getPaddingRight()) - ((((((getWidth() - getPaddingLeft()) - getPaddingRight()) * progress) / 100) - getPaddingStart()) + (this.a.measureText(strRelease) / 2.0f)), (this.b + getPaddingTop()) - this.h, this.a);
        } else {
            canvas.drawText(strRelease, (((((getWidth() - getPaddingLeft()) - getPaddingRight()) * progress) / 100) + getPaddingLeft()) - (this.a.measureText(strRelease) / 2.0f), (this.b + getPaddingTop()) - this.h, this.a);
        }
    }

    public ScaleSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            measuredHeight = ((int) (((this.a.descent() - this.a.ascent()) + this.g) * 2.0f)) + getMeasuredHeight();
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    public ScaleSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.e = -1;
        this.f = 30.0f;
        this.g = 10.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040eb0, R.attr.__res_0x7f040eb1, R.attr.__res_0x7f040eb2, R.attr.__res_0x7f040eb3, R.attr.__res_0x7f040eb6, R.attr.__res_0x7f040eb7});
        if (typedArrayObtainStyledAttributes != null) {
            this.e = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.f = typedArrayObtainStyledAttributes.getDimension(4, 30.0f);
            this.g = typedArrayObtainStyledAttributes.getDimension(3, 10.0f);
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, (int) ((getResources().getDisplayMetrics().density * 3.0f) + 0.5f));
            String string = typedArrayObtainStyledAttributes.getString(5);
            this.d = string;
            if (TextUtils.isEmpty(string)) {
                this.d = "";
            }
            String string2 = typedArrayObtainStyledAttributes.getString(1);
            this.c = string2;
            if (TextUtils.isEmpty(string2)) {
                this.c = "";
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(this.e);
        paint.setTextSize(this.f);
        paint.setAntiAlias(true);
        this.b = paint.descent() - paint.ascent();
    }
}
