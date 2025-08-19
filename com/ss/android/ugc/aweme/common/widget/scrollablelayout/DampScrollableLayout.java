package com.ss.android.ugc.aweme.common.widget.scrollablelayout;

import X.C0XNL;
import X.C10DX;
import X.C10UV;
import X.C1323980kRt;
import X.C290980BLx;
import X.InterfaceC1323930kRo;
import X.InterfaceC1323960kRr;
import X.InterfaceC1323970kRs;
import X.InterfaceC291660BOn;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS5S0102000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.ProfileOnMeasureOpt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class DampScrollableLayout extends LinearLayout implements C10UV, C10DX, InterfaceC291660BOn {
    public static final int L0 = UnitUtils.dp2px(1200.0d);
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final int F;
    public boolean G;
    public InterfaceC1323960kRr H;
    public boolean H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final ValueAnimator f9228J;
    public int K;
    public final List<View> L;
    public DmtTabLayout M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f9229O;
    public ViewGroup P;
    public boolean Q;
    public boolean R;
    public final List<InterfaceC1323930kRo> S;
    public InterfaceC1323930kRo T;
    public final C1323980kRt U;
    public final boolean V;
    public boolean W;
    public final Scroller a;
    public float b;
    public float c;
    public float d;
    public float e;
    public VelocityTracker f;
    public final int g;
    public final int h;
    public final int i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f9230m;
    public float n;
    public View o;
    public ViewPager p;
    public CardEntriesScrollView q;
    public CardEntriesScrollView r;
    public DIRECTION s;

    /* renamed from: t, reason: collision with root package name */
    public int f9231t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    public enum DIRECTION {
        UP,
        DOWN
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    public void setHelper(C1323980kRt c1323980kRt) {
    }

    public void setSticked(boolean z) {
    }

    @Override // X.C10UV
    public int getCurScrollY() {
        return this.A;
    }

    @Override // X.C10UV
    public C1323980kRt getHelper() {
        return this.U;
    }

    @Override // X.C10UV
    public int getMaxY() {
        return this.y;
    }

    @Override // X.C10UV
    public int getMinY() {
        return this.x;
    }

    @Override // X.C10UV
    public InterfaceC1323960kRr getMotionEventConsumer() {
        return this.H;
    }

    @Override // X.C10UV
    public int getTabsMarginTop() {
        return this.z;
    }

    @Override // X.C10UV
    public ViewParent getViewParent() {
        return getParent();
    }

    @Override // X.C10UV
    public final void tR() {
        this.a.forceFinished(true);
    }

    @Override // X.C10UV
    public final void aj() {
        if (this.A != 0) {
            scrollTo(0, 0);
        }
    }

    @Override // X.C10UV
    public final boolean ay() {
        if (this.A >= this.y) {
            return true;
        }
        return false;
    }

    @Override // X.C10UV
    public final boolean nx() {
        if (this.A < this.f9231t - this.z) {
            return true;
        }
        return false;
    }

    @Override // X.C10UV
    public final void ql() {
        scrollBy(0, Pl(0, this.y));
    }

    public final boolean LJFF() {
        CardEntriesScrollView cardEntriesScrollView = this.q;
        if (cardEntriesScrollView == null && this.r == null) {
            return false;
        }
        if (!cardEntriesScrollView.n && !cardEntriesScrollView.o) {
            CardEntriesScrollView cardEntriesScrollView2 = this.r;
            if (!cardEntriesScrollView2.n && !cardEntriesScrollView2.o) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C10UV
    public final void Kx() {
        this.s = DIRECTION.UP;
        this.a.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        this.a.computeScrollOffset();
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        invalidate();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        View view = this.o;
        if (view != null && !view.isClickable()) {
            this.o.setClickable(true);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewPager)) {
                ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                this.p = viewPager;
                viewPager.addOnPageChangeListener(this);
            }
        }
        super.onFinishInflate();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void computeScroll() {
        /*
            r10 = this;
            android.widget.Scroller r0 = r10.a
            boolean r0 = r0.computeScrollOffset()
            if (r0 == 0) goto Lbe
            android.widget.Scroller r0 = r10.a
            int r2 = r0.getCurrY()
            com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout$DIRECTION r0 = r10.s
            com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout$DIRECTION r3 = com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout.DIRECTION.UP
            r5 = 0
            if (r0 != r3) goto L3f
            boolean r0 = r10.ay()
            if (r0 == 0) goto Lb6
            android.widget.Scroller r0 = r10.a
            int r3 = r0.getFinalY()
            int r3 = r3 - r2
            android.widget.Scroller r0 = r10.a
            int r2 = r0.getDuration()
            android.widget.Scroller r0 = r10.a
            int r0 = r0.timePassed()
            int r2 = r2 - r0
            X.0kRt r1 = r10.U
            android.widget.Scroller r0 = r10.a
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r1.LIZJ(r0, r3, r2)
            r10.tR()
            return
        L3f:
            X.0kRt r0 = r10.U
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb2
            int r0 = r10.w
            int r1 = r2 - r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r10)
            int r0 = r0 + r1
            r10.scrollTo(r5, r0)
            android.widget.Scroller r0 = r10.a
            int r4 = r0.getFinalY()
            int r4 = r4 - r2
            android.widget.Scroller r0 = r10.a
            int r1 = r0.getDuration()
            android.widget.Scroller r0 = r10.a
            int r0 = r0.timePassed()
            int r1 = r1 - r0
            android.widget.Scroller r0 = r10.a
            if (r0 == 0) goto L6f
            if (r1 == 0) goto L6f
            int r5 = r4 / r1
        L6f:
            int r1 = java.lang.Math.abs(r5)
            r0 = 1
            if (r1 < r0) goto L8c
            android.widget.Scroller r0 = r10.a
            int r1 = r0.getFinalY()
            int r0 = r10.x
            int r1 = java.lang.Math.max(r1, r0)
            int r0 = r10.A
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            r0 = 5
            if (r1 >= r0) goto La8
        L8c:
            int r0 = r10.A
            if (r0 >= 0) goto La8
            android.widget.Scroller r0 = r10.a
            r0.abortAnimation()
            android.widget.Scroller r4 = r10.a
            r5 = 0
            int r6 = r10.A
            int r8 = -r6
            int r0 = java.lang.Math.abs(r6)
            int r9 = r0 * 2
            r7 = r5
            r4.startScroll(r5, r6, r7, r8, r9)
            r10.s = r3
            goto Lbc
        La8:
            int r1 = r10.A
            int r0 = r10.x
            if (r1 > r0) goto Lb2
            r10.tR()
            goto Lbc
        Lb2:
            r10.invalidate()
            goto Lbc
        Lb6:
            r10.scrollTo(r5, r2)
            r10.invalidate()
        Lbc:
            r10.w = r2
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout.computeScroll():void");
    }

    @Override // X.InterfaceC291660BOn
    public final void LIZIZ(boolean z) {
        this.H0 = z;
    }

    @Override // X.C10UV
    public final void QE(DmtTabLayout dmtTabLayout) {
        this.M = dmtTabLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.K = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // X.C10UV
    public void setConflictScrollableView(ViewGroup viewGroup) {
        this.P = viewGroup;
    }

    public void setCurScrollY(int i) {
        this.A = i;
    }

    public void setMaxY(int i) {
        this.y = i;
    }

    @Override // X.C10UV
    public void setMinY(int i) {
        this.x = i;
    }

    @Override // X.C10UV
    public void setMotionEventConsumer(InterfaceC1323960kRr interfaceC1323960kRr) {
        this.H = interfaceC1323960kRr;
    }

    @Override // X.C10UV
    public void setOnScrollListener(InterfaceC1323930kRo interfaceC1323930kRo) {
        this.T = interfaceC1323930kRo;
    }

    @Override // X.C10UV
    public void setPinOnSticked(boolean z) {
        this.f9229O = z;
    }

    @Override // X.C10DX
    public void setVerticalAnimationStatus(boolean z) {
        this.N = z;
    }

    @Override // X.C10UV
    public void settCardEntriesScrollView(CardEntriesScrollView cardEntriesScrollView) {
        this.q = cardEntriesScrollView;
    }

    @Override // X.C10UV
    public void settCardEntriesScrollViewV3(CardEntriesScrollView cardEntriesScrollView) {
        this.r = cardEntriesScrollView;
    }

    @Override // X.C10DX
    public final void LIZJ(View view) {
        ((ArrayList) this.L).remove(view);
    }

    @Override // X.C10UV
    public void setChildViewPager(ViewPager viewPager) {
        this.p = viewPager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(this);
        }
    }

    @Override // X.C10UV
    public void setTabsMarginTop(int i) {
        this.z = i;
        this.G = true;
    }

    @Override // X.C10UV
    public final void Fl(InterfaceC1323930kRo interfaceC1323930kRo) {
        if (interfaceC1323930kRo != null && ((CopyOnWriteArrayList) this.S).contains(interfaceC1323930kRo)) {
            ((CopyOnWriteArrayList) this.S).remove(interfaceC1323930kRo);
        }
    }

    @Override // X.C10DX
    public final void LIZ(View view) {
        if (((ArrayList) this.L).contains(view)) {
            return;
        }
        ((ArrayList) this.L).add(view);
    }

    @Override // X.C10UV
    public final void Yk(InterfaceC1323930kRo interfaceC1323930kRo) {
        if (interfaceC1323930kRo != null && !((CopyOnWriteArrayList) this.S).contains(interfaceC1323930kRo)) {
            ((CopyOnWriteArrayList) this.S).add(interfaceC1323930kRo);
        }
    }

    @Override // X.C10UV
    public void setCanScrollUp(boolean z) {
        if (z) {
            this.y = this.f9231t - this.z;
        }
        if (!this.G && this.R == z) {
            return;
        }
        this.R = z;
        if (!z) {
            this.y = 0;
        }
        this.G = false;
    }

    @Override // X.C10UV
    public void setMaxScrollHeight(int i) {
        int iMin = Math.min(i, this.f9231t - this.z);
        this.y = iMin;
        this.y = Math.max(iMin, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.scr2.dam", "com_ss_android_ugc_aweme_common_widget_scrollablelayout_DampScrollableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DampScrollableLayout(Context context) {
        super(context, null, 0);
        this.F = 10;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        this.f9228J = valueAnimatorOfInt;
        this.L = new ArrayList();
        this.N = false;
        this.f9229O = false;
        this.R = true;
        this.S = new CopyOnWriteArrayList();
        this.V = false;
        this.W = false;
        this.H0 = false;
        this.U = new C1323980kRt();
        this.a = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.g = viewConfiguration.getScaledTouchSlop();
        this.h = viewConfiguration.getScaledMinimumFlingVelocity();
        this.i = viewConfiguration.getScaledMaximumFlingVelocity();
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040d55});
        this.z = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0kRp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.a.I = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.I = false;
            }
        });
        this.V = ProfileOnMeasureOpt.LIZ();
    }

    @Override // X.C10UV
    public final void LJJIIJZLJL(boolean z) {
        long jMax;
        Float fValueOf = Float.valueOf(1.0f);
        Pair pair = new Pair(fValueOf, fValueOf);
        final Pair pair2 = new Pair(fValueOf, Float.valueOf(-3000.0f));
        if (z) {
            jMax = Math.max(this.y - (this.A / 2), 0);
        } else {
            jMax = 0;
        }
        Intrinsics.checkNotNullParameter(this, "targetView");
        if (jMax <= 0) {
            dispatchTouchEvent(C290980BLx.LIZ(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), 0));
            dispatchTouchEvent(C290980BLx.LIZ(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue(), 2));
            dispatchTouchEvent(C290980BLx.LIZ(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue(), 1));
        } else {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<Pair<? extends Float, ? extends Float>>() { // from class: X.04Em
                @Override // android.animation.TypeEvaluator
                public final Pair<? extends Float, ? extends Float> evaluate(float f, Pair<? extends Float, ? extends Float> pair3, Pair<? extends Float, ? extends Float> pair4) {
                    Pair<? extends Float, ? extends Float> pair5 = pair3;
                    Pair<? extends Float, ? extends Float> pair6 = pair4;
                    if (pair5 != null && pair6 != null) {
                        return new Pair<>(Float.valueOf(((pair6.getFirst().floatValue() - pair5.getFirst().floatValue()) * f) + pair5.getFirst().floatValue()), Float.valueOf(((pair6.getSecond().floatValue() - pair5.getSecond().floatValue()) * f) + pair5.getSecond().floatValue()));
                    }
                    return new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
                }
            }, pair, pair2);
            valueAnimatorOfObject.addUpdateListener(new AUListenerS193S0100000_6(this, 22));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0BLw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.dispatchTouchEvent(C290980BLx.LIZ(pair2.getFirst().floatValue(), pair2.getSecond().floatValue(), 3));
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.dispatchTouchEvent(C290980BLx.LIZ(pair2.getFirst().floatValue(), pair2.getSecond().floatValue(), 1));
                }
            });
            dispatchTouchEvent(C290980BLx.LIZ(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), 0));
            valueAnimatorOfObject.setDuration(jMax);
            valueAnimatorOfObject.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01bf A[Catch: IllegalArgumentException -> 0x03a6, TryCatch #0 {IllegalArgumentException -> 0x03a6, blocks: (B:19:0x002d, B:22:0x0034, B:167:0x0304, B:35:0x0069, B:37:0x006d, B:38:0x0073, B:40:0x007f, B:41:0x0085, B:42:0x008d, B:44:0x0093, B:45:0x00a0, B:47:0x00a4, B:50:0x00aa, B:51:0x00af, B:52:0x00b3, B:56:0x00c3, B:60:0x00db, B:62:0x00f9, B:64:0x00ff, B:66:0x0105, B:68:0x0109, B:72:0x0114, B:76:0x011d, B:78:0x0121, B:79:0x0126, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:86:0x014a, B:88:0x0150, B:92:0x015f, B:94:0x0163, B:96:0x0169, B:98:0x0171, B:100:0x0175, B:101:0x0178, B:103:0x017c, B:105:0x0182, B:106:0x018a, B:108:0x01b3, B:109:0x01bf, B:111:0x01da, B:118:0x01fa, B:113:0x01e0, B:114:0x01e8, B:116:0x01ee, B:121:0x0209, B:123:0x020f, B:126:0x021e, B:128:0x022f, B:130:0x0233, B:131:0x0236, B:133:0x023a, B:135:0x023e, B:137:0x0243, B:139:0x0251, B:141:0x0259, B:160:0x02ed, B:162:0x02f3, B:164:0x02f7, B:166:0x02fd, B:168:0x0309, B:171:0x030f, B:173:0x0313, B:175:0x0317, B:177:0x032c, B:179:0x0332, B:183:0x0342, B:185:0x0347, B:187:0x034d, B:189:0x0353, B:191:0x0357, B:184:0x0345, B:192:0x0374, B:194:0x0378, B:196:0x037e, B:143:0x026c, B:147:0x02af, B:149:0x02b6, B:150:0x02bc, B:152:0x02c2, B:154:0x02c8, B:155:0x02d6, B:157:0x02da, B:158:0x02e0, B:159:0x02e9), top: B:202:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0208 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x026c A[Catch: IllegalArgumentException -> 0x03a6, TryCatch #0 {IllegalArgumentException -> 0x03a6, blocks: (B:19:0x002d, B:22:0x0034, B:167:0x0304, B:35:0x0069, B:37:0x006d, B:38:0x0073, B:40:0x007f, B:41:0x0085, B:42:0x008d, B:44:0x0093, B:45:0x00a0, B:47:0x00a4, B:50:0x00aa, B:51:0x00af, B:52:0x00b3, B:56:0x00c3, B:60:0x00db, B:62:0x00f9, B:64:0x00ff, B:66:0x0105, B:68:0x0109, B:72:0x0114, B:76:0x011d, B:78:0x0121, B:79:0x0126, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:86:0x014a, B:88:0x0150, B:92:0x015f, B:94:0x0163, B:96:0x0169, B:98:0x0171, B:100:0x0175, B:101:0x0178, B:103:0x017c, B:105:0x0182, B:106:0x018a, B:108:0x01b3, B:109:0x01bf, B:111:0x01da, B:118:0x01fa, B:113:0x01e0, B:114:0x01e8, B:116:0x01ee, B:121:0x0209, B:123:0x020f, B:126:0x021e, B:128:0x022f, B:130:0x0233, B:131:0x0236, B:133:0x023a, B:135:0x023e, B:137:0x0243, B:139:0x0251, B:141:0x0259, B:160:0x02ed, B:162:0x02f3, B:164:0x02f7, B:166:0x02fd, B:168:0x0309, B:171:0x030f, B:173:0x0313, B:175:0x0317, B:177:0x032c, B:179:0x0332, B:183:0x0342, B:185:0x0347, B:187:0x034d, B:189:0x0353, B:191:0x0357, B:184:0x0345, B:192:0x0374, B:194:0x0378, B:196:0x037e, B:143:0x026c, B:147:0x02af, B:149:0x02b6, B:150:0x02bc, B:152:0x02c2, B:154:0x02c8, B:155:0x02d6, B:157:0x02da, B:158:0x02e0, B:159:0x02e9), top: B:202:0x002d }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C10UV
    public final void qz(long j, Runnable runnable) {
        TimonTransmit.android_view_View_postDelayed(this, runnable, j);
    }

    @Override // android.view.View, X.C10UV
    public final void scrollBy(int i, int i2) {
        int iPl = Pl(i, i2);
        if (iPl != 0) {
            super.scrollBy(0, iPl);
        }
    }

    @Override // android.view.View, X.C10UV
    public final void scrollTo(int i, int i2) {
        int i3 = this.y;
        if (i2 >= i3 || i2 <= (i3 = this.x)) {
            i2 = i3;
        }
        LIZLLL(i, i2);
    }

    public final void LJ(int i, int i2) {
        if (i == i2) {
            return;
        }
        this.I = true;
        this.f9228J.cancel();
        this.f9228J.removeAllUpdateListeners();
        this.f9228J.addUpdateListener(new AUListenerS5S0102000_28(this, i2, i, 0));
        this.f9228J.setDuration((Math.abs(i - i2) * 1000) / L0);
        this.f9228J.start();
    }

    @Override // X.C10UV
    public final void smoothScrollBy(int i, int i2) {
        if (i2 >= 0) {
            this.s = DIRECTION.UP;
        } else {
            this.s = DIRECTION.DOWN;
        }
        this.a.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, i2, Math.abs(i2));
        this.a.computeScrollOffset();
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(int i, int i2) {
        setCurScrollY(i2);
        InterfaceC1323930kRo interfaceC1323930kRo = this.T;
        if (interfaceC1323930kRo != 0) {
            if (interfaceC1323930kRo instanceof AbsFragment) {
                if (((AbsFragment) interfaceC1323930kRo).isViewValid()) {
                    this.T.onScroll(i2, this.y);
                }
            } else {
                interfaceC1323930kRo.onScroll(i2, this.y);
            }
        }
        Iterator it = ((CopyOnWriteArrayList) this.S).iterator();
        while (it.hasNext()) {
            ((InterfaceC1323930kRo) it.next()).onScroll(i2, this.y);
        }
        if (i2 == 0 || i2 <= this.y) {
            this.I = false;
        }
        super.scrollTo(i, i2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, 0, 0, 0);
            this.f9231t = this.o.getMeasuredHeight();
        }
        if (this.V) {
            KeyEvent.Callback callback = this.o;
            if (callback instanceof InterfaceC1323970kRs) {
                ((InterfaceC1323970kRs) callback).LLJILJIL();
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + (this.f9231t - this.z), 1073741824));
        if (this.V) {
            KeyEvent.Callback callback2 = this.o;
            if (callback2 instanceof InterfaceC1323970kRs) {
                ((InterfaceC1323970kRs) callback2).LLLLJI();
            }
        }
        if (!this.W) {
            this.y = this.f9231t - this.z;
            this.W = true;
        }
        this.I = false;
    }

    @Override // X.C10UV
    public final int Pl(int i, int i2) {
        int i3;
        View viewLIZ;
        if (this.A > this.y) {
            if (i2 < 0 && Math.abs(i) < this.g) {
                int i4 = this.A;
                int i5 = this.y;
                if (i4 < i5) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smoothResetTab but curY < maxYcurY:");
                    sb.append(i4);
                    sb.append("maxY:");
                    sb.append(i5);
                    CrashlyticsWrapper.logException(new RuntimeException(StringBuilderCache.release(sb)));
                    LIZLLL(0, 0);
                } else {
                    C1323980kRt c1323980kRt = this.U;
                    if (c1323980kRt == null || ((viewLIZ = c1323980kRt.LIZ()) != null && (!(viewLIZ instanceof AdapterView) ? !(!(viewLIZ instanceof RecyclerView) || ((ViewGroup) viewLIZ).getChildCount() != 0) : ((ViewGroup) viewLIZ).getChildCount() == 0))) {
                        LJ(i4, 0);
                        return 0;
                    }
                    LJ(i4, i5);
                    return 0;
                }
            }
            return 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (i2 < 0 && (i3 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i2) < 0) {
            i2 = (int) (i2 * 1.2f * (1.0f - ((1.0f / this.x) * i3)));
        }
        int i6 = i2 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int i7 = this.y;
        if (i6 >= i7 || i6 <= (i7 = this.x)) {
            i6 = i7;
        }
        return i6 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
    }

    public final boolean LJI(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i3;
        int measuredHeight = view.getMeasuredHeight() + i4;
        if (i2 < i4 || i2 > measuredHeight || i < i3 || i > measuredWidth) {
            return false;
        }
        return true;
    }
}
