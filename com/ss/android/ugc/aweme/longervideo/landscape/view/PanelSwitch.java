package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.C0XNL;
import X.C840010Wqa;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class PanelSwitch extends C840010Wqa {
    public final boolean T;

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.T) {
            ViewExtensionsKt.expandTouchArea(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    @Override // X.C840010Wqa, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInner(z);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        setAlpha(f);
    }

    private final void setCheckedInner(boolean z) {
        if (z != isChecked() && (getTrackDrawable() instanceof TransitionDrawable)) {
            if (z) {
                setAlpha(1.0f);
                Drawable trackDrawable = getTrackDrawable();
                Intrinsics.checkNotNull(trackDrawable, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
                ((TransitionDrawable) trackDrawable).startTransition(180);
            } else {
                Drawable trackDrawable2 = getTrackDrawable();
                Intrinsics.checkNotNull(trackDrawable2, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
                ((TransitionDrawable) trackDrawable2).reverseTransition(180);
                setAlpha(0.34f);
            }
        }
        super.setChecked(z);
    }

    @Override // X.C840010Wqa, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.PanelSwitch", "com_ss_android_ugc_aweme_longervideo_landscape_view_PanelSwitch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PanelSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.T = true;
        setLayerType(1, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape() { // from class: X.0Wqd
            @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
            public final void draw(Canvas canvas, Paint paint) {
                if (paint != null) {
                    paint.setColor(-1);
                }
                if (this.a.isChecked()) {
                    if (paint != null) {
                        paint.setAlpha(255);
                        paint.setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
                    }
                } else if (paint != null) {
                    paint.setAlpha(87);
                    paint.setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
                }
                super.draw(canvas, paint);
            }
        });
        float f = 21;
        shapeDrawable.setIntrinsicHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        shapeDrawable.setIntrinsicWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setThumbDrawable(shapeDrawable);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        float f2 = 25;
        shapeDrawable2.setIntrinsicHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f3 = 43;
        shapeDrawable2.setIntrinsicWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f4 = (float) 12.5d;
        shapeDrawable2.setShape(new RoundRectShape(new float[]{TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())}, new RectF(), new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}));
        DrawableCompat.setTint(shapeDrawable2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56FFFFFF"));
        ShapeDrawable shapeDrawable3 = new ShapeDrawable();
        shapeDrawable3.setIntrinsicHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        shapeDrawable3.setIntrinsicWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        shapeDrawable3.setShape(new RoundRectShape(new float[]{TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())}, new RectF(), new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}));
        DrawableCompat.setTint(shapeDrawable3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33E088"));
        TransitionDrawable transitionDrawable = new TransitionDrawable(new ShapeDrawable[]{shapeDrawable2, shapeDrawable3});
        transitionDrawable.setCrossFadeEnabled(true);
        setTrackDrawable(transitionDrawable);
        Drawable trackDrawable = getTrackDrawable();
        Intrinsics.checkNotNull(trackDrawable, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
        ((TransitionDrawable) trackDrawable).resetTransition();
        float f5 = 2;
        setThumbConstraintRight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setThumbConstraintLeft(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (isChecked()) {
            Drawable trackDrawable2 = getTrackDrawable();
            Intrinsics.checkNotNull(trackDrawable2, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
            ((TransitionDrawable) trackDrawable2).startTransition(180);
            return;
        }
        setAlpha(0.34f);
    }
}
