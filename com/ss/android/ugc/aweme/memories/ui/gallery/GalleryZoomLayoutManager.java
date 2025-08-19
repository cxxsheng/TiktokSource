package com.ss.android.ugc.aweme.memories.ui.gallery;

import X.C2289671Ed0;
import X.C2289681Ed1;
import X.C620120ODv;
import X.InterfaceC1387010m5Y;
import X.InterfaceC2289691Ed2;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.ui.gallery.GalleryZoomLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class GalleryZoomLayoutManager extends LinearLayoutManager {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public final Lazy f;
    public RecyclerView g;
    public final C620120ODv h;
    public final C2289671Ed0 i;
    public InterfaceC1387010m5Y j;
    public InterfaceC2289691Ed2 k;
    public RecyclerView.Recycler l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView.State f11234m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public final Lazy r;

    public final C2289681Ed1 LJIL() {
        return (C2289681Ed1) this.f.getValue();
    }

    public final OrientationHelper LJJ() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OrientationHelper) value;
    }

    public final int LJJIFFI() {
        return (getHeight() - getPaddingBottom()) - getPaddingTop();
    }

    public final void LJJIII() {
        if (this.j != null) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                LJJIIJ(i);
            }
        }
    }

    public final void LJIJJ() {
        this.e = false;
        LJIL().LIZ.clear();
        LJIL().LIZIZ.clear();
        ((ArrayList) LJIL().LIZJ).clear();
        int i = this.c;
        if (i != -1) {
            this.b = i;
        }
        int iMin = Math.min(Math.max(0, this.b), getItemCount() - 1);
        this.b = iMin;
        this.a = iMin;
        this.c = -1;
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.i);
        }
        this.h.attachToRecyclerView(null);
        this.l = null;
        this.f11234m = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsChanged(recyclerView);
        this.e = false;
    }

    public final Integer LJIIZILJ(RecyclerView recyclerView) {
        View viewFindSnapView;
        int position;
        C620120ODv c620120ODv = this.h;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (viewFindSnapView = c620120ODv.findSnapView(layoutManager)) != null && (position = layoutManager.getPosition(viewFindSnapView)) != -1) {
            this.c = position;
            return Integer.valueOf(position);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        int i2 = -1;
        if (getChildCount() != 0 && i >= this.a) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        pointF.x = i2;
        pointF.y = 0.0f;
        return pointF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Ed0] */
    public GalleryZoomLayoutManager(Context context) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.d = -1;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(148));
        this.h = new C620120ODv();
        this.i = new RecyclerView.OnScrollListener() { // from class: X.1Ed0
            public boolean a;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                if (i == 1) {
                    this.a = true;
                    return;
                }
                if (i != 0) {
                    return;
                }
                this.b.LJJIII();
                GalleryZoomLayoutManager galleryZoomLayoutManager = this.b;
                Integer numLJIIZILJ = galleryZoomLayoutManager.LJIIZILJ(recyclerView);
                if (numLJIIZILJ != null) {
                    int iIntValue = numLJIIZILJ.intValue();
                    InterfaceC2289691Ed2 interfaceC2289691Ed2 = galleryZoomLayoutManager.k;
                    if (interfaceC2289691Ed2 != null) {
                        interfaceC2289691Ed2.LIZIZ(galleryZoomLayoutManager.h.findSnapView(galleryZoomLayoutManager), iIntValue);
                    }
                    galleryZoomLayoutManager.d = -1;
                }
                if (this.a) {
                    this.b.LJJII(recyclerView, false);
                }
                this.a = false;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (this.a) {
                    this.b.LJJII(recyclerView, true);
                } else {
                    this.b.LJIIZILJ(recyclerView);
                }
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 553));
    }

    public final void LJIILLIIL(GalleryThumbnailView galleryThumbnailView) {
        if (galleryThumbnailView != null) {
            if (getOrientation() == 0) {
                this.g = galleryThumbnailView;
                this.b = RangesKt___RangesKt.coerceAtLeast(0, 0);
                this.c = 0;
                galleryThumbnailView.setLayoutManager(this);
                this.h.attachToRecyclerView(galleryThumbnailView);
                galleryThumbnailView.addOnScrollListener(this.i);
                return;
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        "attach The attach RecycleView must not null!!".toString();
        throw new IllegalArgumentException("attach The attach RecycleView must not null!!");
    }

    public final void LJJIIJ(int i) {
        View childAt = getChildAt(i);
        if (childAt == null) {
            return;
        }
        OrientationHelper orientationHelperLJJ = LJJ();
        float fMax = Math.max(-1.0f, Math.min(1.0f, (((int) ((((childAt.getWidth() / 2.0f) - 0.0f) + childAt.getLeft()) - (((orientationHelperLJJ.getEndAfterPadding() - orientationHelperLJJ.getStartAfterPadding()) / 2) + orientationHelperLJJ.getStartAfterPadding()))) * 1.0f) / childAt.getWidth()));
        InterfaceC1387010m5Y interfaceC1387010m5Y = this.j;
        Intrinsics.checkNotNull(interfaceC1387010m5Y);
        childAt.getWidth();
        interfaceC1387010m5Y.LIZ(childAt, fMax);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        RecyclerView recyclerView;
        if (this.l != null && this.f11234m != null && (recyclerView = this.g) != null && recyclerView.getAdapter() != null) {
            this.b = i;
            if (i >= 0) {
                RecyclerView.State state = this.f11234m;
                Intrinsics.checkNotNull(state);
                if (i < state.getItemCount()) {
                    this.n = false;
                    LJIL().LIZ.clear();
                    LJIL().LIZIZ.clear();
                    ((ArrayList) LJIL().LIZJ).clear();
                    RecyclerView.Recycler recycler = this.l;
                    Intrinsics.checkNotNull(recycler);
                    RecyclerView.State state2 = this.f11234m;
                    Intrinsics.checkNotNull(state2);
                    RecyclerView recyclerView2 = this.g;
                    if (recyclerView2 != null && recyclerView2.getAdapter() != null) {
                        this.e = true;
                        detachAndScrapAttachedViews(recycler);
                        int startAfterPadding = LJJ().getStartAfterPadding();
                        int endAfterPadding = LJJ().getEndAfterPadding();
                        int i2 = this.b;
                        Rect rect = new Rect();
                        int iLJJIFFI = LJJIFFI();
                        View viewForPosition = recycler.getViewForPosition(this.b);
                        Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
                        addView(viewForPosition, 0);
                        measureChildWithMargins(viewForPosition, 0, 0);
                        int paddingTop = (int) (getPaddingTop() + ((iLJJIFFI - r12) / 2.0f));
                        int paddingLeft = (int) (getPaddingLeft() + ((((getWidth() - getPaddingRight()) - getPaddingLeft()) - r13) / 2.0f));
                        rect.set(paddingLeft, paddingTop, getDecoratedMeasuredWidth(viewForPosition) + paddingLeft, getDecoratedMeasuredHeight(viewForPosition) + paddingTop);
                        layoutDecorated(viewForPosition, rect.left, rect.top, rect.right, rect.bottom);
                        if (LJIL().LIZ.get(i2) == null) {
                            LJIL().LIZ.put(i2, rect);
                        } else {
                            Rect rect2 = LJIL().LIZ.get(i2);
                            Intrinsics.checkNotNull(rect2);
                            rect2.set(rect);
                        }
                        this.a = i2;
                        int decoratedLeft = getDecoratedLeft(viewForPosition);
                        int decoratedRight = getDecoratedRight(viewForPosition);
                        int iLJJIFFI2 = LJJIFFI();
                        for (int i3 = this.b - 1; i3 >= 0 && decoratedLeft > startAfterPadding && i3 < state2.getItemCount(); i3--) {
                            RecyclerView recyclerView3 = this.g;
                            Intrinsics.checkNotNull(recyclerView3);
                            RecyclerView.Adapter adapter = recyclerView3.getAdapter();
                            Intrinsics.checkNotNull(adapter);
                            if (i3 >= adapter.getItemCount()) {
                                break;
                            }
                            Rect rect3 = new Rect();
                            View viewForPosition2 = recycler.getViewForPosition(i3);
                            Intrinsics.checkNotNullExpressionValue(viewForPosition2, "getViewForPosition(...)");
                            addView(viewForPosition2, 0);
                            measureChildWithMargins(viewForPosition2, 0, 0);
                            int paddingTop2 = (int) (getPaddingTop() + ((iLJJIFFI2 - r12) / 2.0f));
                            rect3.set(decoratedLeft - getDecoratedMeasuredWidth(viewForPosition2), paddingTop2, decoratedLeft, getDecoratedMeasuredHeight(viewForPosition2) + paddingTop2);
                            layoutDecorated(viewForPosition2, rect3.left, rect3.top, rect3.right, rect3.bottom);
                            decoratedLeft = rect3.left;
                            this.a = i3;
                            if (LJIL().LIZ.get(i3) == null) {
                                LJIL().LIZ.put(i3, rect3);
                            } else {
                                Rect rect4 = LJIL().LIZ.get(i3);
                                Intrinsics.checkNotNull(rect4);
                                rect4.set(rect3);
                            }
                        }
                        RecyclerView recyclerView4 = this.g;
                        if (recyclerView4 != null && recyclerView4.getAdapter() != null) {
                            int iLJJIFFI3 = LJJIFFI();
                            for (int i4 = this.b + 1; i4 < state2.getItemCount(); i4++) {
                                RecyclerView recyclerView5 = this.g;
                                Intrinsics.checkNotNull(recyclerView5);
                                RecyclerView.Adapter adapter2 = recyclerView5.getAdapter();
                                Intrinsics.checkNotNull(adapter2);
                                if (i4 >= adapter2.getItemCount() || decoratedRight >= endAfterPadding) {
                                    break;
                                }
                                Rect rect5 = new Rect();
                                View viewForPosition3 = recycler.getViewForPosition(i4);
                                Intrinsics.checkNotNullExpressionValue(viewForPosition3, "getViewForPosition(...)");
                                addView(viewForPosition3);
                                measureChildWithMargins(viewForPosition3, 0, 0);
                                int paddingTop3 = (int) (getPaddingTop() + ((iLJJIFFI3 - r10) / 2.0f));
                                rect5.set(decoratedRight, paddingTop3, getDecoratedMeasuredWidth(viewForPosition3) + decoratedRight, getDecoratedMeasuredHeight(viewForPosition3) + paddingTop3);
                                layoutDecorated(viewForPosition3, rect5.left, rect5.top, rect5.right, rect5.bottom);
                                decoratedRight = rect5.right;
                                if (LJIL().LIZ.get(i4) == null) {
                                    LJIL().LIZ.put(i4, rect5);
                                } else {
                                    Rect rect6 = LJIL().LIZ.get(i4);
                                    Intrinsics.checkNotNull(rect6);
                                    rect6.set(rect5);
                                }
                            }
                        }
                    }
                    LJJIII();
                    C2289671Ed0 c2289671Ed0 = this.i;
                    RecyclerView recyclerView6 = this.g;
                    Intrinsics.checkNotNull(recyclerView6);
                    c2289671Ed0.onScrolled(recyclerView6, 0, 0);
                    return;
                }
            }
            this.n = true;
        }
    }

    public static Object LJJI(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < ((ArrayList) list).size()) {
            return ((ArrayList) list).get(i);
        }
        return null;
    }

    public final void LJJII(RecyclerView recyclerView, boolean z) {
        int iIntValue;
        Integer numLJIIZILJ = LJIIZILJ(recyclerView);
        if (numLJIIZILJ != null && this.d != (iIntValue = numLJIIZILJ.intValue())) {
            InterfaceC2289691Ed2 interfaceC2289691Ed2 = this.k;
            if (interfaceC2289691Ed2 != null) {
                interfaceC2289691Ed2.LIZ(iIntValue, z);
            }
            this.d = iIntValue;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        if (r1 == r0.getItemCount()) goto L12;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r5, androidx.recyclerview.widget.RecyclerView.State r6) {
        /*
            r4 = this;
            java.lang.String r0 = "recycler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.l = r5
            r4.f11234m = r6
            boolean r0 = r4.e
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L38
            androidx.recyclerview.widget.RecyclerView r0 = r4.g
            if (r0 == 0) goto L4b
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            if (r0 == 0) goto L4b
            boolean r0 = r4.n
            if (r0 == 0) goto L4b
            int r1 = r6.getItemCount()
            androidx.recyclerview.widget.RecyclerView r0 = r4.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getItemCount()
            if (r1 != r0) goto L4b
        L38:
            int r0 = r4.b
            int r1 = java.lang.Math.max(r2, r0)
            int r0 = r4.getItemCount()
            int r0 = r0 - r3
            int r0 = java.lang.Math.min(r1, r0)
            r4.scrollToPosition(r0)
            return
        L4b:
            r4.LJIJJLI(r2, r5, r6)
            r4.o = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.ui.gallery.GalleryZoomLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsRemoved(recyclerView, i, i2);
        this.o = true;
        this.p = i;
        this.q = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gal.GalleryZoomLayoutManager", "com_ss_android_ugc_aweme_memories_ui_gallery_GalleryZoomLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJI(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gal.GalleryZoomLayoutManager", "com_ss_android_ugc_aweme_memories_ui_gallery_GalleryZoomLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OK2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 20.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View targetView, RecyclerView.State state2, RecyclerView.SmoothScroller.Action action) {
                int width;
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(state2, "state");
                Intrinsics.checkNotNullParameter(action, "action");
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                int height = 0;
                if (layoutManager != null && layoutManager.canScrollHorizontally()) {
                    ViewGroup.LayoutParams layoutParams = targetView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int decoratedLeft = layoutManager.getDecoratedLeft(targetView) - marginLayoutParams.leftMargin;
                    int decoratedRight = layoutManager.getDecoratedRight(targetView) + marginLayoutParams.rightMargin;
                    int paddingLeft = layoutManager.getPaddingLeft();
                    width = ((int) (((layoutManager.getWidth() - layoutManager.getPaddingRight()) - paddingLeft) / 2.0f)) - (decoratedLeft + ((int) ((decoratedRight - decoratedLeft) / 2.0f)));
                } else {
                    width = 0;
                }
                RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
                if (layoutManager2 != null && layoutManager2.canScrollVertically()) {
                    ViewGroup.LayoutParams layoutParams2 = targetView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int decoratedTop = layoutManager2.getDecoratedTop(targetView) - marginLayoutParams2.topMargin;
                    int decoratedBottom = layoutManager2.getDecoratedBottom(targetView) + marginLayoutParams2.bottomMargin;
                    int paddingTop = layoutManager2.getPaddingTop();
                    height = ((int) (((layoutManager2.getHeight() - layoutManager2.getPaddingBottom()) - paddingTop) / 2.0f)) - (decoratedTop + ((int) ((decoratedBottom - decoratedTop) / 2.0f)));
                }
                float f = width;
                float f2 = f * 1.0f * f;
                float f3 = height;
                int iCalculateTimeForScrolling = calculateTimeForScrolling((int) Math.sqrt(f2 + (1.0f * f3 * f3))) + 400;
                if (iCalculateTimeForScrolling > 0) {
                    action.update(-width, -height, iCalculateTimeForScrolling, this.mDecelerateInterpolator);
                }
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public final int LJIJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iMin;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        int i2 = -i;
        int endAfterPadding = ((LJJ().getEndAfterPadding() - LJJ().getStartAfterPadding()) / 2) + LJJ().getStartAfterPadding();
        if (i >= 0) {
            View childAt = getChildAt(getChildCount() - 1);
            int itemCount = getItemCount() - 1;
            if (childAt != null && getPosition(childAt) >= itemCount) {
                iMin = Math.max(0, Math.min(i, (((childAt.getRight() - childAt.getLeft()) / 2) + childAt.getLeft()) - endAfterPadding));
                i2 = -iMin;
            }
        } else if (this.a == 0) {
            View childAt2 = getChildAt(0);
            Intrinsics.checkNotNull(childAt2);
            iMin = Math.min(0, Math.max(i, (((childAt2.getRight() - childAt2.getLeft()) / 2) + childAt2.getLeft()) - endAfterPadding));
            i2 = -iMin;
        }
        int i3 = -i2;
        LJIL().getClass();
        LJIJJLI(i3, recycler, state);
        offsetChildrenHorizontal(i2);
        return i3;
    }

    public final int LJIJI(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iMin;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        int i2 = -i;
        int endAfterPadding = ((LJJ().getEndAfterPadding() - LJJ().getStartAfterPadding()) / 2) + LJJ().getStartAfterPadding();
        if (i > 0) {
            View childAt = getChildAt(getChildCount() - 1);
            Intrinsics.checkNotNull(childAt);
            if (getPosition(childAt) == getItemCount() - 1) {
                View childAt2 = getChildAt(getChildCount() - 1);
                Intrinsics.checkNotNull(childAt2);
                iMin = Math.max(0, Math.min(i, (((getDecoratedBottom(childAt2) - getDecoratedTop(childAt2)) / 2) + getDecoratedTop(childAt2)) - endAfterPadding));
                i2 = -iMin;
            }
        } else if (this.a == 0) {
            View childAt3 = getChildAt(0);
            Intrinsics.checkNotNull(childAt3);
            iMin = Math.min(0, Math.max(i, (((getDecoratedBottom(childAt3) - getDecoratedTop(childAt3)) / 2) + getDecoratedTop(childAt3)) - endAfterPadding));
            i2 = -iMin;
        }
        int i3 = -i2;
        LJIL().getClass();
        LJIJJLI(i3, recycler, state);
        offsetChildrenVertical(i2);
        return i3;
    }

    public final void LJIJJLI(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int decoratedRight;
        View viewFindViewByPosition;
        View childAt;
        if (getItemCount() == 0) {
            return;
        }
        int startAfterPadding = LJJ().getStartAfterPadding();
        int endAfterPadding = LJJ().getEndAfterPadding();
        int decoratedLeft = -1;
        int i2 = 0;
        if (getChildCount() > 0) {
            if (i >= 0) {
                int childCount = getChildCount();
                int i3 = 0;
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt2 = getChildAt(i4 + i3);
                    Intrinsics.checkNotNull(childAt2);
                    if (getDecoratedRight(childAt2) - i >= startAfterPadding) {
                        break;
                    }
                    removeAndRecycleView(childAt2, recycler);
                    LJIL().LIZ.remove(i4);
                    this.a++;
                    i3--;
                }
                if (this.o && (viewFindViewByPosition = findViewByPosition(this.p - 1)) != null) {
                    RecyclerView recyclerView = this.g;
                    Intrinsics.checkNotNull(recyclerView);
                    int iIndexOfChild = recyclerView.indexOfChild(viewFindViewByPosition) + 1;
                    int i5 = this.q + iIndexOfChild;
                    while (iIndexOfChild < i5) {
                        if (1 <= iIndexOfChild && iIndexOfChild < getChildCount() && (childAt = getChildAt(iIndexOfChild)) != null) {
                            removeAndRecycleView(childAt, recycler);
                            LJIL().LIZ.remove(iIndexOfChild);
                        }
                        iIndexOfChild++;
                    }
                }
            } else {
                for (int childCount2 = getChildCount() - 1; -1 < childCount2; childCount2--) {
                    View childAt3 = getChildAt(childCount2);
                    Intrinsics.checkNotNull(childAt3);
                    if (getDecoratedLeft(childAt3) - i > endAfterPadding) {
                        removeAndRecycleView(childAt3, recycler);
                        LJIL().LIZ.remove(childCount2);
                    }
                }
            }
        }
        int position = this.a;
        int iLJJIFFI = LJJIFFI();
        if (i >= 0) {
            if (getChildCount() != 0) {
                View childAt4 = getChildAt(getChildCount() - 1);
                View viewFindViewByPosition2 = findViewByPosition(this.p - 1);
                if (this.o && viewFindViewByPosition2 != null) {
                    position = this.p;
                    decoratedRight = getDecoratedRight(viewFindViewByPosition2);
                } else if (childAt4 != null) {
                    position = getPosition(childAt4) + 1;
                    decoratedRight = getDecoratedRight(childAt4);
                } else {
                    decoratedRight = -1;
                }
            } else {
                decoratedRight = -1;
            }
            int i6 = position;
            while (i6 < state.getItemCount() && decoratedRight < endAfterPadding + i) {
                Rect rect = LJIL().LIZ.get(i6);
                View viewForPosition = recycler.getViewForPosition(i6);
                Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
                addView(viewForPosition);
                if (rect == null) {
                    rect = new Rect();
                    LJIL().LIZ.put(i6, rect);
                }
                measureChildWithMargins(viewForPosition, i2, i2);
                int decoratedMeasuredWidth = getDecoratedMeasuredWidth(viewForPosition);
                int decoratedMeasuredHeight = getDecoratedMeasuredHeight(viewForPosition);
                int paddingTop = (int) (getPaddingTop() + ((iLJJIFFI - decoratedMeasuredHeight) / 2.0f));
                if (decoratedRight == -1 && position == 0) {
                    int paddingLeft = (int) (getPaddingLeft() + ((((getWidth() - getPaddingRight()) - getPaddingLeft()) - decoratedMeasuredWidth) / 2.0f));
                    rect.set(paddingLeft, paddingTop, decoratedMeasuredWidth + paddingLeft, decoratedMeasuredHeight + paddingTop);
                } else {
                    rect.set(decoratedRight, paddingTop, decoratedMeasuredWidth + decoratedRight, decoratedMeasuredHeight + paddingTop);
                }
                layoutDecorated(viewForPosition, rect.left, rect.top, rect.right, rect.bottom);
                decoratedRight = rect.right;
                i6++;
                i2 = 0;
            }
        } else {
            if (getChildCount() > 0) {
                View childAt5 = getChildAt(0);
                Intrinsics.checkNotNull(childAt5);
                position = getPosition(childAt5) - 1;
                decoratedLeft = getDecoratedLeft(childAt5);
            }
            while (position >= 0 && decoratedLeft > startAfterPadding + i && position < state.getItemCount()) {
                Rect rect2 = LJIL().LIZ.get(position);
                View viewForPosition2 = recycler.getViewForPosition(position);
                Intrinsics.checkNotNullExpressionValue(viewForPosition2, "getViewForPosition(...)");
                addView(viewForPosition2, 0);
                if (rect2 == null) {
                    rect2 = new Rect();
                    LJIL().LIZ.put(position, rect2);
                }
                measureChildWithMargins(viewForPosition2, 0, 0);
                int paddingTop2 = (int) (getPaddingTop() + ((iLJJIFFI - r2) / 2.0f));
                rect2.set(decoratedLeft - getDecoratedMeasuredWidth(viewForPosition2), paddingTop2, decoratedLeft, getDecoratedMeasuredHeight(viewForPosition2) + paddingTop2);
                layoutDecorated(viewForPosition2, rect2.left, rect2.top, rect2.right, rect2.bottom);
                decoratedLeft = rect2.left;
                this.a = position;
                position--;
            }
        }
        LJJIII();
    }
}
