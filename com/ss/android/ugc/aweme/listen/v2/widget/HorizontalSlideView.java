package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import X.C20202213uT;
import X.InterfaceC2235051CTc;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS34S0100001_47;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class HorizontalSlideView extends View {
    public Function1<? super Float, ? extends CharSequence> A;
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10999m;
    public final float n;
    public final SparseArray<Pair<Float, Float>> o;
    public final Paint p;
    public final Paint q;
    public C20202213uT r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f11000t;
    public float u;
    public boolean v;
    public boolean w;
    public Lambda x;
    public InterfaceC2235051CTc y;
    public final Lazy z;

    public final C20202213uT getConfig() {
        return this.r;
    }

    public final float getCurrentScale() {
        return this.s;
    }

    public final InterfaceC2235051CTc getMSlideListener() {
        return this.y;
    }

    public final float getScale() {
        return this.s;
    }

    public final Function1<Float, CharSequence> getStateDescriptionProvider() {
        return this.A;
    }

    private final int getAccessibilityActionSetProgress() {
        return ((Number) this.z.getValue()).intValue();
    }

    private final int getMSlideHeight() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final int getMSliderPadding() {
        return ((Number) this.g.getValue()).intValue();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    private final int getRailColor() {
        if (TiktokSkinHelper.isNightMode()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823");
    }

    private final ViewGroup getScrollableParent() {
        View view = this;
        do {
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                return null;
            }
            if ((view instanceof ListView) || (view instanceof ScrollView)) {
                break;
            }
        } while (!(view instanceof ViewPager));
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) view;
    }

    public final void setCurrentScale(float f) {
        this.s = f;
    }

    public final void setMSlideListener(InterfaceC2235051CTc interfaceC2235051CTc) {
        this.y = interfaceC2235051CTc;
    }

    public final void setStateDescriptionProvider(Function1<? super Float, ? extends CharSequence> function1) {
        this.A = function1;
    }

    public final void setConfig(C20202213uT c20202213uT) {
        Intrinsics.checkNotNullParameter(c20202213uT, "<set-?>");
        this.r = c20202213uT;
    }

    public final void setOnSlideListener(InterfaceC2235051CTc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.y = listener;
    }

    public final void setSliderX(float f) {
        LIZ(f, false, false);
    }

    public final void setScaleByAccessibility(float f) {
        setScale(f);
        InterfaceC2235051CTc interfaceC2235051CTc = this.y;
        if (interfaceC2235051CTc != null) {
            interfaceC2235051CTc.LIZIZ();
            interfaceC2235051CTc.LIZLLL(f);
            interfaceC2235051CTc.LIZJ(f);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null) {
            C20202213uT c20202213uT = this.r;
            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, c20202213uT.LIZ, c20202213uT.LIZIZ, this.s));
            if (this.s > this.r.LIZ) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (this.s < this.r.LIZIZ) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
            if (Build.VERSION.SDK_INT > 23) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
            }
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        }
    }

    public final void setScale(float f) {
        CharSequence charSequenceValueOf;
        float fMin = Math.min(f, this.r.LIZIZ);
        this.s = f;
        C20202213uT c20202213uT = this.r;
        this.f11000t = this.d + (((fMin - c20202213uT.LIZ) / c20202213uT.LIZLLL) * this.e);
        invalidate();
        Function1<? super Float, ? extends CharSequence> function1 = this.A;
        if (function1 == null || (charSequenceValueOf = function1.invoke(Float.valueOf(this.s))) == null) {
            charSequenceValueOf = String.valueOf((int) this.s);
        }
        setContentDescription(charSequenceValueOf);
        if (Build.VERSION.SDK_INT > 29) {
            setStateDescription(charSequenceValueOf);
        } else {
            announceForAccessibility(getContentDescription());
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        float f = 2;
        canvas.translate(0.0f, this.b / f);
        this.p.setColor(this.i);
        float f2 = this.b;
        float f3 = f2 / f;
        canvas.drawRoundRect(0.0f, (-f2) / f, this.a, f3, f3, f3, this.p);
        this.p.setColor(this.k);
        int i = this.f;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                C20202213uT c20202213uT = this.r;
                float f4 = i2;
                float f5 = c20202213uT.LIZ + (c20202213uT.LIZLLL * f4);
                if (c20202213uT.LJ.contains(Float.valueOf(f5))) {
                    float f6 = this.d + (f4 * this.e);
                    String strInvoke = this.r.LJI.invoke(Float.valueOf(f5));
                    canvas.drawText(strInvoke, f6, this.n, this.p);
                    float fMeasureText = this.p.measureText(strInvoke) / f;
                    this.o.put(i2, new Pair<>(Float.valueOf(f6 - fMeasureText), Float.valueOf(f6 + fMeasureText)));
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        canvas.restore();
        canvas.save();
        canvas.translate(0.0f, this.b / f);
        this.q.setShadowLayer(20.0f, 0.0f, 0.0f, 218103808);
        this.q.setColor(this.j);
        canvas.drawCircle(this.f11000t, 0.0f, this.c, this.q);
        this.q.clearShadowLayer();
        this.q.setColor(this.l);
        this.q.setFakeBoldText(true);
        canvas.drawText(this.r.LJI.invoke(Float.valueOf(this.s)), this.f11000t, this.n, this.q);
        canvas.restore();
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(false);
                            }
                            this.x = null;
                        }
                    } else if (Math.abs(motionEvent.getX() - this.u) >= 8.0f) {
                        if (this.v) {
                            if (!this.w) {
                                this.w = true;
                                InterfaceC2235051CTc interfaceC2235051CTc = this.y;
                                if (interfaceC2235051CTc != null) {
                                    interfaceC2235051CTc.LIZIZ();
                                }
                            }
                            float x = motionEvent.getX();
                            float x2 = this.d;
                            if (x >= x2) {
                                float x3 = motionEvent.getX();
                                x2 = this.a - this.d;
                                if (x3 <= x2) {
                                    x2 = motionEvent.getX();
                                }
                            }
                            LIZ(x2, this.r.LJFF, true);
                            this.x = new ALambdaS34S0100001_47(this, x2, 1);
                        } else {
                            this.x = null;
                        }
                    }
                } else {
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(false);
                    }
                    ?? r0 = this.x;
                    if (r0 != 0) {
                        r0.invoke();
                    }
                }
            } else {
                ViewParent parent3 = getParent();
                if (parent3 != null) {
                    parent3.requestDisallowInterceptTouchEvent(true);
                }
                float x4 = motionEvent.getX();
                float x5 = this.d;
                if (x4 >= x5) {
                    float x6 = motionEvent.getX();
                    x5 = this.a - this.d;
                    if (x6 <= x5) {
                        x5 = motionEvent.getX();
                    }
                }
                this.u = x5;
                float f = this.f11000t;
                float f2 = this.c;
                if (x5 >= f - f2 && x5 <= f + f2) {
                    z = true;
                }
                this.v = z;
                if (!z) {
                    this.x = new ALambdaS34S0100001_47(this, x5, 0);
                }
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.HorizontalSlideView", "com_ss_android_ugc_aweme_listen_v2_widget_HorizontalSlideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalSlideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && layoutParams.height == -2) {
            setMeasuredDimension(i, getMSlideHeight());
        }
    }

    public final void LIZIZ(float f, final boolean z) {
        int iKeyAt;
        if (!z) {
            int size = this.o.size();
            for (int i = 0; i < size; i++) {
                iKeyAt = this.o.keyAt(i);
                Pair<Float, Float> pairValueAt = this.o.valueAt(i);
                if (f >= pairValueAt.getFirst().floatValue() && f <= pairValueAt.getSecond().floatValue()) {
                    break;
                }
            }
            float f2 = f - this.d;
            float f3 = this.e;
            iKeyAt = (int) ((f2 + (f3 / 2)) / f3);
        } else {
            float f22 = f - this.d;
            float f32 = this.e;
            iKeyAt = (int) ((f22 + (f32 / 2)) / f32);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "sliderX", this.f11000t, this.d + (iKeyAt * this.e)).setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter(z) { // from class: X.1CTb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC2235051CTc mSlideListener = this.a.getMSlideListener();
                if (mSlideListener != null) {
                    mSlideListener.LIZJ(this.a.getCurrentScale());
                }
            }
        });
        duration.start();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (i == getAccessibilityActionSetProgress()) {
            if (bundle != null && Build.VERSION.SDK_INT > 23 && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                setScaleByAccessibility(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"));
                return true;
            }
        } else if (i == 4096 || i == 8192) {
            C20202213uT c20202213uT = this.r;
            float fMax = Math.max((c20202213uT.LIZIZ - c20202213uT.LIZ) / 20, c20202213uT.LIZLLL);
            if (i == 8192) {
                fMax = -fMax;
            }
            C20202213uT c20202213uT2 = this.r;
            setScaleByAccessibility(Math.min(c20202213uT2.LIZIZ, Math.max(c20202213uT2.LIZ, this.s + fMax)));
            return true;
        }
        return false;
    }

    public final void LIZ(float f, boolean z, boolean z2) {
        this.f11000t = f;
        float f2 = f - this.d;
        float f3 = this.e;
        C20202213uT c20202213uT = this.r;
        float f4 = c20202213uT.LIZ + (((int) ((f2 + (f3 / 2)) / f3)) * c20202213uT.LIZLLL);
        if (this.s != f4) {
            this.s = f4;
            if (c20202213uT.LJ.contains(Float.valueOf(f4)) && z) {
                performHapticFeedback(3);
            }
            InterfaceC2235051CTc interfaceC2235051CTc = this.y;
            if (interfaceC2235051CTc != null) {
                interfaceC2235051CTc.LIZLLL(this.s);
            }
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalSlideView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 775));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 361));
        int railColor = getRailColor();
        this.i = railColor;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0611bb);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198);
        this.k = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary);
        int iLIZLLL = ListenAwemeCommonExtKt.LIZLLL(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070711));
        this.f10999m = iLIZLLL;
        this.o = new SparseArray<>();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        this.p = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextAlign(Paint.Align.CENTER);
        this.q = paint2;
        this.r = new C20202213uT(0);
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(227));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a9e, R.attr.__res_0x7f040bd9, R.attr.__res_0x7f040bda, R.attr.__res_0x7f040c60, R.attr.__res_0x7f040c61});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.i = typedArrayObtainStyledAttributes.getColor(0, railColor);
            this.k = typedArrayObtainStyledAttributes.getColor(1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            this.f10999m = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, iLIZLLL);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        paint.setTextSize(this.f10999m);
        paint2.setTextSize(this.f10999m);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.bottom;
        this.n = ((f - fontMetrics.top) / 2) - f;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a = i;
        float f = i2;
        this.b = f;
        float f2 = 2;
        this.d = f / f2;
        this.c = (f / f2) - getMSliderPadding();
        this.e = (this.a - (this.d * f2)) / (this.f - 1);
        setScale(this.s);
    }
}
