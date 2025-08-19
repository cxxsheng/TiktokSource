package com.google.android.flexbox;

import X.C2289851EdI;
import X.C2289861EdJ;
import X.C2289871EdK;
import X.C2289881EdL;
import X.C2289931EdQ;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements FlexContainer, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final Rect z = new Rect();
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public List<C2289871EdK> h;
    public final C2289861EdJ i;
    public RecyclerView.Recycler j;
    public RecyclerView.State k;
    public C2289851EdI l;

    /* renamed from: m, reason: collision with root package name */
    public final C2289881EdL f8171m;
    public OrientationHelper n;
    public OrientationHelper o;
    public SavedState p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8172t;
    public final SparseArray<View> u;
    public final Context v;
    public View w;
    public int x;
    public final C2289931EdQ y;

    @Override // com.google.android.flexbox.FlexContainer
    public final int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void onNewFlexLineAdded(C2289871EdK c2289871EdK) {
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: X.1EdO
            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.LayoutParams[] newArray(int i) {
                return new FlexboxLayoutManager.LayoutParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.LayoutParams createFromParcel(Parcel parcel) {
                return new FlexboxLayoutManager.LayoutParams(parcel);
            }
        };
        public final float a;
        public final float b;
        public final int c;
        public final float d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int LJJJJLI() {
            return this.h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float LJLJI() {
            return this.d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float LJZ() {
            return this.a;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int LLFII() {
            return this.c;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final boolean LLFZ() {
            return this.i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float LLIIIZ() {
            return this.b;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMaxWidth() {
            return this.g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMinHeight() {
            return this.f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMinWidth() {
            return this.e;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        public LayoutParams() {
            super(-2, -2);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            boolean z;
            super(-2, -2);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            this.c = parcel.readInt();
            this.d = parcel.readFloat();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.b = 1.0f;
            this.c = -1;
            this.d = -1.0f;
            this.g = ViewCompat.MEASURED_SIZE_MASK;
            this.h = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeInt(this.c);
            parcel.writeFloat(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1EdP
            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.SavedState[] newArray(int i) {
                return new FlexboxLayoutManager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FlexboxLayoutManager.SavedState createFromParcel(Parcel parcel) {
                return new FlexboxLayoutManager.SavedState(parcel);
            }
        };
        public int a;
        public int b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SavedState{mAnchorPosition=");
            sb.append(this.a);
            sb.append(", mAnchorOffset=");
            sb.append(this.b);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
        }

        public SavedState(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getAlignItems() {
        return this.d;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getFlexDirection() {
        return this.a;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final List<C2289871EdK> getFlexLinesInternal() {
        return this.h;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getFlexWrap() {
        return this.b;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getJustifyContent() {
        return this.c;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getMaxLine() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getFlexItemCount() {
        return this.k.getItemCount();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public final void LJJIII() {
        int widthMode;
        boolean z2;
        if (isMainAxisDirectionHorizontal()) {
            widthMode = getHeightMode();
        } else {
            widthMode = getWidthMode();
        }
        C2289851EdI c2289851EdI = this.l;
        if (widthMode != 0 && widthMode != Integer.MIN_VALUE) {
            z2 = false;
        } else {
            z2 = true;
        }
        c2289851EdI.LIZIZ = z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (isMainAxisDirectionHorizontal() && getWidth() <= this.w.getWidth()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (!isMainAxisDirectionHorizontal() && getHeight() <= this.w.getHeight()) {
            return false;
        }
        return true;
    }

    public final int findFirstVisibleItemPosition() {
        View viewLJIL = LJIL(0, getChildCount());
        if (viewLJIL == null) {
            return -1;
        }
        return getPosition(viewLJIL);
    }

    public final int findLastVisibleItemPosition() {
        View viewLJIL = LJIL(getChildCount() - 1, -1);
        if (viewLJIL == null) {
            return -1;
        }
        return getPosition(viewLJIL);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getSumOfCrossSize() {
        int size = this.h.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.h.get(i2).LJI;
        }
        return i;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final List<C2289871EdK> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.h.size());
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            C2289871EdK c2289871EdK = this.h.get(i);
            if (c2289871EdK.LJII != 0) {
                arrayList.add(c2289871EdK);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getLargestMainSize() {
        if (this.h.size() == 0) {
            return 0;
        }
        int size = this.h.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, this.h.get(i).LJ);
        }
        return iMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        if (this.p != null) {
            return new SavedState(this.p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            savedState.a = getPosition(childAt);
            savedState.b = this.n.getDecoratedStart(childAt) - this.n.getStartAfterPadding();
            return savedState;
        }
        savedState.a = -1;
        return savedState;
    }

    public final void LJIILLIIL() {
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
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void setFlexLines(List<C2289871EdK> list) {
        this.h = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        computeScrollOffset(state);
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final View getReorderedFlexItemAt(int i) {
        return getFlexItemAt(i);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void setAlignContent(int i) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.w = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.p = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setJustifyContent(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void setMaxLine(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final View getFlexItemAt(int i) {
        View view = this.u.get(i);
        if (view != null) {
            return view;
        }
        return this.j.getViewForPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.p = null;
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.x = -1;
        this.f8171m.LIZIZ();
        this.u.clear();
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

    public final View LJIJ(int i) {
        View viewLJJ = LJJ(0, getChildCount(), i);
        if (viewLJJ == null) {
            return null;
        }
        int i2 = this.i.LIZJ[getPosition(viewLJJ)];
        if (i2 == -1) {
            return null;
        }
        return LJIJI(viewLJJ, this.h.get(i2));
    }

    public final View LJIJJ(int i) {
        View viewLJJ = LJJ(getChildCount() - 1, -1, i);
        if (viewLJJ == null) {
            return null;
        }
        return LJIJJLI(viewLJJ, this.h.get(this.i.LIZJ[getPosition(viewLJJ)]));
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        LJIILLIIL();
        View viewLJIJ = LJIJ(itemCount);
        View viewLJIJJ = LJIJJ(itemCount);
        if (state.getItemCount() == 0 || viewLJIJ == null || viewLJIJJ == null) {
            return 0;
        }
        return Math.min(this.n.getTotalSpace(), this.n.getDecoratedEnd(viewLJIJJ) - this.n.getDecoratedStart(viewLJIJ));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i) {
        int i2;
        if (getChildCount() == 0) {
            return null;
        }
        if (i < getPosition(getChildAt(0))) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        if (isMainAxisDirectionHorizontal()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignItems(int i) {
        int i2 = this.d;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                this.h.clear();
                this.f8171m.LIZIZ();
                this.f8171m.LIZLLL = 0;
            }
            this.d = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexDirection(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.n = null;
            this.o = null;
            this.h.clear();
            this.f8171m.LIZIZ();
            this.f8171m.LIZLLL = 0;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexWrap(int i) {
        if (i != 2) {
            int i2 = this.b;
            if (i2 != i) {
                if (i2 == 0 || i == 0) {
                    removeAllViews();
                    this.h.clear();
                    this.f8171m.LIZIZ();
                    this.f8171m.LIZLLL = 0;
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

    public final int LJJIFFI(int i) {
        int height;
        int height2;
        int i2;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        LJIILLIIL();
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.w;
        if (zIsMainAxisDirectionHorizontal) {
            height = view.getWidth();
            height2 = getWidth();
        } else {
            height = view.getHeight();
            height2 = getHeight();
        }
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((height2 + this.f8171m.LIZLLL) - height, iAbs);
            }
            i2 = this.f8171m.LIZLLL;
            if (i2 + i <= 0) {
                return i;
            }
        } else {
            if (i > 0) {
                return Math.min((height2 - this.f8171m.LIZLLL) - height, i);
            }
            i2 = this.f8171m.LIZLLL;
            if (i2 + i >= 0) {
                return i;
            }
        }
        return -i2;
    }

    public final void LJJIIJ(int i) {
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        if (i >= iFindLastVisibleItemPosition) {
            return;
        }
        int childCount = getChildCount();
        this.i.LJIIIZ(childCount);
        this.i.LJIIJ(childCount);
        this.i.LJIIIIZZ(childCount);
        if (i >= this.i.LIZJ.length) {
            return;
        }
        this.x = i;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        if (iFindFirstVisibleItemPosition <= i && i <= iFindLastVisibleItemPosition) {
            return;
        }
        this.q = getPosition(childAt);
        if (!isMainAxisDirectionHorizontal() && this.f) {
            this.r = this.n.getDecoratedEnd(childAt) + this.n.getEndPadding();
        } else {
            this.r = this.n.getDecoratedStart(childAt) - this.n.getStartAfterPadding();
        }
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewLJIJ = LJIJ(itemCount);
        View viewLJIJJ = LJIJJ(itemCount);
        if (state.getItemCount() != 0 && viewLJIJ != null && viewLJIJJ != null) {
            int position = getPosition(viewLJIJ);
            int position2 = getPosition(viewLJIJJ);
            int iAbs = Math.abs(this.n.getDecoratedEnd(viewLJIJJ) - this.n.getDecoratedStart(viewLJIJ));
            int[] iArr = this.i.LIZJ;
            int i = iArr[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((iArr[position2] - i) + 1))) + (this.n.getStartAfterPadding() - this.n.getDecoratedStart(viewLJIJ)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewLJIJ = LJIJ(itemCount);
        View viewLJIJJ = LJIJJ(itemCount);
        if (state.getItemCount() == 0 || viewLJIJ == null || viewLJIJJ == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = findLastVisibleItemPosition();
        return (int) ((Math.abs(this.n.getDecoratedEnd(viewLJIJJ) - this.n.getDecoratedStart(viewLJIJ)) / ((iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    public FlexboxLayoutManager(Context context, int i) {
        this(context, i, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void updateViewCache(int i, View view) {
        this.u.put(i, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIJI(android.view.View r7, X.C2289871EdK r8) {
        /*
            r6 = this;
            boolean r5 = r6.isMainAxisDirectionHorizontal()
            int r4 = r8.LJII
            r3 = 1
        L7:
            if (r3 >= r4) goto L3e
            android.view.View r2 = r6.getChildAt(r3)
            if (r2 == 0) goto L2c
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 == r0) goto L2c
            boolean r0 = r6.f
            if (r0 == 0) goto L2f
            if (r5 != 0) goto L2f
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r1 = r0.getDecoratedEnd(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r0 = r0.getDecoratedEnd(r2)
            if (r1 >= r0) goto L2c
        L2b:
            r7 = r2
        L2c:
            int r3 = r3 + 1
            goto L7
        L2f:
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r1 = r0.getDecoratedStart(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r0 = r0.getDecoratedStart(r2)
            if (r1 <= r0) goto L2c
            goto L2b
        L3e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.LJIJI(android.view.View, X.1EdK):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIJJLI(android.view.View r7, X.C2289871EdK r8) {
        /*
            r6 = this;
            boolean r5 = r6.isMainAxisDirectionHorizontal()
            int r0 = r6.getChildCount()
            int r3 = r0 + (-2)
            int r1 = r6.getChildCount()
            int r0 = r8.LJII
            int r1 = r1 - r0
            int r4 = r1 + (-1)
        L13:
            if (r3 <= r4) goto L4a
            android.view.View r2 = r6.getChildAt(r3)
            if (r2 == 0) goto L38
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 == r0) goto L38
            boolean r0 = r6.f
            if (r0 == 0) goto L3b
            if (r5 != 0) goto L3b
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r1 = r0.getDecoratedStart(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r0 = r0.getDecoratedStart(r2)
            if (r1 <= r0) goto L38
        L37:
            r7 = r2
        L38:
            int r3 = r3 + (-1)
            goto L13
        L3b:
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r1 = r0.getDecoratedEnd(r7)
            androidx.recyclerview.widget.OrientationHelper r0 = r6.n
            int r0 = r0.getDecoratedEnd(r2)
            if (r1 >= r0) goto L38
            goto L37
        L4a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.LJIJJLI(android.view.View, X.1EdK):android.view.View");
    }

    public final View LJIL(int i, int i2) {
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
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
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
            i += i3;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(androidx.recyclerview.widget.RecyclerView.Recycler r11, X.C2289851EdI r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.LJJII(androidx.recyclerview.widget.RecyclerView$Recycler, X.1EdI):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0211  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r24, androidx.recyclerview.widget.RecyclerView.State r25) {
        /*
            Method dump skipped, instructions count: 1145
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        LJJIIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        LJJIIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        LJJIIJ(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final int getDecorationLengthMainAxis(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i) {
                return false;
            }
            return true;
        }
        if (size < i) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (!isMainAxisDirectionHorizontal()) {
                int iLJJI = LJJI(i, recycler, state);
                this.u.clear();
                return iLJJI;
            }
            int iLJJIFFI = LJJIFFI(i);
            this.f8171m.LIZLLL += iLJJIFFI;
            this.o.offsetChildren(-iLJJIFFI);
            return iLJJIFFI;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (isMainAxisDirectionHorizontal()) {
                int iLJJI = LJJI(i, recycler, state);
                this.u.clear();
                return iLJJI;
            }
            int iLJJIFFI = LJJIFFI(i);
            this.f8171m.LIZLLL += iLJJIFFI;
            this.o.offsetChildren(-iLJJIFFI);
            return iLJJIFFI;
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public final View LJJ(int i, int i2, int i3) {
        int i4;
        LJIILLIIL();
        if (this.l == null) {
            this.l = new C2289851EdI();
        }
        int startAfterPadding = this.n.getStartAfterPadding();
        int endAfterPadding = this.n.getEndAfterPadding();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.n.getDecoratedStart(childAt) >= startAfterPadding && this.n.getDecoratedEnd(childAt) <= endAfterPadding) {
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

    public final void LJJIIJZLJL(C2289881EdL c2289881EdL, boolean z2, boolean z3) {
        int i;
        if (z3) {
            LJJIII();
        } else {
            this.l.LIZIZ = false;
        }
        if (!isMainAxisDirectionHorizontal() && this.f) {
            this.l.LIZ = c2289881EdL.LIZJ - getPaddingRight();
        } else {
            this.l.LIZ = this.n.getEndAfterPadding() - c2289881EdL.LIZJ;
        }
        C2289851EdI c2289851EdI = this.l;
        c2289851EdI.LIZLLL = c2289881EdL.LIZ;
        c2289851EdI.LJII = 1;
        c2289851EdI.LJIIIIZZ = 1;
        c2289851EdI.LJ = c2289881EdL.LIZJ;
        c2289851EdI.LJFF = Integer.MIN_VALUE;
        c2289851EdI.LIZJ = c2289881EdL.LIZIZ;
        if (z2 && this.h.size() > 1 && (i = c2289881EdL.LIZIZ) >= 0 && i < this.h.size() - 1) {
            C2289871EdK c2289871EdK = this.h.get(c2289881EdL.LIZIZ);
            C2289851EdI c2289851EdI2 = this.l;
            c2289851EdI2.LIZJ++;
            c2289851EdI2.LIZLLL += c2289871EdK.LJII;
        }
    }

    public final void LJJIIZ(C2289881EdL c2289881EdL, boolean z2, boolean z3) {
        if (z3) {
            LJJIII();
        } else {
            this.l.LIZIZ = false;
        }
        if (!isMainAxisDirectionHorizontal() && this.f) {
            this.l.LIZ = (this.w.getWidth() - c2289881EdL.LIZJ) - this.n.getStartAfterPadding();
        } else {
            this.l.LIZ = c2289881EdL.LIZJ - this.n.getStartAfterPadding();
        }
        C2289851EdI c2289851EdI = this.l;
        c2289851EdI.LIZLLL = c2289881EdL.LIZ;
        c2289851EdI.LJII = 1;
        c2289851EdI.LJIIIIZZ = -1;
        c2289851EdI.LJ = c2289881EdL.LIZJ;
        c2289851EdI.LJFF = Integer.MIN_VALUE;
        int i = c2289881EdL.LIZIZ;
        c2289851EdI.LIZJ = i;
        if (z2 && i > 0) {
            int size = this.h.size();
            int i2 = c2289881EdL.LIZIZ;
            if (size > i2) {
                C2289871EdK c2289871EdK = this.h.get(i2);
                C2289851EdI c2289851EdI2 = this.l;
                c2289851EdI2.LIZJ--;
                c2289851EdI2.LIZLLL -= c2289871EdK.LJII;
            }
        }
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.e = -1;
        this.h = new ArrayList();
        this.i = new C2289861EdJ(this);
        this.f8171m = new C2289881EdL(this);
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.s = Integer.MIN_VALUE;
        this.f8172t = Integer.MIN_VALUE;
        this.u = new SparseArray<>();
        this.x = -1;
        this.y = new C2289931EdQ();
        setFlexDirection(i);
        setFlexWrap(i2);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.v = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x03ca, code lost:
    
        r4 = r34.LIZ - r19;
        r34.LIZ = r4;
        r3 = r34.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03d4, code lost:
    
        if (r3 == Integer.MIN_VALUE) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03d6, code lost:
    
        r3 = r3 + r19;
        r34.LJFF = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03da, code lost:
    
        if (r4 >= 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03dc, code lost:
    
        r34.LJFF = r3 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03df, code lost:
    
        LJJII(r32, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03e7, code lost:
    
        return r15 - r34.LIZ;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIZILJ(androidx.recyclerview.widget.RecyclerView.Recycler r32, androidx.recyclerview.widget.RecyclerView.State r33, X.C2289851EdI r34) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.LJIIZILJ(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, X.1EdI):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJI(int r25, androidx.recyclerview.widget.RecyclerView.Recycler r26, androidx.recyclerview.widget.RecyclerView.State r27) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.LJJI(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        LJJIIJ(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        LJJIIJ(i);
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        if (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
            return false;
        }
        return true;
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iLJJI;
        int endAfterPadding;
        if (!isMainAxisDirectionHorizontal() && this.f) {
            int startAfterPadding = i - this.n.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iLJJI = LJJI(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.n.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iLJJI = -LJJI(-endAfterPadding2, recycler, state);
        }
        int i2 = i + iLJJI;
        if (z2 && (endAfterPadding = this.n.getEndAfterPadding() - i2) > 0) {
            this.n.offsetChildren(endAfterPadding);
            return endAfterPadding + iLJJI;
        }
        return iLJJI;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iLJJI;
        int startAfterPadding;
        if (!isMainAxisDirectionHorizontal() && this.f) {
            int endAfterPadding = this.n.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iLJJI = LJJI(-endAfterPadding, recycler, state);
        } else {
            int startAfterPadding2 = i - this.n.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iLJJI = -LJJI(startAfterPadding2, recycler, state);
        }
        int i2 = i + iLJJI;
        if (z2 && (startAfterPadding = i2 - this.n.getStartAfterPadding()) > 0) {
            this.n.offsetChildren(-startAfterPadding);
            return iLJJI - startAfterPadding;
        }
        return iLJJI;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public final void onNewFlexItemAdded(View view, int i, int i2, C2289871EdK c2289871EdK) {
        calculateItemDecorationsForChild(view, z);
        if (isMainAxisDirectionHorizontal()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            c2289871EdK.LJ += leftDecorationWidth;
            c2289871EdK.LJFF += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            c2289871EdK.LJ += topDecorationHeight;
            c2289871EdK.LJFF += topDecorationHeight;
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.e = -1;
        this.h = new ArrayList();
        this.i = new C2289861EdJ(this);
        this.f8171m = new C2289881EdL(this);
        this.q = -1;
        this.r = Integer.MIN_VALUE;
        this.s = Integer.MIN_VALUE;
        this.f8172t = Integer.MIN_VALUE;
        this.u = new SparseArray<>();
        this.x = -1;
        this.y = new C2289931EdQ();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (properties.reverseLayout) {
            setFlexDirection(1);
        } else {
            setFlexDirection(0);
        }
        setFlexWrap(1);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.v = context;
    }
}
