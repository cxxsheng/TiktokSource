package com.ss.android.ugc.aweme.shortvideo.edit.chapter.view;

import X.C0SW1;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChapterVideoTimePlayHead extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public float d;

    public final float getGapWidth() {
        return this.d;
    }

    public final float getPlayHeadWidth() {
        return this.c;
    }

    private final float getBackgroundWidth() {
        return this.c + (2 * this.d);
    }

    public final void setGapWidth(float f) {
        this.d = f;
    }

    public final void setPlayHeadWidth(float f) {
        this.c = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.v.ChapterVideoTimePlayHead", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_view_ChapterVideoTimePlayHead_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.setStrokeWidth(getBackgroundWidth());
        this.b.setStrokeWidth(this.c);
        float width = getWidth() / 2.0f;
        float f = 2;
        float strokeWidth = this.a.getStrokeWidth() / f;
        float strokeWidth2 = this.b.getStrokeWidth() / f;
        canvas.drawLine(width, strokeWidth, width, getHeight() - strokeWidth, this.a);
        canvas.drawLine(width, strokeWidth2 + this.d, width, getHeight() - (strokeWidth2 + this.d), this.b);
    }

    public ChapterVideoTimePlayHead(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        this.c = C0SW1.LIZ(3.0f);
        this.d = C0SW1.LIZ(1.0f);
        paint.setStrokeWidth(getBackgroundWidth());
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAlpha(100);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint2.setStrokeWidth(this.c);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
    }
}
