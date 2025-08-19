package com.bytedance.android.shopping.store.home.view;

import X.C0XNL;
import X.C602190Ncs;
import X.InterfaceC602350Nd8;
import X.InterfaceC602790Ndq;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TopSheetLayout extends LinearLayout {
    public ArrayList<View> a;
    public View b;
    public final Scroller c;
    public WeakReference<View> d;
    public InterfaceC602790Ndq e;
    public boolean f;
    public boolean g;
    public final int h;
    public int i;
    public int j;
    public final VelocityTracker k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7250m;
    public boolean n;
    public final ArrayList<Integer> o;
    public boolean p;
    public InterfaceC602350Nd8 q;
    public RecyclerView r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public View f7251t;
    public final ASListenerS7S0100000_14 u;
    public final int v;
    public boolean w;
    public final int[] x;
    public int y;
    public boolean z;

    public final View getContentView() {
        return this.b;
    }

    public final boolean getEnableInternalScroll() {
        return this.n;
    }

    public final boolean getEnableSetNestedScrollView() {
        return this.p;
    }

    public final boolean getEnableSheetScroll() {
        return this.f7250m;
    }

    public final InterfaceC602790Ndq getOnTopSheetOffsetChangeListener() {
        return this.e;
    }

    public final InterfaceC602350Nd8 getScrollListener() {
        return this.q;
    }

    public final boolean getSlideByHand() {
        return this.w;
    }

    public final View getTargetChild() {
        return this.f7251t;
    }

    public final ArrayList<View> getTopSheetViews() {
        return this.a;
    }

    private final int getTopSheetViewHeight() {
        Iterator<View> it = this.a.iterator();
        int iLJ = 0;
        while (it.hasNext()) {
            iLJ += LJ(it.next());
        }
        return iLJ;
    }

    private final View getCurrentSheetView() {
        int size = this.a.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            View childAt = getChildAt(i);
            View childAt2 = getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
            int iLJ = LJ(childAt2) + i2;
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            if (i2 <= iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= iLJ) {
                return childAt;
            }
            i++;
            i2 = iLJ;
        }
        return null;
    }

    public final void LJII() {
        this.c.abortAnimation();
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        this.c.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), this.v);
        invalidate();
        LIZIZ();
    }

    public final void LIZIZ() {
        if (getTopSheetViewHeight() > 0.0f && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= getTopSheetViewHeight()) {
            InterfaceC602790Ndq interfaceC602790Ndq = this.e;
            if (interfaceC602790Ndq != null) {
                interfaceC602790Ndq.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / getTopSheetViewHeight(), this.w);
            }
            View currentSheetView = getCurrentSheetView();
            if (currentSheetView == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            currentSheetView.getY();
            if (LJ(currentSheetView) != 0) {
                LJ(currentSheetView);
            }
            Integer numLJFF = LJFF(currentSheetView);
            if (numLJFF != null) {
                numLJFF.intValue();
                InterfaceC602790Ndq interfaceC602790Ndq2 = this.e;
                if (interfaceC602790Ndq2 != null) {
                    interfaceC602790Ndq2.LIZ(currentSheetView);
                }
            }
        }
    }

    public final void LJI() {
        View currentSheetView;
        int i;
        Integer numLJFF;
        int iIntValue;
        if (!this.c.isFinished() || (currentSheetView = getCurrentSheetView()) == null) {
            return;
        }
        int iLJ = LJ(currentSheetView);
        View childAt = currentSheetView;
        while (CollectionsKt___CollectionsKt.contains(this.o, LJFF(childAt)) && (numLJFF = LJFF(childAt)) != null && (iIntValue = numLJFF.intValue() + 1) < getChildCount() && (childAt = getChildAt(iIntValue)) != null) {
            iLJ += LJ(childAt);
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = (int) (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - currentSheetView.getY());
        if (1 <= iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < iLJ / 2) {
            i = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        } else if (iLJ / 2 > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= iLJ) {
            return;
        } else {
            i = iLJ - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        }
        if (i != 0) {
            this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            this.c.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, i);
            invalidate();
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        View view;
        super.computeScroll();
        if (this.c.computeScrollOffset()) {
            this.z = true;
            int currY = this.c.getCurrY() - this.y;
            this.y = this.c.getCurrY();
            WeakReference<View> weakReference = this.d;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            int[] iArr = this.x;
            iArr[0] = 0;
            iArr[1] = 0;
            LJIIIIZZ(currY, view, iArr);
            if (view != null) {
                int i = currY - this.x[1];
                if (view.canScrollVertically(i)) {
                    try {
                        view.scrollBy(0, i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.TopSheetLayout", "com8scr1", "java/lang/Exception", ProfileManager.VERSION);
                        ECLogService.INSTANCE.tag("shop.topsheetlayout").e(e.getMessage(), e);
                    }
                }
            }
            invalidate();
        }
        if (this.z && this.c.isFinished()) {
            this.z = false;
            this.d = null;
            LJI();
            if (this.r != null && this.s != 0) {
                LIZJ(0);
            }
        }
    }

    public final void setContentView(View view) {
        this.b = view;
    }

    public final void setEnableInternalScroll(boolean z) {
        this.n = z;
    }

    public final void setEnableSetNestedScrollView(boolean z) {
        this.p = z;
    }

    public final void setEnableSheetScroll(boolean z) {
        this.f7250m = z;
    }

    public final void setOnTopSheetOffsetChangeListener(InterfaceC602790Ndq interfaceC602790Ndq) {
        this.e = interfaceC602790Ndq;
    }

    public final void setScrollListener(InterfaceC602350Nd8 interfaceC602350Nd8) {
        this.q = interfaceC602350Nd8;
    }

    public final void setSlideByHand(boolean z) {
        this.w = z;
    }

    public final void setTargetChild(View view) {
        this.f7251t = view;
    }

    public final void setTopSheetViews(ArrayList<View> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.a = arrayList;
    }

    public final void LIZJ(int i) {
        this.s = i;
        InterfaceC602350Nd8 interfaceC602350Nd8 = this.q;
        if (interfaceC602350Nd8 != null) {
            interfaceC602350Nd8.onScrollStateChanged(i);
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if ((i >= 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) != 0) && this.f7250m) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.onStopNestedScroll(child);
        this.g = false;
        LJI();
    }

    public static int LJ(View view) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        } else {
            i = 0;
        }
        return height + i;
    }

    public final Integer LJFF(View view) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (Intrinsics.areEqual(getChildAt(i), view)) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    public final void LIZ(boolean z) {
        this.c.abortAnimation();
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        this.c.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, getTopSheetViewHeight() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), this.v);
        invalidate();
        this.w = z;
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getAction()
            r2 = 2
            r4 = 1
            if (r0 != 0) goto L1e
            r1 = 0
            r6.f7251t = r1
            android.widget.Scroller r0 = r6.c
            r0.abortAnimation()
            r6.d = r1
            int r0 = r6.s
            if (r0 != r2) goto L1e
            r6.LIZJ(r4)
        L1e:
            boolean r0 = r6.g
            r5 = 0
            if (r0 != 0) goto L4a
            int r1 = r7.getAction()
            if (r1 != r2) goto L38
            boolean r0 = r6.f
            if (r0 == 0) goto L38
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto Lce
            boolean r5 = r0.booleanValue()
            goto Laf
        L38:
            boolean r0 = super.onInterceptTouchEvent(r7)
            if (r0 != 0) goto L2d
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            if (r0 != 0) goto L4c
            boolean r0 = r6.canScrollVertically(r4)
            if (r0 != 0) goto L4c
        L4a:
            r4 = 0
            goto L2d
        L4c:
            if (r1 == 0) goto L94
            if (r1 != r2) goto L86
            android.view.VelocityTracker r0 = r6.k
            r0.addMovement(r7)
            float r0 = r7.getY()
            int r3 = (int) r0
            int r2 = r6.i
            int r2 = r2 - r3
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            int r0 = r6.getTopSheetViewHeight()
            if (r1 != r0) goto L89
            android.view.View r0 = r6.f7251t
            if (r0 == 0) goto L89
            boolean r0 = r0.canScrollVertically(r2)
            if (r0 != r4) goto L89
            r6.f = r5
        L73:
            int r0 = r6.s
            if (r0 == r4) goto L84
            boolean r0 = r6.f
            if (r0 == 0) goto L84
            boolean r0 = r6.canScrollVertically(r2)
            if (r0 == 0) goto L84
            r6.LIZJ(r4)
        L84:
            r6.j = r3
        L86:
            boolean r4 = r6.f
            goto L2d
        L89:
            int r1 = java.lang.Math.abs(r2)
            int r0 = r6.h
            if (r1 <= r0) goto L73
            r6.f = r4
            goto L73
        L94:
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.i = r0
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.j = r0
            r6.f = r5
            android.view.VelocityTracker r0 = r6.k
            r0.clear()
            android.view.VelocityTracker r0 = r6.k
            r0.addMovement(r7)
            goto L86
        Laf:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc1
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lcd
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc1
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lcd
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lc1
            return r5
        Lc1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sto.hom.v.TopSheetLayout"
            java.lang.String r0 = "com_bytedance_android_shopping_store_home_view_TopSheetLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lcd:
            return r5
        Lce:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.view.TopSheetLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (this.f7250m) {
            int action = ev.getAction();
            this.k.addMovement(ev);
            if (action != 1) {
                if (action != 2) {
                    if (action == 1) {
                    }
                } else {
                    int y = (int) (this.j - ev.getY());
                    int[] iArr = this.x;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    LJIIIIZZ(y, this.f7251t, iArr);
                    View view = this.f7251t;
                    if (view != null) {
                        view.scrollBy(0, y - this.x[1]);
                    }
                    this.j = (int) ev.getY();
                    if (this.s != 1 && Math.abs(y) > this.h && canScrollVertically(y)) {
                        LIZJ(1);
                    }
                }
            } else {
                this.k.computeCurrentVelocity(1000, this.l);
                LIZLLL(-this.k.getYVelocity(), this.f7251t);
            }
            if (this.c.isFinished()) {
                LJI();
            }
        }
        this.w = true;
        if (super.onTouchEvent(ev) || this.f7250m) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.TopSheetLayout", "com_bytedance_android_shopping_store_home_view_TopSheetLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(float f, View view) {
        if (view != null) {
            this.d = new WeakReference<>(view);
        }
        int i = (int) f;
        if (canScrollVertically(i)) {
            this.c.abortAnimation();
            this.c.fling(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, i, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
            this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            invalidate();
            if (this.r != null && this.s != 2) {
                LIZJ(2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopSheetLayout(Context context, AttributeSet attributeSet) {
        long jLIZ;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.c = new Scroller(context, new AccelerateDecelerateInterpolator());
        this.k = VelocityTracker.obtain();
        this.f7250m = true;
        this.n = true;
        this.o = new ArrayList<>();
        this.u = new ASListenerS7S0100000_14(this, 10);
        C602190Ncs c602190NcsLJFF = ECStoreSettings.LJFF();
        if (c602190NcsLJFF != null) {
            jLIZ = c602190NcsLJFF.LIZ();
        } else {
            jLIZ = 500;
        }
        this.v = (int) jLIZ;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.l = viewConfiguration.getScaledMaximumFlingVelocity();
        this.h = viewConfiguration.getScaledTouchSlop();
        setOrientation(1);
        this.x = new int[2];
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getChildCount() >= 2) {
            this.a.clear();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (i3 < getChildCount() - 1) {
                    this.a.add(childAt);
                } else {
                    this.b = childAt;
                }
                measureChild(childAt, i, i2);
            }
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        throw new IllegalArgumentException("child count must >= 2");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.f7250m) {
            return false;
        }
        LIZLLL(f2, target);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.f7250m || i != 2) {
            return false;
        }
        this.g = true;
        return true;
    }

    public final void LJIIIIZZ(int i, View view, int[] iArr) {
        int topSheetViewHeight;
        if (getTopSheetViewHeight() > 0 && i != 0 && this.n) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) >= getTopSheetViewHeight()) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) == getTopSheetViewHeight()) {
                    if (view != null && view.canScrollVertically(i)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i > getTopSheetViewHeight()) {
                topSheetViewHeight = getTopSheetViewHeight() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            } else {
                topSheetViewHeight = i;
            }
            if (i + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < 0) {
                topSheetViewHeight = -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            }
            scrollBy(0, topSheetViewHeight);
            if (iArr != null) {
                iArr[1] = topSheetViewHeight;
            }
            if (topSheetViewHeight == 0) {
                return;
            }
            this.w = true;
            LIZIZ();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if ((target instanceof ECHybridRecyclerView) && this.p) {
            if (!Intrinsics.areEqual(target, this.r)) {
                ((RecyclerView) target).addOnScrollListener(this.u);
                this.r = (RecyclerView) target;
            }
        } else {
            RecyclerView recyclerView = this.r;
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(this.u);
            }
            this.r = null;
        }
        LJIIIIZZ(i2, target, consumed);
    }
}
