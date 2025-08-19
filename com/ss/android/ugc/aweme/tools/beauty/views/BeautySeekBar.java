package com.ss.android.ugc.aweme.tools.beauty.views;

import X.C1390670mBS;
import X.C706770RhA;
import X.InterfaceC1390700mBV;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautySeekBar extends View {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f13066O = 0;
    public final Paint A;
    public final Paint B;
    public String C;
    public int D;
    public final Rect E;
    public boolean F;
    public Drawable G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f13067J;
    public int K;
    public int L;
    public final Lazy M;
    public C1390670mBS N;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public boolean i;
    public float j;
    public float k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public float f13068m;
    public float n;
    public float o;
    public float p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13069t;
    public int u;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    public final int getMaxPercent() {
        return this.b;
    }

    public final int getMinPercent() {
        return this.a;
    }

    public final int getPercent() {
        return this.e;
    }

    public final int getSuggestPercent() {
        return this.f;
    }

    public final class PercentCalculator {
        public final Lazy LIZ;

        public final boolean LIZJ() {
            return ((Boolean) this.LIZ.getValue()).booleanValue();
        }

        public PercentCalculator() {
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(BeautySeekBar.this, 776));
        }

        public final float LIZ(int i) {
            float f;
            float f2;
            int iMin = Math.min(BeautySeekBar.this.b, Math.max(BeautySeekBar.this.a, i));
            boolean zLIZJ = LIZJ();
            if (!zLIZJ) {
                BeautySeekBar beautySeekBar = BeautySeekBar.this;
                f = (iMin - beautySeekBar.a) * beautySeekBar.h;
                f2 = beautySeekBar.p;
            } else if (zLIZJ) {
                BeautySeekBar beautySeekBar2 = BeautySeekBar.this;
                f = ((beautySeekBar2.c - iMin) + beautySeekBar2.a) * beautySeekBar2.h;
                f2 = beautySeekBar2.p;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return f + f2;
        }

        public final int LIZIZ(float f) {
            int i;
            int i2;
            BeautySeekBar beautySeekBar = BeautySeekBar.this;
            float f2 = beautySeekBar.p;
            Context context = beautySeekBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (f < f2 - UIUtils.dip2Px(context, 10.0f)) {
                if (LIZJ()) {
                    i = BeautySeekBar.this.b;
                } else {
                    i = BeautySeekBar.this.a;
                }
            } else {
                float fLJIIIZ = C706770RhA.LJIIIZ(BeautySeekBar.this.getContext().getApplicationContext());
                BeautySeekBar beautySeekBar2 = BeautySeekBar.this;
                float f3 = beautySeekBar2.p;
                Context context2 = beautySeekBar2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (f > fLJIIIZ - (f3 - UIUtils.dip2Px(context2, 10.0f))) {
                    if (LIZJ()) {
                        i = BeautySeekBar.this.a;
                    } else {
                        i = BeautySeekBar.this.b;
                    }
                } else {
                    boolean zLIZJ = LIZJ();
                    if (!zLIZJ) {
                        BeautySeekBar beautySeekBar3 = BeautySeekBar.this;
                        i = ((int) ((f - beautySeekBar3.p) / beautySeekBar3.h)) + beautySeekBar3.a;
                    } else if (zLIZJ) {
                        BeautySeekBar beautySeekBar4 = BeautySeekBar.this;
                        i = beautySeekBar4.a + (beautySeekBar4.c - ((int) ((f - beautySeekBar4.p) / beautySeekBar4.h)));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            BeautySeekBar beautySeekBar5 = BeautySeekBar.this;
            int i3 = beautySeekBar5.a;
            if (i3 != 0 || ((i2 = beautySeekBar5.g) != i3 && i2 != beautySeekBar5.b)) {
                int i4 = beautySeekBar5.g;
                if (i >= i4 - 2 && i <= i4 + 2) {
                    i = i4;
                }
            }
            return Math.min(Math.max(i3, i), BeautySeekBar.this.b);
        }
    }

    private final PercentCalculator getMPercentCalculator() {
        return (PercentCalculator) this.M.getValue();
    }

    public final void LIZIZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.L = (int) UIUtils.dip2Px(context, 32.0f);
        this.h = (this.f13067J - (this.p * 2)) / this.c;
        this.I = true;
        invalidate();
    }

    public final void setNeedShowSuggestCircle(boolean z) {
        this.i = z;
    }

    public final void setSuggestPercent(int i) {
        this.f = i;
    }

    public final void setBarPadding(float f) {
        this.p = f;
        LIZIZ();
    }

    private final void setCurrentPercent(int i) {
        setPercent(i);
        invalidate();
        sendAccessibilityEvent(4);
    }

    private final void setTextAlpha(int i) {
        this.D = i;
        this.A.setAlpha(i);
        this.z.setAlpha(i);
    }

    public final void setBarHeight(float f) {
        this.v.setStrokeWidth(f);
        this.w.setStrokeWidth(f);
    }

    public final void setDefaultCircleConfig(int i) {
        this.y.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
    }

    public final void setOnLevelChangeListener(InterfaceC1390700mBV onLevelChangeListener) {
        Intrinsics.checkNotNullParameter(onLevelChangeListener, "onLevelChangeListener");
        this.N = new C1390670mBS(onLevelChangeListener);
    }

    public final void setSuggestCircleColor(int i) {
        this.B.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
    }

    public final void setTextSize(float f) {
        this.A.setTextSize(f);
        this.z.setTextSize(f);
    }

    public final void setPercent(int i) {
        if (this.e != i) {
            this.e = i;
            C1390670mBS c1390670mBS = this.N;
            if (c1390670mBS != null) {
                c1390670mBS.LIZLLL(i);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent event) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(event);
        event.setItemCount(this.b - this.a);
        event.setCurrentItemIndex(this.e);
        if (getTag() != null) {
            string = getTag().toString();
        } else {
            string = "";
        }
        setContentDescription(getResources().getString(R.string.__res_0x7f118c62, string));
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = View.class.getDeclaredField("mContentDescription");
            declaredField.setAccessible(true);
            declaredField.set(this, charSequence);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.vie3.bea3", "secon2des3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            super.setContentDescription(charSequence);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.bea.vie3.bea3", "secon2des3", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            super.setContentDescription(charSequence);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        if (Build.VERSION.SDK_INT >= 24) {
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        }
        if (isEnabled()) {
            if (this.e > this.a) {
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (this.e < this.b) {
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
        }
        AccessibilityNodeInfo.RangeInfo rangeInfoObtain = AccessibilityNodeInfo.RangeInfo.obtain(0, this.a, this.b, this.e);
        Intrinsics.checkNotNullExpressionValue(rangeInfoObtain, "obtain(...)");
        info.setRangeInfo(rangeInfoObtain);
    }

    public final void LIZJ(boolean z) {
        this.v.setColor(this.q);
        if (z) {
            Paint paint = this.v;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            paint.setShadowLayer(UIUtils.dip2Px(context, 1.0f), 0.0f, 0.0f, this.s);
        }
        this.w.setColor(this.r);
        if (z) {
            Paint paint2 = this.w;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            paint2.setShadowLayer(UIUtils.dip2Px(context2, 1.0f), 0.0f, 0.0f, this.s);
        }
        this.x.setColor(this.f13069t);
        if (z) {
            Paint paint3 = this.x;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            paint3.setShadowLayer(UIUtils.dip2Px(context3, 3.0f), 0.0f, 0.0f, this.s);
        }
        this.y.setColor(this.q);
        this.B.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), android.R.color.white));
        this.z.setColor(this.u);
        this.A.setColor(this.q);
        setTextAlpha(this.D);
        this.F = false;
        if (this.G == null) {
            this.G = getResources().getDrawable(R.drawable.av_bg_beauty_seek);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.I) {
            return;
        }
        float fLIZ = getMPercentCalculator().LIZ(this.e);
        float fLIZ2 = getMPercentCalculator().LIZ(this.g);
        float fLIZ3 = getMPercentCalculator().LIZ(this.f);
        float fLIZ4 = getMPercentCalculator().LIZ(this.d);
        float f = this.p;
        float f2 = this.L;
        canvas.drawLine(f, f2, this.f13067J - f, f2, this.w);
        float f3 = this.L;
        canvas.drawLine(fLIZ4, f3, fLIZ, f3, this.v);
        this.x.setAlpha(255);
        this.y.setAlpha(255);
        this.B.setAlpha(255);
        this.A.setAlpha(255);
        this.z.setAlpha(255);
        int i = this.a;
        int i2 = this.b;
        int i3 = this.g;
        if (i <= i3 && i3 <= i2) {
            z = true;
        } else {
            z = false;
        }
        if (z && (i != 0 || (i3 != i && i3 != i2))) {
            float f4 = this.L;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            canvas.drawCircle(fLIZ2, f4, UIUtils.dip2Px(context, 2.0f), this.y);
        }
        int i4 = this.a;
        int i5 = this.b;
        int i6 = this.f;
        if (i4 <= i6 && i6 <= i5 && this.i) {
            float f5 = this.L;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            canvas.drawCircle(fLIZ3, f5, UIUtils.dip2Px(context2, 3.0f), this.B);
        }
        canvas.drawCircle(fLIZ, this.L, this.n, this.x);
        String strValueOf = String.valueOf(this.e);
        if (!TextUtils.isEmpty(this.l) && !TextUtils.isEmpty(strValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.l);
            sb.append(' ');
            sb.append(strValueOf);
            strValueOf = StringBuilderCache.release(sb);
        }
        this.C = strValueOf;
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        Paint paint = this.z;
        String str = this.C;
        paint.getTextBounds(str, 0, str.length(), this.E);
        int iWidth = this.E.width();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context3, 14.0f);
        int i7 = (int) fLIZ;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iDip2Px2 = (i7 - (iWidth / 2)) - ((int) UIUtils.dip2Px(context4, 1.0f));
        int i8 = this.L - iDip2Px;
        if (!this.F && (drawable = this.G) != null) {
            int iMax = Math.max(iWidth, drawable.getIntrinsicWidth());
            int i9 = this.D;
            float f6 = i7 - (iMax / 2.0f);
            float f7 = this.L;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            float fDip2Px = f7 - UIUtils.dip2Px(context5, 57.0f);
            drawable.setAlpha(i9);
            drawable.setBounds(0, 0, iMax, drawable.getIntrinsicHeight());
            canvas.save();
            canvas.translate(f6, fDip2Px);
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.drawText(this.C, iDip2Px2, i8, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.views.BeautySeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(int i, int i2) {
        int i3;
        this.b = i;
        this.a = i2;
        if (i >= 0 && i2 <= 0) {
            i3 = 0;
        } else {
            i3 = i;
        }
        this.g = i3;
        this.c = i - i2;
        this.d = 0;
        if (this.f13067J > 0 && this.K > 0) {
            LIZIZ();
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!isEnabled()) {
            return false;
        }
        if (i != 4096 && i != 8192) {
            if (i != 16908349) {
                return super.performAccessibilityAction(i, bundle);
            }
            if (Build.VERSION.SDK_INT < 24 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                return false;
            }
            setCurrentPercent((int) bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"));
            return true;
        }
        int iMax = Math.max(1, Math.round((this.b - this.a) / 20));
        if (i == 8192) {
            iMax = -iMax;
        }
        setCurrentPercent(this.e + iMax);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySeekBar(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        this.p = UIUtils.dip2Px(context, 40.0f);
        Paint paint = new Paint();
        this.v = paint;
        Paint paint2 = new Paint();
        this.w = paint2;
        Paint paint3 = new Paint();
        this.x = paint3;
        Paint paint4 = new Paint();
        this.y = paint4;
        Paint paint5 = new Paint();
        this.z = paint5;
        Paint paint6 = new Paint();
        this.A = paint6;
        Paint paint7 = new Paint();
        this.B = paint7;
        this.C = "";
        this.E = new Rect();
        this.H = true;
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 777));
        if (attributeSet == null) {
            i = 26;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0401db, R.attr.__res_0x7f0401dd, R.attr.__res_0x7f0401de, R.attr.__res_0x7f0401e1, R.attr.__res_0x7f0401e2, R.attr.__res_0x7f0401e3, R.attr.__res_0x7f0401e4, R.attr.__res_0x7f0401e5});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(5);
            this.l = string != null ? string : "";
            typedArrayObtainStyledAttributes.getColor(6, ViewCompat.MEASURED_STATE_MASK);
            this.f13068m = typedArrayObtainStyledAttributes.getDimension(7, UIUtils.dip2Px(context, 14.0f));
            this.p = typedArrayObtainStyledAttributes.getDimension(0, UIUtils.dip2Px(context, 40.0f));
            this.n = typedArrayObtainStyledAttributes.getDimension(3, UIUtils.dip2Px(context, 9.0f));
            this.o = typedArrayObtainStyledAttributes.getDimension(2, UIUtils.dip2Px(context, 4.0f));
            typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
            this.u = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), android.R.color.white));
            typedArrayObtainStyledAttributes.recycle();
            setLayerType(1, null);
            this.q = android.R.color.white;
            this.r = 1040187391;
            this.s = 1073741824;
            this.f13069t = android.R.color.white;
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeWidth(this.o);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setAntiAlias(true);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setStrokeWidth(this.o);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setAntiAlias(true);
            paint3.setStyle(Paint.Style.FILL);
            paint3.setAntiAlias(true);
            paint4.setStyle(Paint.Style.FILL);
            paint4.setAntiAlias(true);
            paint7.setStyle(Paint.Style.FILL);
            paint7.setAntiAlias(true);
            paint5.setTextSize(this.f13068m);
            paint5.setAntiAlias(true);
            paint6.setTextSize(this.f13068m);
            paint6.setAntiAlias(true);
            LIZJ(true);
            setImportantForAccessibility(1);
            setFocusable(true);
            setFocusableInTouchMode(true);
            setClickable(true);
            if (Build.VERSION.SDK_INT >= 26) {
                setFocusedByDefault(true);
            }
            i = 26;
        }
        setImportantForAccessibility(1);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setClickable(true);
        if (Build.VERSION.SDK_INT >= i) {
            setFocusedByDefault(true);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.K != getMeasuredHeight() || this.f13067J != getMeasuredWidth()) {
            this.f13067J = getMeasuredWidth();
            this.K = getMeasuredHeight();
            LIZIZ();
        }
    }
}
