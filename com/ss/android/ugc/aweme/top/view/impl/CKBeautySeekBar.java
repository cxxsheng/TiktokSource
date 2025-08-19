package com.ss.android.ugc.aweme.top.view.impl;

import X.C1390660mBR;
import X.C706770RhA;
import X.InterfaceC1390690mBU;
import android.R;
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
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CKBeautySeekBar extends View {
    public static final /* synthetic */ int R = 0;
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public final Paint D;
    public String E;
    public int F;
    public final Rect G;
    public boolean H;
    public Drawable I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f13629J;
    public boolean K;
    public int L;
    public int M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public float f13630O;
    public final Lazy P;
    public C1390660mBR Q;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public boolean i;
    public boolean j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f13631m;
    public String n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13632t;
    public int u;
    public int v;
    public int w;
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
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(CKBeautySeekBar.this, 1168));
        }

        public final float LIZ(int i) {
            float f;
            float f2;
            int iMin = Math.min(CKBeautySeekBar.this.b, Math.max(CKBeautySeekBar.this.a, i));
            boolean zLIZJ = LIZJ();
            if (!zLIZJ) {
                CKBeautySeekBar cKBeautySeekBar = CKBeautySeekBar.this;
                f = (iMin - cKBeautySeekBar.a) * cKBeautySeekBar.h;
                f2 = cKBeautySeekBar.r;
            } else if (zLIZJ) {
                CKBeautySeekBar cKBeautySeekBar2 = CKBeautySeekBar.this;
                f = ((cKBeautySeekBar2.c - iMin) + cKBeautySeekBar2.a) * cKBeautySeekBar2.h;
                f2 = cKBeautySeekBar2.r;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return f + f2;
        }

        public final int LIZIZ(float f) {
            int i;
            int i2;
            int i3;
            CKBeautySeekBar cKBeautySeekBar = CKBeautySeekBar.this;
            float f2 = cKBeautySeekBar.r;
            Context context = cKBeautySeekBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (f < f2 - UIUtils.dip2Px(context, 10.0f)) {
                if (LIZJ()) {
                    i = CKBeautySeekBar.this.b;
                } else {
                    i = CKBeautySeekBar.this.a;
                }
            } else {
                float fLJIIIZ = C706770RhA.LJIIIZ(CKBeautySeekBar.this.getContext().getApplicationContext());
                CKBeautySeekBar cKBeautySeekBar2 = CKBeautySeekBar.this;
                float f3 = cKBeautySeekBar2.r;
                Context context2 = cKBeautySeekBar2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (f > fLJIIIZ - (f3 - UIUtils.dip2Px(context2, 10.0f))) {
                    if (LIZJ()) {
                        i = CKBeautySeekBar.this.a;
                    } else {
                        i = CKBeautySeekBar.this.b;
                    }
                } else {
                    boolean zLIZJ = LIZJ();
                    if (!zLIZJ) {
                        CKBeautySeekBar cKBeautySeekBar3 = CKBeautySeekBar.this;
                        i = ((int) ((f - cKBeautySeekBar3.r) / cKBeautySeekBar3.h)) + cKBeautySeekBar3.a;
                    } else if (zLIZJ) {
                        CKBeautySeekBar cKBeautySeekBar4 = CKBeautySeekBar.this;
                        i = cKBeautySeekBar4.a + (cKBeautySeekBar4.c - ((int) ((f - cKBeautySeekBar4.r) / cKBeautySeekBar4.h)));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            CKBeautySeekBar cKBeautySeekBar5 = CKBeautySeekBar.this;
            if (cKBeautySeekBar5.j && ((i2 = cKBeautySeekBar5.a) != 0 || ((i3 = cKBeautySeekBar5.g) != i2 && i3 != cKBeautySeekBar5.b))) {
                int i4 = cKBeautySeekBar5.g;
                if (i >= i4 - 2 && i <= i4 + 2) {
                    i = i4;
                }
            }
            return Math.min(Math.max(cKBeautySeekBar5.a, i), CKBeautySeekBar.this.b);
        }
    }

    private final PercentCalculator getMPercentCalculator() {
        return (PercentCalculator) this.P.getValue();
    }

    public final void LIZIZ() {
        float fDip2Px;
        float f = this.f13631m;
        if (f > 0.0f) {
            fDip2Px = ((this.M - f) - this.p) - (this.q / 2.0f);
        } else {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fDip2Px = UIUtils.dip2Px(context, 32.0f);
        }
        this.N = fDip2Px;
        this.h = (this.L - (this.r * 2)) / this.c;
        this.K = true;
        invalidate();
    }

    public final void setLocationYOffset(float f) {
        this.f13630O = f;
    }

    public final void setNeedShowDefaultCircle(boolean z) {
        this.j = z;
    }

    public final void setNeedShowSuggestCircle(boolean z) {
        this.i = z;
    }

    public final void setSuggestPercent(int i) {
        this.f = i;
    }

    public final void setBarPadding(float f) {
        this.r = f;
        LIZIZ();
    }

    private final void setCurrentPercent(int i) {
        setPercent(i);
        invalidate();
        sendAccessibilityEvent(4);
    }

    private final void setTextAlpha(int i) {
        this.F = i;
        this.C.setAlpha(i);
        this.B.setAlpha(i);
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(event);
    }

    public final void setBarHeight(float f) {
        this.x.setStrokeWidth(f);
        this.y.setStrokeWidth(f);
    }

    public final void setDefaultCircleConfig(int i) {
        this.A.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setOnLevelChangeListener(InterfaceC1390690mBU onLevelChangeListener) {
        Intrinsics.checkNotNullParameter(onLevelChangeListener, "onLevelChangeListener");
        this.Q = new C1390660mBR(onLevelChangeListener);
    }

    public final void setSuggestCircleColor(int i) {
        this.D.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setTextSize(float f) {
        this.C.setTextSize(f);
        this.B.setTextSize(f);
    }

    public final void setPercent(int i) {
        if (this.e != i) {
            this.e = i;
            C1390660mBR c1390660mBR = this.Q;
            if (c1390660mBR != null) {
                c1390660mBR.LIZLLL(i, false);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        try {
            Field declaredField = View.class.getDeclaredField("mContentDescription");
            declaredField.setAccessible(true);
            declaredField.set(this, charSequence);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top5.v.im.ckb", "secon2des3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            super.setContentDescription(charSequence);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.top5.v.im.ckb", "secon2des3", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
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
        this.x.setColor(this.s);
        if (z) {
            Paint paint = this.x;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            paint.setShadowLayer(UIUtils.dip2Px(context, 1.0f), 0.0f, 0.0f, this.u);
        }
        this.y.setColor(this.f13632t);
        if (z) {
            Paint paint2 = this.y;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            paint2.setShadowLayer(UIUtils.dip2Px(context2, 1.0f), 0.0f, 0.0f, this.u);
        }
        this.z.setColor(this.v);
        if (z) {
            Paint paint3 = this.z;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            paint3.setShadowLayer(UIUtils.dip2Px(context3, 3.0f), 0.0f, 0.0f, this.u);
        }
        this.A.setColor(this.s);
        this.D.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        this.B.setColor(this.w);
        this.C.setColor(this.s);
        setTextAlpha(this.F);
        this.H = false;
        if (this.I == null) {
            this.I = getResources().getDrawable(com.ss.android.ugc.aweme.R.drawable.av_bg_beauty_seek);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.K) {
            return;
        }
        float fLIZ = getMPercentCalculator().LIZ(this.e);
        float fLIZ2 = getMPercentCalculator().LIZ(this.g);
        float fLIZ3 = getMPercentCalculator().LIZ(this.f);
        float fLIZ4 = getMPercentCalculator().LIZ(this.d);
        float f = this.r;
        float f2 = this.N;
        canvas.drawLine(f, f2, this.L - f, f2, this.y);
        float f3 = this.N;
        canvas.drawLine(fLIZ4, f3, fLIZ, f3, this.x);
        this.z.setAlpha(255);
        this.A.setAlpha(255);
        this.D.setAlpha(255);
        this.C.setAlpha(255);
        this.B.setAlpha(255);
        int i = this.a;
        int i2 = this.b;
        int i3 = this.g;
        if (i <= i3 && i3 <= i2) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.j && (i != 0 || (i3 != i && i3 != i2))) {
            float f4 = this.N;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            canvas.drawCircle(fLIZ2, f4, UIUtils.dip2Px(context, 2.0f), this.A);
        }
        int i4 = this.a;
        int i5 = this.b;
        int i6 = this.f;
        if (i4 <= i6 && i6 <= i5 && this.i) {
            float f5 = this.N;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            canvas.drawCircle(fLIZ3, f5, UIUtils.dip2Px(context2, 3.0f), this.D);
        }
        canvas.drawCircle(fLIZ, this.N, this.p, this.z);
        String strValueOf = String.valueOf(this.e);
        if (!TextUtils.isEmpty(this.n) && !TextUtils.isEmpty(strValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.n);
            sb.append(' ');
            sb.append(strValueOf);
            strValueOf = StringBuilderCache.release(sb);
        }
        this.E = strValueOf;
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        Paint paint = this.B;
        String str = this.E;
        paint.getTextBounds(str, 0, str.length(), this.G);
        int iWidth = this.G.width();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context3, 14.0f);
        int i7 = (int) fLIZ;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iDip2Px2 = (i7 - (iWidth / 2)) - ((int) UIUtils.dip2Px(context4, 1.0f));
        float f6 = (this.N - iDip2Px) - this.f13630O;
        if (!this.H && (drawable = this.I) != null) {
            int iMax = Math.max(iWidth, drawable.getIntrinsicWidth());
            int i8 = this.F;
            float f7 = i7 - (iMax / 2.0f);
            float f8 = this.N;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            float fDip2Px = f8 - UIUtils.dip2Px(context5, 57.0f);
            drawable.setAlpha(i8);
            drawable.setBounds(0, 0, iMax, drawable.getIntrinsicHeight());
            canvas.save();
            canvas.translate(f7, fDip2Px);
            drawable.draw(canvas);
            canvas.restore();
        }
        paint.setFakeBoldText(true);
        canvas.drawText(this.E, iDip2Px2, f6, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.top.view.impl.CKBeautySeekBar.onTouchEvent(android.view.MotionEvent):boolean");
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
        if (this.L > 0 && this.M > 0) {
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
        C1390660mBR c1390660mBR = this.Q;
        if (c1390660mBR != null) {
            c1390660mBR.LIZJ();
        }
        int iMax = Math.max(1, Math.round((this.b - this.a) / 20));
        if (i == 8192) {
            iMax = -iMax;
        }
        setCurrentPercent(this.e + iMax);
        C1390660mBR c1390660mBR2 = this.Q;
        if (c1390660mBR2 != null) {
            c1390660mBR2.LIZ(this.e);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKBeautySeekBar(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        this.j = true;
        this.r = UIUtils.dip2Px(context, 40.0f);
        Paint paint = new Paint();
        this.x = paint;
        Paint paint2 = new Paint();
        this.y = paint2;
        Paint paint3 = new Paint();
        this.z = paint3;
        Paint paint4 = new Paint();
        this.A = paint4;
        Paint paint5 = new Paint();
        this.B = paint5;
        Paint paint6 = new Paint();
        this.C = paint6;
        Paint paint7 = new Paint();
        this.D = paint7;
        this.E = "";
        this.G = new Rect();
        this.f13629J = true;
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1169));
        if (attributeSet == null) {
            i = 26;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f0401da, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401db, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401dc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401dd, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401de, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401df, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e5});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(9);
            this.n = string != null ? string : "";
            typedArrayObtainStyledAttributes.getColor(10, ViewCompat.MEASURED_STATE_MASK);
            this.o = typedArrayObtainStyledAttributes.getDimension(11, UIUtils.dip2Px(context, 14.0f));
            this.r = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 40.0f));
            this.p = typedArrayObtainStyledAttributes.getDimension(7, UIUtils.dip2Px(context, 9.0f));
            this.q = typedArrayObtainStyledAttributes.getDimension(4, UIUtils.dip2Px(context, 4.0f));
            this.f13631m = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 1.0f);
            this.w = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            this.s = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            this.f13632t = typedArrayObtainStyledAttributes.getColor(6, 1040187391);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(2, true);
            typedArrayObtainStyledAttributes.recycle();
            setLayerType(1, null);
            this.u = 637534208;
            this.v = R.color.white;
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeWidth(this.q);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setAntiAlias(true);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setStrokeWidth(this.q);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setAntiAlias(true);
            paint3.setStyle(Paint.Style.FILL);
            paint3.setAntiAlias(true);
            paint4.setStyle(Paint.Style.FILL);
            paint4.setAntiAlias(true);
            paint7.setStyle(Paint.Style.FILL);
            paint7.setAntiAlias(true);
            paint5.setTextSize(this.o);
            paint5.setAntiAlias(true);
            paint6.setTextSize(this.o);
            paint6.setAntiAlias(true);
            LIZJ(z);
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
        if (this.M != getMeasuredHeight() || this.L != getMeasuredWidth()) {
            this.L = getMeasuredWidth();
            this.M = getMeasuredHeight();
            LIZIZ();
        }
    }
}
