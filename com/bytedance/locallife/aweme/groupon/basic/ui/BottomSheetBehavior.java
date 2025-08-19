package com.bytedance.locallife.aweme.groupon.basic.ui;

import X.C1228150hxK;
import X.InterfaceC1228190hxO;
import X.RunnableC1228160hxL;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.locallife.aweme.groupon.basic.ui.BottomSheetBehavior;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final C1228150hxK A;
    public int a;
    public boolean b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7917m;
    public WeakReference<View> n;
    public ViewDragHelper o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7918t;
    public final int u;
    public final int v;
    public VelocityTracker w;
    public boolean x;
    public WeakReference<View> y;
    public final Set<InterfaceC1228190hxO> z;

    public static final class Companion {
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.k;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hxK] */
    public BottomSheetBehavior() {
        this.a = 4;
        this.b = true;
        this.e = true;
        this.s = -1;
        this.f7918t = true;
        this.z = new LinkedHashSet();
        this.A = new ViewDragHelper.Callback(this) { // from class: X.0hxK
            public final /* synthetic */ BottomSheetBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<V> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.d) {
                    return bottomSheetBehavior.j;
                }
                return bottomSheetBehavior.f7917m;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                BottomSheetBehavior<V> bottomSheetBehavior;
                int i2;
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<V> bottomSheetBehavior2 = this.LIZ;
                if (bottomSheetBehavior2.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = bottomSheetBehavior2.o;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                WeakReference<View> weakReference = this.LIZ.y;
                if ((weakReference != null && weakReference.get() != null) || (i3 = (i2 = (bottomSheetBehavior = this.LIZ).q) - bottomSheetBehavior.r) == 0) {
                    return false;
                }
                if ((bottomSheetBehavior.a != 4 || (!bottomSheetBehavior.d && i3 >= 0)) && LIZ(bottomSheetBehavior.p, i2, -i3, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJFF(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<V> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.d) {
                    i3 = bottomSheetBehavior.j;
                } else {
                    i3 = bottomSheetBehavior.f7917m;
                }
                int expandedOffset = bottomSheetBehavior.getExpandedOffset();
                if (i3 < expandedOffset) {
                    BottomSheetBehavior<V> bottomSheetBehavior2 = this.LIZ;
                    C1009660cGv.LIZ(new Object(i3, expandedOffset, bottomSheetBehavior2.f7917m, bottomSheetBehavior2.j, bottomSheetBehavior2.c, bottomSheetBehavior2.i) { // from class: X.0327
                        public final int LIZ;
                        public final int LIZIZ;
                        public final int LIZJ;
                        public final int LIZLLL;
                        public final int LJ;
                        public final int LJFF;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof AnonymousClass0327) {
                                return CheckNpe.checkEqual(((AnonymousClass0327) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("BehaviorErrorMobData:%s,%s,%s,%s,%s,%s", LIZ());
                        }

                        {
                            this.LIZ = i3;
                            this.LIZIZ = expandedOffset;
                            this.LIZJ = i;
                            this.LIZLLL = i;
                            this.LJ = i;
                            this.LJFF = i;
                        }
                    });
                }
                return RangesKt___RangesKt.coerceIn(i, RangesKt___RangesKt.coerceAtMost(i3, expandedOffset), RangesKt___RangesKt.coerceAtLeast(i3, expandedOffset));
            }

            public final View LIZ(int i, int i2, int i3, View view) {
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.o;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i, i2)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                View childAt = viewGroup.getChildAt(childCount);
                                Intrinsics.checkNotNull(childAt);
                                View viewLIZ = LIZ(i - childAt.getLeft(), i2 - childAt.getTop(), i3, childAt);
                                if (viewLIZ != null) {
                                    return viewLIZ;
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public final void dispatchOnSlide(int i) {
        WeakReference<View> weakReference = this.n;
        if (weakReference != null && weakReference.get() != null) {
            Iterator<InterfaceC1228190hxO> it = this.z.iterator();
            while (it.hasNext()) {
                it.next().onSlide();
            }
        }
    }

    public final void setFitToContents(boolean z) {
        int i;
        int iMax;
        if (this.b != z) {
            this.b = z;
            if (this.n != null) {
                if (z) {
                    iMax = Math.max(this.j - this.i, this.k);
                } else {
                    iMax = this.j - this.i;
                }
                this.f7917m = iMax;
            }
            if (this.b && this.a == 6) {
                i = 3;
            } else {
                i = this.a;
            }
            setStateInternal(i);
        }
    }

    public final void setHideable(boolean z) {
        if (this.d != z) {
            this.d = z;
            if (!z && this.a == 5) {
                WeakReference<View> weakReference = this.n;
                if (weakReference == null) {
                    this.a = 4;
                    return;
                }
                final View view = weakReference.get();
                if (view == null) {
                    return;
                }
                if (view.getParent() != null && view.getParent().isLayoutRequested() && view.isAttachedToWindow()) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hxN
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int c = 4;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.startSettlingAnimation(view, this.c);
                        }
                    });
                } else {
                    startSettlingAnimation(view, 4);
                }
            }
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<View> weakReference;
        View view;
        if (i == -1) {
            if (!this.g) {
                this.g = true;
            } else {
                return;
            }
        } else {
            if (!this.g && this.c == i) {
                return;
            }
            this.g = false;
            this.c = Math.max(0, i);
            this.f7917m = this.j - i;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 5) && (weakReference = this.n) != null && (view = weakReference.get()) != null) {
            view.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.a != i) {
            this.a = i;
            WeakReference<View> weakReference = this.n;
            if (weakReference != null && weakReference.get() != null) {
                Iterator<InterfaceC1228190hxO> it = this.z.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        }
    }

    public static final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hxM
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new BottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new BottomSheetBehavior.SavedState(source, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final BottomSheetBehavior.SavedState createFromParcel(Parcel source, ClassLoader loader) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(loader, "loader");
                return new BottomSheetBehavior.SavedState(source, loader);
            }
        };
        public final int a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source, ClassLoader classLoader) {
            super(source, classLoader);
            Intrinsics.checkNotNullParameter(source, "source");
            this.a = source.readInt();
            this.b = source.readInt();
            this.c = source.readBoolean();
            this.d = source.readBoolean();
            this.e = source.readBoolean();
            this.f = source.readBoolean();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            super.writeToParcel(dest, i);
            dest.writeInt(this.a);
            dest.writeInt(this.b);
            dest.writeBoolean(this.c);
            dest.writeBoolean(this.d);
            dest.writeBoolean(this.e);
            dest.writeBoolean(this.f);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = z2;
            this.e = z3;
            this.f = z4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(parent, child);
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = Bundle.EMPTY;
        }
        Intrinsics.checkNotNull(parcelableOnSaveInstanceState);
        int i2 = this.a;
        if (this.g) {
            i = -1;
        } else {
            i = this.c;
        }
        return new SavedState(parcelableOnSaveInstanceState, i2, i, this.b, this.d, this.f, this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hxK] */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = true;
        this.e = true;
        this.s = -1;
        this.f7918t = true;
        this.z = new LinkedHashSet();
        this.A = new ViewDragHelper.Callback(this) { // from class: X.0hxK
            public final /* synthetic */ BottomSheetBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<V> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.d) {
                    return bottomSheetBehavior.j;
                }
                return bottomSheetBehavior.f7917m;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i2) {
                BottomSheetBehavior<V> bottomSheetBehavior;
                int i22;
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<V> bottomSheetBehavior2 = this.LIZ;
                if (bottomSheetBehavior2.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = bottomSheetBehavior2.o;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                WeakReference<View> weakReference = this.LIZ.y;
                if ((weakReference != null && weakReference.get() != null) || (i3 = (i22 = (bottomSheetBehavior = this.LIZ).q) - bottomSheetBehavior.r) == 0) {
                    return false;
                }
                if ((bottomSheetBehavior.a != 4 || (!bottomSheetBehavior.d && i3 >= 0)) && LIZ(bottomSheetBehavior.p, i22, -i3, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i2, int i22) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJFF(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i2, int i22) {
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<V> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.d) {
                    i3 = bottomSheetBehavior.j;
                } else {
                    i3 = bottomSheetBehavior.f7917m;
                }
                int expandedOffset = bottomSheetBehavior.getExpandedOffset();
                if (i3 < expandedOffset) {
                    BottomSheetBehavior<V> bottomSheetBehavior2 = this.LIZ;
                    C1009660cGv.LIZ(new Object(i3, expandedOffset, bottomSheetBehavior2.f7917m, bottomSheetBehavior2.j, bottomSheetBehavior2.c, bottomSheetBehavior2.i) { // from class: X.0327
                        public final int LIZ;
                        public final int LIZIZ;
                        public final int LIZJ;
                        public final int LIZLLL;
                        public final int LJ;
                        public final int LJFF;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof AnonymousClass0327) {
                                return CheckNpe.checkEqual(((AnonymousClass0327) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("BehaviorErrorMobData:%s,%s,%s,%s,%s,%s", LIZ());
                        }

                        {
                            this.LIZ = i3;
                            this.LIZIZ = expandedOffset;
                            this.LIZJ = i;
                            this.LIZLLL = i;
                            this.LJ = i;
                            this.LJFF = i;
                        }
                    });
                }
                return RangesKt___RangesKt.coerceIn(i2, RangesKt___RangesKt.coerceAtMost(i3, expandedOffset), RangesKt___RangesKt.coerceAtLeast(i3, expandedOffset));
            }

            public final View LIZ(int i2, int i22, int i3, View view) {
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.o;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i2, i22)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                View childAt = viewGroup.getChildAt(childCount);
                                Intrinsics.checkNotNull(childAt);
                                View viewLIZ = LIZ(i2 - childAt.getLeft(), i22 - childAt.getTop(), i3, childAt);
                                if (viewLIZ != null) {
                                    return viewLIZ;
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i2, int i22, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        setPeekHeight((typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1) : i);
        setHideable(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(3, true));
        this.f = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.v = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        if (i == 4) {
            expandedOffset = this.f7917m;
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (i == 6) {
            int i2 = this.l;
            if (this.b && i2 <= (expandedOffset = this.k)) {
                i = 3;
            } else {
                expandedOffset = i2;
            }
        } else if (i == 5 && this.d) {
            expandedOffset = this.j;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid state: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        ViewDragHelper viewDragHelper = this.o;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC1228160hxL(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        SavedState savedState = (SavedState) state;
        Parcelable superState = savedState.getSuperState();
        if (superState == null) {
            superState = Bundle.EMPTY;
        }
        super.onRestoreInstanceState(parent, child, superState);
        this.e = savedState.f;
        setPeekHeight(savedState.b);
        setFitToContents(savedState.c);
        setHideable(savedState.d);
        this.f = savedState.e;
        int i = savedState.a;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.a = i;
    }

    public final void LJFF(float f, View view, boolean z) {
        boolean z2;
        boolean zSmoothSlideViewTo;
        int i = 0;
        if (Math.abs(f) > this.u) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = 6;
        if (z2 && f < 0.0f) {
            if (this.b) {
                i = this.k;
            } else {
                int top = view.getTop();
                int i3 = this.l;
                if (top > i3) {
                    i = i3;
                }
            }
            i2 = 3;
        } else if (this.d && (this.f || (view.getTop() >= this.f7917m && Math.abs((view.getTop() + (0.1f * f)) - this.f7917m) / this.c > 0.5f))) {
            i = this.j;
            i2 = 5;
        } else {
            if (z2 && f > 0.0f) {
                i = this.f7917m;
            } else {
                int top2 = view.getTop();
                if (this.b) {
                    if (Math.abs(top2 - this.k) < Math.abs(top2 - this.f7917m)) {
                        i = this.k;
                        i2 = 3;
                    } else {
                        i = this.f7917m;
                    }
                } else {
                    int i4 = this.l;
                    if (top2 < i4) {
                        if (top2 < Math.abs(top2 - this.f7917m)) {
                            i2 = 3;
                        } else {
                            i = this.l;
                        }
                    } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.f7917m)) {
                        i = this.l;
                    } else {
                        i = this.f7917m;
                    }
                }
            }
            i2 = 4;
        }
        ViewDragHelper viewDragHelper = null;
        if (z) {
            ViewDragHelper viewDragHelper2 = this.o;
            if (viewDragHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            } else {
                viewDragHelper = viewDragHelper2;
            }
            zSmoothSlideViewTo = viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i);
        } else {
            ViewDragHelper viewDragHelper3 = this.o;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            } else {
                viewDragHelper = viewDragHelper3;
            }
            zSmoothSlideViewTo = viewDragHelper.settleCapturedViewAt(view.getLeft(), i);
        }
        if (zSmoothSlideViewTo) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC1228160hxL(this, view, i2));
        } else {
            setStateInternal(i2);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ViewDragHelper viewDragHelper;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.e && child.isShown()) {
            int actionMasked = event.getActionMasked();
            this.p = (int) event.getX();
            this.q = (int) event.getY();
            if (actionMasked == 0) {
                this.s = -1;
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.w = null;
            }
            if (this.w == null) {
                this.w = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.w;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.s = -1;
                    if (!this.f7918t) {
                        this.f7918t = true;
                        return false;
                    }
                }
            } else {
                this.s = event.getPointerId(event.getActionIndex());
                int y = (int) event.getY();
                this.r = y;
                this.x = false;
                this.y = null;
                if (!parent.isPointInChildBounds(child, this.p, y)) {
                    this.f7918t = false;
                }
            }
            if (!this.f7918t || (viewDragHelper = this.o) == null || !viewDragHelper.shouldInterceptTouchEvent(event)) {
                return false;
            }
            return true;
        }
        this.f7918t = false;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        int iMax;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (parent.getFitsSystemWindows() && !child.getFitsSystemWindows()) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        this.j = parent.getHeight();
        if (this.g) {
            if (this.h == 0) {
                this.h = parent.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.i = Math.max(this.h, this.j - ((parent.getWidth() * 9) / 16));
        } else {
            this.i = this.c;
        }
        int iMax2 = Math.max(0, this.j - child.getHeight());
        this.k = iMax2;
        int i2 = this.j;
        this.l = i2 / 2;
        if (this.b) {
            iMax = Math.max(i2 - this.i, iMax2);
        } else {
            iMax = i2 - this.i;
        }
        this.f7917m = iMax;
        switch (this.a) {
            case 1:
            case 2:
                ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                break;
            case 3:
                ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
                break;
            case 4:
                ViewCompat.offsetTopAndBottom(child, iMax);
                break;
            case 5:
                ViewCompat.offsetTopAndBottom(child, this.j);
                break;
            case 6:
                ViewCompat.offsetTopAndBottom(child, this.l);
                break;
        }
        this.n = new WeakReference<>(child);
        if (this.o == null) {
            ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(parent, this.A);
            Intrinsics.checkNotNullExpressionValue(viewDragHelperCreate, "create(...)");
            this.o = viewDragHelperCreate;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.e || !child.isShown()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 && this.a == 1) {
            return true;
        }
        this.p = (int) event.getX();
        this.q = (int) event.getY();
        ViewDragHelper viewDragHelper = null;
        if (actionMasked == 0) {
            this.s = -1;
            VelocityTracker velocityTracker = this.w;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.w = null;
        }
        if (this.w == null) {
            this.w = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.w;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(event);
        }
        ViewDragHelper viewDragHelper2 = this.o;
        if (viewDragHelper2 != null) {
            viewDragHelper2.processTouchEvent(event);
        }
        if (this.f7918t && actionMasked == 2) {
            int iAbs = Math.abs(this.r - this.q);
            ViewDragHelper viewDragHelper3 = this.o;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                viewDragHelper3 = null;
            }
            if (iAbs >= viewDragHelper3.getTouchSlop()) {
                ViewDragHelper viewDragHelper4 = this.o;
                if (viewDragHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper = viewDragHelper4;
                }
                viewDragHelper.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
        }
        return this.f7918t;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        View view;
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (child.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.y;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (Intrinsics.areEqual(target, view) && this.x) {
            VelocityTracker velocityTracker = this.w;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.v);
                yVelocity = velocityTracker.getYVelocity(this.s);
            } else {
                yVelocity = 0.0f;
            }
            LJFF(yVelocity, child, true);
            this.x = false;
            this.y = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.e) {
            WeakReference<View> weakReference = this.y;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (Intrinsics.areEqual(target, view)) {
                if (this.a != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.x = false;
        if (!this.e) {
            return false;
        }
        WeakReference<View> weakReference = this.n;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (!Intrinsics.areEqual(view, directTargetChild) || (i & 2) == 0) {
            return false;
        }
        this.y = new WeakReference<>(target);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.y;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (!Intrinsics.areEqual(target, view)) {
            return;
        }
        int top = child.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < getExpandedOffset()) {
                int expandedOffset = top - getExpandedOffset();
                consumed[1] = expandedOffset;
                ViewCompat.offsetTopAndBottom(child, -expandedOffset);
                setStateInternal(3);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !target.canScrollVertically(-1)) {
            int i5 = this.f7917m;
            if (i4 > i5 && !this.d) {
                int i6 = top - i5;
                consumed[1] = i6;
                ViewCompat.offsetTopAndBottom(child, -i6);
                setStateInternal(4);
            } else {
                consumed[1] = i2;
                ViewCompat.offsetTopAndBottom(child, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(child.getTop());
        this.x = true;
    }
}
