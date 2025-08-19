package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.C05O6;
import X.C0ME3;
import X.C0MFC;
import X.C1682640tmN;
import X.C1B63;
import X.C1BBG;
import X.C1BI1;
import X.C1BI3;
import X.C1BI4;
import X.C1BI5;
import X.C2277808pR;
import Y.ASListenerS32S0100000_46;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatSideBarPresenter;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.view.FloatWindowFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class FloatSideBarPresenter extends AbsFloatWindowPresenter {
    public final C0ME3 e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public Animator k;
    public C1BI1 l;

    /* renamed from: m, reason: collision with root package name */
    public final float f8836m;
    public final float n;
    public Animator o;
    public final C1BI5 p;
    public final C1BI4 q;
    public final C1BI3 r;

    public final RadiusLayout a0() {
        return (RadiusLayout) this.i.getValue();
    }

    public final RadiusLayout b0() {
        return (RadiusLayout) this.g.getValue();
    }

    public final float Z() {
        return (-getView().getRight()) + getView().getPaddingRight() + this.f8836m;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1BI1] */
    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
        final int scaledTouchSlop = ViewConfiguration.get(getView().getContext()).getScaledTouchSlop();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (C2RecFloatPlayerExp.LIZ().LIZJ()) {
            this.l = new C05O6() { // from class: X.1BI1
                public float LIZ = -1.0f;

                @Override // X.C05O6
                public final boolean LIZ(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    float height = (this.LIZIZ.a0().getHeight() - (this.LIZIZ.a0().getHeight() * this.LIZIZ.a0().getScaleY())) / 2;
                    float x = this.LIZIZ.getView().getX();
                    float x2 = this.LIZIZ.getView().getX() + this.LIZIZ.getView().getWidth();
                    float x3 = event.getX();
                    if (x <= x3 && x3 <= x2) {
                        float top = this.LIZIZ.getView().getTop() + height;
                        float bottom = this.LIZIZ.getView().getBottom() - height;
                        float y = event.getY();
                        if (top <= y && y <= bottom) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C05O6
                public final void LIZIZ(MotionEvent event) {
                    float f;
                    Intrinsics.checkNotNullParameter(event, "event");
                    View view = this.LIZIZ.getView();
                    int action = event.getAction();
                    if (action != 0) {
                        boolean z = true;
                        if (action != 1) {
                            if (action != 2) {
                                if (action != 3 && action != 4) {
                                    return;
                                }
                            } else {
                                float x = event.getX() - floatRef2.element;
                                float y = event.getY() - floatRef3.element;
                                if (!booleanRef.element && floatRef.element != 0.0f && Math.abs(x) > Math.abs(y) && Math.abs(event.getX() - floatRef.element) > scaledTouchSlop) {
                                    if (x > 0.0f && view.getTranslationX() >= 0.0f) {
                                        return;
                                    }
                                    booleanRef.element = true;
                                    this.LIZIZ.Y();
                                    ((ViewGroup) this.LIZIZ.f.getValue()).requestDisallowInterceptTouchEvent(true);
                                    FloatSideBarPresenter floatSideBarPresenter = this.LIZIZ;
                                    if (((View) floatSideBarPresenter.j.getValue()).getAlpha() != 0.0f) {
                                        ((View) floatSideBarPresenter.j.getValue()).animate().alpha(0.0f).setDuration(100L).start();
                                    }
                                }
                                if (!booleanRef.element) {
                                    return;
                                }
                                if (Math.abs(x) > Math.abs(y)) {
                                    float fCoerceIn = RangesKt___RangesKt.coerceIn((view.getTranslationX() + x) / this.LIZIZ.Z(), 0.0f, (this.LIZIZ.Z() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / this.LIZIZ.Z());
                                    this.LIZ = fCoerceIn;
                                    this.LIZIZ.setWindowCollapseProgress(fCoerceIn);
                                }
                                floatRef2.element = event.getX();
                                floatRef3.element = event.getY();
                                return;
                            }
                        }
                        if (this.LIZ != -1.0f) {
                            C2206681BHz value = this.LIZIZ.U().g.getValue();
                            if (value == null) {
                                value = new C2206681BHz(0);
                            }
                            float f2 = this.LIZ;
                            boolean z2 = value.LIZ;
                            if (z2) {
                                f = 0.67f;
                            } else {
                                f = 0.33f;
                            }
                            if (f2 <= f) {
                                z = false;
                                if (z2) {
                                    value.LIZIZ = false;
                                }
                            }
                            value.LIZ = z;
                            this.LIZIZ.U().g.setValue(value);
                        }
                        booleanRef.element = false;
                        floatRef.element = 0.0f;
                        this.LIZ = -1.0f;
                        ((ViewGroup) this.LIZIZ.f.getValue()).requestDisallowInterceptTouchEvent(false);
                        return;
                    }
                    floatRef.element = event.getX();
                    floatRef2.element = event.getX();
                    floatRef3.element = event.getY();
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Animator animator = this.k;
        if (animator != null) {
            animator.cancel();
        }
        ((FloatWindowFrameLayout) this.f.getValue()).setDragListener(null);
        U().g.setValue(null);
        Y();
        setWindowCollapseProgress(0.0f);
    }

    public final void Y() {
        Animator animator = this.o;
        if (animator != null) {
            animator.cancel();
        }
        this.o = null;
        TimonTransmit.android_view_View_removeCallbacks(b0(), this.q);
        TimonTransmit.android_view_View_removeCallbacks(b0(), this.p);
        b0().setBackgroundColor(-12630968);
        ((ImageView) this.h.getValue()).getDrawable().setAlpha(255);
        ((View) this.h.getValue()).invalidate();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void W() {
        C1B63 c1b63;
        super.W();
        U().g.observe(getQContext().lifecycleOwner(), new C2277808pR(new ALambdaS268S0300000_46(this, (FloatSideBarPresenter) new Ref.BooleanRef(), (Ref.BooleanRef) new Ref.ObjectRef(), (Ref.ObjectRef<C0MFC>) 3)));
        if (C2RecFloatPlayerExp.LIZ().LIZLLL()) {
            U().b.observe(getQContext().lifecycleOwner(), new C2277808pR(new ALambdaS930S0100000_46(this, 131)));
        }
        if (C2RecFloatPlayerExp.LIZ().LIZIZ()) {
            C0ME3 c0me3 = this.e;
            c0me3.WE0(Reflection.getOrCreateKotlinClass(C1BBG.class), c0me3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 132));
        }
        if (C2RecFloatPlayerExp.LIZ().LJ() && (c1b63 = this.e.getViewContext().LIZ) != null) {
            c1b63.addOnScrollListener(new ASListenerS32S0100000_46(this, 5));
        }
        U().h.observe(getQContext().lifecycleOwner(), new C2277808pR(new ALambdaS930S0100000_46(this, 133)));
    }

    private final void setInActiveAlpha(float f) {
        int i = (int) (255 * f);
        b0().getBackground().setAlpha(i);
        b0().invalidate();
        ((ImageView) this.h.getValue()).getDrawable().setAlpha(i);
        ((View) this.h.getValue()).invalidate();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void X(C1682640tmN awemeInfo) {
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        ((FloatWindowFrameLayout) this.f.getValue()).setDragListener(this.l);
        if (C2RecFloatPlayerExp.LIZ().LIZLLL() && awemeInfo.LIZIZ) {
            TimonTransmit.android_view_View_postDelayed(b0(), this.q, C2RecFloatPlayerExp.LIZ().LJI());
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.1BI5] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.1BI4] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.1BI3] */
    public FloatSideBarPresenter(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        this.e = archContext;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 150));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 266));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 149));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 265));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 148));
        this.f8836m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.n = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.p = new Runnable() { // from class: X.1BI5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b0().setBackgroundColor(-11711155);
                Animator animator = this.a.o;
                if (animator != null) {
                    animator.cancel();
                }
                FloatSideBarPresenter floatSideBarPresenter = this.a;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatSideBarPresenter, "inActiveAlpha", 1.0f, 0.6f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.start();
                floatSideBarPresenter.o = objectAnimatorOfFloat;
            }
        };
        this.q = new Runnable() { // from class: X.1BI4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2206681BHz value = this.a.U().g.getValue();
                if (value == null) {
                    value = new C2206681BHz(0);
                }
                FloatSideBarPresenter floatSideBarPresenter = this.a;
                if (floatSideBarPresenter.a != null && !value.LIZ && value.LIZIZ) {
                    value.LIZ = true;
                    floatSideBarPresenter.U().g.setValue(value);
                }
            }
        };
        this.r = new Runnable() { // from class: X.1BI3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FloatSideBarPresenter floatSideBarPresenter = this.a;
                if (floatSideBarPresenter.a == null) {
                    return;
                }
                floatSideBarPresenter.setWindowCollapseProgress(1.0f);
                C2206681BHz value = this.a.U().g.getValue();
                if (value == null) {
                    value = new C2206681BHz(0);
                }
                value.LIZ = true;
                this.a.U().g.setValue(value);
            }
        };
    }

    public final void setWindowCollapseProgress(float f) {
        if (b0().getHeight() <= 0) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setWindowCollapseProgress: ");
        sb.append(f);
        log.d("FloatSideBarPresenter", StringBuilderCache.release(sb));
        getView().setTranslationX(Z() * f);
        float height = 1.0f - ((1.0f - (this.n / b0().getHeight())) * f);
        a0().setScaleY(height);
        a0().setAlpha(1 - f);
        b0().setScaleY(height);
        b0().setAlpha(f);
        ((View) this.h.getValue()).setAlpha(f);
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
        float f2 = fRoundToInt / height;
        a0().LJII(fRoundToInt, f2);
        b0().LJII(fRoundToInt, f2);
    }
}
