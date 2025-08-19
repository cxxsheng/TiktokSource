package com.ss.android.ugc.aweme.search.vision.result.panel.behavior;

import X.AbstractC1199580hDF;
import X.C1199820hDd;
import X.C1227040hvX;
import X.C1228290hxY;
import X.RunnableC1227020hvV;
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
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.vision.result.panel.behavior.VSearchBehaviorAdaptM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class SearchBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public boolean A;
    public boolean B;
    public boolean C;
    public final C1227040hvX D;
    public final float a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public ViewDragHelper l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12175m;
    public int n;
    public boolean o;
    public int p;
    public WeakReference<V> q;
    public WeakReference<View> r;
    public final List<AbstractC1199580hDF> s;

    /* renamed from: t, reason: collision with root package name */
    public VelocityTracker f12176t;
    public int u;
    public int v;
    public boolean w;
    public int x;
    public int y;
    public boolean z;

    public boolean LJIIJJI(View view) {
        return true;
    }

    public final int LJIIIIZZ() {
        int i = this.x;
        if (i > 0) {
            return i;
        }
        return this.p;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hvX] */
    public SearchBottomSheetBehavior() {
        this.i = true;
        this.j = true;
        this.k = 4;
        this.s = new ArrayList();
        this.x = -1;
        this.y = -1;
        this.z = false;
        this.A = true;
        this.B = false;
        this.C = false;
        this.D = new ViewDragHelper.Callback() { // from class: X.0hvX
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
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.LIZ;
                if (searchBottomSheetBehavior.h) {
                    i = searchBottomSheetBehavior.p;
                    i2 = searchBottomSheetBehavior.f;
                } else {
                    i = searchBottomSheetBehavior.g;
                    i2 = searchBottomSheetBehavior.f;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                View view2;
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.LIZ;
                int i2 = searchBottomSheetBehavior.k;
                if (i2 == 1 || searchBottomSheetBehavior.w) {
                    return false;
                }
                if ((i2 == 3 && searchBottomSheetBehavior.u == i && (view2 = searchBottomSheetBehavior.r.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.q) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                this.LIZ.LJIIJ(f, f2, view);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i, int i2) {
                int i3;
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.LIZ;
                int i4 = searchBottomSheetBehavior.f;
                if (searchBottomSheetBehavior.h) {
                    i3 = searchBottomSheetBehavior.p;
                } else {
                    i3 = searchBottomSheetBehavior.g;
                }
                return MathUtils.clamp(i, i4, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public final void LJFF(AbstractC1199580hDF abstractC1199580hDF) {
        if (abstractC1199580hDF != null && !this.s.contains(abstractC1199580hDF)) {
            this.s.add(abstractC1199580hDF);
        }
    }

    public int LJIIIZ(int i) {
        int i2 = this.y;
        if (i2 > 0) {
            return i2;
        }
        return Math.max(this.p - i, this.f);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hwZ
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SearchBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SearchBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SearchBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                if (Build.VERSION.SDK_INT <= 23 && ((Boolean) VSearchBehaviorAdaptM.LIZ.getValue()).booleanValue()) {
                    return new SearchBottomSheetBehavior.SavedState(parcel);
                }
                return new SearchBottomSheetBehavior.SavedState(parcel, classLoader);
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

    public static <V extends View> SearchBottomSheetBehavior<V> LJII(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof SearchBottomSheetBehavior) {
                return (SearchBottomSheetBehavior) behavior;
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
            if (!this.d) {
                this.d = true;
            } else {
                return;
            }
        } else {
            if (!this.d && this.b == i) {
                return;
            }
            this.d = false;
            this.b = Math.max(0, i);
            this.g = this.p - i;
        }
        if (this.k == 4 && (weakReference = this.q) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        V v = this.q.get();
        if (v != null && !((ArrayList) this.s).isEmpty()) {
            for (int i2 = 0; i2 < ((ArrayList) this.s).size(); i2++) {
                ((AbstractC1199580hDF) ((ArrayList) this.s).get(i2)).LIZIZ(v, i);
            }
        }
    }

    public final void dispatchOnSlide(int i) {
        V v = this.q.get();
        if (v != null && !((ArrayList) this.s).isEmpty()) {
            int i2 = 0;
            if (i > this.g) {
                while (i2 < ((ArrayList) this.s).size()) {
                    ((AbstractC1199580hDF) ((ArrayList) this.s).get(i2)).LIZ(v, (this.g - i) / (LJIIIIZZ() - this.g));
                    i2++;
                }
            } else {
                while (i2 < ((ArrayList) this.s).size()) {
                    AbstractC1199580hDF abstractC1199580hDF = (AbstractC1199580hDF) ((ArrayList) this.s).get(i2);
                    int i3 = this.g;
                    abstractC1199580hDF.LIZ(v, (i3 - i) / (i3 - this.f));
                    i2++;
                }
            }
        }
    }

    public final void setState(final int i) {
        if (this.B || i == this.k) {
            return;
        }
        WeakReference<V> weakReference = this.q;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.h && i == 5)) {
                this.k = i;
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
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.0hvY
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

    public ViewDragHelper LJI(CoordinatorLayout coordinatorLayout, ViewDragHelper.Callback callback) {
        return ViewDragHelper.create(coordinatorLayout, callback);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.k);
    }

    public boolean shouldHide(View view, float f) {
        if (this.j) {
            return true;
        }
        if (view.getTop() >= this.g && Math.abs((view.getTop() + (f * 0.1f)) - this.g) / this.b > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hvX] */
    public SearchBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.i = true;
        this.j = true;
        this.k = 4;
        this.s = new ArrayList();
        this.x = -1;
        this.y = -1;
        this.z = false;
        this.A = true;
        this.B = false;
        this.C = false;
        this.D = new ViewDragHelper.Callback() { // from class: X.0hvX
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
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.LIZ;
                if (searchBottomSheetBehavior.h) {
                    i2 = searchBottomSheetBehavior.p;
                    i22 = searchBottomSheetBehavior.f;
                } else {
                    i2 = searchBottomSheetBehavior.g;
                    i22 = searchBottomSheetBehavior.f;
                }
                return i2 - i22;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                View view2;
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.LIZ;
                int i22 = searchBottomSheetBehavior.k;
                if (i22 == 1 || searchBottomSheetBehavior.w) {
                    return false;
                }
                if ((i22 == 3 && searchBottomSheetBehavior.u == i2 && (view2 = searchBottomSheetBehavior.r.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.q) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i2, int i22) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                this.LIZ.LJIIJ(f, f2, view);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i2, int i22) {
                int i3;
                SearchBottomSheetBehavior searchBottomSheetBehavior = this.LIZ;
                int i4 = searchBottomSheetBehavior.f;
                if (searchBottomSheetBehavior.h) {
                    i3 = searchBottomSheetBehavior.p;
                } else {
                    i3 = searchBottomSheetBehavior.g;
                }
                return MathUtils.clamp(i2, i4, i3);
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
        int iLJIIIIZZ;
        if (this.B) {
            return;
        }
        if (i == 4) {
            iLJIIIIZZ = this.g;
        } else if (i == 3) {
            iLJIIIIZZ = this.f;
        } else if (this.h && i == 5) {
            iLJIIIIZZ = LJIIIIZZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        C1199820hDd.LJIILIIL = System.currentTimeMillis();
        ViewDragHelper viewDragHelper = this.l;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, view.getLeft(), iLJIIIIZZ)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC1227020hvV(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        if (!this.A) {
            return;
        }
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.k = i;
        } else {
            this.k = 4;
        }
    }

    public void LJIIJ(float f, float f2, View view) {
        int iLJIIIIZZ;
        int i = 3;
        if (f2 < 0.0f) {
            iLJIIIIZZ = this.f;
        } else if (this.h && shouldHide(view, f2)) {
            iLJIIIIZZ = LJIIIIZZ();
            i = 5;
        } else {
            if (f2 == 0.0f) {
                int top = view.getTop();
                if (Math.abs(top - this.f) < Math.abs(top - this.g)) {
                    iLJIIIIZZ = this.f;
                } else {
                    iLJIIIIZZ = this.g;
                }
            } else {
                iLJIIIIZZ = this.g;
            }
            i = 4;
        }
        ViewDragHelper viewDragHelper = this.l;
        if (viewDragHelper != null && viewDragHelper.settleCapturedViewAt(view.getLeft(), iLJIIIIZZ)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC1227020hvV(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        ViewDragHelper viewDragHelper;
        if (this.B) {
            return super.onInterceptTouchEvent(coordinatorLayout, v, motionEvent);
        }
        if (this.C) {
            return false;
        }
        if (!v.isShown()) {
            this.f12175m = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        View view2 = null;
        if (actionMasked == 0) {
            this.u = -1;
            VelocityTracker velocityTracker = this.f12176t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f12176t = null;
            }
        }
        if (this.f12176t == null) {
            this.f12176t = VelocityTracker.obtain();
        }
        this.f12176t.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.w = false;
                this.u = -1;
                if (this.f12175m) {
                    this.f12175m = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            this.v = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.r;
            if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.v)) {
                this.u = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.w = true;
            }
            if (this.u == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.v)) {
                z = true;
            } else {
                z = false;
            }
            this.f12175m = z;
        }
        if (!this.f12175m && (viewDragHelper = this.l) != null && viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.r;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        }
        if (actionMasked != 2 || view2 == null || this.f12175m || this.k == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.l == null || Math.abs(this.v - motionEvent.getY()) <= this.l.getTouchSlop()) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iMax;
        int iLJIIIIZZ;
        if (this.B) {
            return false;
        }
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            ViewCompat.setFitsSystemWindows(v, true);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.p = coordinatorLayout.getHeight();
        if (this.d) {
            if (this.e == 0) {
                this.e = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.e, this.p - ((coordinatorLayout.getWidth() * 9) / 16));
            this.c = iMax;
        } else {
            iMax = this.b;
        }
        int iMax2 = this.y;
        if (iMax2 <= 0) {
            iMax2 = Math.max(0, this.p - v.getHeight());
        }
        this.f = iMax2;
        int iLJIIIZ = LJIIIZ(iMax);
        this.g = iLJIIIZ;
        int i2 = this.k;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, this.f);
        } else if (this.h && i2 == 5) {
            if (this.z) {
                iLJIIIIZZ = LJIIIIZZ();
            } else {
                iLJIIIIZZ = this.p;
            }
            ViewCompat.offsetTopAndBottom(v, iLJIIIIZZ);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, iLJIIIZ);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.l == null) {
            this.l = LJI(coordinatorLayout, this.D);
        }
        this.q = new WeakReference<>(v);
        this.r = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.View r7) {
        /*
            r4 = this;
            boolean r0 = r4.B
            if (r0 == 0) goto L5
            return
        L5:
            boolean r0 = r4.C
            if (r0 == 0) goto La
            return
        La:
            int r1 = r6.getTop()
            int r0 = r4.f
            r3 = 3
            if (r1 != r0) goto L17
            r4.setStateInternal(r3)
            return
        L17:
            java.lang.ref.WeakReference<android.view.View> r0 = r4.r
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r0.get()
            if (r7 != r0) goto L4e
            boolean r0 = r4.o
            if (r0 == 0) goto L4e
            int r0 = r4.n
            if (r0 <= 0) goto L53
            boolean r0 = r4.LJIIJJI(r6)
            if (r0 == 0) goto L53
            int r2 = r4.f
        L31:
            androidx.customview.widget.ViewDragHelper r1 = r4.l
            if (r1 == 0) goto L4f
            int r0 = r6.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r6, r0, r2)
            if (r0 == 0) goto L4f
            r0 = 2
            r4.setStateInternal(r0)
            X.0hvV r0 = new X.0hvV
            r0.<init>(r4, r6, r3)
            androidx.core.view.ViewCompat.postOnAnimation(r6, r0)
        L4b:
            r0 = 0
            r4.o = r0
        L4e:
            return
        L4f:
            r4.setStateInternal(r3)
            goto L4b
        L53:
            boolean r0 = r4.h
            if (r0 == 0) goto L7e
            android.view.VelocityTracker r0 = r4.f12176t
            if (r0 != 0) goto L61
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.f12176t = r0
        L61:
            android.view.VelocityTracker r2 = r4.f12176t
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r4.a
            r2.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r4.f12176t
            int r0 = r4.u
            float r0 = r1.getYVelocity(r0)
            boolean r0 = r4.shouldHide(r6, r0)
            if (r0 == 0) goto L7e
            int r2 = r4.LJIIIIZZ()
            r3 = 5
            goto L31
        L7e:
            int r0 = r4.n
            if (r0 != 0) goto L9a
            int r2 = r6.getTop()
            int r0 = r4.f
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.g
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto L9d
            int r2 = r4.f
            goto L31
        L9a:
            int r2 = r4.g
            goto L9f
        L9d:
            int r2 = r4.g
        L9f:
            r3 = 4
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.MotionEvent r9) {
        /*
            r6 = this;
            boolean r0 = r6.B
            if (r0 == 0) goto L9
            boolean r0 = super.onTouchEvent(r7, r8, r9)
            return r0
        L9:
            boolean r0 = r6.C
            r5 = 0
            if (r0 == 0) goto Lf
            return r5
        Lf:
            boolean r0 = r8.isShown()
            if (r0 != 0) goto L16
            return r5
        L16:
            int r3 = r9.getActionMasked()
            int r0 = r6.k
            r4 = 1
            if (r0 != r4) goto L22
            if (r3 != 0) goto L22
            return r4
        L22:
            int r0 = r9.getAction()
            r2 = 2
            if (r0 == r2) goto L30
            int r1 = r9.getAction()
            r0 = 6
            if (r1 != r0) goto L9c
        L30:
            androidx.customview.widget.ViewDragHelper r0 = r6.l
            int r0 = r0.getActivePointerId()
            int r1 = r9.findPointerIndex(r0)
            androidx.customview.widget.ViewDragHelper r0 = r6.l
            if (r0 == 0) goto L9c
            int r0 = r0.getViewDragState()
            if (r0 != r4) goto L9c
            if (r1 >= 0) goto L9c
        L46:
            androidx.customview.widget.ViewDragHelper r0 = r6.l
            if (r0 == 0) goto L4f
            if (r5 == 0) goto L4f
            r0.processTouchEvent(r9)
        L4f:
            if (r3 != 0) goto L5e
            r0 = -1
            r6.u = r0
            android.view.VelocityTracker r0 = r6.f12176t
            if (r0 == 0) goto L5e
            r0.recycle()
            r0 = 0
            r6.f12176t = r0
        L5e:
            android.view.VelocityTracker r0 = r6.f12176t
            if (r0 != 0) goto L68
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.f12176t = r0
        L68:
            android.view.VelocityTracker r0 = r6.f12176t
            r0.addMovement(r9)
            if (r3 != r2) goto L97
            boolean r0 = r6.f12175m
            if (r0 != 0) goto L97
            int r0 = r6.v
            float r1 = (float) r0
            float r0 = r9.getY()
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            androidx.customview.widget.ViewDragHelper r0 = r6.l
            int r0 = r0.getTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L97
            androidx.customview.widget.ViewDragHelper r1 = r6.l
            int r0 = r9.getActionIndex()
            int r0 = r9.getPointerId(r0)
            r1.captureChildView(r8, r0)
        L97:
            boolean r0 = r6.f12175m
            r0 = r0 ^ 1
            return r0
        L9c:
            r5 = 1
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.panel.behavior.SearchBottomSheetBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.r.get()) {
            if (this.k != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        if (this.C) {
            return false;
        }
        if (this.B) {
            return super.onStartNestedScroll(coordinatorLayout, v, view, view2, i);
        }
        this.n = 0;
        this.o = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        if (this.B || this.C || view != this.r.get()) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (i2 > 0) {
            int i4 = this.f;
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
            int i6 = this.g;
            if (i3 > i6 && !this.h) {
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
        this.n = i2;
        this.o = true;
    }
}
