package com.bytedance.photodraweeview.circular;

import X.C2289261EcL;
import X.C2289341EcT;
import X.C2289431Ecc;
import X.C2289501Ecj;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.photodraweeview.circular.LooperHorizontalLinearLayoutManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;

/* loaded from: classes46.dex */
public class LooperHorizontalLinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public int b;
    public C2289341EcT c;
    public OrientationHelper d;
    public SavedState h;
    public final C2289261EcL i;
    public final C2289431Ecc j;
    public final int k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewBoundsCheck f8100m;
    public final boolean a = true;
    public final boolean e = true;
    public int f = -1;
    public int g = Integer.MIN_VALUE;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1EcX
            @Override // android.os.Parcelable.Creator
            public final LooperHorizontalLinearLayoutManager.SavedState[] newArray(int i) {
                return new LooperHorizontalLinearLayoutManager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LooperHorizontalLinearLayoutManager.SavedState createFromParcel(Parcel parcel) {
                return new LooperHorizontalLinearLayoutManager.SavedState(parcel);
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

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        if (this.h == null) {
            return true;
        }
        return false;
    }

    public final void ensureLayoutState() {
        if (this.c == null) {
            this.c = new C2289341EcT();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        if (this.h != null) {
            return new SavedState(this.h);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            View childAt = getChildAt(0);
            savedState.a = getPosition(childAt);
            savedState.b = this.d.getDecoratedStart(childAt) - this.d.getStartAfterPadding();
            return savedState;
        }
        savedState.a = -1;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.h == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.h = null;
        this.f = -1;
        this.g = Integer.MIN_VALUE;
        C2289261EcL c2289261EcL = this.i;
        c2289261EcL.LIZIZ = -1;
        c2289261EcL.LIZJ = Integer.MIN_VALUE;
        c2289261EcL.LIZLLL = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.h = savedState;
            if (this.f != -1) {
                savedState.a = -1;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        this.f = i;
        this.g = Integer.MIN_VALUE;
        SavedState savedState = this.h;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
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
        if (this.b == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View findViewByPosition(int i) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i) {
                return childAt;
            }
        }
        return super.findViewByPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int position;
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
            int position2 = -1;
            if (viewFindOneVisibleChild == null) {
                position = -1;
            } else {
                position = getPosition(viewFindOneVisibleChild);
            }
            accessibilityEvent.setFromIndex(position);
            View viewFindOneVisibleChild2 = findOneVisibleChild(getChildCount() - 1, -1, false, true);
            if (viewFindOneVisibleChild2 != null) {
                position2 = getPosition(viewFindOneVisibleChild2);
            }
            accessibilityEvent.setToIndex(position2);
        }
    }

    public LooperHorizontalLinearLayoutManager(Context context) {
        C2289261EcL c2289261EcL = new C2289261EcL();
        this.i = c2289261EcL;
        this.j = new C2289431Ecc();
        this.k = 2;
        this.l = new int[2];
        this.f8100m = new ViewBoundsCheck(new C2289501Ecj(this));
        assertNotInLayoutOrScroll(null);
        if (this.b != 0 || this.d == null) {
            OrientationHelper orientationHelperCreateOrientationHelper = OrientationHelper.createOrientationHelper(this, 0);
            this.d = orientationHelperCreateOrientationHelper;
            c2289261EcL.LIZ = orientationHelperCreateOrientationHelper;
            this.b = 0;
            requestLayout();
        }
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        OrientationHelper orientationHelper = this.d;
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), !this.e, true);
        View viewFindOneVisibleChild2 = findOneVisibleChild(getChildCount() - 1, -1, !this.e, true);
        boolean z = this.e;
        if (getChildCount() == 0 || state.getItemCount() == 0 || viewFindOneVisibleChild == null || viewFindOneVisibleChild2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(getPosition(viewFindOneVisibleChild) - getPosition(viewFindOneVisibleChild2)) + 1;
        }
        return Math.min(orientationHelper.getTotalSpace(), orientationHelper.getDecoratedEnd(viewFindOneVisibleChild2) - orientationHelper.getDecoratedStart(viewFindOneVisibleChild));
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        OrientationHelper orientationHelper = this.d;
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), !this.e, true);
        View viewFindOneVisibleChild2 = findOneVisibleChild(getChildCount() - 1, -1, !this.e, true);
        boolean z = this.e;
        if (getChildCount() == 0 || state.getItemCount() == 0 || viewFindOneVisibleChild == null || viewFindOneVisibleChild2 == null) {
            return 0;
        }
        if (!z) {
            return state.getItemCount();
        }
        return (int) (((orientationHelper.getDecoratedEnd(viewFindOneVisibleChild2) - orientationHelper.getDecoratedStart(viewFindOneVisibleChild)) / (Math.abs(getPosition(viewFindOneVisibleChild) - getPosition(viewFindOneVisibleChild2)) + 1)) * state.getItemCount());
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        OrientationHelper orientationHelper = this.d;
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), !this.e, true);
        View viewFindOneVisibleChild2 = findOneVisibleChild(getChildCount() - 1, -1, !this.e, true);
        boolean z = this.e;
        if (getChildCount() == 0 || state.getItemCount() == 0 || viewFindOneVisibleChild == null || viewFindOneVisibleChild2 == null) {
            return 0;
        }
        int iMin = Math.min(getPosition(viewFindOneVisibleChild), getPosition(viewFindOneVisibleChild2));
        Math.max(getPosition(viewFindOneVisibleChild), getPosition(viewFindOneVisibleChild2));
        int iMax = Math.max(0, iMin);
        if (z) {
            return Math.round((iMax * (Math.abs(orientationHelper.getDecoratedEnd(viewFindOneVisibleChild2) - orientationHelper.getDecoratedStart(viewFindOneVisibleChild)) / (Math.abs(getPosition(viewFindOneVisibleChild) - getPosition(viewFindOneVisibleChild2)) + 1))) + (orientationHelper.getStartAfterPadding() - orientationHelper.getDecoratedStart(viewFindOneVisibleChild)));
        }
        return iMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
    }

    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        int totalSpace;
        int i;
        if (state.hasTargetScrollPosition()) {
            totalSpace = this.d.getTotalSpace();
        } else {
            totalSpace = 0;
        }
        if (this.c.LJFF == -1) {
            i = 0;
        } else {
            i = totalSpace;
            totalSpace = 0;
        }
        iArr[0] = totalSpace;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectInitialPrefetchPositions(int i, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i2;
        SavedState savedState = this.h;
        if ((savedState == null || (i2 = savedState.a) < 0) && (i2 = this.f) == -1) {
            i2 = 0;
        }
        for (int i3 = 0; i3 < this.k && i2 >= 0 && i2 < i; i3++) {
            layoutPrefetchRegistry.addPosition(i2, 0);
            i2++;
        }
    }

    public final View findOnePartiallyOrCompletelyInvisibleChild(int i, int i2) {
        int i3;
        int i4;
        ensureLayoutState();
        if (i2 <= i && i2 >= i) {
            return getChildAt(i);
        }
        if (this.d.getDecoratedStart(getChildAt(i)) < this.d.getStartAfterPadding()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = MessageConstant.MessageType.MESSAGE_NOTIFICATION;
        }
        return this.f8100m.LIZ(i, i2, i3, i4);
    }

    public final void LJIIZILJ(RecyclerView.Recycler recycler, C2289341EcT c2289341EcT) {
        if (c2289341EcT.LIZ && !c2289341EcT.LJIIJ) {
            int i = c2289341EcT.LJI;
            int i2 = c2289341EcT.LJIIIIZZ;
            if (c2289341EcT.LJFF == -1) {
                int childCount = getChildCount();
                if (i >= 0) {
                    int end = (this.d.getEnd() - i) + i2;
                    int i3 = childCount - 1;
                    for (int i4 = i3; i4 >= 0; i4--) {
                        View childAt = getChildAt(i4);
                        if (this.d.getDecoratedStart(childAt) < end || this.d.getTransformedStartWithDecoration(childAt) < end) {
                            if (i3 != i4) {
                                if (i4 > i3) {
                                    for (int i5 = i4 - 1; i5 >= i3; i5--) {
                                        removeAndRecycleViewAt(i5, recycler);
                                    }
                                    return;
                                }
                                while (i3 > i4) {
                                    removeAndRecycleViewAt(i3, recycler);
                                    i3--;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i >= 0) {
                int i6 = i - i2;
                int childCount2 = getChildCount();
                int i7 = 0;
                for (int i8 = 0; i8 < childCount2; i8++) {
                    View childAt2 = getChildAt(i8);
                    if (this.d.getDecoratedEnd(childAt2) > i6 || this.d.getTransformedEndWithDecoration(childAt2) > i6) {
                        if (i8 != 0) {
                            if (i8 > 0) {
                                for (int i9 = i8 - 1; i9 >= 0; i9--) {
                                    removeAndRecycleViewAt(i9, recycler);
                                }
                                return;
                            }
                            do {
                                removeAndRecycleViewAt(i7, recycler);
                                i7--;
                            } while (i7 > i8);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x030c, code lost:
    
        r1 = getPosition(r6);
        r5.LIZJ = r5.LIZ.getDecoratedStart(r6);
        r5.LIZIZ = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x031e, code lost:
    
        if (r19.isPreLayout() != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0324, code lost:
    
        if (supportsPredictiveItemAnimations() == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0326, code lost:
    
        r8 = r17.d.getDecoratedStart(r6);
        r7 = r17.d.getDecoratedEnd(r6);
        r6 = r17.d.getStartAfterPadding();
        r0 = r17.d.getEndAfterPadding();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x033e, code lost:
    
        if (r7 > r6) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0340, code lost:
    
        if (r8 >= r6) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0342, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0343, code lost:
    
        if (r8 < r0) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0345, code lost:
    
        if (r7 <= r0) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0347, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0348, code lost:
    
        if (r1 != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x034a, code lost:
    
        if (r0 == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x034c, code lost:
    
        r5.LIZJ = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0350, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0352, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0357  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r18, androidx.recyclerview.widget.RecyclerView.State r19) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.photodraweeview.circular.LooperHorizontalLinearLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return scrollBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.pho1.circular.LooperHorizontalLinearLayoutManager", "com_bytedance_photodraweeview_circular_LooperHorizontalLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int scrollBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        ensureLayoutState();
        this.c.LIZ = true;
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        updateLayoutState(i2, iAbs, true, state);
        C2289341EcT c2289341EcT = this.c;
        int iLJIILLIIL = c2289341EcT.LJI + LJIILLIIL(recycler, c2289341EcT, state, false);
        if (iLJIILLIIL < 0) {
            return 0;
        }
        if (iAbs > iLJIILLIIL) {
            i = i2 * iLJIILLIIL;
        }
        this.d.offsetChildren(-i);
        this.c.LJIIIZ = i;
        return i;
    }

    public final View findOneVisibleChild(int i, int i2, boolean z, boolean z2) {
        int i3;
        ensureLayoutState();
        if (z) {
            i3 = 24579;
        } else {
            i3 = 320;
        }
        return this.f8100m.LIZ(i, i2, i3, 320);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i3;
        if (getChildCount() != 0 && i != 0) {
            ensureLayoutState();
            if (i > 0) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            updateLayoutState(i3, Math.abs(i), true, state);
            C2289341EcT c2289341EcT = this.c;
            int i4 = c2289341EcT.LIZLLL;
            if (i4 >= 0 && i4 < state.getItemCount()) {
                layoutPrefetchRegistry.addPosition(i4, Math.max(0, c2289341EcT.LJI));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[RETURN] */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r8, int r9, androidx.recyclerview.widget.RecyclerView.Recycler r10, androidx.recyclerview.widget.RecyclerView.State r11) {
        /*
            r7 = this;
            int r0 = r7.getChildCount()
            r6 = 0
            if (r0 != 0) goto L8
            return r6
        L8:
            r4 = -1
            r5 = 1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r5) goto L1c
            r0 = 2
            if (r9 == r0) goto L1a
            r0 = 17
            if (r9 == r0) goto L1c
            r0 = 66
            if (r9 == r0) goto L1a
            return r6
        L1a:
            r3 = 1
            goto L1d
        L1c:
            r3 = -1
        L1d:
            r7.ensureLayoutState()
            androidx.recyclerview.widget.OrientationHelper r0 = r7.d
            int r0 = r0.getTotalSpace()
            float r1 = (float) r0
            r0 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r1 = r1 * r0
            int r0 = (int) r1
            r1 = 0
            r7.updateLayoutState(r3, r0, r1, r11)
            X.1EcT r0 = r7.c
            r0.LJI = r2
            r0.LIZ = r1
            r7.LJIILLIIL(r10, r0, r11, r5)
            if (r3 != r4) goto L50
            int r0 = r7.getChildCount()
            android.view.View r2 = r7.findOnePartiallyOrCompletelyInvisibleChild(r1, r0)
        L43:
            android.view.View r1 = r7.getChildAt(r1)
        L47:
            boolean r0 = r1.hasFocusable()
            if (r0 == 0) goto L68
            if (r2 != 0) goto L67
            return r6
        L50:
            int r0 = r7.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r2 = r7.findOnePartiallyOrCompletelyInvisibleChild(r0, r4)
            if (r3 == r4) goto L43
            int r0 = r7.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r1 = r7.getChildAt(r0)
            goto L47
        L67:
            return r1
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.photodraweeview.circular.LooperHorizontalLinearLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):android.view.View");
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    public final void prepareForDrop(View view, View view2, int i, int i2) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        if (position < position2) {
            int decoratedEnd = this.d.getDecoratedEnd(view2) - this.d.getDecoratedMeasurement(view);
            this.f = position2;
            this.g = decoratedEnd;
            SavedState savedState = this.h;
            if (savedState != null) {
                savedState.a = -1;
            }
            requestLayout();
            return;
        }
        int decoratedStart = this.d.getDecoratedStart(view2);
        this.f = position2;
        this.g = decoratedStart;
        SavedState savedState2 = this.h;
        if (savedState2 != null) {
            savedState2.a = -1;
        }
        requestLayout();
    }

    public LooperHorizontalLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        C2289261EcL c2289261EcL = new C2289261EcL();
        this.i = c2289261EcL;
        this.j = new C2289431Ecc();
        this.k = 2;
        this.l = new int[2];
        this.f8100m = new ViewBoundsCheck(new C2289501Ecj(this));
        int i3 = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2).orientation;
        assertNotInLayoutOrScroll(null);
        if (i3 != this.b || this.d == null) {
            OrientationHelper orientationHelperCreateOrientationHelper = OrientationHelper.createOrientationHelper(this, i3);
            this.d = orientationHelperCreateOrientationHelper;
            c2289261EcL.LIZ = orientationHelperCreateOrientationHelper;
            this.b = i3;
            requestLayout();
        }
    }

    public final int LJIILLIIL(RecyclerView.Recycler recycler, C2289341EcT c2289341EcT, RecyclerView.State state, boolean z) {
        int i;
        int i2;
        int i3;
        int i4 = c2289341EcT.LIZJ;
        int i5 = c2289341EcT.LJI;
        if (i5 != Integer.MIN_VALUE) {
            if (i4 < 0) {
                c2289341EcT.LJI = i5 + i4;
            }
            LJIIZILJ(recycler, c2289341EcT);
        }
        int i6 = c2289341EcT.LIZJ + c2289341EcT.LJII;
        C2289431Ecc c2289431Ecc = this.j;
        while (true) {
            if ((!c2289341EcT.LJIIJ && i6 <= 0) || (i = c2289341EcT.LIZLLL) < 0 || i >= state.getItemCount()) {
                break;
            }
            c2289431Ecc.LIZ = 0;
            c2289431Ecc.LIZIZ = false;
            c2289431Ecc.LIZJ = false;
            c2289431Ecc.LIZLLL = false;
            View viewForPosition = recycler.getViewForPosition(c2289341EcT.LIZLLL);
            c2289341EcT.LIZLLL += c2289341EcT.LJ;
            if (viewForPosition == null) {
                c2289431Ecc.LIZIZ = true;
            } else {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
                if (c2289341EcT.LJFF != -1) {
                    addView(viewForPosition);
                } else {
                    addView(viewForPosition, 0);
                }
                measureChildWithMargins(viewForPosition, 0, 0);
                c2289431Ecc.LIZ = this.d.getDecoratedMeasurement(viewForPosition);
                int paddingTop = getPaddingTop();
                int decoratedMeasurementInOther = paddingTop + this.d.getDecoratedMeasurementInOther(viewForPosition);
                if (c2289341EcT.LJFF == -1) {
                    i3 = c2289341EcT.LIZIZ;
                    i2 = i3 - c2289431Ecc.LIZ;
                } else {
                    i2 = c2289341EcT.LIZIZ;
                    i3 = c2289431Ecc.LIZ + i2;
                }
                layoutDecoratedWithMargins(viewForPosition, i2, paddingTop, i3, decoratedMeasurementInOther);
                if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
                    c2289431Ecc.LIZJ = true;
                }
                c2289431Ecc.LIZLLL = viewForPosition.hasFocusable();
            }
            if (!c2289431Ecc.LIZIZ) {
                c2289341EcT.LIZIZ += c2289431Ecc.LIZ * c2289341EcT.LJFF;
                if (!c2289431Ecc.LIZJ || !state.isPreLayout()) {
                    int i7 = c2289341EcT.LIZJ;
                    int i8 = c2289431Ecc.LIZ;
                    c2289341EcT.LIZJ = i7 - i8;
                    i6 -= i8;
                }
                int i9 = c2289341EcT.LJI;
                if (i9 != Integer.MIN_VALUE) {
                    int i10 = i9 + c2289431Ecc.LIZ;
                    c2289341EcT.LJI = i10;
                    int i11 = c2289341EcT.LIZJ;
                    if (i11 < 0) {
                        c2289341EcT.LJI = i10 + i11;
                    }
                    LJIIZILJ(recycler, c2289341EcT);
                }
                if (z && c2289431Ecc.LIZLLL) {
                    break;
                }
            } else {
                break;
            }
        }
        return i4 - c2289341EcT.LIZJ;
    }

    public final void updateLayoutState(int i, int i2, boolean z, RecyclerView.State state) {
        boolean z2;
        boolean z3;
        int i3;
        int startAfterPadding;
        C2289341EcT c2289341EcT = this.c;
        if (this.d.getMode() == 0 && this.d.getEnd() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c2289341EcT.LJIIJ = z2;
        this.c.LJFF = i;
        int[] iArr = this.l;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int iMax = Math.max(0, this.l[0]);
        int iMax2 = Math.max(0, this.l[1]);
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2289341EcT c2289341EcT2 = this.c;
        if (z3) {
            i3 = iMax2;
        } else {
            i3 = iMax;
        }
        c2289341EcT2.LJII = i3;
        if (!z3) {
            iMax = iMax2;
        }
        c2289341EcT2.LJIIIIZZ = iMax;
        if (z3) {
            c2289341EcT2.LJII = i3 + this.d.getEndPadding();
            View childAt = getChildAt(getChildCount() - 1);
            C2289341EcT c2289341EcT3 = this.c;
            c2289341EcT3.LJ = 1;
            if (this.a) {
                if (getPosition(childAt) == getItemCount() - 1) {
                    this.c.LIZLLL = 0;
                } else {
                    this.c.LIZLLL = getPosition(childAt) + this.c.LJ;
                }
            } else {
                c2289341EcT3.LIZLLL = getPosition(childAt) + this.c.LJ;
            }
            this.c.LIZIZ = this.d.getDecoratedEnd(childAt);
            startAfterPadding = this.d.getDecoratedEnd(childAt) - this.d.getEndAfterPadding();
        } else {
            View childAt2 = getChildAt(0);
            this.c.LJII += this.d.getStartAfterPadding();
            C2289341EcT c2289341EcT4 = this.c;
            c2289341EcT4.LJ = -1;
            if (this.a) {
                if (getPosition(childAt2) == 0) {
                    this.c.LIZLLL = getItemCount() - 1;
                } else {
                    this.c.LIZLLL = getPosition(childAt2) + this.c.LJ;
                }
            } else {
                c2289341EcT4.LIZLLL = getPosition(childAt2) + this.c.LJ;
            }
            this.c.LIZIZ = this.d.getDecoratedStart(childAt2);
            startAfterPadding = (-this.d.getDecoratedStart(childAt2)) + this.d.getStartAfterPadding();
        }
        C2289341EcT c2289341EcT5 = this.c;
        c2289341EcT5.LIZJ = i2;
        if (z) {
            c2289341EcT5.LIZJ = i2 - startAfterPadding;
        }
        c2289341EcT5.LJI = startAfterPadding;
    }
}
