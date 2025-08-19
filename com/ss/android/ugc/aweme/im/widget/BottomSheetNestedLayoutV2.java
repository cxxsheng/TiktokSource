package com.ss.android.ugc.aweme.im.widget;

import X.C0QIH;
import X.C2348321GpP;
import X.C2348451Gpc;
import X.C2348461Gpd;
import X.InterfaceC1324000kRv;
import X.InterfaceC1752660vbJ;
import X.InterfaceC2348481Gpf;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class BottomSheetNestedLayoutV2 extends LinearLayout implements NestedScrollingParent, InterfaceC1752660vbJ {
    public static final /* synthetic */ KProperty<Object>[] R;
    public static final Pools.SynchronizedPool<Rect> S;
    public boolean A;
    public final C2348321GpP B;
    public final Lazy C;
    public PanelApi D;
    public InterfaceC1324000kRv E;
    public boolean F;
    public final Lazy G;
    public final View H;
    public Function1<? super MotionEvent, Boolean> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10906J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public Function0<Unit> f10907O;
    public final C2348461Gpd P;
    public final C2348451Gpc Q;
    public int a;
    public final Lazy b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f10908m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f10909t;
    public ValueAnimator u;
    public InterfaceC2348481Gpf v;
    public Function0<Unit> w;
    public Function2<? super Float, ? super Float, Unit> x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC1752660vbJ
    public final void LIZ() {
        this.y = false;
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

    @Override // X.InterfaceC1752660vbJ
    public final boolean LJ() {
        return this.y;
    }

    public final boolean getFollowChildScrolling() {
        return this.z;
    }

    public final Function1<MotionEvent, Boolean> getInTargetAreaBlock() {
        return this.I;
    }

    public final boolean getOpenScroll() {
        return this.y;
    }

    public final InterfaceC1324000kRv getScrollableContainer() {
        return this.E;
    }

    private final int getExpandMaxHeight() {
        InterfaceC2348481Gpf interfaceC2348481Gpf = this.v;
        if (interfaceC2348481Gpf != null) {
            return interfaceC2348481Gpf.LIZJ();
        }
        return getMeasuredHeight();
    }

    private final boolean getMAnimating() {
        if (!this.K && !this.L && !this.M) {
            return false;
        }
        return true;
    }

    private final float getMBSViewRealWidth() {
        return getMBottomSheetView().getMeasuredWidth();
    }

    private final AccelerateDecelerateInterpolator getMInterpolator() {
        return (AccelerateDecelerateInterpolator) this.i.getValue();
    }

    private final float getMMaximumVelocity() {
        return ((Number) this.g.getValue()).floatValue();
    }

    private final float getMMinimumVelocity() {
        return ((Number) this.f.getValue()).floatValue();
    }

    private final View getMPlaceholder() {
        return (View) this.C.getValue();
    }

    private final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.G.getValue();
    }

    private final int getMTouchSlop() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final VelocityTracker getMVelocityTracker() {
        return (VelocityTracker) this.h.getValue();
    }

    public final boolean LJIIIZ() {
        if (getOrientation() == 0) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        this.s = false;
        setMTouchScrollingChild(false);
        this.F = false;
        this.q = 0.0f;
    }

    @Override // X.InterfaceC1752660vbJ
    public Float getBottomSheetViewHeight() {
        return Float.valueOf(getMBSViewRealHeight());
    }

    public final float getMBSViewRealHeight() {
        return getMBottomSheetView().getMeasuredHeight();
    }

    public final View getMBottomSheetView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ViewConfiguration getMViewConfiguration() {
        return (ViewConfiguration) this.d.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BottomSheetNestedLayoutV2.class, "mTouchScrollingChild", "getMTouchScrollingChild()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        R = new KProperty[]{mutablePropertyReference1Impl};
        S = new Pools.SynchronizedPool<>(12);
    }

    private final boolean getMTouchScrollingChild() {
        return getValue(this, R[0]).booleanValue();
    }

    public final RecyclerView getMScrollingChild() {
        RecyclerView recyclerView;
        InterfaceC1324000kRv interfaceC1324000kRv = this.E;
        View viewLJJI = null;
        if (interfaceC1324000kRv != null) {
            viewLJJI = interfaceC1324000kRv.LJJI();
        }
        if (!(viewLJJI instanceof RecyclerView) || (recyclerView = (RecyclerView) viewLJJI) == null) {
            RecyclerView mRecyclerView = getMRecyclerView();
            Intrinsics.checkNotNullExpressionValue(mRecyclerView, "<get-mRecyclerView>(...)");
            return mRecyclerView;
        }
        return recyclerView;
    }

    public final boolean LJIIJ() {
        if (!this.L) {
            if (!this.K) {
                if (LJIIIZ()) {
                    if (getTranslationX() >= getMBSViewRealWidth()) {
                        return false;
                    }
                } else {
                    if (getTranslationY() < getMBSViewRealHeight()) {
                        return true;
                    }
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void setFollowChildScrolling(boolean z) {
        this.z = z;
    }

    public final void setInTargetAreaBlock(Function1<? super MotionEvent, Boolean> function1) {
        this.I = function1;
    }

    @Override // X.InterfaceC1752660vbJ
    public void setInTargetAreaFunc(Function1<? super MotionEvent, Boolean> function1) {
        this.I = function1;
    }

    @Override // X.InterfaceC1752660vbJ
    public void setNotifyScrollCloseStartListener(Function0<Unit> function0) {
        this.f10907O = function0;
    }

    @Override // X.InterfaceC1752660vbJ
    public void setOnAnimatorUpdateListener(Function2<? super Float, ? super Float, Unit> function2) {
        this.x = function2;
    }

    @Override // X.InterfaceC1752660vbJ
    public void setOnBackPressedListener(Function0<Unit> function0) {
        this.w = function0;
    }

    public final void setOpenScroll(boolean z) {
        this.y = z;
    }

    public final void setScrollableContainer(InterfaceC1324000kRv interfaceC1324000kRv) {
        this.E = interfaceC1324000kRv;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    @Override // X.InterfaceC1752660vbJ
    public void setOnBottomSheetStateListener(InterfaceC2348481Gpf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.v = listener;
    }

    private final void setMTouchScrollingChild(boolean z) {
        setValue(this, R[0], Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1752660vbJ
    public final void LIZLLL(long j) {
        LJII(j, "click_show", true, true);
    }

    @Override // X.InterfaceC1752660vbJ
    public final void hide(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        LJII(200L, clickType, false, true);
    }

    @Override // X.InterfaceC1752660vbJ
    public final void LIZIZ(int i) {
        if (i >= 0) {
            this.a = i;
        }
        getMBottomSheetView().getLayoutParams().height = this.a;
        setGravity(80);
    }

    public final void setMIsFocus(boolean z) {
        if (this.N ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.N = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.y) {
            return super.dispatchTouchEvent(ev);
        }
        if (ev.getActionMasked() == 0) {
            this.j = getMAnimating();
        }
        if (this.j && !getMAnimating() && ev.getActionMasked() == 2) {
            ev.setAction(0);
            this.j = false;
        }
        if (getVisibility() == 8) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        String str = "im_search_slide";
        boolean z = true;
        if (LJIIIZ()) {
            float f = 2;
            if (getTranslationX() * f >= this.c) {
                z = false;
            }
            if (getTranslationX() * f >= this.c) {
                str = "other_type";
            }
            LJII(200L, str, z, false);
            return;
        }
        if (this.A) {
            float translationY = getTranslationY();
            int measuredHeight = getMBottomSheetView().getMeasuredHeight();
            if (measuredHeight != this.a) {
                LJI(measuredHeight, null);
                return;
            }
            float f2 = 2;
            if (translationY * f2 >= measuredHeight) {
                z = false;
            }
            if (getTranslationY() * f2 >= this.a) {
                str = "other_type";
            }
            LJII(200L, str, z, false);
            return;
        }
        float f3 = 2;
        if (getTranslationY() * f3 >= this.a) {
            z = false;
        }
        if (getTranslationY() * f3 >= this.a) {
            str = "other_type";
        }
        LJII(200L, str, z, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00eb, code lost:
    
        if (java.lang.Math.abs(r2) > getMTouchSlop()) goto L56;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        getMeasuredHeight();
        getMeasuredWidth();
    }

    @Override // X.InterfaceC1752660vbJ
    public final void LJFF(float f, PanelApi panelApi) {
        LIZIZ((int) f);
        this.A = true;
        this.D = panelApi;
        setVisibility(0);
        setTranslationY(f);
    }

    @Override // X.InterfaceC1752660vbJ
    public final boolean LIZJ(MotionEvent event, View view) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        Pools.SynchronizedPool<Rect> synchronizedPool = S;
        Rect rectAcquire = synchronizedPool.acquire();
        if (rectAcquire == null) {
            rectAcquire = new Rect();
        }
        C0QIH.LIZ(this, view, rectAcquire);
        try {
            boolean zContains = rectAcquire.contains((int) event.getX(), (int) event.getY());
            rectAcquire.setEmpty();
            synchronizedPool.release(rectAcquire);
            return zContains;
        } catch (Throwable th) {
            rectAcquire.setEmpty();
            S.release(rectAcquire);
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.1GpP] */
    public BottomSheetNestedLayoutV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UnitUtils.dp2px(768.0d);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 430));
        this.c = UnitUtils.dp2px(365.0d);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(context, 276));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 275));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 274));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 273));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(186));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(433));
        this.y = true;
        final Boolean bool = Boolean.FALSE;
        this.B = new ObservableProperty<Boolean>(bool) { // from class: X.1GpP
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool3.booleanValue() ^ bool2.booleanValue()) {
                    BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2 = this;
                    if (bottomSheetNestedLayoutV2.getMScrollingChild().computeVerticalScrollExtent() >= this.getMScrollingChild().computeVerticalScrollRange()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bottomSheetNestedLayoutV2.f10906J = z;
                }
            }
        };
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 337));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 431));
        this.P = new C2348461Gpd(this);
        this.Q = new C2348451Gpc(this);
        setMIsFocus(true);
        setOnKeyListener(new View.OnKeyListener() { // from class: X.1Gpe
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (this.a.LJIIJ() && i == 4 && keyEvent.getAction() == 0) {
                    Function0<Unit> function0 = this.a.w;
                    if (function0 != null) {
                        function0.invoke();
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jdc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
    
        if (r3 > r13.a) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (r15.floatValue() < 0.0f) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b4, code lost:
    
        if ((2 * r8) < r14) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
    
        LJII(200, "im_search_slide", false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final int r14, java.lang.Float r15) {
        /*
            r13 = this;
            r7 = r13
            boolean r0 = r7.getMAnimating()
            if (r0 == 0) goto L10
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_ROOM
            r1 = 0
            java.lang.String r0 = "animateToExpandVertical animating return"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r1)
            return
        L10:
            int r6 = r7.getExpandMaxHeight()
            float r8 = r7.getTranslationY()
            r4 = 0
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r11 = 0
            r1 = 2
            r2 = 1
            r5 = r14
            if (r0 <= 0) goto L8f
            if (r15 == 0) goto Laf
            float r3 = (float) r5
            float r3 = r3 - r8
            float r0 = r15.floatValue()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L87
            int r0 = r7.a
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb6
        L34:
            r3 = 2
        L35:
            android.animation.ObjectAnimator r0 = r7.f10909t
            if (r0 == 0) goto L46
            boolean r0 = r0.isRunning()
            if (r0 != r2) goto L46
            android.animation.ObjectAnimator r0 = r7.f10909t
            if (r0 == 0) goto L46
            r0.cancel()
        L46:
            android.animation.ValueAnimator r0 = r7.u
            if (r0 == 0) goto L57
            boolean r0 = r0.isRunning()
            if (r0 != r2) goto L57
            android.animation.ValueAnimator r0 = r7.u
            if (r0 == 0) goto L57
            r0.cancel()
        L57:
            if (r3 != r1) goto L85
            r4 = 1
        L5a:
            float[] r0 = new float[r1]
            r0 = {x00c2: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            r7.u = r2
            X.1Gpb r3 = new X.1Gpb
            r3.<init>()
            r2.addUpdateListener(r3)
            X.1Gpa r0 = new X.1Gpa
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r2, r0)
            r0 = 100
            r2.setDuration(r0)
            android.view.animation.AccelerateDecelerateInterpolator r0 = r7.getMInterpolator()
            r2.setInterpolator(r0)
            r2.start()
            return
        L85:
            r4 = 0
            goto L5a
        L87:
            int r0 = r7.a
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb9
            goto Lb6
        L8f:
            if (r15 == 0) goto L9a
            float r0 = r15.floatValue()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto Lb9
            goto L34
        L9a:
            int r4 = r7.a
            if (r5 < r4) goto Lb6
            int r0 = r5 - r4
            float r3 = (float) r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 * r0
            int r0 = r6 - r4
            float r0 = (float) r0
            float r3 = r3 / r0
            r0 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb6
            goto L34
        Laf:
            float r3 = (float) r1
            float r3 = r3 * r8
            float r0 = (float) r5
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lb9
        Lb6:
            r3 = 1
            goto L35
        Lb9:
            java.lang.String r10 = "im_search_slide"
            r8 = 200(0xc8, double:9.9E-322)
            r12 = r11
            r7.LJII(r8, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2.LJI(int, java.lang.Float):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.y && (target instanceof NestedScrollingChild)) {
            if (!LJIIIZ() && (i & 2) != 0) {
                return true;
            }
            if (LJIIIZ() && (i & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        int iComputeVerticalScrollOffset;
        boolean z;
        int iComputeHorizontalScrollOffset;
        boolean z2;
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.y) {
            return false;
        }
        String str = "other_type";
        if (LJIIIZ()) {
            if (target instanceof ScrollingView) {
                iComputeHorizontalScrollOffset = ((ScrollingView) target).computeHorizontalScrollOffset();
            } else {
                iComputeHorizontalScrollOffset = 0;
            }
            if (!this.z || iComputeHorizontalScrollOffset != 0) {
                return false;
            }
            if (f > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
                str = "im_search_slide";
            }
            LJII(200L, str, z2, false);
        } else {
            if (target instanceof ScrollingView) {
                iComputeVerticalScrollOffset = ((ScrollingView) target).computeVerticalScrollOffset();
            } else {
                iComputeVerticalScrollOffset = 0;
            }
            if (!this.z || iComputeVerticalScrollOffset != 0) {
                return false;
            }
            if (f2 > 0.0f) {
                z = true;
            } else {
                z = false;
                str = "im_search_slide";
            }
            LJII(200L, str, z, false);
        }
        return true;
    }

    public final void LJII(long j, String str, boolean z, boolean z2) {
        float f;
        Animator.AnimatorListener animatorListener;
        ObjectAnimator objectAnimator;
        int i;
        float mBSViewRealWidth;
        Animator.AnimatorListener animatorListener2;
        ObjectAnimator objectAnimator2;
        if (getMAnimating()) {
            return;
        }
        int i2 = 8;
        float mBSViewRealHeight = 0.0f;
        if (LJIIIZ()) {
            if (z) {
                mBSViewRealWidth = 0.0f;
            } else {
                mBSViewRealWidth = getMBSViewRealWidth();
            }
            if (getTranslationX() == mBSViewRealWidth) {
                if (z) {
                    if (getVisibility() != 0) {
                        i2 = 0;
                    } else {
                        return;
                    }
                } else if (getVisibility() == 8) {
                    return;
                }
                setVisibility(i2);
                LJIIJJI();
                if (z2) {
                    if (z) {
                        if (getMBSViewRealWidth() <= 0.0f) {
                            mBSViewRealHeight = this.c;
                        } else {
                            mBSViewRealHeight = getMBSViewRealHeight();
                        }
                    }
                    setTranslationX(mBSViewRealHeight);
                }
            }
            ObjectAnimator objectAnimator3 = this.f10909t;
            if (objectAnimator3 != null && objectAnimator3.isRunning() && (objectAnimator2 = this.f10909t) != null) {
                objectAnimator2.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<BottomSheetNestedLayoutV2, Float>) View.TRANSLATION_X, getTranslationX(), mBSViewRealWidth);
            this.f10909t = objectAnimatorOfFloat;
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(j);
            ObjectAnimator objectAnimator4 = this.f10909t;
            Intrinsics.checkNotNull(objectAnimator4);
            objectAnimator4.setInterpolator(getMInterpolator());
            if (!z) {
                C2348451Gpc c2348451Gpc = this.Q;
                c2348451Gpc.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c2348451Gpc.a = str;
            }
            ObjectAnimator objectAnimator5 = this.f10909t;
            Intrinsics.checkNotNull(objectAnimator5);
            if (z) {
                animatorListener2 = this.P;
            } else {
                animatorListener2 = this.Q;
            }
            TimonTransmit.android_animation_Animator_addListener(objectAnimator5, animatorListener2);
            ObjectAnimator objectAnimator6 = this.f10909t;
            Intrinsics.checkNotNull(objectAnimator6);
            objectAnimator6.start();
            return;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = this.a;
        }
        if (getTranslationY() == f) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            if (i == getVisibility()) {
                return;
            }
            if (z) {
                i2 = 0;
            }
            setVisibility(i2);
            LJIIJJI();
            if (z2) {
                if (z) {
                    mBSViewRealHeight = this.a;
                }
                setTranslationY(mBSViewRealHeight);
            }
        }
        ObjectAnimator objectAnimator7 = this.f10909t;
        if (objectAnimator7 != null && objectAnimator7.isRunning() && (objectAnimator = this.f10909t) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<BottomSheetNestedLayoutV2, Float>) View.TRANSLATION_Y, getTranslationY(), f);
        this.f10909t = objectAnimatorOfFloat2;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(j);
        ObjectAnimator objectAnimator8 = this.f10909t;
        Intrinsics.checkNotNull(objectAnimator8);
        objectAnimator8.setInterpolator(getMInterpolator());
        if (!z) {
            C2348451Gpc c2348451Gpc2 = this.Q;
            c2348451Gpc2.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2348451Gpc2.a = str;
        }
        C2348461Gpd c2348461Gpd = this.P;
        c2348461Gpd.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2348461Gpd.a = str;
        ObjectAnimator objectAnimator9 = this.f10909t;
        Intrinsics.checkNotNull(objectAnimator9);
        objectAnimator9.addUpdateListener(new AUListenerS213S0100000_29(this, 92));
        ObjectAnimator objectAnimator10 = this.f10909t;
        Intrinsics.checkNotNull(objectAnimator10);
        if (z) {
            animatorListener = this.P;
        } else {
            animatorListener = this.Q;
        }
        TimonTransmit.android_animation_Animator_addListener(objectAnimator10, animatorListener);
        ObjectAnimator objectAnimator11 = this.f10909t;
        Intrinsics.checkNotNull(objectAnimator11);
        objectAnimator11.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        int iComputeVerticalScrollOffset;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (!this.y) {
            return;
        }
        int iComputeHorizontalScrollOffset = 0;
        float mBSViewRealWidth = 0.0f;
        if (LJIIIZ()) {
            float translationX = getTranslationX();
            if (translationX > 0.0f) {
                float f = translationX - i;
                if (f >= 0.0f) {
                    mBSViewRealWidth = f;
                }
                if (mBSViewRealWidth > getMBSViewRealWidth()) {
                    mBSViewRealWidth = getMBSViewRealWidth();
                }
                setTranslationX(mBSViewRealWidth);
                if (getMTouchScrollingChild() && !this.f10906J) {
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
            if (((!getMTouchScrollingChild() || !this.z) && getMTouchScrollingChild()) || i >= 0) {
                return;
            }
            if (iComputeHorizontalScrollOffset != 0 && getMTouchScrollingChild()) {
                return;
            }
            float mBSViewRealWidth2 = translationX - i;
            if (mBSViewRealWidth2 > getMBSViewRealWidth()) {
                mBSViewRealWidth2 = getMBSViewRealWidth();
            }
            setTranslationX(mBSViewRealWidth2);
            return;
        }
        float translationY = getTranslationY();
        float mBSViewRealHeight = getMBSViewRealHeight();
        if (translationY > 0.0f) {
            float f2 = translationY - i2;
            if (f2 >= 0.0f) {
                mBSViewRealWidth = f2;
            }
            if (mBSViewRealWidth > mBSViewRealHeight) {
                mBSViewRealWidth = mBSViewRealHeight;
            }
            setTranslationY(mBSViewRealWidth);
            if (getMTouchScrollingChild() && !this.f10906J) {
                consumed[1] = consumed[1] + i2;
            }
        } else if (translationY == 0.0f) {
            if (target instanceof ScrollingView) {
                iComputeVerticalScrollOffset = ((ScrollingView) target).computeVerticalScrollOffset();
            } else {
                iComputeVerticalScrollOffset = 0;
            }
            if ((getMTouchScrollingChild() && this.z) || !getMTouchScrollingChild()) {
                if (this.A) {
                    if (i2 < 0) {
                        if (iComputeVerticalScrollOffset == 0 || !getMTouchScrollingChild()) {
                            float f3 = translationY - i2;
                            if (f3 > mBSViewRealHeight) {
                                f3 = mBSViewRealHeight;
                            }
                            setTranslationY(f3);
                        }
                    } else if (i2 > 0 && (iComputeVerticalScrollOffset == 0 || !getMTouchScrollingChild())) {
                        int iCoerceIn = RangesKt___RangesKt.coerceIn((int) (mBSViewRealHeight - this.q), 0, getMeasuredHeight());
                        ViewGroup.LayoutParams layoutParams = getMBottomSheetView().getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = iCoerceIn;
                        }
                        Integer numValueOf = Integer.valueOf(iCoerceIn);
                        requestLayout();
                        if (numValueOf != null) {
                            numValueOf.intValue();
                            InterfaceC2348481Gpf interfaceC2348481Gpf = this.v;
                            if (interfaceC2348481Gpf != null) {
                                getMeasuredHeight();
                                interfaceC2348481Gpf.LJFF();
                                if (Unit.INSTANCE != null) {
                                    return;
                                }
                            }
                        }
                    }
                } else if (i2 < 0 && (iComputeVerticalScrollOffset == 0 || !getMTouchScrollingChild())) {
                    float f4 = translationY - i2;
                    if (f4 > mBSViewRealHeight) {
                        f4 = mBSViewRealHeight;
                    }
                    setTranslationY(f4);
                }
            }
        }
        Function2<? super Float, ? super Float, Unit> function2 = this.x;
        if (function2 == null) {
            return;
        }
        function2.invoke(Float.valueOf(mBSViewRealHeight - getTranslationY()), Float.valueOf(mBSViewRealHeight));
    }
}
