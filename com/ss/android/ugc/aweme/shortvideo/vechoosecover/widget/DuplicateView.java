package com.ss.android.ugc.aweme.shortvideo.vechoosecover.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DuplicateView extends View {
    public View a;
    public float b;
    public boolean c;
    public float d;
    public float e;
    public int f;
    public int g;

    public final void setIsPortrait(boolean z) {
        this.c = z;
    }

    public final void setSourceView(View view) {
        this.a = view;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.b;
        canvas.scale(f, f);
        canvas.translate(this.d, this.e);
        View view = this.a;
        if (view != null) {
            view.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vec1.w.DuplicateView", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_widget_DuplicateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuplicateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 1.0f;
        this.c = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.g = measuredHeight;
        View view = this.a;
        if (view != null) {
            if (this.c) {
                if (this.f != 0 && view.getWidth() != 0) {
                    this.b = (this.f * 1.0f) / view.getWidth();
                    this.e = (-(view.getHeight() - (this.g / this.b))) / 2.0f;
                    this.d = 0.0f;
                    return;
                }
                return;
            }
            if (measuredHeight == 0 || view.getHeight() == 0) {
                return;
            }
            this.b = (this.g * 1.0f) / view.getHeight();
            this.d = (-(view.getWidth() - (this.f / this.b))) / 2.0f;
            this.e = 0.0f;
        }
    }
}
