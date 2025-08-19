package com.bytedance.ies.ugc.aweme.dito.view;

import X.C16WM;
import X.C16WP;
import X.C1913250zmK;
import X.C1916670zrq;
import Y.ASListenerS25S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DitoNestedParentRecyclerView extends C16WM implements NestedScrollingParent3, NestedScrollingParent2 {
    public float h;
    public int i;
    public ViewGroup j;
    public ViewGroup k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f7673m;
    public final int[] n;
    public final int[] o;
    public final NestedScrollingParentHelper p;
    public boolean q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f7674t;

    public final boolean getNeedForbidNestedScroll() {
        return this.q;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.p.getNestedScrollAxes();
    }

    private final boolean getFixNestedClickError() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    private final ASListenerS25S0100000_37 getMNestedChildScrollListener() {
        return (ASListenerS25S0100000_37) this.s.getValue();
    }

    public final void LJJIIZ() {
        RecyclerView recyclerViewLJJIFFI = LJJIFFI();
        if (recyclerViewLJJIFFI != null) {
            recyclerViewLJJIFFI.scrollToPosition(0);
        }
        setNestedTotalScrollY(0);
        this.h = 0.0f;
        this.i = 0;
        int[] iArr = this.n;
        iArr[0] = 0;
        iArr[1] = 0;
        int[] iArr2 = this.o;
        iArr2[0] = 0;
        iArr2[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView LJJIFFI() {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView r4 = r5.l
            if (r4 != 0) goto L18
            android.view.ViewGroup r0 = r5.j
            androidx.recyclerview.widget.RecyclerView r1 = r5.LJJI(r0)
            r5.l = r1
            if (r1 == 0) goto L15
            Y.ASListenerS25S0100000_37 r0 = r5.getMNestedChildScrollListener()
            r1.addOnScrollListener(r0)
        L15:
            androidx.recyclerview.widget.RecyclerView r0 = r5.l
            return r0
        L18:
            android.view.ViewGroup r0 = r5.j
            android.view.ViewGroup r2 = r5.k
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L3e
            boolean r0 = r0.isAttachedToWindow()
            if (r0 != r1) goto L3e
            boolean r0 = r4.isAttachedToWindow()
            if (r0 != 0) goto L3e
        L2c:
            android.view.ViewGroup r0 = r5.j
            androidx.recyclerview.widget.RecyclerView r1 = r5.LJJI(r0)
            r5.l = r1
            if (r1 == 0) goto L15
            Y.ASListenerS25S0100000_37 r0 = r5.getMNestedChildScrollListener()
            r1.addOnScrollListener(r0)
            goto L15
        L3e:
            com.bytedance.ies.ugc.aweme.dito.Dito r0 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ
            com.bytedance.ies.ugc.aweme.dito.settings.DitoSettings r0 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZJ()
            boolean r0 = r0.getPagerMultiTabFix()
            if (r0 == 0) goto L15
            boolean r0 = r2 instanceof com.bytedance.ies.ugc.aweme.dito.view.DitoViewPagerView
            if (r0 == 0) goto L15
            android.graphics.Rect r0 = r5.f7673m
            r4.getGlobalVisibleRect(r0)
            android.graphics.Rect r2 = r5.f7673m
            int r1 = r5.getWidth()
            int r0 = r5.getHeight()
            boolean r0 = r2.intersect(r3, r3, r1, r0)
            if (r0 != 0) goto L15
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerView.LJJIFFI():androidx.recyclerview.widget.RecyclerView");
    }

    public final void setNeedForbidNestedScroll(boolean z) {
        this.q = z;
    }

    public final void LJJIIJZLJL(String str) {
        C1916670zrq.LIZ.e("NestedParentRecycler", str);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void smoothScrollToPosition(int i) {
        LJJIIZ();
        super.smoothScrollToPosition(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        onStopNestedScroll(target, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildAttachedToWindow(View child) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(child, "child");
        ViewGroup viewGroupLJJII = LJJII(child);
        if (viewGroupLJJII != null) {
            if (child instanceof ViewGroup) {
                viewGroup = (ViewGroup) child;
            } else {
                viewGroup = null;
            }
            this.j = viewGroup;
            this.k = viewGroupLJJII;
        }
    }

    @Override // X.C16WM
    public final void LJJ(int i) {
        RecyclerView recyclerViewLJJIFFI;
        if (i > 0 && (recyclerViewLJJIFFI = LJJIFFI()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFlingEnd fling child velocityY: ");
            sb.append(i);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            recyclerViewLJJIFFI.fling(0, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ViewGroup LJJII(View view) {
        if (view != 0 && (view instanceof ViewGroup)) {
            if ((view instanceof C16WP) && ((C16WP) view).LJI()) {
                return (ViewGroup) view;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                ViewGroup viewGroupLJJII = LJJII(viewGroup.getChildAt(childCount));
                if (viewGroupLJJII != null) {
                    return viewGroupLJJII;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildDetachedFromWindow(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.j) {
            LJJIIJZLJL("onChildDetachedFromWindow mContentView");
            this.j = null;
            this.k = null;
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(getMNestedChildScrollListener());
            }
            this.l = null;
        }
    }

    public final RecyclerView LJJI(View view) {
        DitoViewPagerView ditoViewPagerView;
        C1913250zmK adapter;
        WeakHashMap<Integer, Fragment> weakHashMap;
        Fragment fragment;
        View view2;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        if (view != null && view.getVisibility() == 0) {
            if ((view instanceof RecyclerView) && (layoutManager = (recyclerView = (RecyclerView) view).getLayoutManager()) != null && layoutManager.canScrollVertically()) {
                return recyclerView;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            Dito dito = Dito.LIZ;
            if (Dito.LIZJ().getPagerMultiTabFix() && (view instanceof DitoViewPagerView) && (adapter = (ditoViewPagerView = (DitoViewPagerView) view).getAdapter()) != null && (weakHashMap = adapter.c) != null && (fragment = weakHashMap.get(Integer.valueOf(ditoViewPagerView.getViewPager().getCurrentItem()))) != null && (view2 = fragment.getView()) != null) {
                return LJJI(view2);
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                RecyclerView recyclerViewLJJI = LJJI(viewGroup.getChildAt(childCount));
                if (recyclerViewLJJI != null) {
                    return recyclerViewLJJI;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            androidx.recyclerview.widget.RecyclerView r1 = r6.LJJIFFI()
            if (r1 == 0) goto L72
            boolean r0 = r1.isAttachedToWindow()
            if (r0 == 0) goto L72
            int r4 = r6.LJJIIJ(r1, r6)
            int r3 = r6.LJJIII(r1, r6)
            int r2 = r1.getWidth()
            int r2 = r2 + r3
            int r1 = r1.getHeight()
            int r1 = r1 + r4
            android.graphics.Rect r0 = r6.f7674t
            r0.set(r3, r4, r2, r1)
            android.graphics.Rect r2 = r6.f7674t
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
            boolean r2 = r2.contains(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "nestedScrollChildBounds:"
            r1.append(r0)
            android.graphics.Rect r0 = r6.f7674t
            r1.append(r0)
            java.lang.String r0 = ",isTouchInChildArea:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.LJJIIJZLJL(r0)
            if (r2 == 0) goto L72
            java.lang.String r0 = "onInterceptTouchEvent isTouchInChildArea"
            r6.LJJIIJZLJL(r0)
            int r1 = r6.getScrollState()
            r0 = 2
            if (r1 != r0) goto L66
            r6.stopScroll()
        L66:
            r0 = 0
        L67:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L96
            boolean r5 = r0.booleanValue()
            goto L77
        L72:
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L67
        L77:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L89
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L95
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L89
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L95
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L89
            return r5
        L89:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.dit.v.DitoNestedParentRecyclerView"
            java.lang.String r0 = "com_bytedance_ies_ugc_aweme_dito_view_DitoNestedParentRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L95:
            return r5
        L96:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // X.C16WM, androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DitoNestedParentRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int LJJIII(View view, ViewGroup viewGroup) {
        View view2;
        if (view == null) {
            return 0;
        }
        if (view.getParent() == viewGroup) {
            return view.getLeft();
        }
        int left = view.getLeft();
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        return LJJIII(view2, viewGroup) + left;
    }

    public final int LJJIIJ(View view, ViewGroup viewGroup) {
        View view2;
        if (view == null) {
            return 0;
        }
        if (view.getParent() == viewGroup) {
            return view.getTop();
        }
        int top = view.getTop();
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        return LJJIIJ(view2, viewGroup) + top;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll type: ");
        sb.append(i);
        sb.append(", scrollState: ");
        sb.append(getScrollState());
        LJJIIJZLJL(StringBuilderCache.release(sb));
        if ((i == 0 && getScrollState() == 2) || getFixNestedClickError()) {
            LJJIIJZLJL("onStopNestedScroll stop it");
            stopScroll();
        }
        this.p.onStopNestedScroll(target, i);
        stopNestedScroll(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScrollAccepted(child, target, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return onStartNestedScroll(child, target, i, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoNestedParentRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOverScrollMode(0);
        this.f7673m = new Rect();
        this.n = new int[2];
        this.o = new int[2];
        this.p = new NestedScrollingParentHelper(this);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(132));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 111));
        this.f7674t = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        onNestedPreScroll(target, i, i2, consumed, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.p.onNestedScrollAccepted(child, target, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedFling velocityY: ");
        sb.append(f2);
        sb.append(", consumed: ");
        sb.append(z);
        LJJIIJZLJL(StringBuilderCache.release(sb));
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        fling(0, (int) f2);
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartNestedScroll type: ");
        sb.append(i2);
        sb.append(", scrollState: ");
        sb.append(getScrollState());
        LJJIIJZLJL(StringBuilderCache.release(sb));
        boolean z = false;
        if (this.q) {
            return false;
        }
        if ((i & 2) != 0) {
            z = true;
            if (i2 == 0 && getScrollState() == 2) {
                stopScroll();
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScroll(target, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (!dispatchNestedPreScroll(i, i2, consumed, null, i3) && i2 > 0 && !(!canScrollVertically(1))) {
            int[] iArr = this.n;
            iArr[1] = 0;
            LJIJJLI(i2, iArr);
            consumed[1] = this.n[1];
            if (i3 == 0) {
                i4 = 1;
            } else {
                i4 = 2;
            }
            setScrollState(i4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNestedPreScroll dy:");
            sb.append(i2);
            sb.append(", consumedY: ");
            sb.append(consumed[1]);
            sb.append(", type:");
            sb.append(i3);
            LJJIIJZLJL(StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScroll(target, i, i2, i3, i4, i5, this.o);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i4 != 0) {
            int[] iArr = this.n;
            iArr[1] = 0;
            LJIJJLI(i4, iArr);
            int i6 = this.n[1];
            consumed[1] = consumed[1] + i6;
            int i7 = i4 - i6;
            dispatchNestedScroll(0, i6, 0, i7, null, i5, consumed);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNestedScrollInternal dyUnconsumed:");
            sb.append(i4);
            sb.append(", consumedY:");
            sb.append(i6);
            sb.append(", myUnconsumedY:");
            sb.append(i7);
            sb.append(", type:");
            sb.append(i5);
            LJJIIJZLJL(StringBuilderCache.release(sb));
            if (i4 < 0 && i5 == 0) {
                setScrollState(1);
            }
        }
    }
}
