package com.ss.android.ugc.aweme.location.permission;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.cardview.widget.CardView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PowerfulCardView extends CardView {
    public float a;
    public float b;
    public float c;
    public float d;
    public final Path e;
    public final Rect f;
    public final RectF g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PowerfulCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setBlRadius(float f) {
        this.d = f;
    }

    public final void setBrRadius(float f) {
        this.c = f;
    }

    public final void setTlRadius(float f) {
        this.a = f;
    }

    public final void setTrRadius(float f) {
        this.b = f;
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.d = f;
        this.c = f;
        this.b = f;
        this.a = f;
    }

    @Override // androidx.cardview.widget.CardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.PowerfulCardView", "com_ss_android_ugc_aweme_location_permission_PowerfulCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getDrawingRect(this.f);
        this.g.set(this.f);
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        this.e.addRoundRect(this.g, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        canvas.clipPath(this.e, Region.Op.INTERSECT);
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerfulCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = getRadius();
        this.c = getRadius();
        this.b = getRadius();
        this.a = getRadius();
        setCardBackgroundColor(0);
        setCardElevation(0.0f);
        setRadius(0.0f);
        this.e = new Path();
        this.f = new Rect();
        this.g = new RectF();
    }

    public /* synthetic */ PowerfulCardView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
