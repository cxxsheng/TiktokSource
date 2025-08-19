package com.bytedance.ies.ugc.aweme.dito.view;

import X.C0XNL;
import X.C16WM;
import X.C16WN;
import X.C16WP;
import X.InterfaceC1917910ztq;
import Y.ASListenerS25S0100000_37;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class DitoNestedParentRecyclerViewV2 extends C16WM implements NestedScrollingParent3 {
    public final int[] h;
    public final Rect i;
    public final HashMap<String, Rect> j;
    public final Rect k;
    public final LinkedHashMap<View, C16WP> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7675m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public boolean q;
    public C16WN r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7676t;
    public View u;
    public final Lazy v;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    public final boolean getDisableNestedResetToEdge() {
        return this.q;
    }

    private final ASListenerS25S0100000_37 getNestedChildScrollListener() {
        return (ASListenerS25S0100000_37) this.f7676t.getValue();
    }

    private final NestedScrollingParentHelper getNestedScrollingParentHelper() {
        return (NestedScrollingParentHelper) this.f7675m.getValue();
    }

    public final Method getSetScrollStateMethod() {
        return (Method) this.v.getValue();
    }

    private final Rect getCurrentVisibleBounds() {
        Rect rectLIZIZ;
        InterfaceC1917910ztq ditoNestedRecycleViewExtension = getDitoNestedRecycleViewExtension();
        if (ditoNestedRecycleViewExtension == null || (rectLIZIZ = ditoNestedRecycleViewExtension.LIZIZ(this)) == null) {
            getGlobalVisibleRect(this.k);
            return this.k;
        }
        return rectLIZIZ;
    }

    public final void setDisableNestedResetToEdge(boolean z) {
        this.q = z;
    }

    public final void setScrollFromFling(boolean z) {
        this.s = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ev.getActionMasked();
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJJII(View view) {
        ScrollingView scrollingView;
        if ((view instanceof ScrollingView) && (scrollingView = (ScrollingView) view) != null) {
            return (scrollingView.computeVerticalScrollRange() - scrollingView.computeVerticalScrollExtent()) - scrollingView.computeVerticalScrollOffset();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildAttachedToWindow(View child) {
        C16WP c16wpLJJIIZ;
        Intrinsics.checkNotNullParameter(child, "child");
        super.onChildAttachedToWindow(child);
        if (!this.l.containsKey(child) && (c16wpLJJIIZ = LJJIIZ(child)) != null) {
            this.l.put(child, c16wpLJJIIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C16WP LJJIIZ(View view) {
        C16WP c16wp;
        if (view != 0 && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if ((viewGroup instanceof C16WP) && (c16wp = (C16WP) viewGroup) != null && c16wp.LJI()) {
                return (C16WP) view;
            }
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                C16WP c16wpLJJIIZ = LJJIIZ(viewGroup.getChildAt(childCount));
                if (c16wpLJJIIZ != null) {
                    return c16wpLJJIIZ;
                }
            }
        }
        return null;
    }

    public final void LJJIFFI(View view) {
        Boolean bool;
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.r3e);
        }
        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue()) {
            bool.booleanValue();
            view.setTag(R.id.r3e, Boolean.FALSE);
        }
    }

    public final void LJJIII(View view) {
        Boolean bool;
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.yy0);
        }
        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue()) {
            bool.booleanValue();
            LJJIIJ(0, view);
            view.setTag(R.id.yy0, Boolean.FALSE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildDetachedFromWindow(View child) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(child, "child");
        super.onChildDetachedFromWindow(child);
        C16WP c16wpRemove = this.l.remove(child);
        if (c16wpRemove != null) {
            View nestedScrollTarget = c16wpRemove.getNestedScrollTarget();
            if ((nestedScrollTarget instanceof RecyclerView) && (recyclerView = (RecyclerView) nestedScrollTarget) != null) {
                recyclerView.removeOnScrollListener(getNestedChildScrollListener());
                recyclerView.setTag(R.id.r3f, Boolean.FALSE);
                recyclerView.setTag(R.id.r3k, null);
                recyclerView.setTag(R.id.r3j, null);
                LJJIFFI(recyclerView);
            }
        }
    }

    @Override // X.C16WM, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.dit37", "com_bytedance_ies_ugc_aweme_dito_view_DitoNestedParentRecyclerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0) {
            this.r = null;
            Collection<C16WP> collectionValues = this.l.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C16WP c16wp : collectionValues) {
                LJJIII(c16wp.getNestedScrollTarget());
                List<C16WN> listLJIIZILJ = c16wp.LJIIZILJ();
                if (listLJIIZILJ != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        LJJIII(((C16WN) it.next()).LIZIZ());
                    }
                }
            }
            this.q = false;
            this.s = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Object next;
        View view;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent != null && motionEvent.getAction() == 0) {
            C16WN c16wn = null;
            if (motionEvent != null && motionEvent.getAction() == 0) {
                Collection<C16WP> collectionValues = this.l.values();
                Intrinsics.checkNotNull(collectionValues);
                Iterator<T> it = collectionValues.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C16WP c16wp = (C16WP) it.next();
                    LJJIFFI(c16wp.getNestedScrollTarget());
                    List<C16WN> listLJIIZILJ = c16wp.LJIIZILJ();
                    if (listLJIIZILJ != null) {
                        Iterator<T> it2 = listLJIIZILJ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                WeakReference<View> weakReference = ((C16WN) next).LIZIZ;
                                if (weakReference != null && (view = weakReference.get()) != null) {
                                    view.setTag(R.id.y58, null);
                                    if (view.getWindowToken() != null) {
                                        Rect rect = this.i;
                                        rect.setEmpty();
                                        if (view.getVisibility() == 0 && view.getGlobalVisibleRect(rect) && this.i.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C16WN c16wn2 = (C16WN) next;
                        if (c16wn2 != null) {
                            c16wn2.LIZJ = c16wp;
                            c16wn = c16wn2;
                        }
                    }
                }
            }
            this.r = c16wn;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.dit37", "com_bytedance_ies_ugc_aweme_dito_view_DitoNestedParentRecyclerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        this.s = true;
        return super.dispatchNestedPreFling(f, f2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DitoNestedParentRecyclerViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        getNestedScrollingParentHelper().onStopNestedScroll(target);
    }

    public final void LJJIJ(View view, String str) {
        if (!this.n || str == null) {
            return;
        }
        Rect rect = this.j.get(str);
        if (rect == null) {
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            this.j.put(str, rect2);
            return;
        }
        view.getGlobalVisibleRect(rect);
    }

    public final void LJJIIJ(int i, View view) {
        Object objCreateFailure;
        Method setScrollStateMethod;
        try {
            if ((view instanceof RecyclerView) && (setScrollStateMethod = getSetScrollStateMethod()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(setScrollStateMethod, view, new Object[]{Integer.valueOf(i)});
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.v.dit37", "dis2vscr1sta1cha", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchViewScrollStateChange error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            StringBuilderCache.release(sb);
        }
    }

    public final boolean LJJI(C16WP c16wp, View view, boolean z) {
        Object tag = view.getTag(R.id.r3e);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool)) {
            return true;
        }
        if (getSmoothScrollToTargetPosition() != -1) {
            LJJIFFI(view);
            return false;
        }
        if (!c16wp.LJIILIIL()) {
            LJJIFFI(view);
            return false;
        }
        if (z) {
            view.setTag(R.id.r3e, bool);
            return z;
        }
        LJJIFFI(view);
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoNestedParentRecyclerViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new int[2];
        this.i = new Rect();
        this.j = new HashMap<>();
        this.k = new Rect();
        this.l = new LinkedHashMap<>();
        this.f7675m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 84));
        Dito dito = Dito.LIZ;
        this.n = Dito.LIZJ().getEnableChildInterceptScroll();
        this.o = Dito.LIZJ().getAllowJsbControlDitoScroll();
        this.p = Dito.LIZJ().getAllowResetToBottomEdgeWhenFling();
        this.f7676t = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 112));
        this.v = LazyKt__LazyJVMKt.lazy((DitoNestedParentRecyclerViewV2$setScrollStateMethod$2) new Function0<Method>() { // from class: com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerViewV2$setScrollStateMethod$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() throws SecurityException {
                Method method;
                Method[] declaredMethods = RecyclerView.class.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    method = null;
                    if (i2 >= length) {
                        break;
                    }
                    method = declaredMethods[i2];
                    if (method.getName().equals("setScrollState")) {
                        method.setAccessible(true);
                        break;
                    }
                    i2++;
                }
                return method;
            }
        });
    }

    public static void LJJIIZI(View view, boolean z, C16WP c16wp) {
        Class<?> cls;
        RecyclerView recyclerView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToEden target:");
        Class<?> cls2 = null;
        if (view != null) {
            cls = view.getClass();
        } else {
            cls = null;
        }
        sb.append(cls);
        sb.append(" top:");
        sb.append(z);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            int itemCount = 0;
            if (z) {
                if (recyclerView.canScrollVertically(-1)) {
                    recyclerView.scrollToPosition(0);
                    if (c16wp != null) {
                        c16wp.LJJIIJZLJL(recyclerView, ListEdge.Top, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!recyclerView.canScrollVertically(1)) {
                return;
            }
            RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount() - 1;
            }
            recyclerView.scrollToPosition(itemCount);
            if (c16wp == null) {
                return;
            }
            c16wp.LJJIIJZLJL(recyclerView, ListEdge.Bottom, itemCount);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scrollToEden target is not RecyclerView,target:");
        if (view != null) {
            cls2 = view.getClass();
        }
        sb2.append(cls2);
        StringBuilderCache.release(sb2);
    }

    public final void LJJIIJZLJL(int i, int i2, View view) {
        Boolean bool;
        RecyclerView recyclerView;
        int i3;
        if (i == 0) {
            return;
        }
        Object tag = view.getTag(R.id.r3f);
        if (tag instanceof Boolean) {
            bool = (Boolean) tag;
        } else {
            bool = null;
        }
        if (bool == null || !bool.booleanValue()) {
            if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
                recyclerView.addOnScrollListener(getNestedChildScrollListener());
            }
            view.setTag(R.id.r3f, Boolean.TRUE);
        }
        if (i2 == 0) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        view.setTag(R.id.yy0, Boolean.TRUE);
        LJJIIJ(i3, view);
        view.scrollBy(0, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.u = target;
        getNestedScrollingParentHelper().onNestedScrollAccepted(child, target, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if ((i & 2) == 0) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            if (!layoutManager.canScrollVertically()) {
                return false;
            }
        } else if (!canScrollVertically(-1) && !canScrollVertically(1)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return super.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x041c A[PHI: r19
      0x041c: PHI (r19v11 boolean) = (r19v10 boolean), (r19v12 boolean) binds: [B:361:0x060f, B:247:0x040d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:396:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd A[EDGE_INSN: B:50:0x00d7->B:51:0x00dd BREAK  A[LOOP:1: B:37:0x0088->B:377:0x0088], PHI: r7
      0x00dd: PHI (r7v23 boolean) = (r7v21 boolean), (r7v25 boolean) binds: [B:58:0x00e7, B:50:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0134  */
    @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchNestedPreScroll(int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instructions count: 1569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerViewV2.dispatchNestedPreScroll(int, int, int[], int[], int):boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScroll(target, i, i2, i3, i4, i5, new int[2]);
    }
}
