package com.ss.android.ugc.aweme.teen.base.ui.shape;

import X.C0XNL;
import X.C1CMW;
import X.C1CMX;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class ShapeButton extends DmtButton {
    public static final /* synthetic */ int A = 0;
    public int b;
    public int c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public final boolean i;
    public int j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12907m;
    public int n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public final int f12908t;
    public final int u;
    public final int v;
    public final int w;
    public final Rect x;
    public final Lazy y;
    public final boolean z;

    public final int getStrokeColor() {
        return this.e;
    }

    public final C1CMX getShadowParam() {
        return getShadowRoundRectDrawable().LIZ;
    }

    private final LayerDrawable getShadowGradientLayer() {
        return (LayerDrawable) this.q.getValue();
    }

    private final TouchDelegate getTouchDelegateCustom() {
        return (TouchDelegate) this.y.getValue();
    }

    public final GradientDrawable getNormalGradientDrawable() {
        return (GradientDrawable) this.o.getValue();
    }

    public final C1CMW getShadowRoundRectDrawable() {
        return (C1CMW) this.p.getValue();
    }

    private final Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private final float[] getCornerRadiusByPosition() {
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        float f = this.g;
        int i = this.h;
        if ((i | 1) == i) {
            fArr[0] = f;
            fArr[1] = f;
        }
        if ((i | 2) == i) {
            fArr[2] = f;
            fArr[3] = f;
        }
        if ((i | 4) == i) {
            fArr[4] = f;
            fArr[5] = f;
        }
        if ((8 | i) == i) {
            fArr[6] = f;
            fArr[7] = f;
        }
        return fArr;
    }

    public final void setStrokeColor(int i) {
        this.e = i;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.sha63.sha128", "com_ss_android_ugc_aweme_teen_base_ui_shape_ShapeButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z = true;
        if (this.r > 0.0f && ((i2 = this.n) == 0 || i2 == 2)) {
            canvas.save();
            canvas.translate((getWidth() - this.r) / 2, 0.0f);
        } else if (this.s > 0.0f && ((i = this.n) == 1 || i == 3)) {
            canvas.save();
            canvas.translate(0.0f, (getHeight() - this.s) / 2);
        } else if (this.l > 0 && !this.i) {
            canvas.save();
            float f = 2;
            canvas.translate(((-(getPaddingLeft() - getShadowRoundRectDrawable().LIZIZ)) + (getPaddingRight() - getShadowRoundRectDrawable().LIZJ)) / f, (((-(getPaddingTop() - getShadowRoundRectDrawable().LIZLLL)) + getPaddingBottom()) - getShadowRoundRectDrawable().LJ) / f);
        } else {
            z = false;
        }
        super.onDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShapeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        Drawable normalGradientDrawable;
        super.onMeasure(i, i2);
        float[] cornerRadiusByPosition = getCornerRadiusByPosition();
        GradientDrawable normalGradientDrawable2 = getNormalGradientDrawable();
        int i3 = this.j;
        if (i3 == -1 && this.k == -1) {
            int i4 = this.c;
            normalGradientDrawable2.setColors(new int[]{i4, i4});
        } else {
            normalGradientDrawable2.setColors(new int[]{i3, this.k});
            switch (this.f12907m) {
                case 0:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                    break;
                case 1:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.TR_BL);
                    break;
                case 2:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
                    break;
                case 3:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.BR_TL);
                    break;
                case 4:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                    break;
                case 5:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.BL_TR);
                    break;
                case 6:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                    break;
                case 7:
                    normalGradientDrawable2.setOrientation(GradientDrawable.Orientation.TL_BR);
                    break;
            }
        }
        int i5 = this.b;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        normalGradientDrawable2.setShape(3);
                    }
                } else {
                    normalGradientDrawable2.setShape(2);
                }
            } else {
                normalGradientDrawable2.setShape(1);
            }
        } else {
            normalGradientDrawable2.setShape(0);
        }
        if (this.h == -1) {
            normalGradientDrawable2.setCornerRadius(this.g);
        } else {
            normalGradientDrawable2.setCornerRadii(cornerRadiusByPosition);
        }
        int i6 = this.e;
        if (i6 != 0) {
            normalGradientDrawable2.setStroke(this.f, i6);
        }
        if (this.i) {
            normalGradientDrawable = new RippleDrawable(ColorStateList.valueOf(this.d), getNormalGradientDrawable(), null);
        } else if (this.l > 0) {
            C1CMX c1cmx = getShadowRoundRectDrawable().LIZ;
            c1cmx.getClass();
            Intrinsics.checkNotNullParameter(cornerRadiusByPosition, "<set-?>");
            c1cmx.LIZ = cornerRadiusByPosition;
            getShadowRoundRectDrawable().LIZ(c1cmx);
            C1CMW shadowRoundRectDrawable = getShadowRoundRectDrawable();
            LayerDrawable layerDrawable = getShadowGradientLayer();
            shadowRoundRectDrawable.getClass();
            Intrinsics.checkNotNullParameter(layerDrawable, "layerDrawable");
            layerDrawable.setLayerInset(0, (int) shadowRoundRectDrawable.LIZIZ, (int) shadowRoundRectDrawable.LIZLLL, (int) shadowRoundRectDrawable.LIZJ, (int) shadowRoundRectDrawable.LJ);
            C1CMW shadowRoundRectDrawable2 = getShadowRoundRectDrawable();
            LayerDrawable layerDrawable2 = getShadowGradientLayer();
            shadowRoundRectDrawable2.getClass();
            Intrinsics.checkNotNullParameter(layerDrawable2, "layerDrawable");
            layerDrawable2.setLayerInset(1, (int) shadowRoundRectDrawable2.LIZIZ, (int) shadowRoundRectDrawable2.LIZLLL, (int) shadowRoundRectDrawable2.LIZJ, (int) shadowRoundRectDrawable2.LJ);
            if (Build.VERSION.SDK_INT < 28 && getShadowRoundRectDrawable().getPaint() != null) {
                setLayerType(1, getPaint());
            }
            normalGradientDrawable = getShadowGradientLayer();
        } else {
            normalGradientDrawable = getNormalGradientDrawable();
        }
        setBackground(normalGradientDrawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShapeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = -1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS345S0000000_47.get$arr$(122));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS345S0000000_47.get$arr$(123));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 277));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 278));
        this.z = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ba1, R.attr.__res_0x7f040ba2, R.attr.__res_0x7f040ba3, R.attr.__res_0x7f040ba4, R.attr.__res_0x7f040ba5, R.attr.__res_0x7f040ba6, R.attr.__res_0x7f040ba7, R.attr.__res_0x7f040ba8, R.attr.__res_0x7f040ba9, R.attr.__res_0x7f040baa, R.attr.__res_0x7f040bab, R.attr.__res_0x7f040bac, R.attr.__res_0x7f040bad, R.attr.__res_0x7f040bae, R.attr.__res_0x7f040baf, R.attr.__res_0x7f040bb0, R.attr.__res_0x7f040bb1, R.attr.__res_0x7f040bb2, R.attr.__res_0x7f040bb3, R.attr.__res_0x7f040bb4, R.attr.__res_0x7f040bb6, R.attr.__res_0x7f040bb7, R.attr.__res_0x7f040bb8, R.attr.__res_0x7f040bb9, R.attr.__res_0x7f040bba, R.attr.__res_0x7f040bbb, R.attr.__res_0x7f040bbc});
        this.b = typedArrayObtainStyledAttributes.getInt(18, 0);
        this.c = typedArrayObtainStyledAttributes.getColor(11, -1);
        this.d = typedArrayObtainStyledAttributes.getColor(13, -10066330);
        this.e = typedArrayObtainStyledAttributes.getColor(20, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(21, 0);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.h = typedArrayObtainStyledAttributes.getInt(2, -1);
        this.i = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.n = typedArrayObtainStyledAttributes.getInt(4, -1);
        this.j = typedArrayObtainStyledAttributes.getColor(19, -1);
        this.k = typedArrayObtainStyledAttributes.getColor(5, -1);
        this.f12907m = typedArrayObtainStyledAttributes.getColor(12, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, dimensionPixelSize);
        this.f12908t = dimensionPixelSize2;
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, dimensionPixelSize);
        this.u = dimensionPixelSize3;
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(25, dimensionPixelSize);
        this.v = dimensionPixelSize4;
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, dimensionPixelSize);
        this.w = dimensionPixelSize5;
        this.z = typedArrayObtainStyledAttributes.getBoolean(1, true);
        int color = typedArrayObtainStyledAttributes.getColor(15, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(7, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(10, false);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0);
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, 0);
        int dimensionPixelSize8 = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        this.l = dimensionPixelSize8;
        if (dimensionPixelSize2 > 0 && dimensionPixelSize3 > 0 && dimensionPixelSize4 > 0 && dimensionPixelSize5 > 0) {
            this.x = new Rect();
        }
        C1CMX c1cmx = getShadowRoundRectDrawable().LIZ;
        c1cmx.LIZJ = dimensionPixelSize6;
        c1cmx.LIZLLL = dimensionPixelSize7;
        c1cmx.LJI = color;
        c1cmx.LIZIZ = 0;
        c1cmx.LJ = dimensionPixelSize8;
        c1cmx.LJFF = z;
        c1cmx.LJII = z2;
        c1cmx.LJIIIIZZ = z3;
        c1cmx.LJIIIZ = z4;
        c1cmx.LJIIJ = z5;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.base.ui.shape.ShapeButton.onLayout(boolean, int, int, int, int):void");
    }
}
