package com.bytedance.locallife.dito.view;

import X.C0XNL;
import X.C16WL;
import X.C16WO;
import X.C16WQ;
import X.C1912680zlP;
import X.InterfaceC1917920ztr;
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
import com.bytedance.locallife.dito.Dito;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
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
public class SaaSDitoNestedParentRecyclerViewV2 extends C16WL implements NestedScrollingParent3 {
    public final int[] i;
    public final Rect j;
    public final HashMap<String, Rect> k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap<View, C16WQ> f7993m;
    public final Lazy n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public boolean r;
    public C16WO s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7994t;
    public final Lazy u;
    public View v;
    public final Lazy w;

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
        return this.r;
    }

    private final ASListenerS25S0100000_37 getNestedChildScrollListener() {
        return (ASListenerS25S0100000_37) this.u.getValue();
    }

    private final NestedScrollingParentHelper getNestedScrollingParentHelper() {
        return (NestedScrollingParentHelper) this.n.getValue();
    }

    public final Method getSetScrollStateMethod() {
        return (Method) this.w.getValue();
    }

    private final Rect getCurrentVisibleBounds() {
        Rect rectLIZ;
        InterfaceC1917920ztr ditoNestedRecycleViewExtension = getDitoNestedRecycleViewExtension();
        if (ditoNestedRecycleViewExtension == null || (rectLIZ = ditoNestedRecycleViewExtension.LIZ(this)) == null) {
            getGlobalVisibleRect(this.l);
            return this.l;
        }
        return rectLIZ;
    }

    public final void setDisableNestedResetToEdge(boolean z) {
        this.r = z;
    }

    public final void setScrollFromFling(boolean z) {
        this.f7994t = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ev.getActionMasked();
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJJIIJ(View view) {
        ScrollingView scrollingView;
        if ((view instanceof ScrollingView) && (scrollingView = (ScrollingView) view) != null) {
            return (scrollingView.computeVerticalScrollRange() - scrollingView.computeVerticalScrollExtent()) - scrollingView.computeVerticalScrollOffset();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildAttachedToWindow(View child) {
        C16WQ c16wqLJJIJ;
        Intrinsics.checkNotNullParameter(child, "child");
        super.onChildAttachedToWindow(child);
        if (!this.f7993m.containsKey(child) && (c16wqLJJIJ = LJJIJ(child)) != null) {
            this.f7993m.put(child, c16wqLJJIJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C16WQ LJJIJ(View view) {
        C16WQ c16wq;
        if (view != 0 && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if ((viewGroup instanceof C16WQ) && (c16wq = (C16WQ) viewGroup) != null && c16wq.LJI()) {
                return (C16WQ) view;
            }
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                C16WQ c16wqLJJIJ = LJJIJ(viewGroup.getChildAt(childCount));
                if (c16wqLJJIJ != null) {
                    return c16wqLJJIJ;
                }
            }
        }
        return null;
    }

    public final void LJJIII(View view) {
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

    public final void LJJIIJZLJL(View view) {
        Boolean bool;
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.yy0);
        }
        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue()) {
            bool.booleanValue();
            LJJIIZ(0, view);
            view.setTag(R.id.yy0, Boolean.FALSE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildDetachedFromWindow(View child) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(child, "child");
        super.onChildDetachedFromWindow(child);
        C16WQ c16wqRemove = this.f7993m.remove(child);
        if (c16wqRemove != null) {
            View nestedScrollTarget = c16wqRemove.getNestedScrollTarget();
            if ((nestedScrollTarget instanceof RecyclerView) && (recyclerView = (RecyclerView) nestedScrollTarget) != null) {
                recyclerView.removeOnScrollListener(getNestedChildScrollListener());
                recyclerView.setTag(R.id.r3f, Boolean.FALSE);
                recyclerView.setTag(R.id.r3k, null);
                recyclerView.setTag(R.id.r3j, null);
                LJJIII(recyclerView);
            }
        }
    }

    @Override // X.C16WL, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.v.saa9", "com_bytedance_locallife_dito_view_SaaSDitoNestedParentRecyclerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0) {
            this.s = null;
            Collection<C16WQ> collectionValues = this.f7993m.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "nestedScrollTargetMap.values");
            for (C16WQ c16wq : collectionValues) {
                LJJIIJZLJL(c16wq.getNestedScrollTarget());
                List<C16WO> listLJIIZILJ = c16wq.LJIIZILJ();
                if (listLJIIZILJ != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        LJJIIJZLJL(((C16WO) it.next()).LIZIZ());
                    }
                }
            }
            this.r = false;
            this.f7994t = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Object next;
        View view;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent != null && motionEvent.getAction() == 0) {
            C16WO c16wo = null;
            if (motionEvent != null && motionEvent.getAction() == 0) {
                Collection<C16WQ> nestedScrollTarget = this.f7993m.values();
                Intrinsics.checkNotNullExpressionValue(nestedScrollTarget, "nestedScrollTarget");
                Iterator<T> it = nestedScrollTarget.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C16WQ c16wq = (C16WQ) it.next();
                    LJJIII(c16wq.getNestedScrollTarget());
                    List<C16WO> listLJIIZILJ = c16wq.LJIIZILJ();
                    if (listLJIIZILJ != null) {
                        Iterator<T> it2 = listLJIIZILJ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                WeakReference<View> weakReference = ((C16WO) next).LIZIZ;
                                if (weakReference != null && (view = weakReference.get()) != null) {
                                    view.setTag(R.id.y58, null);
                                    if (view.getWindowToken() != null) {
                                        Rect rect = this.j;
                                        rect.setEmpty();
                                        if (view.getVisibility() == 0 && view.getGlobalVisibleRect(rect) && this.j.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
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
                        C16WO c16wo2 = (C16WO) next;
                        if (c16wo2 != null) {
                            c16wo2.LIZJ = c16wq;
                            c16wo = c16wo2;
                        }
                    }
                }
            }
            this.s = c16wo;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.v.saa9", "com_bytedance_locallife_dito_view_SaaSDitoNestedParentRecyclerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.f7994t = true;
        return super.dispatchNestedPreFling(f, f2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SaaSDitoNestedParentRecyclerViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        getNestedScrollingParentHelper().onStopNestedScroll(target);
    }

    public final void LJJIJIIJIL(View view, String str) {
        if (!this.o || str == null) {
            return;
        }
        Rect rect = this.k.get(str);
        if (rect == null) {
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            this.k.put(str, rect2);
            return;
        }
        view.getGlobalVisibleRect(rect);
    }

    public final void LJJIIZ(int i, View view) {
        Object objCreateFailure;
        Method setScrollStateMethod;
        try {
            if ((view instanceof RecyclerView) && (setScrollStateMethod = getSetScrollStateMethod()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(setScrollStateMethod, view, new Object[]{Integer.valueOf(i)});
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.v.saa9", "dis2vscr1sta1cha", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final boolean LJJII(C16WQ c16wq, View view, boolean z) {
        Object tag = view.getTag(R.id.r3e);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool)) {
            return true;
        }
        if (getSmoothScrollToTargetPosition() != -1) {
            LJJIII(view);
            return false;
        }
        if (!c16wq.LJIILIIL()) {
            LJJIII(view);
            return false;
        }
        if (z) {
            view.setTag(R.id.r3e, bool);
            return z;
        }
        LJJIII(view);
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaaSDitoNestedParentRecyclerViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new int[2];
        this.j = new Rect();
        this.k = new HashMap<>();
        this.l = new Rect();
        this.f7993m = new LinkedHashMap<>();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 99));
        Dito dito = Dito.LIZ;
        this.o = C1912680zlP.LJIIJ().getEnableChildInterceptScroll();
        this.p = C1912680zlP.LJIIJ().getAllowJsbControlDitoScroll();
        this.q = C1912680zlP.LJIIJ().getAllowResetToBottomEdgeWhenFling();
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, BuildConfig.VERSION_CODE));
        this.w = LazyKt__LazyJVMKt.lazy((SaaSDitoNestedParentRecyclerViewV2$setScrollStateMethod$2) new Function0<Method>() { // from class: com.bytedance.locallife.dito.view.SaaSDitoNestedParentRecyclerViewV2$setScrollStateMethod$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Method invoke() throws SecurityException {
                Method method;
                Method[] declaredMethods = RecyclerView.class.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "RecyclerView::class.java.declaredMethods");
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

    public static void LJJIJIIJI(View view, boolean z, C16WQ c16wq) {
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
                    if (c16wq != null) {
                        c16wq.LJJI(recyclerView, ListEdge.Top, 0);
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
            if (c16wq == null) {
                return;
            }
            c16wq.LJJI(recyclerView, ListEdge.Bottom, itemCount);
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

    public final void LJJIIZI(int i, int i2, View view) {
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
        LJJIIZ(i3, view);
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
        this.v = target;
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
    /* JADX WARN: Removed duplicated region for block: B:160:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0397 A[PHI: r17
      0x0397: PHI (r17v8 boolean) = (r17v5 boolean), (r17v7 boolean), (r17v9 boolean) binds: [B:294:0x044c, B:354:0x051f, B:242:0x0388] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:390:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0102 A[EDGE_INSN: B:60:0x00fc->B:61:0x0102 BREAK  A[LOOP:1: B:47:0x00b2->B:371:0x00b2], PHI: r6
      0x0102: PHI (r6v11 boolean) = (r6v9 boolean), (r6v13 boolean) binds: [B:68:0x010c, B:60:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010e  */
    @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchNestedPreScroll(int r21, int r22, int[] r23, int[] r24, int r25) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.view.SaaSDitoNestedParentRecyclerViewV2.dispatchNestedPreScroll(int, int, int[], int[], int):boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        onNestedScroll(target, i, i2, i3, i4, i5, new int[2]);
    }
}
