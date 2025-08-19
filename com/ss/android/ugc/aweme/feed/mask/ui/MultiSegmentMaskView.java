package com.ss.android.ugc.aweme.feed.mask.ui;

import X.C0XNL;
import X.C1CIR;
import X.C2075407xt;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import defpackage.v2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MultiSegmentMaskView extends View {
    public Paint a;
    public List<C2075407xt> b;
    public int[] c;
    public float[] d;
    public final Lazy e;
    public Triple<Integer, Integer, Integer> f;

    private final Paint getDebugBorderPaint() {
        return (Paint) this.e.getValue();
    }

    @Override // android.view.View
    @Deprecated(message = "Deprecated in Java")
    public void setBackgroundDrawable(Drawable drawable) {
        Drawable c1cir;
        if (!PlayerSettingCenter.isRunPlateAnimationDirectly()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable != null) {
            c1cir = new C1CIR(drawable, new ALambdaS957S0100000_20(this, 16));
        } else {
            c1cir = drawable;
        }
        super.setBackgroundDrawable(c1cir);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mas.ui.MultiSegmentMaskView", "com_ss_android_ugc_aweme_feed_mask_ui_MultiSegmentMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<C2075407xt> list = this.b;
        if (list != null && !list.isEmpty()) {
            LIZ(canvas);
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f = measuredHeight;
            if (this.a == null) {
                this.a = new Paint();
            }
            Paint paint = this.a;
            if (paint != null) {
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, this.c, this.d, Shader.TileMode.CLAMP));
                canvas.drawRect(new Rect(0, 0, measuredWidth, measuredHeight), paint);
            }
        }
    }

    public final void LIZ(Canvas canvas) {
        Triple<Integer, Integer, Integer> triple = this.f;
        if (triple != null) {
            int iIntValue = triple.getFirst().intValue();
            int iIntValue2 = triple.getSecond().intValue();
            int iIntValue3 = triple.getThird().intValue();
            Path path = new Path();
            path.setFillType(Path.FillType.EVEN_ODD);
            path.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
            Path path2 = new Path();
            path2.setFillType(Path.FillType.EVEN_ODD);
            float f = iIntValue3 / 2;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            Pair pair = new Pair(Integer.valueOf(iIntValue - iArr[0]), Integer.valueOf(iIntValue2 - iArr[1]));
            path2.addCircle(((Number) pair.getFirst()).intValue() + f, ((Number) pair.getSecond()).intValue() + f, f, Path.Direction.CW);
            path.op(path2, Path.Op.DIFFERENCE);
            canvas.clipPath(path);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiSegmentMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new int[0];
        this.d = new float[0];
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(366));
    }
}
