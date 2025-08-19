package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.C2290181Edp;
import X.InterfaceC2290081Edf;
import X.InterfaceC2290091Edg;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchStackLayoutManager extends LinearLayoutManager {
    public JavaOnlyArray a;
    public JavaOnlyArray b;
    public JavaOnlyArray c;
    public boolean d;
    public int e;
    public int f;
    public final int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public FlingOrientation f13730m;
    public int n;
    public Animator o;
    public int p;
    public int q;
    public RecyclerView r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2290091Edg f13731t;
    public InterfaceC2290081Edf u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    public static final class StackLayoutHelper {
        public final Map<Integer, Float> LIZ = new LinkedHashMap();
        public final List<Float> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(0.6f), Float.valueOf(0.2f), Float.valueOf(0.0f)});
        public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(563));
        public float LIZLLL = 0.95f;
        public float LJ;
        public float LJFF;
        public int LJI;
        public int LJII;
        public int LJIIIIZZ;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return 0;
    }

    public final int getAnimateValue() {
        return this.p;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes40.dex */
    public static final class FlingOrientation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FlingOrientation[] $VALUES;
        public static final FlingOrientation LEFT_TO_RIGHT;
        public static final FlingOrientation NONE;
        public static final FlingOrientation RIGHT_TO_LEFT;

        public static EnumEntries<FlingOrientation> getEntries() {
            return $ENTRIES;
        }

        public static FlingOrientation[] values() {
            return (FlingOrientation[]) $VALUES.clone();
        }

        static {
            FlingOrientation flingOrientation = new FlingOrientation("NONE", 0);
            NONE = flingOrientation;
            FlingOrientation flingOrientation2 = new FlingOrientation("LEFT_TO_RIGHT", 1);
            LEFT_TO_RIGHT = flingOrientation2;
            FlingOrientation flingOrientation3 = new FlingOrientation("RIGHT_TO_LEFT", 2);
            RIGHT_TO_LEFT = flingOrientation3;
            FlingOrientation[] flingOrientationArr = {flingOrientation, flingOrientation2, flingOrientation3};
            $VALUES = flingOrientationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(flingOrientationArr);
        }

        public static FlingOrientation valueOf(String str) {
            return (FlingOrientation) Enum.valueOf(FlingOrientation.class, str);
        }

        public FlingOrientation(String str, int i) {
        }
    }

    public final int LJIJJLI() {
        return Math.max(0, getItemCount() - (LJIJJ().size() + LJIJI().size()));
    }

    public final void LJIL() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                childAt.setTranslationX(this.k);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastVisibleItemPosition() {
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        if (this.g + iFindFirstVisibleItemPosition > LJIJJLI() - 1) {
            return LJIJJLI() - 1;
        }
        return iFindFirstVisibleItemPosition + this.g;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstVisibleItemPosition() {
        int iFloor;
        if (this.h == 0 || (iFloor = (int) Math.floor((this.j * 1.0f) / r2)) < 0) {
            return 0;
        }
        if (iFloor > LJIJJLI() - 1) {
            return LJIJJLI() - 1;
        }
        return iFloor;
    }

    public final Set<Integer> LJIJI() {
        JavaOnlyArray javaOnlyArray = this.c;
        if (javaOnlyArray != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = javaOnlyArray.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof Integer) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int iIntValue = ((Number) next2).intValue();
                JavaOnlyArray javaOnlyArray2 = this.a;
                if (javaOnlyArray2 != null && javaOnlyArray2.contains(Integer.valueOf(iIntValue))) {
                    arrayList2.add(next2);
                }
            }
            Set<Integer> set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            if (set != null) {
                return set;
            }
        }
        return SetsKt__SetsKt.emptySet();
    }

    public final Set<Integer> LJIJJ() {
        JavaOnlyArray javaOnlyArray = this.b;
        if (javaOnlyArray != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = javaOnlyArray.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof Integer) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int iIntValue = ((Number) next2).intValue();
                JavaOnlyArray javaOnlyArray2 = this.a;
                if (javaOnlyArray2 != null && javaOnlyArray2.contains(Integer.valueOf(iIntValue))) {
                    arrayList2.add(next2);
                }
            }
            Set<Integer> set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            if (set != null) {
                return set;
            }
        }
        return SetsKt__SetsKt.emptySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            r9 = this;
            androidx.recyclerview.widget.RecyclerView r7 = r9.r
            if (r7 == 0) goto L36
            int r1 = r9.k
            r5 = 0
            if (r1 != 0) goto L3a
            int r6 = r9.findFirstVisibleItemPosition()
            com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager$FlingOrientation r1 = r9.f13730m
            com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager$FlingOrientation r0 = com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager.FlingOrientation.NONE
            r9.f13730m = r0
            com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager$FlingOrientation r0 = com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager.FlingOrientation.RIGHT_TO_LEFT
            if (r1 == r0) goto L37
            com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager$FlingOrientation r0 = com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager.FlingOrientation.LEFT_TO_RIGHT
            if (r1 == r0) goto L2d
            int r0 = r9.j
            int r2 = r9.h
            int r0 = r0 % r2
            float r1 = (float) r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r0
            float r0 = (float) r2
            float r1 = r1 / r0
            double r3 = (double) r1
            r1 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L37
        L2d:
            int r0 = r9.h
            int r6 = r6 * r0
            int r0 = r9.j
            int r6 = r6 - r0
            r7.smoothScrollBy(r6, r5)
        L36:
            return
        L37:
            int r6 = r6 + 1
            goto L2d
        L3a:
            int r0 = r9.j
            r8 = 1
            if (r0 != 0) goto La5
            r0 = 1
        L40:
            r6 = 4606101554889448489(0x3fec28f5c28f5c29, double:0.88)
            if (r0 == 0) goto L5b
            int r0 = java.lang.Math.abs(r1)
            double r3 = (double) r0
            int r0 = r9.e
            double r1 = (double) r0
            double r1 = r1 * r6
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5b
            X.1Edf r0 = r9.u
            if (r0 == 0) goto L5b
            r0.LJIJJ()
        L5b:
            int r2 = r9.j
            int r1 = r9.h
            int r0 = r9.LJIJJLI()
            int r0 = r0 - r8
            int r1 = r1 * r0
            if (r2 != r1) goto L7d
            int r0 = r9.k
            int r0 = java.lang.Math.abs(r0)
            double r3 = (double) r0
            int r0 = r9.f
            double r1 = (double) r0
            double r1 = r1 * r6
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7d
            X.1Edf r0 = r9.u
            if (r0 == 0) goto L7d
            r0.LIZ()
        L7d:
            r0 = 2
            int[] r1 = new int[r0]
            int r0 = r9.k
            r1[r5] = r0
            r1[r8] = r5
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofInt(r1)
            r0 = 200(0xc8, double:9.9E-322)
            r2.setDuration(r0)
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            r2.setInterpolator(r0)
            Y.AUListenerS231S0100000_49 r1 = new Y.AUListenerS231S0100000_49
            r0 = 24
            r1.<init>(r9, r0)
            r2.addUpdateListener(r1)
            r2.start()
            return
        La5:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager.LJIILLIIL():void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.r = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOnFlingListener((RecyclerView.OnFlingListener) this.x.getValue());
            recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) this.w.getValue());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        if (i <= LJIJJLI() - 1 && i >= 0) {
            this.j = i * this.h;
            requestLayout();
        }
    }

    public final void setAnimateValue(int i) {
        this.p = i;
        int i2 = i - this.q;
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            recyclerView.scrollBy(i2, 0);
        }
        this.q = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3 A[LOOP:0: B:7:0x001a->B:25:0x00d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01af A[EDGE_INSN: B:80:0x01af->B:61:0x01af BREAK  A[LOOP:0: B:7:0x001a->B:25:0x00d3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(androidx.recyclerview.widget.RecyclerView.Recycler r21) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager.LJIJ(androidx.recyclerview.widget.RecyclerView$Recycler):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getItemCount() <= 0 || state.isPreLayout()) {
            return;
        }
        detachAndScrapAttachedViews(recycler);
        LJIJ(recycler);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        RecyclerView.OnFlingListener onFlingListener;
        super.onDetachedFromWindow(recyclerView, recycler);
        if (recyclerView != null) {
            onFlingListener = recyclerView.getOnFlingListener();
        } else {
            onFlingListener = null;
        }
        if (Intrinsics.areEqual(onFlingListener, this.x.getValue())) {
            recyclerView.setOnFlingListener(null);
        } else if (recyclerView == null) {
            return;
        }
        recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) this.w.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStackLayoutManager(Context context, C2290181Edp xStackData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xStackData, "xStackData");
        this.g = 3;
        this.f13730m = FlingOrientation.NONE;
        this.s = -1;
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(187));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 260));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 259));
        setItemPrefetchEnabled(false);
        setRecycleChildrenOnDetach(false);
        setOrientation(0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIIZILJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.sea362.SearchStackLayoutManager", "com_ss_android_ugc_aweme_xsearch_searchstacklist_SearchStackLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        if (i <= LJIJJLI() - 1 && i >= 0) {
            this.l = true;
            recyclerView.smoothScrollBy((i * this.h) - this.j, 0);
        }
    }

    public final int LJIIZILJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.d) {
            if (this.j == 0 && (i3 = this.e) > 0) {
                int iMin = Math.min(i3, this.k - i);
                this.k = iMin;
                if (iMin <= 0) {
                    this.k = 0;
                    LJIL();
                } else {
                    LJIL();
                    return i;
                }
            }
            if (this.j == this.h * (LJIJJLI() - 1) && (i2 = this.f) > 0) {
                int iMax = Math.max(-i2, this.k - i);
                this.k = iMax;
                if (iMax >= 0) {
                    this.k = 0;
                    LJIL();
                } else {
                    LJIL();
                    return i;
                }
            }
        }
        int i4 = this.j + i;
        int iMin2 = Math.min(Math.max(0, i4), this.h * (LJIJJLI() - 1));
        this.j = iMin2;
        int i5 = (iMin2 - i4) + i;
        if (i5 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        LJIJ(recycler);
        if (i != 0 && getChildCount() != 0) {
            if (i > 0) {
                int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition() - 1;
                if (iFindFirstVisibleItemPosition >= 0) {
                    View viewForPosition = recycler.getViewForPosition(iFindFirstVisibleItemPosition);
                    Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
                    removeAndRecycleView(viewForPosition, recycler);
                }
            } else {
                int iFindLastVisibleItemPosition = findLastVisibleItemPosition() + 1;
                if (iFindLastVisibleItemPosition < LJIJJLI()) {
                    View viewForPosition2 = recycler.getViewForPosition(iFindLastVisibleItemPosition);
                    Intrinsics.checkNotNullExpressionValue(viewForPosition2, "getViewForPosition(...)");
                    removeAndRecycleView(viewForPosition2, recycler);
                    return i5;
                }
            }
        }
        return i5;
    }
}
