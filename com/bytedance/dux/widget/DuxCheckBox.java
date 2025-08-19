package com.bytedance.dux.widget;

import X.C0XNL;
import X.InterfaceC675100QTh;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class DuxCheckBox extends AppCompatImageView implements Checkable {
    public static final int[] r = {R.attr.state_checked};
    public static final DuxComponent s = DuxComponent.CHECK_BOX;
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public ColorFilter h;
    public ColorFilter i;
    public InterfaceC675100QTh j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7522m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getEnableToggle() {
        return this.p;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f;
    }

    public final void LJ() {
        this.a = true;
        setSize(this.c);
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (this.p) {
            setChecked(!this.f);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.o) {
            ViewExtensionsKt.expandTouchArea(this, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    private final void LJIIJ() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3 = getDrawable();
        if (drawable3 != null) {
            drawable3.clearColorFilter();
        }
        LIZJ();
        if (this.f && !this.f7522m && (drawable2 = getDrawable()) != null) {
            drawable2.setColorFilter(this.h);
        }
        if (!this.f && !this.n && (drawable = getDrawable()) != null) {
            drawable.setColorFilter(this.i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LJIIJJI() {
        /*
            r2 = this;
            int r0 = r2.b
            if (r0 != 0) goto L27
            boolean r0 = r2.g
            if (r0 == 0) goto L17
            android.content.Context r1 = r2.getContext()
            r0 = 2131236886(0x7f081816, float:1.8090007E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
        L13:
            r2.setButtonDrawable(r0)
            return
        L17:
            boolean r0 = r2.g
            if (r0 != 0) goto L37
            android.content.Context r1 = r2.getContext()
            r0 = 2131236885(0x7f081815, float:1.8090005E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            goto L13
        L27:
            boolean r0 = r2.g
            if (r0 == 0) goto L37
            android.content.Context r1 = r2.getContext()
            r0 = 2131236888(0x7f081818, float:1.809001E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            goto L13
        L37:
            android.content.Context r1 = r2.getContext()
            r0 = 2131236887(0x7f081817, float:1.8090009E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.widget.DuxCheckBox.LJIIJJI():void");
    }

    private final void LIZJ() {
        if (this.k != -1) {
            this.h = new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, Color.red(r4), 0.0f, 1.0f, 0.0f, 0.0f, Color.green(r4), 0.0f, 0.0f, 1.0f, 0.0f, Color.blue(r4), 0.0f, 0.0f, 0.0f, (Color.alpha(r4) * 1.0f) / 255, 0.0f});
        }
        if (this.l != -1) {
            this.i = new PorterDuffColorFilter(this.l, PorterDuff.Mode.SRC_IN);
        }
    }

    public final void setButtonDrawable(Drawable drawable) {
        setImageDrawable(drawable);
    }

    public final void setEnableToggle(boolean z) {
        this.p = z;
    }

    public final void setOnCheckedChangeListener(InterfaceC675100QTh interfaceC675100QTh) {
        this.j = interfaceC675100QTh;
    }

    public static void LJIIIIZZ(DuxCheckBox duxCheckBox) {
        duxCheckBox.f7522m = true;
        duxCheckBox.n = false;
        duxCheckBox.LJIIJ();
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.q = DuxLargeFontHelper.LIZ(s, bool);
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.f) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, r);
        }
        return iArrOnCreateDrawableState;
    }

    public final void setAdaptLargeFont(Boolean bool) {
        setAdaptLargeFontInternal(bool);
        setSize(this.c);
    }

    public final void setAlwaysLight(boolean z) {
        this.g = z;
        LJIIJJI();
        invalidate();
    }

    public final void setShape(int i) {
        this.b = i;
        LJIIJJI();
        invalidate();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f != z) {
            this.f = z;
            LJIIJ();
            refreshDrawableState();
            InterfaceC675100QTh interfaceC675100QTh = this.j;
            if (interfaceC675100QTh != null) {
                interfaceC675100QTh.LIZ(this, this.f);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.w.DuxCheckBox", "com_bytedance_dux_widget_DuxCheckBox_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSize(int r6) {
        /*
            r5 = this;
            r5.c = r6
            int r1 = r5.d
            r4 = 2
            r3 = 1066611507(0x3f933333, float:1.15)
            r2 = 1
            if (r1 <= 0) goto L61
            boolean r0 = r5.q
            if (r0 == 0) goto L4f
            boolean r0 = r5.a
            if (r0 == 0) goto L39
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)
            float r1 = r1 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L33:
            r5.e = r0
            r5.requestLayout()
            return
        L39:
            boolean r0 = r5.a
            if (r0 != 0) goto L4f
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        L4f:
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        L61:
            if (r6 != 0) goto Lb7
            boolean r0 = r5.q
            r1 = 16
            if (r0 == 0) goto La4
            boolean r0 = r5.a
            if (r0 == 0) goto L8e
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)
            float r1 = r1 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        L8e:
            boolean r0 = r5.a
            if (r0 != 0) goto La4
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        La4:
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        Lb7:
            boolean r0 = r5.q
            r1 = 20
            if (r0 == 0) goto Lfa
            boolean r0 = r5.a
            if (r0 == 0) goto Le3
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)
            float r1 = r1 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        Le3:
            boolean r0 = r5.a
            if (r0 != 0) goto Lfa
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        Lfa:
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.widget.DuxCheckBox.setSize(int):void");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.e;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        int i4 = this.e;
        if (i4 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxCheckBox(Context context, AttributeSet attributeSet, int i, int i2) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        this.a = false;
        this.k = -1;
        this.l = -1;
        this.o = true;
        this.p = true;
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.q = DuxLargeFontHelper.LIZ(s, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f04010c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04010e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040543, com.ss.android.ugc.aweme.R.attr.__res_0x7f040544, com.ss.android.ugc.aweme.R.attr.__res_0x7f040545, com.ss.android.ugc.aweme.R.attr.__res_0x7f040546, com.ss.android.ugc.aweme.R.attr.__res_0x7f040547, com.ss.android.ugc.aweme.R.attr.__res_0x7f040548, com.ss.android.ugc.aweme.R.attr.__res_0x7f040549, com.ss.android.ugc.aweme.R.attr.__res_0x7f04054a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04085e}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.o = typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.k = typedArrayObtainStyledAttributes.getColor(4, -1);
        this.l = typedArrayObtainStyledAttributes.getColor(9, -1);
        this.g = typedArrayObtainStyledAttributes.getBoolean(2, false);
        setClickable(typedArrayObtainStyledAttributes.getBoolean(5, true));
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            this.a = typedArrayObtainStyledAttributes.getBoolean(10, false);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        typedArrayObtainStyledAttributes.recycle();
        LIZJ();
        if (drawable != null) {
            setButtonDrawable(drawable);
        } else {
            setShape(this.b);
            setSize(this.c);
        }
        setBackground(null);
        LJIIJ();
    }
}
