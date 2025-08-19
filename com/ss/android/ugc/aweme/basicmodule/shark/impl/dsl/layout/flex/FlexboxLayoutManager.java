package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex;

import X.C2283001EHn;
import X.C2289591Ecs;
import X.C2289601Ect;
import X.C2289611Ecu;
import X.C2289631Ecw;
import X.InterfaceC2289701Ed3;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements InterfaceC2289701Ed3, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final Rect z = new Rect();
    public int a;
    public int b;
    public int c;
    public int d;
    public final int e;
    public boolean f;
    public boolean g;
    public List<C2289631Ecw> h;
    public final FlexboxHelper i;
    public RecyclerView.Recycler j;
    public RecyclerView.State k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C2289591Ecs f8688m;
    public OrientationHelper n;
    public OrientationHelper o;
    public SavedState p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8689t;
    public final SparseArray<View> u;
    public final Context v;
    public View w;
    public int x;
    public final C2289611Ecu y;

    public void LJIIL(C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getAlignContent() {
        return 5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getAlignItems() {
        return this.d;
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getFlexDirection() {
        return this.a;
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getFlexWrap() {
        return this.b;
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getMaxLine() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new FlexboxManagerLayoutParams(-2, -2);
    }

    public final C2289601Ect LJJIII() {
        return (C2289601Ect) this.l.getValue();
    }

    @Override // X.InterfaceC2289701Ed3
    public final List<C2289631Ecw> getFlexLinesInternal() {
        List<C2289631Ecw> list = this.h;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC2289701Ed3
    public final boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    private final void LJIILLIIL() {
        List<C2289631Ecw> list = this.h;
        if (list != null) {
            list.clear();
        }
        this.f8688m.LIZIZ();
        this.f8688m.LIZLLL = 0;
    }

    private final void LJJIIZI() {
        int widthMode;
        boolean z2;
        if (isMainAxisDirectionHorizontal()) {
            widthMode = getHeightMode();
        } else {
            widthMode = getWidthMode();
        }
        C2289601Ect c2289601EctLJJIII = LJJIII();
        if (widthMode != 0 && widthMode != Integer.MIN_VALUE) {
            z2 = false;
        } else {
            z2 = true;
        }
        c2289601EctLJJIII.LIZIZ = z2;
    }

    public int getFlexItemCount() {
        Integer numValueOf;
        RecyclerView.State state = this.k;
        if (state != null) {
            numValueOf = Integer.valueOf(state.getItemCount());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getSumOfCrossSize() {
        List<C2289631Ecw> list = this.h;
        int i = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                i += ((C2289631Ecw) it.next()).LJI;
            }
        }
        return i;
    }

    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1Dlf
            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.SavedState[] newArray(int i) {
                return new FlexboxLayoutManager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.SavedState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new FlexboxLayoutManager.SavedState();
            }
        };
        public int a;
        public int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SavedState{anchorPosition=");
            sb.append(this.a);
            sb.append(", anchorOffset=");
            sb.append(this.b);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        Integer numValueOf;
        if (this.b == 0) {
            return isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            int width = getWidth();
            View view = this.w;
            if (view != null) {
                numValueOf = Integer.valueOf(view.getWidth());
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = 0;
            }
            if (width <= numValueOf.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        Integer numValueOf;
        if (this.b == 0) {
            if (isMainAxisDirectionHorizontal()) {
                return false;
            }
        } else if (!isMainAxisDirectionHorizontal()) {
            int height = getHeight();
            View view = this.w;
            if (view != null) {
                numValueOf = Integer.valueOf(view.getHeight());
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = 0;
            }
            if (height > numValueOf.intValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getLargestMainSize() {
        List<C2289631Ecw> list = this.h;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        List<C2289631Ecw> list2 = this.h;
        int iMax = Integer.MIN_VALUE;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                iMax = Math.max(iMax, ((C2289631Ecw) it.next()).LJ);
            }
        }
        return iMax;
    }

    private final void LJIJI() {
        if (this.n != null) {
            return;
        }
        if (isMainAxisDirectionHorizontal()) {
            if (this.b == 0) {
                this.n = OrientationHelper.createHorizontalHelper(this);
                this.o = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.n = OrientationHelper.createVerticalHelper(this);
                this.o = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.b == 0) {
            this.n = OrientationHelper.createVerticalHelper(this);
            this.o = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.n = OrientationHelper.createHorizontalHelper(this);
            this.o = OrientationHelper.createVerticalHelper(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        if (this.p != null) {
            SavedState savedState = this.p;
            Intrinsics.checkNotNull(savedState);
            Intrinsics.checkNotNullParameter(savedState, "savedState");
            SavedState savedState2 = new SavedState();
            savedState2.a = savedState.a;
            savedState2.b = savedState.b;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                savedState3.a = getPosition(childAt);
                OrientationHelper orientationHelper = this.n;
                if (orientationHelper != null) {
                    savedState3.b = orientationHelper.getDecoratedStart(childAt) - orientationHelper.getStartAfterPadding();
                }
            }
            return savedState3;
        }
        savedState3.a = -1;
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        return lp instanceof FlexboxManagerLayoutParams;
    }

    @Override // X.InterfaceC2289701Ed3
    public final View getReorderedFlexItemAt(int i) {
        return getFlexItemAt(i);
    }

    @Override // X.InterfaceC2289701Ed3
    public final void setFlexLines(List<C2289631Ecw> flexLines) {
        Intrinsics.checkNotNullParameter(flexLines, "flexLines");
        this.h = flexLines;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return computeScrollRange(state);
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // X.InterfaceC2289701Ed3
    public final View getFlexItemAt(int i) {
        View view = this.u.get(i);
        if (view == null) {
            RecyclerView.Recycler recycler = this.j;
            if (recycler != null) {
                return recycler.getViewForPosition(i);
            }
            return null;
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToWindow(recyclerView);
        Object parent = recyclerView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        this.w = (View) parent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutCompleted(state);
        this.p = null;
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.x = -1;
        this.f8688m.LIZIZ();
        this.u.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof SavedState) {
            this.p = (SavedState) state;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        this.q = i;
        this.r = Integer.MIN_VALUE;
        SavedState savedState = this.p;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public final void setAlignItems(int i) {
        int i2 = this.d;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                LJIILLIIL();
            }
            this.d = i;
            requestLayout();
        }
    }

    public final void setFlexDirection(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.n = null;
            this.o = null;
            LJIILLIIL();
            requestLayout();
        }
    }

    private final View LJIJJLI(int i) {
        View viewLJJII;
        int i2;
        List<C2289631Ecw> list;
        C2289631Ecw c2289631Ecw;
        int[] iArr = this.i.LIZJ;
        if (iArr == null || (viewLJJII = LJJII(0, getChildCount(), i)) == null || (i2 = iArr[getPosition(viewLJJII)]) == -1 || (list = this.h) == null || (c2289631Ecw = list.get(i2)) == null) {
            return null;
        }
        return LJIL(viewLJJII, c2289631Ecw);
    }

    private final View LJJ(int i) {
        C2289631Ecw c2289631Ecw;
        int[] iArr = this.i.LIZJ;
        if (iArr != null) {
            View viewLJJII = LJJII(getChildCount() - 1, -1, i);
            if (viewLJJII == null) {
                return null;
            }
            int i2 = iArr[getPosition(viewLJJII)];
            List<C2289631Ecw> list = this.h;
            if (list == null || (c2289631Ecw = list.get(i2)) == null) {
                return null;
            }
            return LJJI(viewLJJII, c2289631Ecw);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        View childAt;
        int i2;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        if (i < getPosition(childAt)) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        if (isMainAxisDirectionHorizontal()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    public final void setFlexWrap(int i) {
        if (i != 2) {
            int i2 = this.b;
            if (i2 != i) {
                if (i2 == 0 || i == 0) {
                    removeAllViews();
                    LJIILLIIL();
                }
                this.b = i;
                this.n = null;
                this.o = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    private final int LJJIIJZLJL(int i) {
        View view;
        int height;
        int height2;
        int i2;
        if (getChildCount() == 0 || i == 0 || (view = this.w) == null) {
            return 0;
        }
        LJIJI();
        if (isMainAxisDirectionHorizontal()) {
            height = view.getWidth();
            height2 = getWidth();
        } else {
            height = view.getHeight();
            height2 = getHeight();
        }
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((height2 + this.f8688m.LIZLLL) - height, iAbs);
            }
            i2 = this.f8688m.LIZLLL;
            if (i2 + i <= 0) {
                return i;
            }
        } else {
            if (i > 0) {
                return Math.min((height2 - this.f8688m.LIZLLL) - height, i);
            }
            i2 = this.f8688m.LIZLLL;
            if (i2 + i >= 0) {
                return i;
            }
        }
        return -i2;
    }

    private final void LJJIJ(int i) {
        int decoratedStart;
        int position = -1;
        View viewLJJIFFI = LJJIFFI(getChildCount() - 1, -1);
        if (viewLJJIFFI != null) {
            position = getPosition(viewLJJIFFI);
        }
        if (i >= position) {
            return;
        }
        int childCount = getChildCount();
        this.i.LJI(childCount);
        this.i.LJII(childCount);
        this.i.LJFF(childCount);
        int[] iArr = this.i.LIZJ;
        if (iArr != null) {
            OrientationHelper orientationHelper = this.n;
            if (orientationHelper != null) {
                if (i >= iArr.length) {
                    return;
                }
                this.x = i;
                View childAt = getChildAt(0);
                if (childAt == null) {
                    return;
                }
                this.q = getPosition(childAt);
                if (!isMainAxisDirectionHorizontal() && this.f) {
                    decoratedStart = orientationHelper.getDecoratedEnd(childAt) + orientationHelper.getEndPadding();
                } else {
                    decoratedStart = orientationHelper.getDecoratedStart(childAt) - orientationHelper.getStartAfterPadding();
                }
                this.r = decoratedStart;
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    private final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        LJIJI();
        OrientationHelper orientationHelper = this.n;
        if (orientationHelper != null) {
            View viewLJIJJLI = LJIJJLI(itemCount);
            View viewLJJ = LJJ(itemCount);
            if (state.getItemCount() == 0 || viewLJIJJLI == null || viewLJJ == null) {
                return 0;
            }
            return Math.min(orientationHelper.getTotalSpace(), orientationHelper.getDecoratedEnd(viewLJJ) - orientationHelper.getDecoratedStart(viewLJIJJLI));
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    private final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewLJIJJLI = LJIJJLI(itemCount);
        View viewLJJ = LJJ(itemCount);
        if (state.getItemCount() == 0 || viewLJIJJLI == null || viewLJJ == null) {
            return 0;
        }
        int[] iArr = this.i.LIZJ;
        if (this.n != null) {
            if (iArr != null) {
                int position = getPosition(viewLJIJJLI);
                int position2 = getPosition(viewLJJ);
                int iAbs = (int) Math.abs(r4.getDecoratedEnd(viewLJJ) - r4.getDecoratedStart(viewLJIJJLI));
                int i = iArr[position];
                if (i == -1 || i == 0) {
                    return 0;
                }
                return Math.round((i * (iAbs / ((iArr[position2] - i) + 1))) + (r4.getStartAfterPadding() - r4.getDecoratedStart(viewLJIJJLI)));
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    private final int computeScrollRange(RecyclerView.State state) {
        int position;
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewLJIJJLI = LJIJJLI(itemCount);
        View viewLJJ = LJJ(itemCount);
        if (state.getItemCount() == 0 || viewLJIJJLI == null || viewLJJ == null) {
            return 0;
        }
        if (this.n != null) {
            View viewLJJIFFI = LJJIFFI(0, getChildCount());
            int position2 = -1;
            if (viewLJJIFFI != null) {
                position = getPosition(viewLJJIFFI);
            } else {
                position = -1;
            }
            View viewLJJIFFI2 = LJJIFFI(getChildCount() - 1, -1);
            if (viewLJJIFFI2 != null) {
                position2 = getPosition(viewLJJIFFI2);
            }
            return (int) ((Math.abs(r4.getDecoratedEnd(viewLJJ) - r4.getDecoratedStart(viewLJIJJLI)) / ((position2 - position) + 1)) * state.getItemCount());
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context c, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new FlexboxManagerLayoutParams(c, attrs);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        super.onDetachedFromWindow(view, recycler);
    }

    @Override // X.InterfaceC2289701Ed3
    public final void updateViewCache(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.u.put(i, view);
    }

    private final View LJJIFFI(int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        if (i2 > i) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                int width = getWidth() - getPaddingRight();
                int height = getHeight() - getPaddingBottom();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                ViewGroup.LayoutParams layoutParams4 = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                if (decoratedLeft < width && decoratedRight < paddingLeft) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (decoratedTop < height && decoratedBottom < paddingTop) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z2 && z3) {
                    return childAt;
                }
            }
            i += i3;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIL(android.view.View r8, X.C2289631Ecw r9) {
        /*
            r7 = this;
            boolean r6 = r7.isMainAxisDirectionHorizontal()
            androidx.recyclerview.widget.OrientationHelper r5 = r7.n
            if (r5 == 0) goto L3b
            int r4 = r9.LJII
            r3 = 1
        Lb:
            if (r3 >= r4) goto L3a
            android.view.View r2 = r7.getChildAt(r3)
            if (r2 == 0) goto L2c
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 == r0) goto L2c
            boolean r0 = r7.f
            if (r0 == 0) goto L2f
            if (r6 != 0) goto L2f
            int r1 = r5.getDecoratedEnd(r8)
            int r0 = r5.getDecoratedEnd(r2)
            if (r1 >= r0) goto L2c
        L2b:
            r8 = r2
        L2c:
            int r3 = r3 + 1
            goto Lb
        L2f:
            int r1 = r5.getDecoratedStart(r8)
            int r0 = r5.getDecoratedStart(r2)
            if (r1 <= r0) goto L2c
            goto L2b
        L3a:
            return r8
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager.LJIL(android.view.View, X.1Ecw):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJI(android.view.View r8, X.C2289631Ecw r9) {
        /*
            r7 = this;
            boolean r6 = r7.isMainAxisDirectionHorizontal()
            androidx.recyclerview.widget.OrientationHelper r5 = r7.n
            if (r5 == 0) goto L47
            int r0 = r7.getChildCount()
            int r4 = r0 + (-2)
            int r1 = r7.getChildCount()
            int r0 = r9.LJII
            int r1 = r1 - r0
            int r3 = r1 + (-1)
        L17:
            if (r4 <= r3) goto L46
            android.view.View r2 = r7.getChildAt(r4)
            if (r2 == 0) goto L38
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 == r0) goto L38
            boolean r0 = r7.f
            if (r0 == 0) goto L3b
            if (r6 != 0) goto L3b
            int r1 = r5.getDecoratedStart(r8)
            int r0 = r5.getDecoratedStart(r2)
            if (r1 <= r0) goto L38
        L37:
            r8 = r2
        L38:
            int r4 = r4 + (-1)
            goto L17
        L3b:
            int r1 = r5.getDecoratedEnd(r8)
            int r0 = r5.getDecoratedEnd(r2)
            if (r1 >= r0) goto L38
            goto L37
        L46:
            return r8
        L47:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager.LJJI(android.view.View, X.1Ecw):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(androidx.recyclerview.widget.RecyclerView.Recycler r14, X.C2289601Ect r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager.LJJIIZ(androidx.recyclerview.widget.RecyclerView$Recycler, X.1Ect):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x027b  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r26, androidx.recyclerview.widget.RecyclerView.State r27) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsAdded(recyclerView, i, i2);
        LJJIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsRemoved(recyclerView, i, i2);
        LJJIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsUpdated(recyclerView, i, i2);
        LJJIJ(i);
    }

    public int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    public int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // X.InterfaceC2289701Ed3
    public final int getDecorationLengthMainAxis(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIIZILJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.FlexboxLayoutManager", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_flex_FlexboxLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.FlexboxLayoutManager", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_flex_FlexboxLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public final int LJIIZILJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (isMainAxisDirectionHorizontal() && this.b != 0) {
            int iLJJIIJZLJL = LJJIIJZLJL(i);
            this.f8688m.LIZLLL += iLJJIIJZLJL;
            OrientationHelper orientationHelper = this.o;
            if (orientationHelper != null) {
                orientationHelper.offsetChildren(-iLJJIIJZLJL);
            }
            return iLJJIIJZLJL;
        }
        int iLJJIIJ = LJJIIJ(i, recycler, state);
        this.u.clear();
        return iLJJIIJ;
    }

    public final int LJIJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (isMainAxisDirectionHorizontal() || (this.b == 0 && !isMainAxisDirectionHorizontal())) {
            int iLJJIIJ = LJJIIJ(i, recycler, state);
            this.u.clear();
            return iLJJIIJ;
        }
        int iLJJIIJZLJL = LJJIIJZLJL(i);
        this.f8688m.LIZLLL += iLJJIIJZLJL;
        OrientationHelper orientationHelper = this.o;
        if (orientationHelper == null) {
            return iLJJIIJZLJL;
        }
        orientationHelper.offsetChildren(-iLJJIIJZLJL);
        return iLJJIIJZLJL;
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
        this.h = new ArrayList();
        this.i = new FlexboxHelper(this);
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(74));
        this.f8688m = new C2289591Ecs(this);
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.s = Integer.MIN_VALUE;
        this.f8689t = Integer.MIN_VALUE;
        this.u = new SparseArray<>();
        this.x = -1;
        this.y = new C2289611Ecu();
        setFlexDirection(i);
        setFlexWrap(i2);
        this.d = 4;
        this.v = context;
    }

    private final View LJJII(int i, int i2, int i3) {
        int i4;
        int position;
        LJIJI();
        OrientationHelper orientationHelper = this.n;
        View view = null;
        if (orientationHelper == null) {
            return null;
        }
        int startAfterPadding = orientationHelper.getStartAfterPadding();
        int endAfterPadding = orientationHelper.getEndAfterPadding();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i3) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                if (((RecyclerView.LayoutParams) layoutParams).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (orientationHelper.getDecoratedStart(childAt) >= startAfterPadding && orientationHelper.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    public final void LJJIJIIJI(C2289591Ecs c2289591Ecs, boolean z2, boolean z3) {
        Integer numValueOf;
        Integer numValueOf2;
        int i;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer num = 0;
        if (z3) {
            LJJIIZI();
        } else {
            LJJIII().LIZIZ = false;
        }
        C2289631Ecw c2289631Ecw = null;
        if (!isMainAxisDirectionHorizontal() && this.f) {
            LJJIII().LIZ = c2289591Ecs.LIZJ - getPaddingRight();
        } else {
            C2289601Ect c2289601EctLJJIII = LJJIII();
            OrientationHelper orientationHelper = this.n;
            if (orientationHelper == null || (numValueOf = Integer.valueOf(orientationHelper.getEndAfterPadding())) == null) {
                numValueOf = num;
            }
            c2289601EctLJJIII.LIZ = numValueOf.intValue() - c2289591Ecs.LIZJ;
        }
        LJJIII().LIZLLL = c2289591Ecs.LIZ;
        LJJIII().LJII = 1;
        LJJIII().LJIIIIZZ = 1;
        LJJIII().LJ = c2289591Ecs.LIZJ;
        LJJIII().LJFF = Integer.MIN_VALUE;
        LJJIII().LIZJ = c2289591Ecs.LIZIZ;
        if (z2) {
            List<C2289631Ecw> list = this.h;
            if (list == null || (numValueOf2 = Integer.valueOf(list.size())) == null) {
                numValueOf2 = num;
            }
            if (numValueOf2.intValue() > 1 && (i = c2289591Ecs.LIZIZ) >= 0) {
                List<C2289631Ecw> list2 = this.h;
                if (list2 == null || (numValueOf3 = Integer.valueOf(list2.size())) == null) {
                    numValueOf3 = num;
                }
                if (i < numValueOf3.intValue() - 1) {
                    List<C2289631Ecw> list3 = this.h;
                    if (list3 != null) {
                        c2289631Ecw = list3.get(c2289591Ecs.LIZIZ);
                    }
                    LJJIII().LIZJ++;
                    C2289601Ect c2289601EctLJJIII2 = LJJIII();
                    int i2 = c2289601EctLJJIII2.LIZLLL;
                    if (c2289631Ecw != null && (numValueOf4 = Integer.valueOf(c2289631Ecw.LJII)) != null) {
                        num = numValueOf4;
                    }
                    c2289601EctLJJIII2.LIZLLL = i2 + num.intValue();
                }
            }
        }
    }

    public final void LJJIJIIJIL(C2289591Ecs c2289591Ecs, boolean z2, boolean z3) {
        Integer numValueOf;
        C2289631Ecw c2289631Ecw;
        Integer numValueOf2;
        OrientationHelper orientationHelper = this.n;
        if (orientationHelper == null) {
            return;
        }
        if (z3) {
            LJJIIZI();
        } else {
            LJJIII().LIZIZ = false;
        }
        Integer numValueOf3 = null;
        if (!isMainAxisDirectionHorizontal() && this.f) {
            C2289601Ect c2289601EctLJJIII = LJJIII();
            View view = this.w;
            if (view != null) {
                numValueOf2 = Integer.valueOf(view.getWidth());
            } else {
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                numValueOf2 = 0;
            }
            c2289601EctLJJIII.LIZ = (numValueOf2.intValue() - c2289591Ecs.LIZJ) - orientationHelper.getStartAfterPadding();
        } else {
            LJJIII().LIZ = c2289591Ecs.LIZJ - orientationHelper.getStartAfterPadding();
        }
        LJJIII().LIZLLL = c2289591Ecs.LIZ;
        LJJIII().LJII = 1;
        LJJIII().LJIIIIZZ = -1;
        LJJIII().LJ = c2289591Ecs.LIZJ;
        LJJIII().LJFF = Integer.MIN_VALUE;
        C2289601Ect c2289601EctLJJIII2 = LJJIII();
        int i = c2289591Ecs.LIZIZ;
        c2289601EctLJJIII2.LIZJ = i;
        if (z2 && i > 0) {
            List<C2289631Ecw> list = this.h;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = 0;
            }
            int iIntValue = numValueOf.intValue();
            int i2 = c2289591Ecs.LIZIZ;
            if (iIntValue > i2) {
                List<C2289631Ecw> list2 = this.h;
                if (list2 != null) {
                    c2289631Ecw = list2.get(i2);
                } else {
                    c2289631Ecw = null;
                }
                C2289601Ect c2289601EctLJJIII3 = LJJIII();
                c2289601EctLJJIII3.LIZJ--;
                C2289601Ect c2289601EctLJJIII4 = LJJIII();
                int i3 = c2289601EctLJJIII4.LIZLLL;
                if (c2289631Ecw != null) {
                    numValueOf3 = Integer.valueOf(c2289631Ecw.LJII);
                }
                if (numValueOf3 == null) {
                    numValueOf3 = 0;
                }
                c2289601EctLJJIII4.LIZLLL = i3 - numValueOf3.intValue();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[PHI: r16
      0x0024: PHI (r16v3 boolean) = (r16v0 boolean), (r16v4 boolean) binds: [B:75:0x0280, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0284 A[PHI: r16
      0x0284: PHI (r16v1 boolean) = (r16v0 boolean), (r16v4 boolean) binds: [B:75:0x0280, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int LJJIIJ(int r18, androidx.recyclerview.widget.RecyclerView.Recycler r19, androidx.recyclerview.widget.RecyclerView.State r20) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager.LJJIIJ(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x0418, code lost:
    
        r4 = r37.LIZ - r21;
        r37.LIZ = r4;
        r3 = r37.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0422, code lost:
    
        if (r3 == Integer.MIN_VALUE) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0424, code lost:
    
        r3 = r3 + r21;
        r37.LJFF = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0428, code lost:
    
        if (r4 >= 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x042a, code lost:
    
        r37.LJFF = r3 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x042d, code lost:
    
        LJJIIZ(r35, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0436, code lost:
    
        return r2 - r37.LIZ;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJJ(androidx.recyclerview.widget.RecyclerView.Recycler r35, androidx.recyclerview.widget.RecyclerView.State r36, X.C2289601Ect r37) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutManager.LJIJJ(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, X.1Ect):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsMoved(recyclerView, i, i2, i3);
        LJJIJ(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onItemsUpdated(recyclerView, i, i2, obj);
        LJJIJ(i);
    }

    private final boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        if (!view.isLayoutRequested() && isMeasurementCacheEnabled() && C2283001EHn.LIZ(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && C2283001EHn.LIZ(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
            return false;
        }
        return true;
    }

    public void LJFF(View view, int i, int i2, C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        calculateItemDecorationsForChild(view, z);
        if (isMainAxisDirectionHorizontal()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            flexLine.LJ += leftDecorationWidth;
            flexLine.LJFF += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            flexLine.LJ += topDecorationHeight;
            flexLine.LJFF += topDecorationHeight;
        }
    }

    private final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iLJJIIJ;
        int endAfterPadding;
        OrientationHelper orientationHelper = this.n;
        if (orientationHelper != null) {
            if (!isMainAxisDirectionHorizontal() && this.f) {
                int startAfterPadding = i - orientationHelper.getStartAfterPadding();
                if (startAfterPadding <= 0) {
                    return 0;
                }
                iLJJIIJ = LJJIIJ(startAfterPadding, recycler, state);
            } else {
                int endAfterPadding2 = orientationHelper.getEndAfterPadding() - i;
                if (endAfterPadding2 <= 0) {
                    return 0;
                }
                iLJJIIJ = -LJJIIJ(-endAfterPadding2, recycler, state);
            }
            int i2 = i + iLJJIIJ;
            if (z2 && (endAfterPadding = orientationHelper.getEndAfterPadding() - i) > 0) {
                orientationHelper.offsetChildren(endAfterPadding);
                return endAfterPadding + i2;
            }
            return iLJJIIJ;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    private final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iLJJIIJ;
        int startAfterPadding;
        OrientationHelper orientationHelper = this.n;
        if (orientationHelper != null) {
            if (!isMainAxisDirectionHorizontal() && this.f) {
                int endAfterPadding = orientationHelper.getEndAfterPadding() - i;
                if (endAfterPadding <= 0) {
                    return 0;
                }
                iLJJIIJ = LJJIIJ(-endAfterPadding, recycler, state);
            } else {
                int startAfterPadding2 = i - orientationHelper.getStartAfterPadding();
                if (startAfterPadding2 <= 0) {
                    return 0;
                }
                iLJJIIJ = -LJJIIJ(startAfterPadding2, recycler, state);
            }
            int i2 = i + iLJJIIJ;
            if (z2 && (startAfterPadding = i2 - orientationHelper.getStartAfterPadding()) > 0) {
                orientationHelper.offsetChildren(-startAfterPadding);
                return iLJJIIJ - startAfterPadding;
            }
            return iLJJIIJ;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
        this.h = new ArrayList();
        this.i = new FlexboxHelper(this);
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(74));
        this.f8688m = new C2289591Ecs(this);
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.s = Integer.MIN_VALUE;
        this.f8689t = Integer.MIN_VALUE;
        this.u = new SparseArray<>();
        this.x = -1;
        this.y = new C2289611Ecu();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i4 = properties.orientation;
        if (i4 != 0) {
            if (i4 == 1) {
                if (properties.reverseLayout) {
                    i3 = 3;
                } else {
                    i3 = 2;
                }
                this.a = i3;
            }
        } else {
            this.a = properties.reverseLayout ? 1 : 0;
        }
        setFlexWrap(1);
        this.d = 4;
        this.v = context;
    }
}
