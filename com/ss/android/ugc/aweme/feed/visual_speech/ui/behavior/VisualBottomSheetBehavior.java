package com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior;

import X.AbstractC1227920hwx;
import X.C1227870hws;
import X.C1228290hxY;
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
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes20.dex */
public class VisualBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public Map<View, Integer> A;
    public final boolean B;
    public final C1227870hws C;
    public boolean a;
    public int b;
    public final float c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10131m;
    public int n;
    public ViewDragHelper o;
    public boolean p;
    public int q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<V> f10132t;
    public WeakReference<View> u;
    public final ArrayList<AbstractC1227920hwx> v;
    public VelocityTracker w;
    public int x;
    public int y;
    public boolean z;

    public final int getExpandedOffset() {
        if (this.a) {
            return this.h;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hws] */
    public VisualBottomSheetBehavior() {
        this.a = true;
        this.b = -1;
        this.l = true;
        this.n = 4;
        this.v = new ArrayList<>();
        this.B = true;
        this.C = new ViewDragHelper.Callback() { // from class: X.0hws
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                if (visualBottomSheetBehavior.k) {
                    return visualBottomSheetBehavior.s;
                }
                return visualBottomSheetBehavior.j;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                    if (visualBottomSheetBehavior.l) {
                        visualBottomSheetBehavior.setStateInternal(1);
                    }
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                View view2;
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                int i2 = visualBottomSheetBehavior.n;
                if (i2 == 1 || visualBottomSheetBehavior.z) {
                    return false;
                }
                if ((i2 == 3 && visualBottomSheetBehavior.x == i && (view2 = visualBottomSheetBehavior.u.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.f10132t) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i, int i2) {
                int i3;
                int expandedOffset = this.LIZ.getExpandedOffset();
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                if (visualBottomSheetBehavior.k) {
                    i3 = visualBottomSheetBehavior.s;
                } else {
                    i3 = visualBottomSheetBehavior.j;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
            }

            /* JADX WARN: Code restructure failed: missing block: B:45:0x00d9, code lost:
            
                if (r1 > r0) goto L46;
             */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r6, float r7, float r8) {
                /*
                    Method dump skipped, instructions count: 230
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1227870hws.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public static <V extends View> VisualBottomSheetBehavior<V> LJFF(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof VisualBottomSheetBehavior) {
                return (VisualBottomSheetBehavior) behavior;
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
        if (view instanceof ViewPager) {
            View viewFindScrollingChild = findScrollingChild(C1228290hxY.LIZ((ViewPager) view));
            if (viewFindScrollingChild != null) {
                return viewFindScrollingChild;
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getVisibility() == 0) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewFindScrollingChild2 = findScrollingChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    if (viewFindScrollingChild2 != null) {
                        return viewFindScrollingChild2;
                    }
                }
            }
        }
        return null;
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.e) {
                this.e = true;
            } else {
                return;
            }
        } else {
            if (!this.e && this.d == i) {
                return;
            }
            this.e = false;
            this.d = Math.max(0, i);
            this.j = this.s - i;
        }
        if (this.n == 4 && (weakReference = this.f10132t) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        if (i != 6 && i != 3) {
            if (i == 5 || i == 4) {
                updateImportantForAccessibility(false);
            }
        } else {
            updateImportantForAccessibility(true);
        }
        V v = this.f10132t.get();
        for (int i2 = 0; i2 < this.v.size(); i2++) {
            this.v.get(i2).LIZIZ(v, i);
        }
    }

    public final void dispatchOnSlide(int i) {
        V v = this.f10132t.get();
        if (v != null && !this.v.isEmpty()) {
            int i2 = 0;
            if (i > this.j) {
                while (i2 < this.v.size()) {
                    AbstractC1227920hwx abstractC1227920hwx = this.v.get(i2);
                    int i3 = this.j;
                    abstractC1227920hwx.LIZ(v, (i3 - i) / (this.s - i3));
                    i2++;
                }
                return;
            }
            while (i2 < this.v.size()) {
                AbstractC1227920hwx abstractC1227920hwx2 = this.v.get(i2);
                int i4 = this.j;
                abstractC1227920hwx2.LIZ(v, (i4 - i) / (i4 - getExpandedOffset()));
                i2++;
            }
        }
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.f10132t;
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
            if (this.A == null) {
                this.A = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != this.f10132t.get()) {
                if (!z) {
                    Map<View, Integer> map = this.A;
                    if (map != null && map.containsKey(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                        ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.A.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).intValue());
                    }
                } else {
                    this.A.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
                    ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 4);
                }
            }
        }
        if (!z) {
            this.A = null;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hww
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new VisualBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new VisualBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final VisualBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new VisualBottomSheetBehavior.SavedState(parcel, classLoader);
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
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.n);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.f10131m) {
            return true;
        }
        if (f == 0.0f) {
            if (view.getTop() > ((this.s - getExpandedOffset()) / 2) + getExpandedOffset()) {
                return true;
            }
            return false;
        }
        if (Math.abs((view.getTop() + (f * 0.1f)) - this.j) / this.d > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hws] */
    public VisualBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = true;
        this.b = -1;
        this.l = true;
        this.n = 4;
        this.v = new ArrayList<>();
        this.B = true;
        this.C = new ViewDragHelper.Callback() { // from class: X.0hws
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                if (visualBottomSheetBehavior.k) {
                    return visualBottomSheetBehavior.s;
                }
                return visualBottomSheetBehavior.j;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                    if (visualBottomSheetBehavior.l) {
                        visualBottomSheetBehavior.setStateInternal(1);
                    }
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                View view2;
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                int i22 = visualBottomSheetBehavior.n;
                if (i22 == 1 || visualBottomSheetBehavior.z) {
                    return false;
                }
                if ((i22 == 3 && visualBottomSheetBehavior.x == i2 && (view2 = visualBottomSheetBehavior.u.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.f10132t) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i2, int i22) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i2, int i22) {
                int i3;
                int expandedOffset = this.LIZ.getExpandedOffset();
                VisualBottomSheetBehavior visualBottomSheetBehavior = this.LIZ;
                if (visualBottomSheetBehavior.k) {
                    i3 = visualBottomSheetBehavior.s;
                } else {
                    i3 = visualBottomSheetBehavior.j;
                }
                return MathUtils.clamp(i2, expandedOffset, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View v, float v2, float v3) {
                /*
                    Method dump skipped, instructions count: 230
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1227870hws.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i2, int i22, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            setPeekHeight(i);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        if (this.a != z) {
            this.a = z;
            if (this.f10132t != null) {
                if (z) {
                    this.j = Math.max(this.s - this.g, this.h);
                } else {
                    this.j = this.s - this.g;
                }
            }
            setStateInternal((this.a && this.n == 6) ? 3 : this.n);
        }
        this.f10131m = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.n = i;
        } else {
            this.n = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.n == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.o;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.x = -1;
            VelocityTracker velocityTracker = this.w;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.w = null;
            }
        }
        if (this.w == null) {
            this.w = VelocityTracker.obtain();
        }
        this.w.addMovement(motionEvent);
        if (actionMasked == 2 && !this.p && Math.abs(this.y - motionEvent.getY()) > this.o.getTouchSlop()) {
            this.o.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        ViewDragHelper viewDragHelper;
        if (v.isShown() && this.l) {
            int actionMasked = motionEvent.getActionMasked();
            View view2 = null;
            if (actionMasked == 0) {
                this.x = -1;
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.w = null;
                }
            }
            if (this.w == null) {
                this.w = VelocityTracker.obtain();
            }
            this.w.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.z = false;
                    this.x = -1;
                    if (this.p) {
                        this.p = false;
                        return false;
                    }
                }
            } else {
                int x = (int) motionEvent.getX();
                this.y = (int) motionEvent.getY();
                WeakReference<View> weakReference = this.u;
                if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.y)) {
                    this.x = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.z = true;
                }
                if (this.x == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.y)) {
                    z = true;
                } else {
                    z = false;
                }
                this.p = z;
            }
            if (!this.p && (viewDragHelper = this.o) != null && viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.u;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            if (actionMasked != 2 || view2 == null || this.p || this.n == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.o == null || Math.abs(this.y - motionEvent.getY()) <= this.o.getTouchSlop()) {
                return false;
            }
            return true;
        }
        this.p = true;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, int r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior.onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9) {
        /*
            r5 = this;
            int r1 = r7.getTop()
            int r0 = r5.getExpandedOffset()
            r4 = 3
            if (r1 != r0) goto Lf
            r5.setStateInternal(r4)
            return
        Lf:
            java.lang.ref.WeakReference<android.view.View> r0 = r5.u
            java.lang.Object r0 = r0.get()
            if (r8 != r0) goto L3e
            boolean r0 = r5.r
            if (r0 == 0) goto L3e
            int r0 = r5.q
            r2 = 0
            if (r0 <= 0) goto L43
            int r3 = r5.getExpandedOffset()
        L24:
            androidx.customview.widget.ViewDragHelper r1 = r5.o
            int r0 = r7.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r7, r0, r3)
            if (r0 == 0) goto L3f
            r0 = 2
            r5.setStateInternal(r0)
            X.0hwt r0 = new X.0hwt
            r0.<init>(r5, r7, r4)
            androidx.core.view.ViewCompat.postOnAnimation(r7, r0)
        L3c:
            r5.r = r2
        L3e:
            return
        L3f:
            r5.setStateInternal(r4)
            goto L3c
        L43:
            boolean r0 = r5.k
            if (r0 == 0) goto L66
            android.view.VelocityTracker r3 = r5.w
            if (r3 != 0) goto L56
            r0 = 0
        L4c:
            boolean r0 = r5.shouldHide(r7, r0)
            if (r0 == 0) goto L66
            int r3 = r5.s
            r4 = 5
            goto L24
        L56:
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r5.c
            r3.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r5.w
            int r0 = r5.x
            float r0 = r1.getYVelocity(r0)
            goto L4c
        L66:
            int r0 = r5.q
            if (r0 != 0) goto Lb0
            int r3 = r7.getTop()
            boolean r0 = r5.a
            if (r0 == 0) goto L86
            int r0 = r5.h
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r5.j
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 >= r0) goto Lb3
            int r3 = r5.h
            goto L24
        L86:
            int r0 = r5.i
            if (r3 >= r0) goto L96
            int r0 = r5.j
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r3 >= r0) goto La8
            r3 = 0
            goto L24
        L96:
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r5.j
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 >= r0) goto Lad
            int r3 = r5.i
            goto Laa
        La8:
            int r3 = r5.i
        Laa:
            r4 = 6
            goto L24
        Lad:
            int r3 = r5.j
            goto Lb5
        Lb0:
            int r3 = r5.j
            goto Lb5
        Lb3:
            int r3 = r5.j
        Lb5:
            r4 = 4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.u.get()) {
            if (this.n != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.q = 0;
        this.r = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1 || view != this.u.get()) {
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
                if (!this.l) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.j;
            if (i4 > i5 && !this.k) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.offsetTopAndBottom(v, -i6);
                setStateInternal(4);
            } else {
                if (!this.l) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.q = i2;
        this.r = true;
    }
}
