package com.ss.android.ugc.aweme.tools.infini.beauty.view;

import X.C1390680mBT;
import X.C706770RhA;
import X.InterfaceC1390710mBW;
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
public final class CustomSeekBarView extends View {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f13190O = 0;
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
    public int f13191J;
    public int K;
    public int L;
    public final Lazy M;
    public C1390680mBT N;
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
    public float f13192m;
    public float n;
    public float o;
    public float p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13193t;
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
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(CustomSeekBarView.this, 833));
        }

        public final float LIZ(int i) {
            float f;
            float f2;
            int iMin = Math.min(CustomSeekBarView.this.b, Math.max(CustomSeekBarView.this.a, i));
            boolean zLIZJ = LIZJ();
            if (!zLIZJ) {
                CustomSeekBarView customSeekBarView = CustomSeekBarView.this;
                f = (iMin - customSeekBarView.a) * customSeekBarView.h;
                f2 = customSeekBarView.p;
            } else if (zLIZJ) {
                CustomSeekBarView customSeekBarView2 = CustomSeekBarView.this;
                f = ((customSeekBarView2.c - iMin) + customSeekBarView2.a) * customSeekBarView2.h;
                f2 = customSeekBarView2.p;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return f + f2;
        }

        public final int LIZIZ(float f) {
            int i;
            CustomSeekBarView customSeekBarView = CustomSeekBarView.this;
            float f2 = customSeekBarView.p;
            Context context = customSeekBarView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (f < f2 - UIUtils.dip2Px(context, 10.0f)) {
                if (LIZJ()) {
                    i = CustomSeekBarView.this.b;
                } else {
                    i = CustomSeekBarView.this.a;
                }
            } else {
                float fLJIIIZ = C706770RhA.LJIIIZ(CustomSeekBarView.this.getContext().getApplicationContext());
                CustomSeekBarView customSeekBarView2 = CustomSeekBarView.this;
                float f3 = customSeekBarView2.p;
                Context context2 = customSeekBarView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (f > fLJIIIZ - (f3 - UIUtils.dip2Px(context2, 10.0f))) {
                    if (LIZJ()) {
                        i = CustomSeekBarView.this.a;
                    } else {
                        i = CustomSeekBarView.this.b;
                    }
                } else {
                    boolean zLIZJ = LIZJ();
                    if (!zLIZJ) {
                        CustomSeekBarView customSeekBarView3 = CustomSeekBarView.this;
                        i = ((int) ((f - customSeekBarView3.p) / customSeekBarView3.h)) + customSeekBarView3.a;
                    } else if (zLIZJ) {
                        CustomSeekBarView customSeekBarView4 = CustomSeekBarView.this;
                        i = customSeekBarView4.a + (customSeekBarView4.c - ((int) ((f - customSeekBarView4.p) / customSeekBarView4.h)));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            CustomSeekBarView.this.getClass();
            return Math.min(Math.max(CustomSeekBarView.this.a, i), CustomSeekBarView.this.b);
        }
    }

    private final PercentCalculator getMPercentCalculator() {
        return (PercentCalculator) this.M.getValue();
    }

    public final void LIZIZ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.L = (int) UIUtils.dip2Px(context, 32.0f);
        this.h = (this.f13191J - (this.p * 2)) / this.c;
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

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(event);
    }

    public final void setBarHeight(float f) {
        this.v.setStrokeWidth(f);
        this.w.setStrokeWidth(f);
    }

    public final void setDefaultCircleConfig(int i) {
        this.y.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setOnLevelChangeListener(InterfaceC1390710mBW onLevelChangeListener) {
        Intrinsics.checkNotNullParameter(onLevelChangeListener, "onLevelChangeListener");
        this.N = new C1390680mBT(onLevelChangeListener);
    }

    public final void setSuggestCircleColor(int i) {
        this.B.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setTextSize(float f) {
        this.A.setTextSize(f);
        this.z.setTextSize(f);
    }

    public final void setPercent(int i) {
        if (this.e != i) {
            this.e = i;
            C1390680mBT c1390680mBT = this.N;
            if (c1390680mBT != null) {
                c1390680mBT.LIZLLL(i);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = View.class.getDeclaredField("mContentDescription");
            declaredField.setAccessible(true);
            declaredField.set(this, charSequence);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bea.v.cus27", "secon2des3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            super.setContentDescription(charSequence);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.bea.v.cus27", "secon2des3", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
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
        this.x.setColor(this.f13193t);
        if (z) {
            Paint paint3 = this.x;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            paint3.setShadowLayer(UIUtils.dip2Px(context3, 3.0f), 0.0f, 0.0f, this.s);
        }
        this.y.setColor(this.q);
        this.B.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        this.z.setColor(this.u);
        this.A.setColor(this.q);
        setTextAlpha(this.D);
        this.F = false;
        if (this.G == null) {
            this.G = getResources().getDrawable(com.ss.android.ugc.aweme.R.drawable.av_bg_beauty_seek);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.I) {
            return;
        }
        float fLIZ = getMPercentCalculator().LIZ(this.e);
        getMPercentCalculator().LIZ(this.g);
        float fLIZ2 = getMPercentCalculator().LIZ(this.f);
        float fLIZ3 = getMPercentCalculator().LIZ(this.d);
        float f = this.p;
        int i = this.L;
        canvas.drawLine(f, i, this.f13191J - f, i, this.w);
        int i2 = this.L;
        canvas.drawLine(fLIZ3, i2, fLIZ, i2, this.v);
        this.x.setAlpha(255);
        this.y.setAlpha(255);
        this.B.setAlpha(255);
        this.A.setAlpha(255);
        this.z.setAlpha(255);
        int i3 = this.a;
        int i4 = this.b;
        boolean z = true;
        int i5 = this.f;
        if (i3 > i5 || i5 > i4) {
            z = false;
        }
        if (z && this.i) {
            float f2 = this.L;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            canvas.drawCircle(fLIZ2, f2, UIUtils.dip2Px(context, 3.0f), this.B);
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
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context2, 15.0f);
        int i6 = (int) fLIZ;
        int i7 = i6 - (iWidth / 2);
        int i8 = this.L - iDip2Px;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iDip2Px2 = i8 - ((int) UIUtils.dip2Px(context3, 4.0f));
        if (!this.F && (drawable = this.G) != null) {
            int iMax = Math.max(iWidth, drawable.getIntrinsicWidth());
            int i9 = this.D;
            float f3 = i6 - (iMax / 2.0f);
            float f4 = this.L;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            float fDip2Px = f4 - UIUtils.dip2Px(context4, 57.0f);
            drawable.setAlpha(i9);
            drawable.setBounds(0, 0, iMax, drawable.getIntrinsicHeight());
            canvas.save();
            canvas.translate(f3, fDip2Px);
            drawable.draw(canvas);
            canvas.restore();
        }
        canvas.drawText(this.C, i7, iDip2Px2, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.view.CustomSeekBarView.onTouchEvent(android.view.MotionEvent):boolean");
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
        if (this.f13191J > 0 && this.K > 0) {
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
        C1390680mBT c1390680mBT = this.N;
        if (c1390680mBT != null) {
            c1390680mBT.LIZJ();
        }
        int iMax = Math.max(1, Math.round((this.b - this.a) / 20));
        if (i == 8192) {
            iMax = -iMax;
        }
        setCurrentPercent(this.e + iMax);
        C1390680mBT c1390680mBT2 = this.N;
        if (c1390680mBT2 != null) {
            c1390680mBT2.LIZ(this.e);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomSeekBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 834));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f0401da, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401db, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401dc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401dd, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401de, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401df, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401e5});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(9);
            this.l = string != null ? string : "";
            typedArrayObtainStyledAttributes.getColor(10, ViewCompat.MEASURED_STATE_MASK);
            this.f13192m = typedArrayObtainStyledAttributes.getDimension(11, UIUtils.dip2Px(context, 14.0f));
            this.p = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 40.0f));
            this.n = typedArrayObtainStyledAttributes.getDimension(7, UIUtils.dip2Px(context, 9.0f));
            this.o = typedArrayObtainStyledAttributes.getDimension(4, UIUtils.dip2Px(context, 4.0f));
            typedArrayObtainStyledAttributes.getFloat(8, 1.0f);
            this.u = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            typedArrayObtainStyledAttributes.recycle();
            setLayerType(1, null);
            this.q = R.color.white;
            this.r = 1040187391;
            this.s = 637534208;
            this.f13193t = R.color.white;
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
            paint5.setTextSize(this.f13192m);
            paint5.setAntiAlias(true);
            paint6.setTextSize(this.f13192m);
            paint6.setAntiAlias(true);
            LIZJ(true);
            setImportantForAccessibility(1);
            setFocusable(true);
            setFocusableInTouchMode(true);
            setClickable(true);
            if (Build.VERSION.SDK_INT >= 26) {
                setFocusedByDefault(true);
            }
        }
        setImportantForAccessibility(1);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setClickable(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setFocusedByDefault(true);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.K != getMeasuredHeight() || this.f13191J != getMeasuredWidth()) {
            this.f13191J = getMeasuredWidth();
            this.K = getMeasuredHeight();
            LIZIZ();
        }
    }
}
