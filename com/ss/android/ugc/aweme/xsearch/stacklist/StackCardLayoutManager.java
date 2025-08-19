package com.ss.android.ugc.aweme.xsearch.stacklist;

import X.C0MFA;
import X.C0Z1C;
import X.C0Z1D;
import X.C885510Yhm;
import X.InterfaceC885350YhW;
import X.InterpolatorC699100RNp;
import X.RunnableC885410Yhc;
import Y.ATListenerS627S0100000_21;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class StackCardLayoutManager extends LinearLayoutManager implements C0MFA {
    public int a;
    public int b;
    public int c;
    public Animator d;
    public int e;
    public int f;
    public final int g;
    public RecyclerView h;
    public RecyclerView.Recycler i;
    public final RunnableC885410Yhc j;
    public final HashSet<Integer> k;
    public final Map<Integer, View> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<Integer, List<View>> f13732m;
    public boolean n;
    public int o;
    public final VelocityTracker p;
    public int q;
    public InterfaceC885350YhW r;
    public final InterpolatorC699100RNp s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<Integer, Float> f13733t;
    public final Map<Integer, Float> u;
    public final Map<Integer, Float> v;
    public final ATListenerS627S0100000_21 w;
    public final C0Z1C x;
    public final C885510Yhm y;
    public final Lazy z;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StackDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StackDirection[] $VALUES;
        public static final StackDirection LEFT;
        public static final StackDirection RIGHT;
        public final int layoutDirection;

        public static EnumEntries<StackDirection> getEntries() {
            return $ENTRIES;
        }

        public final int getLayoutDirection() {
            return this.layoutDirection;
        }

        public static StackDirection[] values() {
            return (StackDirection[]) $VALUES.clone();
        }

        static {
            StackDirection stackDirection = new StackDirection("LEFT", 0, -1);
            LEFT = stackDirection;
            StackDirection stackDirection2 = new StackDirection("RIGHT", 1, 1);
            RIGHT = stackDirection2;
            StackDirection[] stackDirectionArr = {stackDirection, stackDirection2};
            $VALUES = stackDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stackDirectionArr);
        }

        public static StackDirection valueOf(String str) {
            return (StackDirection) Enum.valueOf(StackDirection.class, str);
        }

        public StackDirection(String str, int i, int i2) {
            this.layoutDirection = i2;
        }
    }

    public final int getAnimateValue() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstVisibleItemPosition() {
        return LJIJI();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void requestLayout() {
        super.requestLayout();
        this.n = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        StackDirection stackDirection = this.y.LJFF;
        if (stackDirection != StackDirection.LEFT && stackDirection != StackDirection.RIGHT) {
            return false;
        }
        return true;
    }

    public final int LJIJI() {
        int i = this.a;
        if (i == 0) {
            return 0;
        }
        int i2 = this.c / i;
        if (i2 > getItemCount() - 1) {
            return getItemCount() - 1;
        }
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastVisibleItemPosition() {
        int iLJIJI = LJIJI();
        if (this.y.LIZIZ + iLJIJI < getItemCount() - 1) {
            return iLJIJI + this.y.LIZIZ;
        }
        return getItemCount() - 1;
    }

    public final void LJIJJ() {
        InterfaceC885350YhW interfaceC885350YhW = this.r;
        if (interfaceC885350YhW != null) {
            int i = C0Z1D.LIZ[this.y.LJFF.ordinal()];
            if (i != 1 && i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.a > 0) {
                interfaceC885350YhW.LIZ(Math.abs(this.c) / this.a);
                RecyclerView recyclerView = this.h;
                if (recyclerView != null) {
                    recyclerView.stopScroll();
                }
            }
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(recyclerView2, this.j);
        }
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 != null) {
            TimonTransmit.android_view_View_post(recyclerView3, this.j);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (!this.n) {
            LJIJJ();
            this.n = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.h = recyclerView;
        if (recyclerView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, this.w);
            recyclerView.setOnFlingListener(this.x);
        }
        this.n = false;
    }

    public final void setAnimateValue(int i) {
        this.e = i;
        int i2 = i - this.f;
        RecyclerView.Recycler recycler = this.i;
        if (recycler != null) {
            LJIJ(recycler, this.y.LJFF.getLayoutDirection() * i2);
        }
        this.f = i;
        LJIJJLI(i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        if (i > getItemCount() - 1) {
            return;
        }
        int i2 = C0Z1D.LIZ[this.y.LJFF.ordinal()];
        if (i2 != 1 && i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = this.a;
        if (i3 > 0) {
            LJIILLIIL(0, (i - (this.c / i3)) * i3);
        }
    }

    public final void LJIJJLI(int i) {
        RecyclerView.Adapter adapter;
        if (getChildCount() != 0 && i != 0) {
            if (i > 0) {
                for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
                    View childAt = getChildAt(childCount);
                    if (childAt != null) {
                        int i2 = this.c;
                        float f = this.a;
                        if ((getDecoratedRight(childAt) - ((((i2 * 1.0f) / f) - (i2 / r0)) * f)) - i < getPaddingLeft()) {
                            int position = getPosition(childAt) - 1;
                            if (position >= 0 && !this.k.contains(Integer.valueOf(position))) {
                                this.k.add(Integer.valueOf(position));
                                return;
                            }
                            return;
                        }
                    }
                }
                return;
            }
            if (getChildCount() <= this.y.LIZIZ) {
                return;
            }
            int childCount2 = getChildCount();
            int itemCount = 0;
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2 != null) {
                    int decoratedLeft = getDecoratedLeft(childAt2);
                    childAt2.getTranslationX();
                    if (decoratedLeft < getWidth() - getPaddingRight() && childAt2.getAlpha() == 0.0f) {
                        int position2 = getPosition(childAt2) + 1;
                        RecyclerView recyclerView = this.h;
                        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                            itemCount = adapter.getItemCount();
                        }
                        if (position2 >= itemCount || this.k.contains(Integer.valueOf(position2))) {
                            return;
                        }
                        this.k.add(Integer.valueOf(position2));
                        return;
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        this.n = false;
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }

    public final void LJIILLIIL(int i, int i2) {
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "animateValue", 0, i2);
        this.d = objectAnimatorOfInt;
        if (objectAnimatorOfInt != null) {
            objectAnimatorOfInt.setDuration(i);
        }
        Animator animator2 = this.d;
        if (animator2 != null) {
            animator2.start();
        }
        Animator animator3 = this.d;
        if (animator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator3, new AnimatorListenerAdapter() { // from class: X.0Z1G
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StackCardLayoutManager stackCardLayoutManager = this.a;
                    stackCardLayoutManager.f = 0;
                    stackCardLayoutManager.LJIJJ();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StackCardLayoutManager stackCardLayoutManager = this.a;
                    stackCardLayoutManager.f = 0;
                    stackCardLayoutManager.LJIJJ();
                }
            });
        }
    }

    public final int LJIJ(RecyclerView.Recycler recycler, int i) {
        int layoutDirection = this.y.LJFF.getLayoutDirection() * i;
        int i2 = C0Z1D.LIZ[this.y.LJFF.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return LJIIZILJ(recycler, layoutDirection, false);
            }
            throw new NoWhenBranchMatchedException();
        }
        return LJIIZILJ(recycler, layoutDirection, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getItemCount() <= 0 || state.isPreLayout()) {
            return;
        }
        this.i = recycler;
        detachAndScrapAttachedViews(recycler);
        if (getItemCount() <= 0) {
            getItemCount();
        }
        int i = C0Z1D.LIZ[this.y.LJFF.ordinal()];
        if (i != 1 && i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        this.y.LJFF.getLayoutDirection();
        LJIJ(recycler, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Z1C] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Yhc] */
    public StackCardLayoutManager(Context context, C885510Yhm config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = 300;
        this.j = new Runnable() { // from class: X.0Yhc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int itemViewType;
                RecyclerView.Adapter adapter;
                StackCardLayoutManager stackCardLayoutManager = this.a;
                if (stackCardLayoutManager.i == null) {
                    stackCardLayoutManager.getClass();
                    return;
                }
                Iterator<Integer> it = stackCardLayoutManager.k.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Integer next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    int iIntValue = next.intValue();
                    RecyclerView recyclerView = stackCardLayoutManager.h;
                    if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                        itemViewType = adapter.getItemViewType(iIntValue);
                    } else {
                        itemViewType = 0;
                    }
                    View viewRemove = stackCardLayoutManager.l.remove(Integer.valueOf(iIntValue));
                    if (((LinkedHashMap) stackCardLayoutManager.f13732m).get(Integer.valueOf(itemViewType)) == null) {
                        stackCardLayoutManager.f13732m.put(Integer.valueOf(itemViewType), new ArrayList());
                    }
                    List list = (List) ((LinkedHashMap) stackCardLayoutManager.f13732m).get(Integer.valueOf(itemViewType));
                    if (list != null && viewRemove != null && !list.contains(viewRemove)) {
                        list.add(viewRemove);
                    }
                }
                stackCardLayoutManager.k.clear();
            }
        };
        this.k = new HashSet<>();
        this.l = new LinkedHashMap();
        this.f13732m = new LinkedHashMap();
        this.p = VelocityTracker.obtain();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f13733t = linkedHashMap;
        this.u = new LinkedHashMap();
        float f = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        this.v = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, fValueOf), TuplesKt.to(1, Float.valueOf(0.75f)), TuplesKt.to(2, Float.valueOf(0.3f)), TuplesKt.to(3, fValueOf2));
        this.w = new ATListenerS627S0100000_21(this, 6);
        this.x = new RecyclerView.OnFlingListener() { // from class: X.0Z1C
            /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onFling(int r9, int r10) {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager r0 = r8.LIZ
                    r0.getClass()
                    int r1 = java.lang.Math.abs(r9)
                    int r0 = java.lang.Math.abs(r10)
                    if (r1 > r0) goto L10
                    r9 = r10
                L10:
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager r0 = r8.LIZ
                    X.0Yhm r0 = r0.y
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager$StackDirection r0 = r0.LJFF
                    int[] r1 = X.C0Z1E.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                    r3 = 1
                    if (r1 == r3) goto L2a
                    r0 = 2
                    if (r1 == r0) goto L2a
                    kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                    r0.<init>()
                    throw r0
                L2a:
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager r4 = r8.LIZ
                    int r2 = r4.a
                    if (r2 <= 0) goto L6a
                    int r0 = r4.c
                    int r1 = r0 % r2
                    if (r0 < 0) goto L6b
                    int r2 = r2 - r1
                    X.0Yhm r0 = r4.y
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager$StackDirection r0 = r0.LJFF
                    int r0 = r0.getLayoutDirection()
                    int r0 = r0 * r9
                    if (r0 <= 0) goto L79
                L42:
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager r7 = r8.LIZ
                    int r1 = java.lang.Math.abs(r2)
                    int r0 = java.lang.Math.abs(r9)
                    float r6 = (float) r0
                    float r5 = (float) r1
                    r4 = 1056964608(0x3f000000, float:0.5)
                    float r5 = r5 * r4
                    int r0 = r7.a
                    float r0 = (float) r0
                    float r5 = r5 / r0
                    r0 = 0
                    int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                    if (r1 <= 0) goto L5f
                    int r0 = r7.o
                    float r0 = (float) r0
                    float r0 = r0 * r4
                    float r0 = r0 / r6
                L5f:
                    float r5 = r5 + r0
                    int r0 = r7.g
                    float r0 = (float) r0
                    float r5 = r5 * r0
                    int r1 = (int) r5
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager r0 = r8.LIZ
                    r0.LJIILLIIL(r1, r2)
                L6a:
                    return r3
                L6b:
                    int r2 = -r2
                    int r2 = r2 - r1
                    X.0Yhm r0 = r4.y
                    com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager$StackDirection r0 = r0.LJFF
                    int r0 = r0.getLayoutDirection()
                    int r0 = r0 * r9
                    if (r0 >= 0) goto L79
                    goto L42
                L79:
                    int r2 = -r1
                    goto L42
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0Z1C.onFling(int, int):boolean");
            }
        };
        this.y = new C885510Yhm();
        this.y = config;
        List<Float> list = config.LJI;
        if (list != null) {
            this.s = new InterpolatorC699100RNp(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue(), list.get(3).floatValue());
        }
        linkedHashMap.put(0, fValueOf);
        int i = config.LIZIZ + 1;
        for (int i2 = 1; i2 < i; i2++) {
            f *= this.y.LIZJ;
            this.f13733t.put(Integer.valueOf(i2), Float.valueOf(f));
        }
        this.u.put(0, fValueOf2);
        setItemPrefetchEnabled(false);
        setRecycleChildrenOnDetach(false);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1109));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            int iLJIJ = LJIJ(recycler, i);
            LJIJJLI(i);
            return iLJIJ;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.stacklist.StackCardLayoutManager", "com_ss_android_ugc_aweme_xsearch_stacklist_StackCardLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            return -1;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.stacklist.StackCardLayoutManager", "com_ss_android_ugc_aweme_xsearch_stacklist_StackCardLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        if (i > getItemCount() - 1) {
            return;
        }
        int i2 = C0Z1D.LIZ[this.y.LJFF.ordinal()];
        if (i2 != 1 && i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = this.a;
        if (i3 > 0) {
            int i4 = i - (this.c / i3);
            LJIILLIIL(i4 * 250, i3 * i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02bb A[EDGE_INSN: B:100:0x02bb->B:98:0x02bb BREAK  A[LOOP:0: B:12:0x0044->B:62:0x01ce], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ce A[LOOP:0: B:12:0x0044->B:62:0x01ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIZILJ(androidx.recyclerview.widget.RecyclerView.Recycler r26, int r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager.LJIIZILJ(androidx.recyclerview.widget.RecyclerView$Recycler, int, boolean):int");
    }
}
