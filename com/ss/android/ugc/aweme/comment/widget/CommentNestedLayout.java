package com.ss.android.ugc.aweme.comment.widget;

import X.C08HC;
import X.C0G0D;
import X.C1046610dEW;
import X.C1053070dOw;
import X.C1056400dUJ;
import X.C1059100dYf;
import X.C1059110dYg;
import X.C1059150dYk;
import X.C1059190dYo;
import X.C1059450dZE;
import X.C1064340dh7;
import X.C1064360dh9;
import X.C1068910doU;
import X.C14HE;
import X.C21588519Ua;
import X.C21588619Ub;
import X.C21588719Uc;
import X.C21589719Um;
import X.C2396821IlR;
import X.C961990b22;
import X.InterfaceC1038730d1o;
import X.InterfaceC1048380dHN;
import X.InterfaceC1057480dW3;
import X.InterfaceC1057540dW9;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1059160dYl;
import X.InterfaceC1059170dYm;
import X.InterfaceC1059200dYp;
import X.InterfaceC1324000kRv;
import X.InterfaceC2209508eQ;
import X.InterfaceC851430XLm;
import X.InterpolatorC836940Wld;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmersePauseWrapper;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentNestedLayout extends LinearLayout implements NestedScrollingParent, InterfaceC1059200dYp, InterfaceC851430XLm {
    public static final C1059190dYo C1;
    public static final /* synthetic */ KProperty<Object>[] x1;
    public static final Pools.SynchronizedPool<Rect> y1;
    public InterfaceC1059160dYl A;
    public boolean B;
    public int C;
    public boolean D;
    public OnShowHeightChangeListener E;
    public InterfaceC2209508eQ F;
    public InterfaceC1058130dX6 G;
    public InterfaceC1058140dX7 H;
    public boolean H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public ImmersePauseWrapper f9024J;
    public ImmerseFullWrapper K;
    public boolean L;
    public boolean L0;
    public InterfaceC1059170dYm M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final C21588719Uc f9025O;
    public final C1059450dZE P;
    public boolean P0;
    public final Lazy Q;
    public View R;
    public InterfaceC1324000kRv S;
    public boolean T;
    public RecyclerView U;
    public boolean V;
    public Function2<? super Boolean, ? super String, Unit> V0;
    public boolean W;
    public final Lazy a;
    public final Lazy b;
    public Function1<? super Integer, Unit> b1;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public Function2<? super Integer, ? super String, Integer> g1;
    public final Lazy h;
    public boolean i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f9026m;
    public float n;
    public float o;
    public float p;
    public Function1<? super MotionEvent, Boolean> p1;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public final float f9027t;
    public final float u;
    public final C1059110dYg u1;
    public boolean v;
    public final C1059100dYf v1;
    public ObjectAnimator w;
    public InterfaceC1057540dW9 x;
    public InterfaceC1057480dW3 y;
    public Boolean z;

    @Override // X.InterfaceC851430XLm
    public final void LIZIZ() {
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public final String getAid() {
        return this.I;
    }

    public final boolean getCurAwemeIsPreload() {
        return this.L;
    }

    public final Function2<Integer, String, Integer> getDismissAnimateStateChange() {
        return this.g1;
    }

    public final int getHeaderHeight() {
        return this.C;
    }

    public final ImmerseFullWrapper getMImmerseFullWrapper() {
        return this.K;
    }

    public final ImmersePauseWrapper getMImmersePauseWrapper() {
        return this.f9024J;
    }

    public final InterfaceC2209508eQ getOnCommentTransYStartListener() {
        return this.F;
    }

    public final Function1<MotionEvent, Boolean> getOnDispatchTouchCallback() {
        return this.p1;
    }

    public final InterfaceC1058130dX6 getOnPanelHeightChangeListener() {
        return this.G;
    }

    public final InterfaceC1058140dX7 getOnPanelTransYStartListener() {
        return this.H;
    }

    public final OnShowHeightChangeListener getOnShowHeightChangeListener() {
        return this.E;
    }

    public final InterfaceC1324000kRv getScrollableContainer() {
        return this.S;
    }

    public final Function1<Integer, Unit> getShowAnimateStateChange() {
        return this.b1;
    }

    private final Interpolator getInterpolator() {
        return getMHorizontalInterpolator();
    }

    private final C961990b22 getFullScreenTouchParams() {
        return (C961990b22) this.h.getValue();
    }

    private final InterpolatorC836940Wld getMBezierAnimInterpolator() {
        return (InterpolatorC836940Wld) this.g.getValue();
    }

    private final AccelerateDecelerateInterpolator getMHorizontalInterpolator() {
        return (AccelerateDecelerateInterpolator) this.f.getValue();
    }

    private final float getMMaximumVelocity() {
        return ((Number) this.d.getValue()).floatValue();
    }

    private final float getMMinimumVelocity() {
        return ((Number) this.c.getValue()).floatValue();
    }

    private final View getMPlaceholder() {
        return (View) this.Q.getValue();
    }

    private final int getMTouchSlop() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final VelocityTracker getMVelocityTracker() {
        return (VelocityTracker) this.e.getValue();
    }

    public final boolean LJIIJ() {
        if (getOrientation() == 0) {
            return true;
        }
        return false;
    }

    public final void LJIIZILJ() {
        this.v = false;
        setMTouchScrollingChild(false);
        this.T = false;
        this.p = 0.0f;
        this.B = false;
    }

    public final View getCommentContainer() {
        if (this.R == null) {
            this.R = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ixf);
        }
        return this.R;
    }

    public final ViewConfiguration getMViewConfiguration() {
        return (ViewConfiguration) this.a.getValue();
    }

    public final View getPlaceHolderView() {
        View mPlaceholder = getMPlaceholder();
        Intrinsics.checkNotNullExpressionValue(mPlaceholder, "<get-mPlaceholder>(...)");
        return mPlaceholder;
    }

    private final boolean getMTouchScrollingChild() {
        return getValue(this, x1[0]).booleanValue();
    }

    private final View getRecyclerView() {
        if (this.U == null) {
            this.U = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rou);
        }
        return this.U;
    }

    public final boolean LJIIIZ() {
        if (this.W || this.H0 || (this.L0 && LJIILL())) {
            return true;
        }
        return false;
    }

    public final View getMScrollingChild() {
        InterfaceC1324000kRv interfaceC1324000kRv = this.S;
        View viewLJJI = null;
        if (interfaceC1324000kRv != null) {
            viewLJJI = interfaceC1324000kRv.LJJI();
        }
        if (!(viewLJJI instanceof View) || viewLJJI == null) {
            return getRecyclerView();
        }
        return viewLJJI;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0dYo] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CommentNestedLayout.class, "mTouchScrollingChild", "getMTouchScrollingChild()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        x1 = new KProperty[]{mutablePropertyReference1Impl};
        y1 = new Pools.SynchronizedPool<>(12);
        C1 = new Object() { // from class: X.0dYo
        };
    }

    public final boolean LJIILL() {
        if (!this.H0) {
            if (!this.W) {
                if (LJIIJ()) {
                    if (getTranslationX() >= this.s) {
                        return false;
                    }
                } else if (getTranslationY() >= this.r) {
                    return false;
                }
                C1068910doU c1068910doU = C1068910doU.LIZIZ;
                if (!c1068910doU.LJFF(getContext()) || c1068910doU.LJIIJ(getContext().hashCode())) {
                    if (!C2396821IlR.LIZIZ.LIZLLL() && getVisibility() != 0) {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void LJIJ() {
        if (GeneralVideoScalingSettings.LIZ()) {
            C21589719Um c21589719Um = new C21589719Um(getTranslationY(), this.r, this.C, PanelType.COMMENT, true);
            InterfaceC1058140dX7 interfaceC1058140dX7 = this.H;
            if (interfaceC1058140dX7 != null) {
                interfaceC1058140dX7.LIZ(c21589719Um);
            }
            C21588719Uc c21588719Uc = this.f9025O;
            float f = this.r;
            c21588719Uc.LIZ = f;
            c21588719Uc.LIZIZ = f;
            InterfaceC1058130dX6 interfaceC1058130dX6 = this.G;
            if (interfaceC1058130dX6 != null) {
                interfaceC1058130dX6.LIZ(C21588619Ub.LIZ(c21588719Uc));
            }
            C21588719Uc c21588719Uc2 = this.f9025O;
            c21588719Uc2.LIZ = 0.0f;
            InterfaceC1058130dX6 interfaceC1058130dX62 = this.G;
            if (interfaceC1058130dX62 != null) {
                interfaceC1058130dX62.LIZ(C21588619Ub.LIZ(c21588719Uc2));
                return;
            }
            return;
        }
        InterfaceC2209508eQ interfaceC2209508eQ = this.F;
        if (interfaceC2209508eQ != null) {
            interfaceC2209508eQ.LIZIZ(getTranslationY(), this.r, this.C);
        }
        OnShowHeightChangeListener onShowHeightChangeListener = this.E;
        if (onShowHeightChangeListener != null) {
            float f2 = this.r;
            onShowHeightChangeListener.onShowHeightChange(f2, f2);
        }
        OnShowHeightChangeListener onShowHeightChangeListener2 = this.E;
        if (onShowHeightChangeListener2 == null) {
            return;
        }
        onShowHeightChangeListener2.onShowHeightChange(0.0f, this.r);
    }

    public final void setAid(String str) {
        this.I = str;
    }

    public final void setCommentContainer(View view) {
        this.R = view;
    }

    public final void setCurAwemeIsPreload(boolean z) {
        this.L = z;
    }

    public final void setDismissAnimateStateChange(Function2<? super Integer, ? super String, Integer> function2) {
        this.g1 = function2;
    }

    public final void setFullPanelAnimating(boolean z) {
        this.L0 = z;
    }

    public final void setHeaderHeight(int i) {
        this.C = i;
    }

    public final void setInPadSplitContainer(boolean z) {
        this.N = z;
    }

    public final void setInterceptTouchDelegate(InterfaceC1059160dYl interfaceC1059160dYl) {
        this.A = interfaceC1059160dYl;
    }

    public final void setMImmerseFullWrapper(ImmerseFullWrapper immerseFullWrapper) {
        this.K = immerseFullWrapper;
    }

    public final void setMImmersePauseWrapper(ImmersePauseWrapper immersePauseWrapper) {
        this.f9024J = immersePauseWrapper;
    }

    public final void setOnCommentTransYStartListener(InterfaceC2209508eQ interfaceC2209508eQ) {
        this.F = interfaceC2209508eQ;
    }

    public final void setOnDispatchTouchCallback(Function1<? super MotionEvent, Boolean> function1) {
        this.p1 = function1;
    }

    public final void setOnHideListener(InterfaceC1057540dW9 interfaceC1057540dW9) {
        this.x = interfaceC1057540dW9;
    }

    public final void setOnMeasureListener(InterfaceC1057480dW3 interfaceC1057480dW3) {
        this.y = interfaceC1057480dW3;
    }

    public final void setOnPanelHeightChangeListener(InterfaceC1058130dX6 interfaceC1058130dX6) {
        this.G = interfaceC1058130dX6;
    }

    public final void setOnPanelTransYStartListener(InterfaceC1058140dX7 interfaceC1058140dX7) {
        this.H = interfaceC1058140dX7;
    }

    public final void setOnShowHeightChangeListener(OnShowHeightChangeListener onShowHeightChangeListener) {
        this.E = onShowHeightChangeListener;
    }

    public final void setScrollableContainer(InterfaceC1324000kRv interfaceC1324000kRv) {
        this.S = interfaceC1324000kRv;
    }

    public final void setShowAnimateStateChange(Function1<? super Integer, Unit> function1) {
        this.b1 = function1;
    }

    public final void setVisibleChangedListener(Function2<? super Boolean, ? super String, Unit> function2) {
        this.V0 = function2;
    }

    @Override // X.InterfaceC851430XLm
    public final void LIZJ(InterfaceC1059170dYm child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.M = child;
    }

    public final void LJIJI(boolean z) {
        LJII("click_outside");
    }

    private final void setMTouchScrollingChild(boolean z) {
        setValue(this, x1[0], Boolean.valueOf(z));
    }

    private final void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    public final void setMIsFocus(boolean z) {
        if (this.P0 ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            this.P0 = z;
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTranslationX ");
        sb.append(this.s);
        sb.append(' ');
        sb.append(f);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1059200dYp
    public final void LIZ(boolean z) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.w;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.w) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CommentNestedLayout, Float>) LinearLayout.TRANSLATION_X, (-this.u) / 3);
        this.w = objectAnimatorOfFloat;
        if (z) {
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(260L);
        } else {
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(0L);
        }
        ObjectAnimator objectAnimator3 = this.w;
        Intrinsics.checkNotNull(objectAnimator3);
        objectAnimator3.setInterpolator(getMBezierAnimInterpolator());
        ObjectAnimator objectAnimator4 = this.w;
        Intrinsics.checkNotNull(objectAnimator4);
        objectAnimator4.start();
        Handler handler = getHandler();
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: X.0dYi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setAlpha(0.0f);
                }
            }, 260L);
        }
    }

    public final void LJII(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide visibility=");
        sb.append(getVisibility());
        sb.append(", clickType=");
        sb.append(clickType);
        StringBuilderCache.release(sb);
        if (getVisibility() == 8) {
            return;
        }
        C1046610dEW c1046610dEW = new C1046610dEW("hide comment", this.I);
        c1046610dEW.LIZ.put("closeType", clickType);
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_panel_hide"), c1046610dEW);
        LIZLLL(clickType, false, true);
    }

    public final void LJIJJ(boolean z) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.w;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.w) != null) {
            objectAnimator.cancel();
        }
        setAlpha(1.0f);
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CommentNestedLayout, Float>) LinearLayout.TRANSLATION_X, 0.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03kt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TimonTransmit.android_animation_Animator_removeListener(objectAnimatorOfFloat, this);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TimonTransmit.android_animation_Animator_removeListener(objectAnimatorOfFloat, this);
            }
        });
        this.w = objectAnimatorOfFloat;
        if (z) {
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(260L);
        } else {
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(0L);
        }
        ObjectAnimator objectAnimator3 = this.w;
        Intrinsics.checkNotNull(objectAnimator3);
        objectAnimator3.setInterpolator(getMBezierAnimInterpolator());
        ObjectAnimator objectAnimator4 = this.w;
        Intrinsics.checkNotNull(objectAnimator4);
        objectAnimator4.start();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        String str = "slide";
        boolean z = true;
        if (LJIIJ()) {
            float f = 2;
            if (getTranslationX() * f >= this.s) {
                z = false;
            }
            if (getTranslationX() * f >= this.s) {
                str = "other_type";
            }
            LIZLLL(str, z, false);
            return;
        }
        if (getTranslationY() >= this.r * 0.75d) {
            z = false;
            str = "other_type";
        }
        LIZLLL(str, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTranslationY(float r5) {
        /*
            r4 = this;
            super.setTranslationY(r5)
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 == 0) goto L74
            X.1IlR r1 = X.C2396821IlR.LIZIZ
            boolean r0 = r1.LJIIIZ()
            if (r0 == 0) goto L74
            boolean r0 = r1.LJIJI()
            if (r0 != 0) goto L1f
            boolean r0 = r1.LJIILJJIL()
            if (r0 != 0) goto L74
        L1f:
            X.1CrX r0 = X.C2247721CrX.LIZIZ
            boolean r0 = r0.LIZJ()
        L25:
            if (r0 != 0) goto L4e
            com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
            r0.getClass()
            int r1 = com.bytedance.dux.window.DuxWindowAdaptManager.LJIIJJI()
            r0 = 2
            if (r1 == r0) goto L4e
            boolean r0 = com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings.LIZ()
            if (r0 == 0) goto L68
            X.0dX6 r3 = r4.G
            if (r3 == 0) goto L4e
            X.19Uc r2 = r4.f9025O
            float r1 = r4.r
            float r0 = r1 - r5
            r2.LIZ = r0
            r2.LIZIZ = r1
            X.19Uc r0 = X.C21588619Ub.LIZ(r2)
            r3.LIZ(r0)
        L4e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setTranslationY "
            r1.append(r0)
            float r0 = r4.r
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        L68:
            com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r2 = r4.E
            if (r2 == 0) goto L4e
            float r1 = r4.r
            float r0 = r1 - r5
            r2.onShowHeightChange(r0, r1)
            goto L4e
        L74:
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r0.LIZIZ()
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.setTranslationY(float):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Fragment commentListFragment;
        InterfaceC1038730d1o interfaceC1038730d1o;
        ViewGroup container;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!C08HC.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchTouchEvent ");
            sb.append(ev);
            StringBuilderCache.release(sb);
        }
        getFullScreenTouchParams().LJ = ev.getAction();
        if (ev.getActionMasked() == 0) {
            C961990b22 fullScreenTouchParams = getFullScreenTouchParams();
            fullScreenTouchParams.LIZ = ev.getRawY();
            fullScreenTouchParams.LIZIZ = ev.getRawY();
            fullScreenTouchParams.LIZJ = ev.getRawY();
            fullScreenTouchParams.LIZLLL = ev.getY();
            Lazy lazy = CommentListPageRouter.LIZIZ;
            InterfaceC1048380dHN interfaceC1048380dHN = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, CommentListPageRouter.LIZIZ(getContext()));
            Integer numValueOf = null;
            if (interfaceC1048380dHN != null && (commentListFragment = interfaceC1048380dHN.getCommentListFragment()) != null && (interfaceC1038730d1o = (InterfaceC1038730d1o) C1056400dUJ.LIZ(InterfaceC1038730d1o.class, commentListFragment)) != null && (container = interfaceC1038730d1o.getContainer()) != null) {
                numValueOf = Integer.valueOf(container.getHeight());
            }
            C0G0D.LJI(numValueOf);
            ScreenUtils.getNavigationBarHeight(getContext());
            ScreenUtils.getFullScreenHeight(getContext());
            ev.getRawY();
            this.i = LJIIIZ();
        }
        if (ev.getActionMasked() == 5 && ev.getPointerCount() >= 1) {
            return true;
        }
        if (ev.getActionMasked() == 2) {
            getFullScreenTouchParams().LIZJ = ev.getRawY();
            getFullScreenTouchParams().LIZLLL = ev.getY();
        }
        if (this.i && !LJIIIZ() && ev.getActionMasked() == 2) {
            ev.setAction(0);
            this.i = false;
        }
        if (getVisibility() == 8) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean LJIIJJI(float f, float f2) {
        if (Math.abs(f) < getMTouchSlop() && Math.abs(f2) < getMTouchSlop()) {
            return true;
        }
        return false;
    }

    public final boolean LJIILIIL(float f, float f2) {
        if (Math.abs(f) > getMTouchSlop() && Math.abs(f) * 0.5f > Math.abs(f2)) {
            return true;
        }
        return false;
    }

    public final long LJFF(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z && this.N && (!C2396821IlR.LIZIZ.LJIJI() || IPadMultiScreenDelegate.INSTANCE.LJIIJ(null))) {
            return 0L;
        }
        C1068910doU c1068910doU = C1068910doU.LIZIZ;
        if (c1068910doU.LIZIZ(context)) {
            return c1068910doU.LJIILIIL(z);
        }
        if (z) {
            return 120L;
        }
        return 160L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r7.getVisibility() == 8) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(android.view.MotionEvent r6, android.view.View r7) {
        /*
            r5 = this;
            X.0doU r4 = X.C1068910doU.LIZIZ
            boolean r0 = r4.LJII()
            r3 = 0
            r2 = 0
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r1 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L3d
            androidx.fragment.app.FragmentActivity r0 = com.ss.android.ugc.aweme.utils.ObjectExtKt.tryAsFragmentActivity(r0)
        L16:
            boolean r0 = r1.isMultiSplitScreenOpen(r0)
            if (r0 == 0) goto L3f
        L1c:
            boolean r0 = r4.LJII()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r1 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L2e
            androidx.fragment.app.FragmentActivity r3 = com.ss.android.ugc.aweme.utils.ObjectExtKt.tryAsFragmentActivity(r0)
        L2e:
            boolean r0 = r1.isMultiSplitScreenOpen(r3)
            if (r0 == 0) goto L46
            int r1 = r7.getVisibility()
            r0 = 8
            if (r1 != r0) goto L46
        L3c:
            return r2
        L3d:
            r0 = r3
            goto L16
        L3f:
            int r0 = r7.getVisibility()
            if (r0 != 0) goto L3c
            goto L1c
        L46:
            androidx.core.util.Pools$SynchronizedPool<android.graphics.Rect> r3 = com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.y1
            java.lang.Object r2 = r3.acquire()
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            if (r2 != 0) goto L55
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
        L55:
            X.C847350X5u.LIZIZ(r5, r7, r2)
            float r0 = r6.getX()     // Catch: java.lang.Throwable -> L6d
            int r1 = (int) r0     // Catch: java.lang.Throwable -> L6d
            float r0 = r6.getY()     // Catch: java.lang.Throwable -> L6d
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r2.contains(r1, r0)     // Catch: java.lang.Throwable -> L6d
            r2.setEmpty()
            r3.release(r2)
            return r0
        L6d:
            r1 = move-exception
            r2.setEmpty()
            androidx.core.util.Pools$SynchronizedPool<android.graphics.Rect> r0 = com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.y1
            r0.release(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.LJIIL(android.view.MotionEvent, android.view.View):boolean");
    }

    public final boolean LJIILJJIL(float f, float f2) {
        C1068910doU c1068910doU = C1068910doU.LIZIZ;
        if (c1068910doU.LIZIZ(getContext()) && this.v) {
            return true;
        }
        if ((!IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(ObjectExtKt.tryAsFragmentActivity(getContext())) || !c1068910doU.LIZJ(ObjectExtKt.tryAsFragmentActivity(getContext())) || !LJIIJ()) && LJIIJ() && Math.abs(f) > getMTouchSlop() && Math.abs(f) * 0.5f > Math.abs(f2)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
        if (LJIIJ()) {
            this.r = getMeasuredHeight();
            this.s = getMeasuredWidth() - getMPlaceholder().getMeasuredWidth();
        } else {
            this.r = getMeasuredHeight() - getMPlaceholder().getMeasuredHeight();
            this.s = getMeasuredWidth();
        }
        InterfaceC1057480dW3 interfaceC1057480dW3 = this.y;
        if (interfaceC1057480dW3 != null) {
            interfaceC1057480dW3.LIZ(this.r);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0dZE] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0dYg] */
    public CommentNestedLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(context, 401));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 400));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 399));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 398));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(225));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(224));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(223));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(407));
        this.f9027t = getX();
        this.u = UIUtils.getScreenWidth(context);
        this.I = "";
        C21588519Ua c21588519Ua = new C21588519Ua(0.0f, 0.0f, PanelType.COMMENT);
        c21588519Ua.LIZJ(VideoScaleType.BOTTOM);
        int i = C14HE.LJIJ;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJIIJ = 120L;
        c21588719Uc.LJIIJJI = 160L;
        c21588519Ua.LIZIZ(C1059150dYk.LIZ(false));
        c21588519Ua.LIZ(C1059150dYk.LIZ(false));
        this.f9025O = c21588519Ua.LIZ;
        final Boolean bool = Boolean.FALSE;
        this.P = new ObservableProperty<Boolean>(bool) { // from class: X.0dZE
            /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
            @Override // kotlin.properties.ObservableProperty
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterChange(kotlin.reflect.KProperty<?> r6, java.lang.Boolean r7, java.lang.Boolean r8) {
                /*
                    r5 = this;
                    java.lang.String r0 = "property"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.Boolean r8 = (java.lang.Boolean) r8
                    boolean r1 = r8.booleanValue()
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r0 = r7.booleanValue()
                    r1 = r1 ^ r0
                    if (r1 == 0) goto L48
                    com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout r3 = r2
                    android.view.View r0 = r3.getMScrollingChild()
                    boolean r0 = r0 instanceof androidx.core.view.ScrollingView
                    r4 = -1
                    r2 = 1
                    if (r0 == 0) goto L4b
                    com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout r0 = r2
                    android.view.View r1 = r0.getMScrollingChild()
                    boolean r0 = r1 instanceof androidx.core.view.ScrollingView
                    if (r0 == 0) goto L32
                    androidx.core.view.ScrollingView r1 = (androidx.core.view.ScrollingView) r1
                    if (r1 == 0) goto L32
                    int r4 = r1.computeVerticalScrollExtent()
                L32:
                    com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout r0 = r2
                    android.view.View r1 = r0.getMScrollingChild()
                    boolean r0 = r1 instanceof androidx.core.view.ScrollingView
                    if (r0 == 0) goto L49
                    androidx.core.view.ScrollingView r1 = (androidx.core.view.ScrollingView) r1
                    if (r1 == 0) goto L49
                    int r0 = r1.computeVerticalScrollRange()
                L44:
                    if (r4 < r0) goto L68
                L46:
                    r3.V = r2
                L48:
                    return
                L49:
                    r0 = 0
                    goto L44
                L4b:
                    com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout r0 = r2
                    android.view.View r0 = r0.getMScrollingChild()
                    if (r0 == 0) goto L68
                    boolean r0 = r0.canScrollVertically(r4)
                    if (r0 != 0) goto L68
                    com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout r0 = r2
                    android.view.View r0 = r0.getMScrollingChild()
                    if (r0 == 0) goto L68
                    boolean r0 = r0.canScrollVertically(r2)
                    if (r0 != 0) goto L68
                    goto L46
                L68:
                    r2 = 0
                    goto L46
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1059450dZE.afterChange(kotlin.reflect.KProperty, java.lang.Object, java.lang.Object):void");
            }
        };
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 196));
        this.u1 = new Animator.AnimatorListener() { // from class: X.0dYg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getClass();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommentNestedLayout commentNestedLayout = this.a;
                commentNestedLayout.H0 = false;
                commentNestedLayout.LJIIZILJ();
                this.a.setMIsFocus(true);
                this.a.getClass();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommentNestedLayout commentNestedLayout = this.a;
                commentNestedLayout.H0 = false;
                commentNestedLayout.LJIIZILJ();
                this.a.setMIsFocus(true);
                Function1<Integer, Unit> showAnimateStateChange = this.a.getShowAnimateStateChange();
                if (showAnimateStateChange != null) {
                    showAnimateStateChange.invoke(1);
                }
                this.a.getClass();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Function2<? super Boolean, ? super String, Unit> function2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a.LJIILL() && (function2 = this.a.V0) != null) {
                    function2.invoke(Boolean.TRUE, "other_type");
                }
                this.a.setVisibility(0);
                CommentNestedLayout commentNestedLayout = this.a;
                commentNestedLayout.H0 = true;
                Function1<Integer, Unit> showAnimateStateChange = commentNestedLayout.getShowAnimateStateChange();
                if (showAnimateStateChange != null) {
                    showAnimateStateChange.invoke(0);
                }
                CommentNestedLayout commentNestedLayout2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show onAnimationStart ");
                sb.append(this.a.LJIILL());
                StringBuilderCache.release(sb);
                commentNestedLayout2.getClass();
            }
        };
        this.v1 = new C1059100dYf(context, this);
        setMIsFocus(true);
        setOnKeyListener(new View.OnKeyListener() { // from class: X.0dYh
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                CommentNestedLayout commentNestedLayout = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OnKeyListener ");
                sb.append(this.a.LJIILL());
                sb.append(' ');
                sb.append(i2);
                sb.append(' ');
                sb.append(keyEvent);
                StringBuilderCache.release(sb);
                commentNestedLayout.getClass();
                if (this.a.LJIILL() && i2 == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.LJII("other_type");
                    }
                    return true;
                }
                return false;
            }
        });
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        ObjectAnimator objectAnimator;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needCallback: ");
        sb.append(z);
        sb.append(", isVisible: ");
        sb.append(LJIILL());
        sb.append(", isFromPreload: ");
        sb.append(z2);
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LJ("CommentNestedLayout", "hideImmediately");
        commentLoggerBuilderLIZIZ.LIZLLL();
        ObjectAnimator objectAnimator2 = this.w;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.w) != null) {
            objectAnimator.cancel();
        }
        if (z) {
            Function2<? super Boolean, ? super String, Unit> function2 = this.V0;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, "other_type");
            }
            Function2<? super Integer, ? super String, Integer> function22 = this.g1;
            if (function22 != null) {
                function22.invoke(2, "other_type");
            }
        }
        Function2<? super Integer, ? super String, Integer> function23 = this.g1;
        if (function23 != null) {
            function23.invoke(3, "other_type");
        }
        if (!IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
            if (GeneralVideoScalingSettings.LIZ()) {
                C21589719Um c21589719Um = new C21589719Um(getTranslationY(), this.r, this.C, PanelType.COMMENT, true);
                InterfaceC1058140dX7 interfaceC1058140dX7 = this.H;
                if (interfaceC1058140dX7 != null) {
                    interfaceC1058140dX7.LIZ(c21589719Um);
                }
            } else {
                InterfaceC2209508eQ interfaceC2209508eQ = this.F;
                if (interfaceC2209508eQ != null) {
                    interfaceC2209508eQ.LIZIZ(getTranslationY(), this.r, this.C);
                }
            }
        }
        setVisibility(8);
        if (LJIIJ()) {
            float f = this.s;
            if (f > 0.0f) {
                setTranslationX(f);
            }
        } else {
            float f2 = this.r;
            if (f2 > 0.0f) {
                setTranslationY(f2);
            }
        }
        LJIIZILJ();
        if (z2) {
            this.L = true;
        }
    }

    public final void LJI(String str, boolean z, boolean z2) {
        if (!this.N) {
            return;
        }
        if (z) {
            if (C2396821IlR.LIZIZ.LJIL()) {
                if (z2) {
                    setTranslationY(0.0f);
                    return;
                } else {
                    setTranslationX(0.0f);
                    return;
                }
            }
            return;
        }
        C1059100dYf c1059100dYf = this.v1;
        c1059100dYf.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1059100dYf.a = str;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (target instanceof NestedScrollingChild) {
            if (!LJIIJ() && (i & 2) != 0) {
                return true;
            }
            if (LJIIJ() && (i & 1) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(target, "target");
        String str = "other_type";
        if (LJIIJ()) {
            if (!(target instanceof ScrollingView) || ((ScrollingView) target).computeHorizontalScrollOffset() == 0) {
                if (f > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                    str = "slide";
                }
                LIZLLL(str, z2, false);
                return true;
            }
            return false;
        }
        if (target instanceof ScrollingView) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = ((ScrollingView) target).computeVerticalScrollOffset();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(target);
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY == 0) {
            if (f2 > 0.0f) {
                z = true;
            } else {
                z = false;
                str = "slide";
            }
            LIZLLL(str, z, false);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0249, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("animateToVisibleVertical return ");
        r1.append(r15);
        r1.append(' ');
        r1.append(getVisibility());
        com.bytedance.memoryx.StringBuilderCache.release(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0262, code lost:
    
        if (r15 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011c, code lost:
    
        r6 = com.bytedance.memoryx.StringBuilderCache.get();
        r6.append("animateToVisibleHorizontal return ");
        r6.append(r15);
        r6.append(' ');
        r6.append(getVisibility());
        com.bytedance.memoryx.StringBuilderCache.release(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout.LIZLLL(java.lang.String, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL(View view, int i, int[] iArr, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        float translationY = getTranslationY();
        float f = 0.0f;
        if (translationY > 0.0f) {
            float f2 = translationY - i;
            if (f2 >= 0.0f) {
                f = f2;
            }
            float f3 = this.r;
            if (f > f3) {
                f = f3;
            }
            setTranslationY(f);
            if (getMTouchScrollingChild() && !this.V) {
                iArr[1] = iArr[1] + i;
                return;
            }
            return;
        }
        if (translationY != 0.0f) {
            return;
        }
        if (view instanceof ScrollingView) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = ((ScrollingView) view).computeVerticalScrollOffset();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        }
        if (i >= 0) {
            return;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != 0 && !z && getMTouchScrollingChild()) {
            return;
        }
        float f4 = translationY - i;
        float f5 = this.r;
        if (f4 > f5) {
            f4 = f5;
        }
        setTranslationY(f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        int iComputeHorizontalScrollOffset = 0;
        if (LJIIJ()) {
            float translationX = getTranslationX();
            float f = 0.0f;
            if (translationX > 0.0f) {
                float f2 = translationX - i;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                float f3 = this.s;
                if (f > f3) {
                    f = f3;
                }
                setTranslationX(f);
                if (getMTouchScrollingChild() && !this.V) {
                    consumed[0] = consumed[0] + i;
                    return;
                }
                return;
            }
            if (translationX != 0.0f) {
                return;
            }
            if (target instanceof ScrollingView) {
                iComputeHorizontalScrollOffset = ((ScrollingView) target).computeHorizontalScrollOffset();
            }
            if (i >= 0) {
                return;
            }
            if (iComputeHorizontalScrollOffset != 0 && getMTouchScrollingChild()) {
                return;
            }
            float f4 = translationX - i;
            float f5 = this.s;
            if (f4 > f5) {
                f4 = f5;
            }
            setTranslationX(f4);
            return;
        }
        LJIILLIIL(target, i2, consumed, false);
    }
}
