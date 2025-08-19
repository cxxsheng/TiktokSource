package com.bytedance.dux.panel;

import X.AbstractC1227330hw0;
import X.C10FK;
import X.C1227400hw7;
import X.C1ED5;
import X.C1ED6;
import X.C1ED7;
import X.C1EDB;
import X.C1EDE;
import X.C1EDG;
import X.C775870UOw;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final ArrayList<C1EDE> A;
    public VelocityTracker B;
    public int C;
    public int D;
    public int E;
    public float F;
    public boolean G;
    public Map<View, Integer> H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C10FK f7508J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f7509O;
    public boolean P;
    public C1EDG Q;
    public final C1ED6 R;
    public final C1ED7 S;
    public int T;
    public boolean a;
    public boolean b;
    public int c;
    public final float d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7510m;
    public boolean n;
    public int o;
    public int p;
    public C1227400hw7 q;
    public C1ED5 r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f7511t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public WeakReference<V> y;
    public WeakReference<View> z;

    /* loaded from: classes20.dex */
    public enum DirectionY {
        T2B,
        B2T,
        NO
    }

    public final int getExpandedOffset() {
        if (this.a) {
            return this.i;
        }
        return 0;
    }

    public void calculateCollapsedOffset() {
        if (this.a) {
            this.k = Math.max(this.v - this.h, this.i);
        } else {
            this.k = this.v - this.h;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1ED6] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1ED7] */
    public BottomSheetBehavior() {
        this.a = true;
        this.c = -1;
        this.f7510m = true;
        this.o = 4;
        this.p = 4;
        this.A = new ArrayList<>();
        this.I = true;
        this.K = false;
        this.L = true;
        this.M = 600;
        this.N = false;
        this.f7509O = 1500;
        this.P = false;
        this.Q = null;
        this.R = new AbstractC1227330hw0() { // from class: X.1ED6
            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.l) {
                    return bottomSheetBehavior.v;
                }
                return bottomSheetBehavior.k;
            }

            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i) {
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                    if (bottomSheetBehavior.f7510m) {
                        bottomSheetBehavior.setStateInternal(1);
                    }
                }
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i) {
                Reference reference;
                View view2;
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                int i2 = bottomSheetBehavior.o;
                if (i2 == 1 || bottomSheetBehavior.G) {
                    return false;
                }
                if ((i2 == 3 && bottomSheetBehavior.C == i && (view2 = bottomSheetBehavior.z.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.y) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i, int i2) {
                int i3;
                int expandedOffset = this.LIZ.getExpandedOffset();
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.l) {
                    i3 = bottomSheetBehavior.v;
                } else {
                    i3 = bottomSheetBehavior.k;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(View view, float f, float f2) {
                int[] iArrLJII = this.LIZ.LJII(f, f2, view);
                int i = iArrLJII[0];
                int i2 = iArrLJII[1];
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                bottomSheetBehavior.p = i2;
                if (bottomSheetBehavior.q.LJIILLIIL(view.getLeft(), i)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new C1EDB(this.LIZ, view, i2));
                } else {
                    this.LIZ.setStateInternal(i2);
                }
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
        this.S = new AbstractC1227330hw0() { // from class: X.1ED7
            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i) {
                LIZLLL(i);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                return LIZJ(view);
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i) {
                return LJI(view, i);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i, int i2) {
                getClass();
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i, int i2) {
                return LIZIZ(view, i, i2);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(final View view, float f, float f2) {
                float f3;
                float f4;
                float f5;
                float f6;
                int[] iArrLJII = this.LIZ.LJII(f, f2, view);
                int i = iArrLJII[0];
                final int i2 = iArrLJII[1];
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                bottomSheetBehavior.p = i2;
                C1ED5 c1ed5 = bottomSheetBehavior.r;
                int left = view.getLeft();
                int i3 = (int) f;
                int i4 = (int) f2;
                c1ed5.getClass();
                int left2 = view.getLeft();
                int top = view.getTop();
                int i5 = left - left2;
                int i6 = i - top;
                if (i5 == 0 && i6 == 0) {
                    c1ed5.LIZ.abortAnimation();
                    this.LIZ.setStateInternal(i2);
                    return;
                }
                int i7 = (int) c1ed5.LIZLLL;
                int i8 = (int) c1ed5.LIZJ;
                int iAbs = Math.abs(i3);
                if (iAbs < i7) {
                    i3 = 0;
                } else if (iAbs > i8) {
                    if (i3 > 0) {
                        i3 = i8;
                    } else {
                        i3 = -i8;
                    }
                }
                int i9 = (int) c1ed5.LIZLLL;
                int i10 = (int) c1ed5.LIZJ;
                int iAbs2 = Math.abs(i4);
                if (iAbs2 < i9) {
                    i4 = 0;
                } else if (iAbs2 > i10) {
                    if (i4 > 0) {
                        i4 = i10;
                    } else {
                        i4 = -i10;
                    }
                }
                int iAbs3 = Math.abs(i5);
                int iAbs4 = Math.abs(i6);
                int iAbs5 = Math.abs(i3);
                int iAbs6 = Math.abs(i4);
                int i11 = iAbs5 + iAbs6;
                int i12 = iAbs3 + iAbs4;
                if (i3 != 0) {
                    f3 = iAbs5;
                    f4 = i11;
                } else {
                    f3 = iAbs3;
                    f4 = i12;
                }
                float f7 = f3 / f4;
                if (i4 != 0) {
                    f5 = iAbs6;
                    f6 = i11;
                } else {
                    f5 = iAbs4;
                    f6 = i12;
                }
                c1ed5.LIZIZ.getClass();
                c1ed5.LIZ.startScroll(left2, top, i5, i6, (int) ((c1ed5.LIZ(i5, i3, 0) * f7) + (c1ed5.LIZ(i6, i4, c1ed5.LIZIZ.LIZJ(view)) * (f5 / f6))));
                c1ed5.LJIIL = true;
                this.LIZ.setStateInternal(2);
                final BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
                ViewCompat.postOnAnimation(view, new Runnable(view, i2) { // from class: X.1ED8
                    public CallbackRunnable _d_p;
                    public final View a;
                    public final int b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1ED5 c1ed52 = this.c.r;
                        if (c1ed52 != null) {
                            View view2 = this.a;
                            if (c1ed52.LJIIL) {
                                boolean zComputeScrollOffset = c1ed52.LIZ.computeScrollOffset();
                                int currX = c1ed52.LIZ.getCurrX();
                                int currY = c1ed52.LIZ.getCurrY();
                                int left3 = currX - view2.getLeft();
                                int top2 = currY - view2.getTop();
                                if (left3 != 0) {
                                    ViewCompat.offsetLeftAndRight(view2, left3);
                                }
                                if (top2 != 0) {
                                    ViewCompat.offsetTopAndBottom(view2, top2);
                                }
                                if (left3 != 0 || top2 != 0) {
                                    c1ed52.LIZIZ.LJ(view2, currX, currY, left3, top2);
                                }
                                if (zComputeScrollOffset) {
                                    if (currX == c1ed52.LIZ.getFinalX() && currY == c1ed52.LIZ.getFinalY()) {
                                        c1ed52.LIZ.abortAnimation();
                                        TimonTransmit.android_view_View_post(c1ed52.LJFF, c1ed52.LJIILIIL);
                                    }
                                } else {
                                    TimonTransmit.android_view_View_post(c1ed52.LJFF, c1ed52.LJIILIIL);
                                }
                            }
                            if (c1ed52.LJIIL) {
                                ViewCompat.postOnAnimation(this.a, this);
                                return;
                            }
                        }
                        this.c.setStateInternal(this.b);
                    }

                    {
                        this.a = view;
                        this.b = i2;
                    }
                });
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i, int i2, int i3, int i4) {
                LJ(view, i, i2, i3, i4);
            }
        };
        this.T = 0;
    }

    public final void LJFF(C1EDE c1ede) {
        if (!this.A.contains(c1ede)) {
            this.A.add(c1ede);
        }
    }

    public final void setFitToContents(boolean z) {
        int i;
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (this.y != null) {
            calculateCollapsedOffset();
        }
        if (this.a && this.o == 6) {
            i = 3;
        } else {
            i = this.o;
        }
        setStateInternal(i);
    }

    public static <V extends View> BottomSheetBehavior<V> LJI(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) behavior;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public final View findScrollingChild(View view) {
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i));
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
        }
        return null;
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.f) {
                this.f = true;
            } else {
                return;
            }
        } else {
            if (!this.f && this.e == i) {
                return;
            }
            this.f = false;
            this.e = Math.max(0, i);
            this.k = this.v - i;
        }
        if (this.o == 4 && (weakReference = this.y) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.o == i) {
            return;
        }
        this.o = i;
        if (i != 6 && i != 3) {
            if (i == 5 || i == 4) {
                updateImportantForAccessibility(false);
            }
        } else {
            updateImportantForAccessibility(true);
        }
        V v = this.y.get();
        for (int i2 = 0; i2 < this.A.size(); i2++) {
            this.A.get(i2).LIZLLL(v, i);
        }
    }

    public final void dispatchOnSlide(int i) {
        V v = this.y.get();
        if (v != null && !this.A.isEmpty()) {
            int i2 = 0;
            if (i > this.k) {
                while (i2 < this.A.size()) {
                    C1EDE c1ede = this.A.get(i2);
                    int i3 = this.k;
                    c1ede.LIZJ(v, (i3 - i) / (this.v - i3));
                    i2++;
                }
                return;
            }
            while (i2 < this.A.size()) {
                C1EDE c1ede2 = this.A.get(i2);
                int i4 = this.k;
                c1ede2.LIZJ(v, (i4 - i) / (i4 - getExpandedOffset()));
                i2++;
            }
        }
    }

    public final void setState(final int i) {
        if (i == this.o) {
            return;
        }
        WeakReference<V> weakReference = this.y;
        if (weakReference == null) {
            if (i == 4 || i == 3 || i == 6 || (this.l && i == 5)) {
                this.o = i;
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EDF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.startSettlingAnimation(v, i);
                }
            });
        } else {
            startSettlingAnimation(v, i);
        }
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.y;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int childCount = viewGroup.getChildCount();
        if (z) {
            if (this.H == null) {
                this.H = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this.y.get()) {
                if (!z) {
                    Map<View, Integer> map = this.H;
                    if (map != null && map.containsKey(childAt)) {
                        ViewCompat.setImportantForAccessibility(childAt, this.H.get(childAt).intValue());
                    }
                } else {
                    this.H.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    ViewCompat.setImportantForAccessibility(childAt, 4);
                }
            }
        }
        if (!z) {
            this.H = null;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EDC
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new BottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new BottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final BottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new BottomSheetBehavior.SavedState(parcel, classLoader);
            }
        };
        public final int a;

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.a = i;
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.o);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.n) {
            return true;
        }
        if (f == 0.0f) {
            if (this.b) {
                if (view.getTop() > this.k + (this.h / 2)) {
                    return true;
                }
                return false;
            }
            if (view.getTop() > ((this.v - getExpandedOffset()) / 2) + getExpandedOffset()) {
                return true;
            }
            return false;
        }
        if (this.p == 4) {
            DuxUnitExtensionKt.LIZIZ(view.getContext());
        }
        if (Math.abs((view.getTop() + (f * 0.1f)) - this.k) / this.e > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.k;
        } else if (i == 6) {
            expandedOffset = this.j;
            if (this.a && expandedOffset <= (i2 = this.i)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.l && i == 5) {
            expandedOffset = this.v;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        this.p = i;
        if (this.q.LJIJ(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new C1EDB(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1ED6] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1ED7] */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = true;
        this.c = -1;
        this.f7510m = true;
        this.o = 4;
        this.p = 4;
        this.A = new ArrayList<>();
        this.I = true;
        this.K = false;
        this.L = true;
        this.M = 600;
        this.N = false;
        this.f7509O = 1500;
        this.P = false;
        this.Q = null;
        this.R = new AbstractC1227330hw0() { // from class: X.1ED6
            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.l) {
                    return bottomSheetBehavior.v;
                }
                return bottomSheetBehavior.k;
            }

            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i2) {
                if (i2 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                    if (bottomSheetBehavior.f7510m) {
                        bottomSheetBehavior.setStateInternal(1);
                    }
                }
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i2) {
                Reference reference;
                View view2;
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                int i22 = bottomSheetBehavior.o;
                if (i22 == 1 || bottomSheetBehavior.G) {
                    return false;
                }
                if ((i22 == 3 && bottomSheetBehavior.C == i2 && (view2 = bottomSheetBehavior.z.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.y) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i2, int i22) {
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i2, int i22) {
                int i3;
                int expandedOffset = this.LIZ.getExpandedOffset();
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.l) {
                    i3 = bottomSheetBehavior.v;
                } else {
                    i3 = bottomSheetBehavior.k;
                }
                return MathUtils.clamp(i2, expandedOffset, i3);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(View view, float f, float f2) {
                int[] iArrLJII = this.LIZ.LJII(f, f2, view);
                int i2 = iArrLJII[0];
                int i22 = iArrLJII[1];
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                bottomSheetBehavior.p = i22;
                if (bottomSheetBehavior.q.LJIILLIIL(view.getLeft(), i2)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new C1EDB(this.LIZ, view, i22));
                } else {
                    this.LIZ.setStateInternal(i22);
                }
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i2, int i22, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        this.S = new AbstractC1227330hw0() { // from class: X.1ED7
            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i2) {
                LIZLLL(i2);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZJ(View view) {
                return LIZJ(view);
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View view, int i2) {
                return LJI(view, i2);
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View view, int i2, int i22) {
                getClass();
                return view.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View view, int i2, int i22) {
                return LIZIZ(view, i2, i22);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(final View view, float f, float f2) {
                float f3;
                float f4;
                float f5;
                float f6;
                int[] iArrLJII = this.LIZ.LJII(f, f2, view);
                int i2 = iArrLJII[0];
                final int i22 = iArrLJII[1];
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                bottomSheetBehavior.p = i22;
                C1ED5 c1ed5 = bottomSheetBehavior.r;
                int left = view.getLeft();
                int i3 = (int) f;
                int i4 = (int) f2;
                c1ed5.getClass();
                int left2 = view.getLeft();
                int top = view.getTop();
                int i5 = left - left2;
                int i6 = i2 - top;
                if (i5 == 0 && i6 == 0) {
                    c1ed5.LIZ.abortAnimation();
                    this.LIZ.setStateInternal(i22);
                    return;
                }
                int i7 = (int) c1ed5.LIZLLL;
                int i8 = (int) c1ed5.LIZJ;
                int iAbs = Math.abs(i3);
                if (iAbs < i7) {
                    i3 = 0;
                } else if (iAbs > i8) {
                    if (i3 > 0) {
                        i3 = i8;
                    } else {
                        i3 = -i8;
                    }
                }
                int i9 = (int) c1ed5.LIZLLL;
                int i10 = (int) c1ed5.LIZJ;
                int iAbs2 = Math.abs(i4);
                if (iAbs2 < i9) {
                    i4 = 0;
                } else if (iAbs2 > i10) {
                    if (i4 > 0) {
                        i4 = i10;
                    } else {
                        i4 = -i10;
                    }
                }
                int iAbs3 = Math.abs(i5);
                int iAbs4 = Math.abs(i6);
                int iAbs5 = Math.abs(i3);
                int iAbs6 = Math.abs(i4);
                int i11 = iAbs5 + iAbs6;
                int i12 = iAbs3 + iAbs4;
                if (i3 != 0) {
                    f3 = iAbs5;
                    f4 = i11;
                } else {
                    f3 = iAbs3;
                    f4 = i12;
                }
                float f7 = f3 / f4;
                if (i4 != 0) {
                    f5 = iAbs6;
                    f6 = i11;
                } else {
                    f5 = iAbs4;
                    f6 = i12;
                }
                c1ed5.LIZIZ.getClass();
                c1ed5.LIZ.startScroll(left2, top, i5, i6, (int) ((c1ed5.LIZ(i5, i3, 0) * f7) + (c1ed5.LIZ(i6, i4, c1ed5.LIZIZ.LIZJ(view)) * (f5 / f6))));
                c1ed5.LJIIL = true;
                this.LIZ.setStateInternal(2);
                final BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
                ViewCompat.postOnAnimation(view, new Runnable(view, i22) { // from class: X.1ED8
                    public CallbackRunnable _d_p;
                    public final View a;
                    public final int b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1ED5 c1ed52 = this.c.r;
                        if (c1ed52 != null) {
                            View view2 = this.a;
                            if (c1ed52.LJIIL) {
                                boolean zComputeScrollOffset = c1ed52.LIZ.computeScrollOffset();
                                int currX = c1ed52.LIZ.getCurrX();
                                int currY = c1ed52.LIZ.getCurrY();
                                int left3 = currX - view2.getLeft();
                                int top2 = currY - view2.getTop();
                                if (left3 != 0) {
                                    ViewCompat.offsetLeftAndRight(view2, left3);
                                }
                                if (top2 != 0) {
                                    ViewCompat.offsetTopAndBottom(view2, top2);
                                }
                                if (left3 != 0 || top2 != 0) {
                                    c1ed52.LIZIZ.LJ(view2, currX, currY, left3, top2);
                                }
                                if (zComputeScrollOffset) {
                                    if (currX == c1ed52.LIZ.getFinalX() && currY == c1ed52.LIZ.getFinalY()) {
                                        c1ed52.LIZ.abortAnimation();
                                        TimonTransmit.android_view_View_post(c1ed52.LJFF, c1ed52.LJIILIIL);
                                    }
                                } else {
                                    TimonTransmit.android_view_View_post(c1ed52.LJFF, c1ed52.LJIILIIL);
                                }
                            }
                            if (c1ed52.LJIIL) {
                                ViewCompat.postOnAnimation(this.a, this);
                                return;
                            }
                        }
                        this.c.setStateInternal(this.b);
                    }

                    {
                        this.a = view;
                        this.b = i22;
                    }
                });
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View view, int i2, int i22, int i3, int i4) {
                LJ(view, i2, i22, i3, i4);
            }
        };
        this.T = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            setPeekHeight(i);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.l = typedArrayObtainStyledAttributes.getBoolean(0, false);
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(3, true));
        this.n = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.o = i;
        } else {
            this.o = 4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r0 > r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] LJII(float r11, float r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.panel.BottomSheetBehavior.LJII(float, float, android.view.View):int[]");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        C10FK c10fk;
        C1227400hw7 c1227400hw7;
        C1ED5 c1ed5;
        if (v.isShown() && this.f7510m) {
            int actionMasked = motionEvent.getActionMasked();
            int i = -1;
            View view2 = null;
            if (actionMasked == 0) {
                this.C = -1;
                VelocityTracker velocityTracker = this.B;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.B = null;
                }
            }
            if (this.B == null) {
                this.B = VelocityTracker.obtain();
            }
            this.B.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.G = false;
                    this.C = -1;
                    if (this.s) {
                        this.s = false;
                        return false;
                    }
                }
            } else {
                int x = (int) motionEvent.getX();
                this.E = (int) motionEvent.getY();
                this.D = x;
                this.F = motionEvent.getRawY();
                WeakReference<View> weakReference = this.z;
                if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.E)) {
                    this.C = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.G = true;
                }
                if (this.C == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.E)) {
                    z = true;
                } else {
                    z = false;
                }
                this.s = z;
            }
            if (this.K && !this.s && (c1ed5 = this.r) != null) {
                c1ed5.LJIIIIZZ = (int) motionEvent.getX();
                c1ed5.LJIIIZ = false;
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    c1ed5.LJI = (int) motionEvent.getX();
                    c1ed5.LJII = (int) motionEvent.getY();
                }
                int x2 = ((int) motionEvent.getX()) - c1ed5.LJI;
                int y = ((int) motionEvent.getY()) - c1ed5.LJII;
                if (actionMasked2 == 2) {
                    float f = x2;
                    float f2 = y;
                    int i2 = c1ed5.LJIIJJI;
                    if (i2 == 1 ? f > 0.0f : !(i2 == 2 && f >= 0.0f)) {
                        if (Math.abs(f) > c1ed5.LJ && Math.abs(f) * 0.5f > Math.abs(f2) && c1ed5.LIZIZ(v) == null) {
                            if (x2 > 0) {
                                i = 1;
                            }
                            c1ed5.LJIIJ = i;
                            c1ed5.LIZIZ.LIZLLL(1);
                            c1ed5.LJIIIZ = true;
                            return true;
                        }
                    }
                }
            }
            if (!this.s && (c1227400hw7 = this.q) != null && c1227400hw7.LJIIZILJ(motionEvent)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.z;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            motionEvent.getRawY();
            if ((actionMasked != 2 || view2 == null || this.s || this.o == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.q == null || Math.abs(this.E - motionEvent.getY()) <= this.q.LIZIZ) && ((c10fk = this.f7508J) == null || !c10fk.LIZIZ(motionEvent, this.o, this.p, new C775870UOw(this.D, this.F, this.E)))) {
                return false;
            }
            return true;
        }
        this.s = true;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout r11, V r12, int r13) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.panel.BottomSheetBehavior.onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1ED5 c1ed5;
        C1ED5 c1ed52;
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.o == 1 && actionMasked == 0) {
            return true;
        }
        C10FK c10fk = this.f7508J;
        if (c10fk != null && c10fk.LIZ(motionEvent)) {
            return false;
        }
        if (actionMasked == 0) {
            this.C = -1;
            VelocityTracker velocityTracker = this.B;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.B = null;
            }
        }
        if (this.B == null) {
            this.B = VelocityTracker.obtain();
        }
        this.B.addMovement(motionEvent);
        if (this.K && (c1ed52 = this.r) != null && c1ed52.LJIIIZ) {
            int i = this.o;
            VelocityTracker velocityTracker2 = this.B;
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 2) {
                int x = (int) motionEvent.getX();
                int i2 = x - c1ed52.LJIIIIZZ;
                c1ed52.LJIIIIZZ = x;
                int left = v.getLeft();
                int height = (int) (i2 * (v.getHeight() / v.getWidth()) * 1.2f);
                int top = v.getTop() + height;
                int left2 = v.getLeft();
                int top2 = v.getTop();
                if (height != 0) {
                    int iLIZIZ = c1ed52.LIZIZ.LIZIZ(v, top, height);
                    ViewCompat.offsetTopAndBottom(v, iLIZIZ - top2);
                    if (height != 0) {
                        c1ed52.LIZIZ.LJ(v, left, iLIZIZ, left - left2, iLIZIZ - top2);
                    }
                }
            } else if (actionMasked2 == 1) {
                if (i == 1) {
                    velocityTracker2.computeCurrentVelocity(1000, c1ed52.LIZJ);
                    velocityTracker2.computeCurrentVelocity(1000, c1ed52.LIZJ);
                    float xVelocity = velocityTracker2.getXVelocity(0);
                    float f = c1ed52.LIZLLL;
                    float f2 = c1ed52.LIZJ;
                    float fAbs = Math.abs(xVelocity);
                    if (fAbs < f) {
                        xVelocity = 0.0f;
                    } else if (fAbs > f2) {
                        if (xVelocity > 0.0f) {
                            xVelocity = f2;
                        } else {
                            xVelocity = -f2;
                        }
                    }
                    c1ed52.LIZIZ.LJFF(v, 0.0f, xVelocity);
                }
            } else if (actionMasked2 == 3 && i == 1) {
                c1ed52.LIZIZ.LJFF(v, 0.0f, 0.0f);
            }
        } else {
            C1227400hw7 c1227400hw7 = this.q;
            if (c1227400hw7 != null) {
                c1227400hw7.LJIIJ(motionEvent);
            }
        }
        if ((!this.K || (c1ed5 = this.r) == null || !c1ed5.LJIIIZ) && actionMasked == 2 && !this.s) {
            float fAbs2 = Math.abs(this.E - motionEvent.getY());
            C1227400hw7 c1227400hw72 = this.q;
            if (fAbs2 > c1227400hw72.LIZIZ) {
                c1227400hw72.LIZIZ(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        boolean z = this.s;
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.View r9, int r10) {
        /*
            r6 = this;
            int r1 = r8.getTop()
            int r0 = r6.getExpandedOffset()
            r2 = 2
            r5 = 3
            if (r1 != r0) goto L14
            int r0 = r6.o
            if (r0 == r2) goto L13
            r6.setStateInternal(r5)
        L13:
            return
        L14:
            java.lang.ref.WeakReference<android.view.View> r0 = r6.z
            java.lang.Object r0 = r0.get()
            if (r9 != r0) goto L44
            boolean r0 = r6.u
            if (r0 == 0) goto L44
            int r0 = r6.f7511t
            r3 = 0
            if (r0 <= 0) goto L49
            int r4 = r6.getExpandedOffset()
        L29:
            r6.p = r5
            X.0hw7 r1 = r6.q
            int r0 = r8.getLeft()
            boolean r0 = r1.LJIJ(r8, r0, r4)
            if (r0 == 0) goto L45
            r6.setStateInternal(r2)
            X.1EDB r0 = new X.1EDB
            r0.<init>(r6, r8, r5)
            androidx.core.view.ViewCompat.postOnAnimation(r8, r0)
        L42:
            r6.u = r3
        L44:
            return
        L45:
            r6.setStateInternal(r5)
            goto L42
        L49:
            boolean r0 = r6.l
            if (r0 == 0) goto L6c
            android.view.VelocityTracker r4 = r6.B
            if (r4 != 0) goto L5c
            r0 = 0
        L52:
            boolean r0 = r6.shouldHide(r8, r0)
            if (r0 == 0) goto L6c
            int r4 = r6.v
            r5 = 5
            goto L29
        L5c:
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r6.d
            r4.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r6.B
            int r0 = r6.C
            float r0 = r1.getYVelocity(r0)
            goto L52
        L6c:
            int r0 = r6.f7511t
            if (r0 != 0) goto Lb6
            int r4 = r8.getTop()
            boolean r0 = r6.a
            if (r0 == 0) goto L8c
            int r0 = r6.i
            int r0 = r4 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r6.k
            int r4 = r4 - r0
            int r0 = java.lang.Math.abs(r4)
            if (r1 >= r0) goto Lb9
            int r4 = r6.i
            goto L29
        L8c:
            int r0 = r6.j
            if (r4 >= r0) goto L9c
            int r0 = r6.k
            int r0 = r4 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r4 >= r0) goto Lae
            r4 = 0
            goto L29
        L9c:
            int r0 = r4 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r6.k
            int r4 = r4 - r0
            int r0 = java.lang.Math.abs(r4)
            if (r1 >= r0) goto Lb3
            int r4 = r6.j
            goto Lb0
        Lae:
            int r4 = r6.j
        Lb0:
            r5 = 6
            goto L29
        Lb3:
            int r4 = r6.k
            goto Lbb
        Lb6:
            int r4 = r6.k
            goto Lbb
        Lb9:
            int r4 = r6.k
        Lbb:
            r5 = 4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.panel.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.z.get()) {
            if (this.o != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f7511t = 0;
        this.u = false;
        if ((this.N && i2 == 1) || (i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1 || view != this.z.get()) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < getExpandedOffset()) {
                int expandedOffset = top - getExpandedOffset();
                iArr[1] = expandedOffset;
                ViewCompat.offsetTopAndBottom(v, -expandedOffset);
                setStateInternal(3);
            } else {
                if (!this.f7510m) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.k;
            if (i4 > i5 && !this.l) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.offsetTopAndBottom(v, -i6);
                setStateInternal(4);
            } else {
                if (!this.f7510m) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.f7511t = i2;
        this.u = true;
    }
}
