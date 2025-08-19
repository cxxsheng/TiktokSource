package com.ss.android.ugc.tools.view.widget;

import X.AbstractC2260801DUd;
import X.C0OC0;
import X.C2281521EBv;
import X.RunnableC2281491EBs;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ViewPagerBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public double clampFraction;
    public float hideThreshold;
    public int mActivePointerId;
    public AbstractC2260801DUd mCallback;
    public boolean mCustomScrollingChild;
    public final ViewDragHelper.Callback mDragCallback;
    public boolean mHideable;
    public boolean mIgnoreEvents;
    public int mInitialY;
    public int mLastNestedScrollDy;
    public int mMaxOffset;
    public float mMaximumVelocity;
    public int mMinOffset;
    public boolean mNestedScrolled;
    public WeakReference<View> mNestedScrollingChildRef;
    public int mParentHeight;
    public int mPeekHeight;
    public boolean mPeekHeightAuto;
    public int mPeekHeightMin;
    public boolean mSkipCollapsed;
    public int mState;
    public boolean mTouchingScrollingChild;
    public VelocityTracker mVelocityTracker;
    public ViewDragHelper mViewDragHelper;
    public WeakReference<V> mViewRef;

    public int getPeekHeightMin() {
        return this.mPeekHeightMin;
    }

    public boolean getSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    public final int getState() {
        return this.mState;
    }

    public boolean isHideable() {
        return this.mHideable;
    }

    private void reset() {
        this.mActivePointerId = -1;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public final int getPeekHeight() {
        if (this.mPeekHeightAuto) {
            return -1;
        }
        return this.mPeekHeight;
    }

    public ViewPagerBottomSheetBehavior() {
        this.hideThreshold = 0.5f;
        this.mState = 4;
        this.clampFraction = 1.0d;
        this.mDragCallback = new ViewDragHelper.Callback() { // from class: X.1EBr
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
                if (viewPagerBottomSheetBehavior.mHideable) {
                    i = viewPagerBottomSheetBehavior.mParentHeight;
                    i2 = viewPagerBottomSheetBehavior.mMinOffset;
                } else {
                    i = viewPagerBottomSheetBehavior.mMaxOffset;
                    i2 = viewPagerBottomSheetBehavior.mMinOffset;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i2 = viewPagerBottomSheetBehavior.mState;
                if (i2 == 1 || viewPagerBottomSheetBehavior.mTouchingScrollingChild) {
                    return false;
                }
                if ((i2 == 3 && viewPagerBottomSheetBehavior.mActivePointerId == i && (weakReference = viewPagerBottomSheetBehavior.mNestedScrollingChildRef) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.mViewRef) == null || reference.get() != view) {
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
                int i4 = i - ((int) (i2 * (1.0d - viewPagerBottomSheetBehavior.clampFraction)));
                int i5 = viewPagerBottomSheetBehavior.mMinOffset;
                if (viewPagerBottomSheetBehavior.mHideable) {
                    i3 = viewPagerBottomSheetBehavior.mParentHeight;
                } else {
                    i3 = viewPagerBottomSheetBehavior.mMaxOffset;
                }
                return MathUtils.clamp(i4, i5, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i;
                View view2;
                AbstractC2260801DUd abstractC2260801DUd;
                int i2 = 3;
                if (f2 < 0.0f) {
                    i = this.LIZ.mMinOffset;
                } else {
                    ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                    if (viewPagerBottomSheetBehavior.mHideable && viewPagerBottomSheetBehavior.shouldHide(view, f2)) {
                        i = this.LIZ.mParentHeight;
                        i2 = 5;
                        Reference reference = this.LIZ.mViewRef;
                        if (reference != null && (view2 = (View) reference.get()) != null && (abstractC2260801DUd = this.LIZ.mCallback) != null) {
                            abstractC2260801DUd.LIZ(view2);
                        }
                    } else {
                        if (f2 == 0.0f) {
                            int top = view.getTop();
                            if (Math.abs(top - this.LIZ.mMinOffset) < Math.abs(top - this.LIZ.mMaxOffset)) {
                                i = this.LIZ.mMinOffset;
                            } else {
                                i = this.LIZ.mMaxOffset;
                            }
                        } else {
                            i = this.LIZ.mMaxOffset;
                        }
                        i2 = 4;
                    }
                }
                if (this.LIZ.mViewDragHelper.settleCapturedViewAt(view.getLeft(), i)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC2281491EBs(this.LIZ, view, i2));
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

    private float getYVelocity() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
        return this.mVelocityTracker.getYVelocity(this.mActivePointerId);
    }

    public void invalidateScrollingChild() {
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference == null) {
            return;
        }
        this.mNestedScrollingChildRef = new WeakReference<>(findScrollingChild(weakReference.get()));
    }

    public void setBottomSheetCallback(AbstractC2260801DUd abstractC2260801DUd) {
        this.mCallback = abstractC2260801DUd;
    }

    public void setClampFraction(double d) {
        this.clampFraction = d;
    }

    public void setHideThreshold(float f) {
        this.hideThreshold = f;
    }

    public void setHideable(boolean z) {
        this.mHideable = z;
    }

    public void setSkipCollapsed(boolean z) {
        this.mSkipCollapsed = z;
    }

    public void setupViewPager(ViewPager viewPager) {
        viewPager.addOnPageChangeListener(new C2281521EBv(viewPager, this));
    }

    public void setStateInternal(int i) {
        V v;
        AbstractC2260801DUd abstractC2260801DUd;
        if (this.mState == i) {
            return;
        }
        this.mState = i;
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference != null && (v = weakReference.get()) != null && (abstractC2260801DUd = this.mCallback) != null) {
            abstractC2260801DUd.LIZJ(v, i);
        }
    }

    public ViewPagerBottomSheetBehavior(Context context) {
        super(context, null);
        this.hideThreshold = 0.5f;
        this.mState = 4;
        this.clampFraction = 1.0d;
        this.mDragCallback = new ViewDragHelper.Callback() { // from class: X.1EBr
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
                if (viewPagerBottomSheetBehavior.mHideable) {
                    i = viewPagerBottomSheetBehavior.mParentHeight;
                    i2 = viewPagerBottomSheetBehavior.mMinOffset;
                } else {
                    i = viewPagerBottomSheetBehavior.mMaxOffset;
                    i2 = viewPagerBottomSheetBehavior.mMinOffset;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i2 = viewPagerBottomSheetBehavior.mState;
                if (i2 == 1 || viewPagerBottomSheetBehavior.mTouchingScrollingChild) {
                    return false;
                }
                if ((i2 == 3 && viewPagerBottomSheetBehavior.mActivePointerId == i && (weakReference = viewPagerBottomSheetBehavior.mNestedScrollingChildRef) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.mViewRef) == null || reference.get() != view) {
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
                int i4 = i - ((int) (i2 * (1.0d - viewPagerBottomSheetBehavior.clampFraction)));
                int i5 = viewPagerBottomSheetBehavior.mMinOffset;
                if (viewPagerBottomSheetBehavior.mHideable) {
                    i3 = viewPagerBottomSheetBehavior.mParentHeight;
                } else {
                    i3 = viewPagerBottomSheetBehavior.mMaxOffset;
                }
                return MathUtils.clamp(i4, i5, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i;
                View view2;
                AbstractC2260801DUd abstractC2260801DUd;
                int i2 = 3;
                if (f2 < 0.0f) {
                    i = this.LIZ.mMinOffset;
                } else {
                    ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                    if (viewPagerBottomSheetBehavior.mHideable && viewPagerBottomSheetBehavior.shouldHide(view, f2)) {
                        i = this.LIZ.mParentHeight;
                        i2 = 5;
                        Reference reference = this.LIZ.mViewRef;
                        if (reference != null && (view2 = (View) reference.get()) != null && (abstractC2260801DUd = this.LIZ.mCallback) != null) {
                            abstractC2260801DUd.LIZ(view2);
                        }
                    } else {
                        if (f2 == 0.0f) {
                            int top = view.getTop();
                            if (Math.abs(top - this.LIZ.mMinOffset) < Math.abs(top - this.LIZ.mMaxOffset)) {
                                i = this.LIZ.mMinOffset;
                            } else {
                                i = this.LIZ.mMaxOffset;
                            }
                        } else {
                            i = this.LIZ.mMaxOffset;
                        }
                        i2 = 4;
                    }
                }
                if (this.LIZ.mViewDragHelper.settleCapturedViewAt(view.getLeft(), i)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC2281491EBs(this.LIZ, view, i2));
                } else {
                    this.LIZ.setStateInternal(i2);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
        setPeekHeight(-1);
        this.mMaximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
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

    public void dispatchOnSlide(int i) {
        V v;
        AbstractC2260801DUd abstractC2260801DUd;
        float f;
        float f2;
        float f3;
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference != null && (v = weakReference.get()) != null && (abstractC2260801DUd = this.mCallback) != null) {
            int i2 = this.mMaxOffset;
            int i3 = i2 - i;
            if (i3 == 0) {
                f3 = 0.0f;
            } else {
                if (i > i2) {
                    f = i3;
                    f2 = this.mParentHeight - i2;
                } else {
                    f = i3;
                    f2 = i2 - this.mMinOffset;
                }
                f3 = f / f2;
            }
            abstractC2260801DUd.LIZIZ(v, f3);
        }
    }

    public void setCustomScrollingChild(View view) {
        V v;
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference != null && (v = weakReference.get()) != null) {
            if (view != null) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent == v) {
                        View viewFindScrollingChild = findScrollingChild(view);
                        if (viewFindScrollingChild != null) {
                            this.mNestedScrollingChildRef = new WeakReference<>(viewFindScrollingChild);
                            this.mCustomScrollingChild = true;
                            return;
                        }
                    }
                }
                throw new IllegalArgumentException("child is not a child of current View.");
            }
            if (!this.mCustomScrollingChild) {
                return;
            }
            this.mCustomScrollingChild = false;
            invalidateScrollingChild();
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.mPeekHeightAuto) {
                this.mPeekHeightAuto = true;
            } else {
                return;
            }
        } else {
            if (!this.mPeekHeightAuto && this.mPeekHeight == i) {
                return;
            }
            this.mPeekHeightAuto = false;
            this.mPeekHeight = Math.max(0, i);
            this.mMaxOffset = this.mParentHeight - i;
        }
        if (this.mState == 4 && (weakReference = this.mViewRef) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setState(final int i) {
        if (i == this.mState) {
            return;
        }
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.mHideable && i == 5)) {
                this.mState = i;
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
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBw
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

    public View findScrollingChild(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (view == null) {
            return null;
        }
        if (this.mCustomScrollingChild) {
            WeakReference<View> weakReference = this.mNestedScrollingChildRef;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        int i = 0;
        if (view instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) view;
            Field field = C0OC0.LIZ;
            int currentItem = viewPager.getCurrentItem();
            while (true) {
                if (i < viewPager.getChildCount()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i);
                    ViewPager.LayoutParams layoutParams = (ViewPager.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    try {
                        int iIntValue = ((Integer) C0OC0.LIZ.get(layoutParams)).intValue();
                        if (!layoutParams.LIZ && currentItem == iIntValue) {
                            break;
                        }
                        i++;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.vie40", "gcuv", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    break;
                }
            }
            View viewFindScrollingChild = findScrollingChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (viewFindScrollingChild != null) {
                return viewFindScrollingChild;
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getVisibility() == 0) {
                int childCount = viewGroup.getChildCount();
                while (i < childCount) {
                    View viewFindScrollingChild2 = findScrollingChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    if (viewFindScrollingChild2 != null) {
                        return viewFindScrollingChild2;
                    }
                    i++;
                }
            }
        }
        return null;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EBt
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

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.mState);
    }

    public boolean shouldHide(View view, float f) {
        if (this.mSkipCollapsed) {
            return true;
        }
        if (view.getTop() >= this.mMaxOffset && Math.abs((view.getTop() + (f * 0.1f)) - this.mMaxOffset) / this.mPeekHeight > this.hideThreshold) {
            return true;
        }
        return false;
    }

    public ViewPagerBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.hideThreshold = 0.5f;
        this.mState = 4;
        this.clampFraction = 1.0d;
        this.mDragCallback = new ViewDragHelper.Callback() { // from class: X.1EBr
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
                if (viewPagerBottomSheetBehavior.mHideable) {
                    i2 = viewPagerBottomSheetBehavior.mParentHeight;
                    i22 = viewPagerBottomSheetBehavior.mMinOffset;
                } else {
                    i2 = viewPagerBottomSheetBehavior.mMaxOffset;
                    i22 = viewPagerBottomSheetBehavior.mMinOffset;
                }
                return i2 - i22;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                int i22 = viewPagerBottomSheetBehavior.mState;
                if (i22 == 1 || viewPagerBottomSheetBehavior.mTouchingScrollingChild) {
                    return false;
                }
                if ((i22 == 3 && viewPagerBottomSheetBehavior.mActivePointerId == i2 && (weakReference = viewPagerBottomSheetBehavior.mNestedScrollingChildRef) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.mViewRef) == null || reference.get() != view) {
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
                int i4 = i2 - ((int) (i22 * (1.0d - viewPagerBottomSheetBehavior.clampFraction)));
                int i5 = viewPagerBottomSheetBehavior.mMinOffset;
                if (viewPagerBottomSheetBehavior.mHideable) {
                    i3 = viewPagerBottomSheetBehavior.mParentHeight;
                } else {
                    i3 = viewPagerBottomSheetBehavior.mMaxOffset;
                }
                return MathUtils.clamp(i4, i5, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i2;
                View view2;
                AbstractC2260801DUd abstractC2260801DUd;
                int i22 = 3;
                if (f2 < 0.0f) {
                    i2 = this.LIZ.mMinOffset;
                } else {
                    ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = this.LIZ;
                    if (viewPagerBottomSheetBehavior.mHideable && viewPagerBottomSheetBehavior.shouldHide(view, f2)) {
                        i2 = this.LIZ.mParentHeight;
                        i22 = 5;
                        Reference reference = this.LIZ.mViewRef;
                        if (reference != null && (view2 = (View) reference.get()) != null && (abstractC2260801DUd = this.LIZ.mCallback) != null) {
                            abstractC2260801DUd.LIZ(view2);
                        }
                    } else {
                        if (f2 == 0.0f) {
                            int top = view.getTop();
                            if (Math.abs(top - this.LIZ.mMinOffset) < Math.abs(top - this.LIZ.mMaxOffset)) {
                                i2 = this.LIZ.mMinOffset;
                            } else {
                                i2 = this.LIZ.mMaxOffset;
                            }
                        } else {
                            i2 = this.LIZ.mMaxOffset;
                        }
                        i22 = 4;
                    }
                }
                if (this.LIZ.mViewDragHelper.settleCapturedViewAt(view.getLeft(), i2)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC2281491EBs(this.LIZ, view, i22));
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
        setSkipCollapsed(typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
        this.mMaximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public void startSettlingAnimation(View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.mMaxOffset;
        } else if (i == 3) {
            i2 = this.mMinOffset;
        } else if (this.mHideable && i == 5) {
            i2 = this.mParentHeight;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        ViewDragHelper viewDragHelper = this.mViewDragHelper;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC2281491EBs(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.mState = i;
        } else {
            this.mState = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        if (!v.isShown()) {
            this.mIgnoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        View view2 = null;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.mTouchingScrollingChild = false;
                this.mActivePointerId = -1;
                if (this.mIgnoreEvents) {
                    this.mIgnoreEvents = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            this.mInitialY = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.mNestedScrollingChildRef;
            if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.mInitialY)) {
                this.mActivePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.mTouchingScrollingChild = true;
            }
            if (this.mActivePointerId == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.mInitialY)) {
                z = true;
            } else {
                z = false;
            }
            this.mIgnoreEvents = z;
        }
        if (this.mViewDragHelper == null) {
            this.mViewDragHelper = ViewDragHelper.create(coordinatorLayout, this.mDragCallback);
        }
        if (!this.mIgnoreEvents && this.mViewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.mNestedScrollingChildRef;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        }
        if (actionMasked != 2 || view2 == null || this.mIgnoreEvents || this.mState == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || Math.abs(this.mInitialY - motionEvent.getY()) <= this.mViewDragHelper.getTouchSlop()) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iMax;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            ViewCompat.setFitsSystemWindows(v, true);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.mParentHeight = coordinatorLayout.getHeight();
        if (this.mPeekHeightAuto) {
            if (this.mPeekHeightMin == 0) {
                this.mPeekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.mPeekHeightMin, this.mParentHeight - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.mPeekHeight;
        }
        int iMax2 = Math.max(0, this.mParentHeight - v.getHeight());
        this.mMinOffset = iMax2;
        int iMax3 = Math.max(this.mParentHeight - iMax, iMax2);
        this.mMaxOffset = iMax3;
        int i2 = this.mState;
        if (i2 == 3) {
            int top2 = v.getTop();
            int i3 = this.mMinOffset;
            if (top2 != i3) {
                ViewCompat.offsetTopAndBottom(v, i3);
            }
        } else if (this.mHideable && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.mParentHeight);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, iMax3);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.mViewDragHelper == null) {
            this.mViewDragHelper = ViewDragHelper.create(coordinatorLayout, this.mDragCallback);
        }
        this.mViewRef = new WeakReference<>(v);
        this.mNestedScrollingChildRef = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view) {
        int i;
        V v2;
        AbstractC2260801DUd abstractC2260801DUd;
        int i2 = 3;
        if (v.getTop() == this.mMinOffset) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.mNestedScrollingChildRef;
        if (weakReference != null && view == weakReference.get() && this.mNestedScrolled) {
            if (this.mLastNestedScrollDy > 0) {
                i = this.mMinOffset;
            } else if (this.mHideable && shouldHide(v, getYVelocity())) {
                i = this.mParentHeight;
                i2 = 5;
                WeakReference<V> weakReference2 = this.mViewRef;
                if (weakReference2 != null && (v2 = weakReference2.get()) != null && (abstractC2260801DUd = this.mCallback) != null) {
                    abstractC2260801DUd.LIZ(v2);
                }
            } else {
                if (this.mLastNestedScrollDy == 0) {
                    int top = v.getTop();
                    if (Math.abs(top - this.mMinOffset) < Math.abs(top - this.mMaxOffset)) {
                        i = this.mMinOffset;
                    } else {
                        i = this.mMaxOffset;
                    }
                } else {
                    i = this.mMaxOffset;
                }
                i2 = 4;
            }
            ViewDragHelper viewDragHelper = this.mViewDragHelper;
            if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(v, v.getLeft(), i)) {
                setStateInternal(2);
                ViewCompat.postOnAnimation(v, new RunnableC2281491EBs(this, v, i2));
            } else {
                setStateInternal(i2);
            }
            this.mNestedScrolled = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper;
        boolean z = false;
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.mState == 1 && actionMasked == 0) {
            return true;
        }
        if ((motionEvent.getAction() != 2 && motionEvent.getAction() != 6) || (viewDragHelper = this.mViewDragHelper) == null || viewDragHelper.getViewDragState() != 1 || motionEvent.findPointerIndex(this.mViewDragHelper.getActivePointerId()) >= 0) {
            z = true;
        }
        ViewDragHelper viewDragHelper2 = this.mViewDragHelper;
        if (viewDragHelper2 != null && z) {
            viewDragHelper2.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 2 && !this.mIgnoreEvents && Math.abs(this.mInitialY - motionEvent.getY()) > this.mViewDragHelper.getTouchSlop()) {
            this.mViewDragHelper.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.mIgnoreEvents;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.mLastNestedScrollDy = 0;
        this.mNestedScrolled = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        View view2;
        WeakReference<View> weakReference = this.mNestedScrollingChildRef;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view == view2) {
            if (this.mState != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        View view2;
        WeakReference<View> weakReference = this.mNestedScrollingChildRef;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view != view2) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (i2 > 0) {
            int i4 = this.mMinOffset;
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
            int i6 = this.mMaxOffset;
            if (i3 > i6 && !this.mHideable) {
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
        this.mLastNestedScrollDy = i2;
        this.mNestedScrolled = true;
    }
}
