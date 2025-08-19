package com.ss.android.ugc.aweme.search.generalabstract;

import X.AbstractC1201000hFX;
import X.C1199820hDd;
import X.C1227120hvf;
import X.C1228290hxY;
import X.RunnableC1227110hve;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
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
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class SearchAbstractBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final float a;
    public int b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public ViewDragHelper k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f12129m;
    public boolean n;
    public int o;
    public WeakReference<V> p;
    public WeakReference<View> q;
    public final List<AbstractC1201000hFX> r;
    public VelocityTracker s;

    /* renamed from: t, reason: collision with root package name */
    public int f12130t;
    public int u;
    public boolean v;
    public final int w;
    public final int x;
    public final boolean y;
    public final C1227120hvf z;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hvf] */
    public SearchAbstractBottomSheetBehavior() {
        this.h = true;
        this.i = true;
        this.j = 4;
        this.r = new ArrayList();
        this.w = -1;
        this.x = -1;
        this.y = true;
        this.z = new ViewDragHelper.Callback() { // from class: X.0hvf
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                int i;
                int i2;
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.LIZ;
                if (searchAbstractBottomSheetBehavior.g) {
                    i = searchAbstractBottomSheetBehavior.o;
                    i2 = searchAbstractBottomSheetBehavior.e;
                } else {
                    i = searchAbstractBottomSheetBehavior.f;
                    i2 = searchAbstractBottomSheetBehavior.e;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                View view2;
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.LIZ;
                int i2 = searchAbstractBottomSheetBehavior.j;
                if (i2 == 1 || searchAbstractBottomSheetBehavior.v) {
                    return false;
                }
                if ((i2 == 3 && searchAbstractBottomSheetBehavior.f12130t == i && (view2 = searchAbstractBottomSheetBehavior.q.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.p) == null || reference.get() != view) {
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
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.LIZ;
                int i4 = searchAbstractBottomSheetBehavior.e;
                if (searchAbstractBottomSheetBehavior.g) {
                    i3 = searchAbstractBottomSheetBehavior.o;
                } else {
                    i3 = searchAbstractBottomSheetBehavior.f;
                }
                return MathUtils.clamp(i, i4, i3);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r6, float r7, float r8) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior r4 = r5.LIZ
                    r1 = 0
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    r3 = 3
                    if (r0 >= 0) goto L33
                    boolean r0 = r4.i
                    if (r0 != 0) goto L30
                    int r0 = r6.getTop()
                    int r2 = r4.f
                    if (r0 <= r2) goto L30
                L14:
                    r3 = 4
                L15:
                    androidx.customview.widget.ViewDragHelper r1 = r4.k
                    if (r1 == 0) goto L75
                    int r0 = r6.getLeft()
                    boolean r0 = r1.settleCapturedViewAt(r0, r2)
                    if (r0 == 0) goto L75
                    r0 = 2
                    r4.setStateInternal(r0)
                    X.0hve r0 = new X.0hve
                    r0.<init>(r4, r6, r3)
                    androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
                    return
                L30:
                    int r2 = r4.e
                    goto L15
                L33:
                    boolean r0 = r4.i
                    if (r0 != 0) goto L41
                    int r0 = r6.getTop()
                    int r2 = r4.f
                    if (r0 >= r2) goto L41
                    r3 = 4
                    goto L15
                L41:
                    boolean r0 = r4.g
                    if (r0 == 0) goto L53
                    boolean r0 = r4.shouldHide(r6, r8)
                    if (r0 == 0) goto L53
                    int r2 = r4.w
                    if (r2 > 0) goto L51
                    int r2 = r4.o
                L51:
                    r3 = 5
                    goto L15
                L53:
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    if (r0 != 0) goto L72
                    int r2 = r6.getTop()
                    int r0 = r4.e
                    int r0 = r2 - r0
                    int r1 = java.lang.Math.abs(r0)
                    int r0 = r4.f
                    int r2 = r2 - r0
                    int r0 = java.lang.Math.abs(r2)
                    if (r1 >= r0) goto L6f
                    int r2 = r4.e
                    goto L15
                L6f:
                    int r2 = r4.f
                    goto L14
                L72:
                    int r2 = r4.f
                    goto L14
                L75:
                    r4.setStateInternal(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1227120hvf.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hwa
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SearchAbstractBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SearchAbstractBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SearchAbstractBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                if (Build.VERSION.SDK_INT <= 23) {
                    return new SearchAbstractBottomSheetBehavior.SavedState(parcel);
                }
                return new SearchAbstractBottomSheetBehavior.SavedState(parcel, classLoader);
            }
        };
        public final int a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }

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
            if (!this.c) {
                this.c = true;
            } else {
                return;
            }
        } else {
            if (!this.c && this.b == i) {
                return;
            }
            this.c = false;
            this.b = Math.max(0, i);
            this.f = this.o - i;
        }
        if (this.j == 4 && (weakReference = this.p) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        V v = this.p.get();
        if (v != null && !((ArrayList) this.r).isEmpty()) {
            for (int i2 = 0; i2 < ((ArrayList) this.r).size(); i2++) {
                ((AbstractC1201000hFX) ((ArrayList) this.r).get(i2)).LIZIZ(v, i);
            }
        }
    }

    public final void dispatchOnSlide(int i) {
        V v = this.p.get();
        if (v != null && !((ArrayList) this.r).isEmpty()) {
            int i2 = 0;
            if (i > this.f) {
                while (i2 < ((ArrayList) this.r).size()) {
                    AbstractC1201000hFX abstractC1201000hFX = (AbstractC1201000hFX) ((ArrayList) this.r).get(i2);
                    float f = this.f - i;
                    int i3 = this.w;
                    if (i3 <= 0) {
                        i3 = this.o;
                    }
                    abstractC1201000hFX.LIZ(v, f / (i3 - r2));
                    i2++;
                }
                return;
            }
            while (i2 < ((ArrayList) this.r).size()) {
                AbstractC1201000hFX abstractC1201000hFX2 = (AbstractC1201000hFX) ((ArrayList) this.r).get(i2);
                int i4 = this.f;
                abstractC1201000hFX2.LIZ(v, (i4 - i) / (i4 - this.e));
                i2++;
            }
        }
    }

    public final void setState(final int i) {
        if (i == this.j) {
            return;
        }
        WeakReference<V> weakReference = this.p;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.g && i == 5)) {
                this.j = i;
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
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.0hvg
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

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.j);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.i) {
            return true;
        }
        if (view.getTop() >= this.f && Math.abs(view.getTop() - this.f) / this.b > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hvf] */
    public SearchAbstractBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.h = true;
        this.i = true;
        this.j = 4;
        this.r = new ArrayList();
        this.w = -1;
        this.x = -1;
        this.y = true;
        this.z = new ViewDragHelper.Callback() { // from class: X.0hvf
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                int i2;
                int i22;
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.LIZ;
                if (searchAbstractBottomSheetBehavior.g) {
                    i2 = searchAbstractBottomSheetBehavior.o;
                    i22 = searchAbstractBottomSheetBehavior.e;
                } else {
                    i2 = searchAbstractBottomSheetBehavior.f;
                    i22 = searchAbstractBottomSheetBehavior.e;
                }
                return i2 - i22;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                View view2;
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.LIZ;
                int i22 = searchAbstractBottomSheetBehavior.j;
                if (i22 == 1 || searchAbstractBottomSheetBehavior.v) {
                    return false;
                }
                if ((i22 == 3 && searchAbstractBottomSheetBehavior.f12130t == i2 && (view2 = searchAbstractBottomSheetBehavior.q.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.p) == null || reference.get() != view) {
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
                SearchAbstractBottomSheetBehavior searchAbstractBottomSheetBehavior = this.LIZ;
                int i4 = searchAbstractBottomSheetBehavior.e;
                if (searchAbstractBottomSheetBehavior.g) {
                    i3 = searchAbstractBottomSheetBehavior.o;
                } else {
                    i3 = searchAbstractBottomSheetBehavior.f;
                }
                return MathUtils.clamp(i2, i4, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View v, float v2, float v3) {
                /*
                    this = this;
                    com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior r4 = r5.LIZ
                    r1 = 0
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    r3 = 3
                    if (r0 >= 0) goto L33
                    boolean r0 = r4.i
                    if (r0 != 0) goto L30
                    int r0 = r6.getTop()
                    int r2 = r4.f
                    if (r0 <= r2) goto L30
                L14:
                    r3 = 4
                L15:
                    androidx.customview.widget.ViewDragHelper r1 = r4.k
                    if (r1 == 0) goto L75
                    int r0 = r6.getLeft()
                    boolean r0 = r1.settleCapturedViewAt(r0, r2)
                    if (r0 == 0) goto L75
                    r0 = 2
                    r4.setStateInternal(r0)
                    X.0hve r0 = new X.0hve
                    r0.<init>(r4, r6, r3)
                    androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
                    return
                L30:
                    int r2 = r4.e
                    goto L15
                L33:
                    boolean r0 = r4.i
                    if (r0 != 0) goto L41
                    int r0 = r6.getTop()
                    int r2 = r4.f
                    if (r0 >= r2) goto L41
                    r3 = 4
                    goto L15
                L41:
                    boolean r0 = r4.g
                    if (r0 == 0) goto L53
                    boolean r0 = r4.shouldHide(r6, r8)
                    if (r0 == 0) goto L53
                    int r2 = r4.w
                    if (r2 > 0) goto L51
                    int r2 = r4.o
                L51:
                    r3 = 5
                    goto L15
                L53:
                    int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                    if (r0 != 0) goto L72
                    int r2 = r6.getTop()
                    int r0 = r4.e
                    int r0 = r2 - r0
                    int r1 = java.lang.Math.abs(r0)
                    int r0 = r4.f
                    int r2 = r2 - r0
                    int r0 = java.lang.Math.abs(r2)
                    if (r1 >= r0) goto L6f
                    int r2 = r4.e
                    goto L15
                L6f:
                    int r2 = r4.f
                    goto L14
                L72:
                    int r2 = r4.f
                    goto L14
                L75:
                    r4.setStateInternal(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1227120hvf.onViewReleased(android.view.View, float, float):void");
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
        typedArrayObtainStyledAttributes.recycle();
        this.a = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void startSettlingAnimation(View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.f;
        } else if (i == 3) {
            i2 = this.e;
        } else if (this.g && i == 5) {
            i2 = this.w;
            if (i2 <= 0) {
                i2 = this.o;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        C1199820hDd.LJIILIIL = System.currentTimeMillis();
        ViewDragHelper viewDragHelper = this.k;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC1227110hve(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        if (!this.y) {
            return;
        }
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.j = i;
        } else {
            this.j = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        ViewDragHelper viewDragHelper;
        if (!v.isShown()) {
            this.l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        View view2 = null;
        if (actionMasked == 0) {
            this.f12130t = -1;
            VelocityTracker velocityTracker = this.s;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.s = null;
            }
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.v = false;
                this.f12130t = -1;
                if (this.l) {
                    this.l = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            this.u = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.q;
            if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.u)) {
                this.f12130t = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.v = true;
            }
            if (this.f12130t == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.u)) {
                z = true;
            } else {
                z = false;
            }
            this.l = z;
        }
        if (!this.l && (viewDragHelper = this.k) != null && viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.q;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        }
        if (actionMasked != 2 || view2 == null || this.l || this.j == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.k == null || Math.abs(this.u - motionEvent.getY()) <= this.k.getTouchSlop()) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iMax;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            ViewCompat.setFitsSystemWindows(v, true);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.o = coordinatorLayout.getHeight();
        if (this.c) {
            if (this.d == 0) {
                this.d = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.d, this.o - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.b;
        }
        int iMax2 = this.x;
        if (iMax2 <= 0) {
            iMax2 = Math.max(0, this.o - v.getHeight());
        }
        this.e = iMax2;
        int iMax3 = this.x;
        if (iMax3 <= 0) {
            iMax3 = Math.max(this.o - iMax, iMax2);
        }
        this.f = iMax3;
        int i2 = this.j;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, this.e);
        } else if (this.g && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.o);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, iMax3);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.k == null) {
            this.k = ViewDragHelper.create(coordinatorLayout, this.z);
        }
        this.p = new WeakReference<>(v);
        this.q = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002c A[PHI: r2
      0x002c: PHI (r2v11 int) = (r2v0 int), (r2v3 int), (r2v9 int), (r2v13 int) binds: [B:51:0x00ab, B:50:0x00a8, B:32:0x005c, B:18:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.View r7) {
        /*
            r4 = this;
            int r1 = r6.getTop()
            int r0 = r4.e
            r3 = 3
            if (r1 != r0) goto Ld
            r4.setStateInternal(r3)
            return
        Ld:
            java.lang.ref.WeakReference<android.view.View> r0 = r4.q
            if (r0 != 0) goto L12
            return
        L12:
            java.lang.Object r0 = r0.get()
            if (r7 != r0) goto L4a
            boolean r0 = r4.n
            if (r0 == 0) goto L4a
            int r0 = r4.f12129m
            if (r0 <= 0) goto L52
            boolean r0 = r4.i
            if (r0 != 0) goto L4f
            int r0 = r6.getTop()
            int r2 = r4.f
            if (r0 <= r2) goto L4f
        L2c:
            r3 = 4
        L2d:
            androidx.customview.widget.ViewDragHelper r1 = r4.k
            if (r1 == 0) goto L4b
            int r0 = r6.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r6, r0, r2)
            if (r0 == 0) goto L4b
            r0 = 2
            r4.setStateInternal(r0)
            X.0hve r0 = new X.0hve
            r0.<init>(r4, r6, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
        L47:
            r0 = 0
            r4.n = r0
        L4a:
            return
        L4b:
            r4.setStateInternal(r3)
            goto L47
        L4f:
            int r2 = r4.e
            goto L2d
        L52:
            boolean r0 = r4.i
            if (r0 != 0) goto L5f
            int r0 = r6.getTop()
            int r2 = r4.f
            if (r0 >= r2) goto L5f
            goto L2c
        L5f:
            boolean r0 = r4.g
            if (r0 == 0) goto L8c
            android.view.VelocityTracker r0 = r4.s
            if (r0 != 0) goto L6d
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.s = r0
        L6d:
            android.view.VelocityTracker r2 = r4.s
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r4.a
            r2.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r4.s
            int r0 = r4.f12130t
            float r0 = r1.getYVelocity(r0)
            boolean r0 = r4.shouldHide(r6, r0)
            if (r0 == 0) goto L8c
            int r2 = r4.w
            if (r2 > 0) goto L8a
            int r2 = r4.o
        L8a:
            r3 = 5
            goto L2d
        L8c:
            int r0 = r4.f12129m
            if (r0 != 0) goto Lab
            int r2 = r6.getTop()
            int r0 = r4.e
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.f
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto La8
            int r2 = r4.e
            goto L2d
        La8:
            int r2 = r4.f
            goto L2c
        Lab:
            int r2 = r4.f
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.MotionEvent r9) {
        /*
            r6 = this;
            boolean r0 = r8.isShown()
            r5 = 0
            if (r0 != 0) goto L8
            return r5
        L8:
            int r3 = r9.getActionMasked()
            int r0 = r6.j
            r4 = 1
            if (r0 != r4) goto L14
            if (r3 != 0) goto L14
            return r4
        L14:
            int r0 = r9.getAction()
            r2 = 2
            if (r0 == r2) goto L22
            int r1 = r9.getAction()
            r0 = 6
            if (r1 != r0) goto L8e
        L22:
            androidx.customview.widget.ViewDragHelper r0 = r6.k
            int r0 = r0.getActivePointerId()
            int r1 = r9.findPointerIndex(r0)
            androidx.customview.widget.ViewDragHelper r0 = r6.k
            if (r0 == 0) goto L8e
            int r0 = r0.getViewDragState()
            if (r0 != r4) goto L8e
            if (r1 >= 0) goto L8e
        L38:
            androidx.customview.widget.ViewDragHelper r0 = r6.k
            if (r0 == 0) goto L41
            if (r5 == 0) goto L41
            r0.processTouchEvent(r9)
        L41:
            if (r3 != 0) goto L50
            r0 = -1
            r6.f12130t = r0
            android.view.VelocityTracker r0 = r6.s
            if (r0 == 0) goto L50
            r0.recycle()
            r0 = 0
            r6.s = r0
        L50:
            android.view.VelocityTracker r0 = r6.s
            if (r0 != 0) goto L5a
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.s = r0
        L5a:
            android.view.VelocityTracker r0 = r6.s
            r0.addMovement(r9)
            if (r3 != r2) goto L89
            boolean r0 = r6.l
            if (r0 != 0) goto L89
            int r0 = r6.u
            float r1 = (float) r0
            float r0 = r9.getY()
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            androidx.customview.widget.ViewDragHelper r0 = r6.k
            int r0 = r0.getTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L89
            androidx.customview.widget.ViewDragHelper r1 = r6.k
            int r0 = r9.getActionIndex()
            int r0 = r9.getPointerId(r0)
            r1.captureChildView(r8, r0)
        L89:
            boolean r0 = r6.l
            r0 = r0 ^ 1
            return r0
        L8e:
            r5 = 1
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractBottomSheetBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.f12129m = 0;
        this.n = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.q;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        if (this.j == 3 && !super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        WeakReference<View> weakReference = this.q;
        if (weakReference == null || view != weakReference.get()) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (i2 > 0) {
            int i4 = this.e;
            if (i3 < i4) {
                int i5 = top - i4;
                iArr[1] = i5;
                ViewCompat.offsetTopAndBottom(v, -i5);
                setStateInternal(3);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.f;
            if (i3 > i6 && !this.g) {
                int i7 = top - i6;
                iArr[1] = i7;
                ViewCompat.offsetTopAndBottom(v, -i7);
                setStateInternal(4);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.f12129m = i2;
        this.n = true;
    }
}
