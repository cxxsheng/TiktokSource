package com.ss.android.ugc.aweme.im.share.sharelist;

import X.AbstractC1090160eMl;
import X.C1227660hwX;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.share.sharelist.MultiNestedBottomSheetBehavior;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes20.dex */
public class MultiNestedBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final C1227660hwX A;
    public boolean a;
    public final float b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public ViewDragHelper f10900m;
    public boolean n;
    public int o;
    public boolean p;
    public int q;
    public WeakReference<V> r;
    public List<WeakReference<View>> s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<View> f10901t;
    public AbstractC1090160eMl u;
    public VelocityTracker v;
    public int w;
    public int x;
    public boolean y;
    public Map<View, Integer> z;

    public final int getExpandedOffset() {
        if (this.a) {
            return this.g;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hwX] */
    public MultiNestedBottomSheetBehavior() {
        this.a = true;
        this.l = 4;
        this.A = new ViewDragHelper.Callback() { // from class: X.0hwX
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = this.LIZ;
                if (multiNestedBottomSheetBehavior.j) {
                    return multiNestedBottomSheetBehavior.q;
                }
                return multiNestedBottomSheetBehavior.i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = this.LIZ;
                int i2 = multiNestedBottomSheetBehavior.l;
                if (i2 == 1 || multiNestedBottomSheetBehavior.y) {
                    return false;
                }
                if ((i2 == 3 && multiNestedBottomSheetBehavior.w == i && (weakReference = multiNestedBottomSheetBehavior.f10901t) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.r) == null || reference.get() != view) {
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
                MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = this.LIZ;
                if (multiNestedBottomSheetBehavior.j) {
                    i3 = multiNestedBottomSheetBehavior.q;
                } else {
                    i3 = multiNestedBottomSheetBehavior.i;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x008e A[PHI: r3
              0x008e: PHI (r3v10 int) = (r3v0 int), (r3v6 int), (r3v0 int) binds: [B:34:0x009c, B:29:0x008a, B:43:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r7, float r8, float r9) {
                /*
                    Method dump skipped, instructions count: 216
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1227660hwX.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public final void dispatchOnSlide(int i) {
        AbstractC1090160eMl abstractC1090160eMl;
        V v = this.r.get();
        if (v != null && (abstractC1090160eMl = this.u) != null) {
            if (i > this.i) {
                abstractC1090160eMl.LIZ(v);
            } else {
                abstractC1090160eMl.LIZ(v);
            }
        }
    }

    public final void setFitToContents(boolean z) {
        int i;
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (this.r != null) {
            if (z) {
                this.i = Math.max(this.q - this.f, this.g);
            } else {
                this.i = this.q - this.f;
            }
        }
        if (this.a && this.l == 6) {
            i = 3;
        } else {
            i = this.l;
        }
        setStateInternal(i);
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.d) {
                this.d = true;
            } else {
                return;
            }
        } else {
            if (!this.d && this.c == i) {
                return;
            }
            this.d = false;
            this.c = Math.max(0, i);
            this.i = this.q - i;
        }
        if (this.l == 4 && (weakReference = this.r) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        AbstractC1090160eMl abstractC1090160eMl;
        if (this.l == i) {
            return;
        }
        this.l = i;
        if (i != 6 && i != 3) {
            if (i == 5 || i == 4) {
                updateImportantForAccessibility(false);
            }
        } else {
            updateImportantForAccessibility(true);
        }
        V v = this.r.get();
        if (v != null && (abstractC1090160eMl = this.u) != null) {
            abstractC1090160eMl.LIZIZ(v, i);
        }
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.r;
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
            if (this.z == null) {
                this.z = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != this.r.get()) {
                if (!z) {
                    Map<View, Integer> map = this.z;
                    if (map != null && map.containsKey(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                        ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.z.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).intValue());
                    }
                } else {
                    this.z.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
                    ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 4);
                }
            }
        }
        if (!z) {
            this.z = null;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hwb
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new MultiNestedBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new MultiNestedBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final MultiNestedBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new MultiNestedBottomSheetBehavior.SavedState(parcel, classLoader);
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

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.l);
    }

    public static void LJFF(View view, List list) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            list.add(new WeakReference(view));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), list);
            }
        }
    }

    public final boolean shouldHide(View view, float f) {
        if (this.k) {
            return true;
        }
        if (view.getTop() >= this.i && Math.abs((view.getTop() + (f * 0.1f)) - this.i) / this.c > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hwX] */
    public MultiNestedBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = true;
        this.l = 4;
        this.A = new ViewDragHelper.Callback() { // from class: X.0hwX
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = this.LIZ;
                if (multiNestedBottomSheetBehavior.j) {
                    return multiNestedBottomSheetBehavior.q;
                }
                return multiNestedBottomSheetBehavior.i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = this.LIZ;
                int i22 = multiNestedBottomSheetBehavior.l;
                if (i22 == 1 || multiNestedBottomSheetBehavior.y) {
                    return false;
                }
                if ((i22 == 3 && multiNestedBottomSheetBehavior.w == i2 && (weakReference = multiNestedBottomSheetBehavior.f10901t) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.r) == null || reference.get() != view) {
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
                MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = this.LIZ;
                if (multiNestedBottomSheetBehavior.j) {
                    i3 = multiNestedBottomSheetBehavior.q;
                } else {
                    i3 = multiNestedBottomSheetBehavior.i;
                }
                return MathUtils.clamp(i2, expandedOffset, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View v, float v2, float v3) {
                /*
                    Method dump skipped, instructions count: 216
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1227660hwX.onViewReleased(android.view.View, float, float):void");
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
        this.j = typedArrayObtainStyledAttributes.getBoolean(0, false);
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(3, true));
        this.k = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.l = i;
        } else {
            this.l = 4;
        }
    }

    public final View LJI(CoordinatorLayout coordinatorLayout, int i, int i2) {
        View view;
        List<WeakReference<View>> list = this.s;
        if (list == null) {
            return null;
        }
        int size = ((ArrayList) list).size();
        for (int i3 = 0; i3 < size; i3++) {
            Reference reference = (Reference) ((ArrayList) this.s).get(i3);
            if (reference != null && (view = (View) reference.get()) != null && coordinatorLayout.isPointInChildBounds(view, i, i2)) {
                return view;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.l == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.f10900m;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.w = -1;
            VelocityTracker velocityTracker = this.v;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.v = null;
            }
        }
        if (this.v == null) {
            this.v = VelocityTracker.obtain();
        }
        this.v.addMovement(motionEvent);
        if (actionMasked == 2 && !this.n && Math.abs(this.x - motionEvent.getY()) > this.f10900m.getTouchSlop()) {
            this.f10900m.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.n;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        ViewDragHelper viewDragHelper;
        if (!v.isShown()) {
            this.n = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.w = -1;
            VelocityTracker velocityTracker = this.v;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.v = null;
            }
        }
        if (this.v == null) {
            this.v = VelocityTracker.obtain();
        }
        this.v.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.y = false;
                this.f10901t = null;
                this.w = -1;
                if (this.n) {
                    this.n = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.x = y;
            View viewLJI = LJI(coordinatorLayout, x, y);
            if (viewLJI != null) {
                this.w = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.y = true;
                this.f10901t = new WeakReference<>(viewLJI);
            }
            if (this.w == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.x)) {
                z = true;
            } else {
                z = false;
            }
            this.n = z;
        }
        if (!this.n && (viewDragHelper = this.f10900m) != null && viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        if (actionMasked == 0) {
            return false;
        }
        View viewLJI2 = LJI(coordinatorLayout, (int) motionEvent.getX(), (int) motionEvent.getY());
        if (actionMasked != 2 || viewLJI2 == null || this.n || this.l == 1 || coordinatorLayout.isPointInChildBounds(viewLJI2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f10900m == null || Math.abs(this.x - motionEvent.getY()) <= this.f10900m.getTouchSlop()) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.q = coordinatorLayout.getHeight();
        if (this.d) {
            if (this.e == 0) {
                this.e = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.f = Math.max(this.e, this.q - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            this.f = this.c;
        }
        int iMax = Math.max(0, this.q - v.getHeight());
        this.g = iMax;
        int i2 = this.q;
        this.h = i2 / 2;
        if (this.a) {
            this.i = Math.max(i2 - this.f, iMax);
        } else {
            this.i = i2 - this.f;
        }
        int i3 = this.l;
        if (i3 == 3) {
            ViewCompat.offsetTopAndBottom(v, getExpandedOffset());
        } else if (i3 == 6) {
            ViewCompat.offsetTopAndBottom(v, this.h);
        } else if (this.j && i3 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.q);
        } else if (i3 == 4) {
            ViewCompat.offsetTopAndBottom(v, this.i);
        } else if (i3 == 1 || i3 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.f10900m == null) {
            this.f10900m = ViewDragHelper.create(coordinatorLayout, this.A);
        }
        this.r = new WeakReference<>(v);
        this.s = new ArrayList();
        LJFF(v, this.s);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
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
            java.lang.ref.WeakReference<android.view.View> r0 = r5.f10901t
            if (r0 == 0) goto L40
            java.lang.Object r0 = r0.get()
            if (r8 != r0) goto L40
            boolean r0 = r5.p
            if (r0 == 0) goto L40
            int r0 = r5.o
            r2 = 0
            if (r0 <= 0) goto L45
            int r3 = r5.getExpandedOffset()
        L26:
            androidx.customview.widget.ViewDragHelper r1 = r5.f10900m
            int r0 = r7.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r7, r0, r3)
            if (r0 == 0) goto L41
            r0 = 2
            r5.setStateInternal(r0)
            X.0hwY r0 = new X.0hwY
            r0.<init>(r5, r7, r4)
            androidx.core.view.ViewCompat.postOnAnimation(r7, r0)
        L3e:
            r5.p = r2
        L40:
            return
        L41:
            r5.setStateInternal(r4)
            goto L3e
        L45:
            boolean r0 = r5.j
            if (r0 == 0) goto L68
            android.view.VelocityTracker r3 = r5.v
            if (r3 != 0) goto L58
            r0 = 0
        L4e:
            boolean r0 = r5.shouldHide(r7, r0)
            if (r0 == 0) goto L68
            int r3 = r5.q
            r4 = 5
            goto L26
        L58:
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r5.b
            r3.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r5.v
            int r0 = r5.w
            float r0 = r1.getYVelocity(r0)
            goto L4e
        L68:
            int r0 = r5.o
            if (r0 != 0) goto Lb2
            int r3 = r7.getTop()
            boolean r0 = r5.a
            if (r0 == 0) goto L88
            int r0 = r5.g
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r5.i
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 >= r0) goto Lb5
            int r3 = r5.g
            goto L26
        L88:
            int r0 = r5.h
            if (r3 >= r0) goto L98
            int r0 = r5.i
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r3 >= r0) goto Laa
            r3 = 0
            goto L26
        L98:
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r5.i
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 >= r0) goto Laf
            int r3 = r5.h
            goto Lac
        Laa:
            int r3 = r5.h
        Lac:
            r4 = 6
            goto L26
        Laf:
            int r3 = r5.i
            goto Lb7
        Lb2:
            int r3 = r5.i
            goto Lb7
        Lb5:
            int r3 = r5.i
        Lb7:
            r4 = 4
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.MultiNestedBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.f10901t;
        if (weakReference != null && view == weakReference.get()) {
            if (this.l != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.o = 0;
        this.p = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        View view2;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f10901t;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view != view2) {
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
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.i;
            if (i4 > i5 && !this.j) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.offsetTopAndBottom(v, -i6);
                setStateInternal(4);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.o = i2;
        this.p = true;
    }
}
