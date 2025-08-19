package com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget;

import X.AbstractC1228950hyc;
import X.C1228290hxY;
import X.C1228910hyY;
import X.RunnableC1228920hyZ;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ViewPagerBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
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
    public boolean f8658m;
    public int n;
    public WeakReference<V> o;
    public WeakReference<View> p;
    public final List<AbstractC1228950hyc> q;
    public VelocityTracker r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8659t;
    public boolean u;
    public final C1228910hyY v;

    public final int getPeekHeight() {
        if (this.c) {
            return -1;
        }
        return this.b;
    }

    public final void reset() {
        this.s = -1;
        VelocityTracker velocityTracker = this.r;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.r = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hyY] */
    public ViewPagerBottomSheetBehavior() {
        this.i = 4;
        this.q = new ArrayList();
        this.v = new ViewDragHelper.Callback() { // from class: X.0hyY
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
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                if (viewPagerBottomSheetBehavior.g) {
                    i = viewPagerBottomSheetBehavior.n;
                    i2 = viewPagerBottomSheetBehavior.e;
                } else {
                    i = viewPagerBottomSheetBehavior.f;
                    i2 = viewPagerBottomSheetBehavior.e;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                View view2;
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i2 = viewPagerBottomSheetBehavior.i;
                if (i2 == 1 || viewPagerBottomSheetBehavior.u) {
                    return false;
                }
                if ((i2 == 3 && viewPagerBottomSheetBehavior.s == i && (view2 = viewPagerBottomSheetBehavior.p.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.o) == null || reference.get() != view) {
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
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i4 = viewPagerBottomSheetBehavior.e;
                if (viewPagerBottomSheetBehavior.g) {
                    i3 = viewPagerBottomSheetBehavior.n;
                } else {
                    i3 = viewPagerBottomSheetBehavior.f;
                }
                return MathUtils.clamp(i, i4, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i;
                int i2 = 3;
                if (f2 < 0.0f) {
                    i = this.LIZ.e;
                } else {
                    ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                    if (viewPagerBottomSheetBehavior.g && viewPagerBottomSheetBehavior.shouldHide(view, f2)) {
                        i = this.LIZ.n;
                        i2 = 5;
                    } else {
                        if (f2 == 0.0f) {
                            int top = view.getTop();
                            if (Math.abs(top - this.LIZ.e) < Math.abs(top - this.LIZ.f)) {
                                i = this.LIZ.e;
                            } else {
                                i = this.LIZ.f;
                            }
                        } else {
                            i = this.LIZ.f;
                        }
                        i2 = 4;
                    }
                }
                if (this.LIZ.j.settleCapturedViewAt(view.getLeft(), i)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC1228920hyZ(this.LIZ, view, i2));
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

    public void setHideable(boolean z) {
        this.g = z;
    }

    public final void LJFF(AbstractC1228950hyc abstractC1228950hyc) {
        if (abstractC1228950hyc != null && !this.q.contains(abstractC1228950hyc)) {
            this.q.add(abstractC1228950hyc);
        }
    }

    public static <V extends View> ViewPagerBottomSheetBehavior<V> from(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof ViewPagerBottomSheetBehavior) {
                return (ViewPagerBottomSheetBehavior) behavior;
            }
            throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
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

    public void setStateInternal(int i) {
        if (this.i == i) {
            return;
        }
        this.i = i;
        V v = this.o.get();
        if (v != null && !((ArrayList) this.q).isEmpty()) {
            for (int i2 = 0; i2 < ((ArrayList) this.q).size(); i2++) {
                ((AbstractC1228950hyc) ((ArrayList) this.q).get(i2)).LIZIZ(v, i);
            }
        }
    }

    public final void dispatchOnSlide(int i) {
        V v = this.o.get();
        if (v != null && !((ArrayList) this.q).isEmpty()) {
            int i2 = 0;
            if (i > this.f) {
                while (i2 < ((ArrayList) this.q).size()) {
                    AbstractC1228950hyc abstractC1228950hyc = (AbstractC1228950hyc) ((ArrayList) this.q).get(i2);
                    int i3 = this.f;
                    abstractC1228950hyc.LIZ(v, (i3 - i) / (this.n - i3));
                    i2++;
                }
                return;
            }
            while (i2 < ((ArrayList) this.q).size()) {
                AbstractC1228950hyc abstractC1228950hyc2 = (AbstractC1228950hyc) ((ArrayList) this.q).get(i2);
                int i4 = this.f;
                abstractC1228950hyc2.LIZ(v, (i4 - i) / (i4 - this.e));
                i2++;
            }
        }
    }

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
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.0hyb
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
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hya
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new ViewPagerBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new ViewPagerBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final ViewPagerBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new ViewPagerBottomSheetBehavior.SavedState(parcel, classLoader);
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

    public ViewDragHelper LJI(CoordinatorLayout coordinatorLayout, ViewDragHelper.Callback callback) {
        return ViewDragHelper.create(coordinatorLayout, callback);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.i);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.h) {
            return true;
        }
        if (view.getTop() >= this.f && Math.abs((view.getTop() + (f * 0.1f)) - this.f) / this.b > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hyY] */
    public ViewPagerBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.i = 4;
        this.q = new ArrayList();
        this.v = new ViewDragHelper.Callback() { // from class: X.0hyY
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
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                if (viewPagerBottomSheetBehavior.g) {
                    i2 = viewPagerBottomSheetBehavior.n;
                    i22 = viewPagerBottomSheetBehavior.e;
                } else {
                    i2 = viewPagerBottomSheetBehavior.f;
                    i22 = viewPagerBottomSheetBehavior.e;
                }
                return i2 - i22;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                View view2;
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i22 = viewPagerBottomSheetBehavior.i;
                if (i22 == 1 || viewPagerBottomSheetBehavior.u) {
                    return false;
                }
                if ((i22 == 3 && viewPagerBottomSheetBehavior.s == i2 && (view2 = viewPagerBottomSheetBehavior.p.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.o) == null || reference.get() != view) {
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
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i4 = viewPagerBottomSheetBehavior.e;
                if (viewPagerBottomSheetBehavior.g) {
                    i3 = viewPagerBottomSheetBehavior.n;
                } else {
                    i3 = viewPagerBottomSheetBehavior.f;
                }
                return MathUtils.clamp(i2, i4, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i2;
                int i22 = 3;
                if (f2 < 0.0f) {
                    i2 = this.LIZ.e;
                } else {
                    ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                    if (viewPagerBottomSheetBehavior.g && viewPagerBottomSheetBehavior.shouldHide(view, f2)) {
                        i2 = this.LIZ.n;
                        i22 = 5;
                    } else {
                        if (f2 == 0.0f) {
                            int top = view.getTop();
                            if (Math.abs(top - this.LIZ.e) < Math.abs(top - this.LIZ.f)) {
                                i2 = this.LIZ.e;
                            } else {
                                i2 = this.LIZ.f;
                            }
                        } else {
                            i2 = this.LIZ.f;
                        }
                        i22 = 4;
                    }
                }
                if (this.LIZ.j.settleCapturedViewAt(view.getLeft(), i2)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC1228920hyZ(this.LIZ, view, i22));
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
        setHideable(typedArrayObtainStyledAttributes.getBoolean(0, false));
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
            ViewCompat.postOnAnimation(view, new RunnableC1228920hyZ(this, view, i));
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
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        if (!v.isShown()) {
            this.k = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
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
            this.f8659t = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.p;
            if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.f8659t)) {
                this.s = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.u = true;
            }
            if (this.s == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.f8659t)) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
        }
        if (!this.k && this.j.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        View view2 = this.p.get();
        if (actionMasked != 2 || view2 == null || this.k || this.i == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || Math.abs(this.f8659t - motionEvent.getY()) <= this.j.getTouchSlop()) {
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
            this.j = LJI(coordinatorLayout, this.v);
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
            boolean r0 = r4.f8658m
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
            X.0hyZ r0 = new X.0hyZ
            r0.<init>(r4, r6, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
        L39:
            r0 = 0
            r4.f8658m = r0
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.MotionEvent r9) {
        /*
            r6 = this;
            boolean r0 = r8.isShown()
            r5 = 0
            if (r0 != 0) goto L8
            return r5
        L8:
            int r3 = r9.getActionMasked()
            int r0 = r6.i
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
            if (r1 != r0) goto L84
        L22:
            androidx.customview.widget.ViewDragHelper r0 = r6.j
            int r0 = r0.getActivePointerId()
            int r1 = r9.findPointerIndex(r0)
            androidx.customview.widget.ViewDragHelper r0 = r6.j
            if (r0 == 0) goto L84
            int r0 = r0.getViewDragState()
            if (r0 != r4) goto L84
            if (r1 >= 0) goto L84
        L38:
            androidx.customview.widget.ViewDragHelper r0 = r6.j
            if (r0 == 0) goto L41
            if (r5 == 0) goto L41
            r0.processTouchEvent(r9)
        L41:
            if (r3 != 0) goto L46
            r6.reset()
        L46:
            android.view.VelocityTracker r0 = r6.r
            if (r0 != 0) goto L50
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.r = r0
        L50:
            android.view.VelocityTracker r0 = r6.r
            r0.addMovement(r9)
            if (r3 != r2) goto L7f
            boolean r0 = r6.k
            if (r0 != 0) goto L7f
            int r0 = r6.f8659t
            float r1 = (float) r0
            float r0 = r9.getY()
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            androidx.customview.widget.ViewDragHelper r0 = r6.j
            int r0 = r0.getTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7f
            androidx.customview.widget.ViewDragHelper r1 = r6.j
            int r0 = r9.getActionIndex()
            int r0 = r9.getPointerId(r0)
            r1.captureChildView(r8, r0)
        L7f:
            boolean r0 = r6.k
            r0 = r0 ^ 1
            return r0
        L84:
            r5 = 1
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.l = 0;
        this.f8658m = false;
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
        this.f8658m = true;
    }
}
