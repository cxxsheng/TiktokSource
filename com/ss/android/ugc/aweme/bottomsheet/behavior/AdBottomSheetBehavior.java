package com.ss.android.ugc.aweme.bottomsheet.behavior;

import X.AbstractC2281471EBq;
import X.C1ED0;
import X.C2281421EBl;
import X.InterfaceC2281461EBp;
import X.RunnableC2281431EBm;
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
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bottomsheet.behavior.AdBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class AdBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements C1ED0 {
    public final C2281421EBl A;
    public final float a;
    public int b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public ViewDragHelper j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8765m;
    public int n;
    public WeakReference<V> o;
    public WeakReference<View> p;
    public AbstractC2281471EBq q;
    public VelocityTracker r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8766t;
    public boolean u;
    public InterfaceC2281461EBp v;
    public final boolean w;
    public boolean x;
    public boolean y;
    public float z;

    @Override // X.C1ED0
    public final boolean LIZJ() {
        return this.x;
    }

    @Override // X.C1ED0
    public final int getState() {
        return this.i;
    }

    @Override // X.C1ED0
    public final boolean isHideable() {
        return this.g;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1EBl] */
    public AdBottomSheetBehavior() {
        this.i = 4;
        this.w = true;
        this.z = 1.0f;
        this.A = new ViewDragHelper.Callback() { // from class: X.1EBl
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
                AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                if (adBottomSheetBehavior.g) {
                    i = adBottomSheetBehavior.n;
                    i2 = adBottomSheetBehavior.e;
                } else {
                    i = adBottomSheetBehavior.f;
                    i2 = adBottomSheetBehavior.e;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                View view2;
                AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                int i2 = adBottomSheetBehavior.i;
                if (i2 == 1 || adBottomSheetBehavior.u) {
                    return false;
                }
                if ((i2 == 3 && adBottomSheetBehavior.s == i && (view2 = adBottomSheetBehavior.p.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.o) == null || reference.get() != view) {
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
                double d;
                AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                if (adBottomSheetBehavior.g) {
                    d = adBottomSheetBehavior.n;
                } else {
                    d = adBottomSheetBehavior.f * adBottomSheetBehavior.z;
                }
                return MathUtils.clamp(i, adBottomSheetBehavior.e, (int) d);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i;
                int i2 = 3;
                if (f2 < 0.0f) {
                    i = this.LIZ.e;
                } else {
                    AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                    if (adBottomSheetBehavior.g && adBottomSheetBehavior.shouldHide(view, f2)) {
                        i = this.LIZ.n;
                        i2 = 5;
                    } else if (f2 == 0.0f) {
                        int top = view.getTop();
                        if (Math.abs(top - this.LIZ.e) >= Math.abs(top - this.LIZ.f)) {
                            AdBottomSheetBehavior adBottomSheetBehavior2 = this.LIZ;
                            if (!adBottomSheetBehavior2.h) {
                                i = adBottomSheetBehavior2.f;
                                i2 = 4;
                            }
                        }
                        i = this.LIZ.e;
                    } else {
                        AdBottomSheetBehavior adBottomSheetBehavior3 = this.LIZ;
                        if (!adBottomSheetBehavior3.h) {
                            int i3 = adBottomSheetBehavior3.f;
                            if (!adBottomSheetBehavior3.w || i3 == 0 || Math.abs(view.getTop() + (f2 * 0.2f)) / i3 > 0.5f) {
                                i = this.LIZ.f;
                                i2 = 4;
                            }
                        }
                        i = this.LIZ.e;
                    }
                }
                if (this.LIZ.j.settleCapturedViewAt(view.getLeft(), i)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC2281431EBm(this.LIZ, view, i2));
                } else {
                    this.LIZ.setStateInternal(i2);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    @Override // X.C1ED0
    public final void LIZ(AbstractC2281471EBq abstractC2281471EBq) {
        this.q = abstractC2281471EBq;
    }

    @Override // X.C1ED0
    public final void LIZLLL(boolean z) {
        this.y = z;
    }

    @Override // X.C1ED0
    public final void LJ(InterfaceC2281461EBp interfaceC2281461EBp) {
        this.v = interfaceC2281461EBp;
    }

    @Override // X.C1ED0
    public final void LLJLLIL(boolean z) {
        this.x = z;
    }

    @Override // X.C1ED0
    public final void setHideable(boolean z) {
        this.g = z;
    }

    @Override // X.C1ED0
    public final void setSkipCollapsed(boolean z) {
        this.h = z;
    }

    @Override // X.C1ED0
    public final void LIZIZ(float f) {
        if (f >= 1.0f) {
            this.z = f;
        }
    }

    public final void setStateInternal(int i) {
        AbstractC2281471EBq abstractC2281471EBq;
        if (this.i == i) {
            return;
        }
        this.i = i;
        V v = this.o.get();
        if (v != null && (abstractC2281471EBq = this.q) != null) {
            abstractC2281471EBq.LIZIZ(v, i);
        }
    }

    public final void dispatchOnSlide(int i) {
        AbstractC2281471EBq abstractC2281471EBq;
        V v = this.o.get();
        if (v != null && (abstractC2281471EBq = this.q) != null) {
            if (i > this.f) {
                abstractC2281471EBq.LIZ(v, (r2 - i) / (this.n - r2));
            } else {
                abstractC2281471EBq.LIZ(v, (r2 - i) / (r2 - this.e));
            }
            InterfaceC2281461EBp interfaceC2281461EBp = this.v;
            if (interfaceC2281461EBp != null) {
                interfaceC2281461EBp.LIZ(i / this.n, v);
            }
        }
    }

    public final View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingChild = findScrollingChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.C1ED0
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
            this.f = this.n - i;
        }
        if (this.i == 4 && (weakReference = this.o) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    @Override // X.C1ED0
    public final void setState(final int i) {
        if (i == this.i) {
            return;
        }
        WeakReference<V> weakReference = this.o;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.g && i == 5)) {
                this.i = i;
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
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBo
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

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EBn
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new AdBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new AdBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final AdBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new AdBottomSheetBehavior.SavedState(parcel, classLoader);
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
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.i);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.h) {
            if ((view.getTop() + (f * 0.2f)) / this.n > 0.5f) {
                return true;
            }
            return false;
        }
        if (view.getTop() >= this.f && Math.abs((view.getTop() + (f * 0.2f)) - this.f) / this.b > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EBl] */
    public AdBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.i = 4;
        this.w = true;
        this.z = 1.0f;
        this.A = new ViewDragHelper.Callback() { // from class: X.1EBl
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
                AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                if (adBottomSheetBehavior.g) {
                    i2 = adBottomSheetBehavior.n;
                    i22 = adBottomSheetBehavior.e;
                } else {
                    i2 = adBottomSheetBehavior.f;
                    i22 = adBottomSheetBehavior.e;
                }
                return i2 - i22;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                View view2;
                AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                int i22 = adBottomSheetBehavior.i;
                if (i22 == 1 || adBottomSheetBehavior.u) {
                    return false;
                }
                if ((i22 == 3 && adBottomSheetBehavior.s == i2 && (view2 = adBottomSheetBehavior.p.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.o) == null || reference.get() != view) {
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
                double d;
                AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                if (adBottomSheetBehavior.g) {
                    d = adBottomSheetBehavior.n;
                } else {
                    d = adBottomSheetBehavior.f * adBottomSheetBehavior.z;
                }
                return MathUtils.clamp(i2, adBottomSheetBehavior.e, (int) d);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i2;
                int i22 = 3;
                if (f2 < 0.0f) {
                    i2 = this.LIZ.e;
                } else {
                    AdBottomSheetBehavior adBottomSheetBehavior = this.LIZ;
                    if (adBottomSheetBehavior.g && adBottomSheetBehavior.shouldHide(view, f2)) {
                        i2 = this.LIZ.n;
                        i22 = 5;
                    } else if (f2 == 0.0f) {
                        int top = view.getTop();
                        if (Math.abs(top - this.LIZ.e) >= Math.abs(top - this.LIZ.f)) {
                            AdBottomSheetBehavior adBottomSheetBehavior2 = this.LIZ;
                            if (!adBottomSheetBehavior2.h) {
                                i2 = adBottomSheetBehavior2.f;
                                i22 = 4;
                            }
                        }
                        i2 = this.LIZ.e;
                    } else {
                        AdBottomSheetBehavior adBottomSheetBehavior3 = this.LIZ;
                        if (!adBottomSheetBehavior3.h) {
                            int i3 = adBottomSheetBehavior3.f;
                            if (!adBottomSheetBehavior3.w || i3 == 0 || Math.abs(view.getTop() + (f2 * 0.2f)) / i3 > 0.5f) {
                                i2 = this.LIZ.f;
                                i22 = 4;
                            }
                        }
                        i2 = this.LIZ.e;
                    }
                }
                if (this.LIZ.j.settleCapturedViewAt(view.getLeft(), i2)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC2281431EBm(this.LIZ, view, i22));
                } else {
                    this.LIZ.setStateInternal(i22);
                }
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
        this.g = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.h = typedArrayObtainStyledAttributes.getBoolean(2, false);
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
            i2 = this.n;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (this.j.smoothSlideViewTo(view, view.getLeft(), i2)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC2281431EBm(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.i = i;
        } else {
            this.i = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.i == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.j;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.s = -1;
            VelocityTracker velocityTracker = this.r;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.r = null;
            }
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (actionMasked == 2 && !this.k && Math.abs(this.f8766t - motionEvent.getY()) > this.j.getTouchSlop()) {
            this.j.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        if (!v.isShown()) {
            this.k = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.s = -1;
            VelocityTracker velocityTracker = this.r;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.r = null;
            }
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        this.r.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.u = false;
                this.s = -1;
                if (this.k) {
                    this.k = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            this.f8766t = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.p;
            if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.f8766t)) {
                this.s = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.u = true;
            }
            if (this.s == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.f8766t)) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
        }
        if (!this.k && this.j.shouldInterceptTouchEvent(motionEvent) && (this.x || this.y)) {
            return true;
        }
        View view2 = this.p.get();
        if (actionMasked != 2 || view2 == null || this.k || this.i == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || Math.abs(this.f8766t - motionEvent.getY()) <= this.j.getTouchSlop()) {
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
        this.n = coordinatorLayout.getHeight();
        if (this.c) {
            if (this.d == 0) {
                this.d = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.d, this.n - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.b;
        }
        int iMax2 = Math.max(0, this.n - v.getHeight());
        this.e = iMax2;
        int iMax3 = Math.max(this.n - iMax, iMax2);
        this.f = iMax3;
        int i2 = this.i;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, this.e);
        } else if (this.g && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.n);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, iMax3);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.j == null) {
            this.j = ViewDragHelper.create(coordinatorLayout, this.A);
        }
        this.o = new WeakReference<>(v);
        this.p = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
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
            java.lang.ref.WeakReference<android.view.View> r0 = r4.p
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.get()
            if (r7 != r0) goto L3c
            boolean r0 = r4.f8765m
            if (r0 == 0) goto L3c
            int r0 = r4.l
            if (r0 <= 0) goto L41
            int r2 = r4.e
        L21:
            androidx.customview.widget.ViewDragHelper r1 = r4.j
            int r0 = r6.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r6, r0, r2)
            if (r0 == 0) goto L3d
            r0 = 2
            r4.setStateInternal(r0)
            X.1EBm r0 = new X.1EBm
            r0.<init>(r4, r6, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
        L39:
            r0 = 0
            r4.f8765m = r0
        L3c:
            return
        L3d:
            r4.setStateInternal(r3)
            goto L39
        L41:
            boolean r0 = r4.g
            if (r0 == 0) goto L60
            android.view.VelocityTracker r2 = r4.r
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r4.a
            r2.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r4.r
            int r0 = r4.s
            float r0 = r1.getYVelocity(r0)
            boolean r0 = r4.shouldHide(r6, r0)
            if (r0 == 0) goto L60
            int r2 = r4.n
            r3 = 5
            goto L21
        L60:
            int r0 = r4.l
            if (r0 != 0) goto L7c
            int r2 = r6.getTop()
            int r0 = r4.e
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.f
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto L7f
            int r2 = r4.e
            goto L21
        L7c:
            int r2 = r4.f
            goto L81
        L7f:
            int r2 = r4.f
        L81:
            r3 = 4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bottomsheet.behavior.AdBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.l = 0;
        this.f8765m = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.p.get()) {
            if (this.i != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        if (view != this.p.get()) {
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
        this.l = i2;
        this.f8765m = true;
    }
}
