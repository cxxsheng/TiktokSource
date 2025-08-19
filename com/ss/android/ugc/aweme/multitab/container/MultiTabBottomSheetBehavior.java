package com.ss.android.ugc.aweme.multitab.container;

import X.C1228220hxR;
import X.InterfaceC1228270hxW;
import X.RunnableC1228230hxS;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.multitab.container.MultiTabBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class MultiTabBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public int c;
    public boolean d;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11365m;
    public WeakReference<View> n;
    public ViewDragHelper o;
    public int p;
    public int q;
    public int r;
    public VelocityTracker u;
    public boolean v;
    public int a = 5;
    public final boolean b = true;
    public final boolean e = true;
    public final boolean f = true;
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11366t = true;
    public final Set<InterfaceC1228270hxW> w = new LinkedHashSet();
    public final C1228220hxR x = new ViewDragHelper.Callback(this) { // from class: X.0hxR
        public final /* synthetic */ MultiTabBottomSheetBehavior<V> LIZ;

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
            MultiTabBottomSheetBehavior<V> multiTabBottomSheetBehavior = this.LIZ;
            if (multiTabBottomSheetBehavior.d) {
                return multiTabBottomSheetBehavior.j;
            }
            return multiTabBottomSheetBehavior.f11365m;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public final boolean tryCaptureView(View child, int i) {
            Intrinsics.checkNotNullParameter(child, "child");
            MultiTabBottomSheetBehavior<V> multiTabBottomSheetBehavior = this.LIZ;
            if (multiTabBottomSheetBehavior.a == 1) {
                return false;
            }
            ViewDragHelper viewDragHelper = multiTabBottomSheetBehavior.o;
            if (viewDragHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                viewDragHelper = null;
            }
            if (viewDragHelper.getViewDragState() == 2) {
                return true;
            }
            this.LIZ.getClass();
            MultiTabBottomSheetBehavior<V> multiTabBottomSheetBehavior2 = this.LIZ;
            int i2 = multiTabBottomSheetBehavior2.q;
            int i3 = i2 - multiTabBottomSheetBehavior2.r;
            if (i3 == 0) {
                return false;
            }
            if ((multiTabBottomSheetBehavior2.a != 4 || (!multiTabBottomSheetBehavior2.d && i3 >= 0)) && LIZ(multiTabBottomSheetBehavior2.p, i2, -i3, child) != null) {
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
            int expandedOffset;
            Intrinsics.checkNotNullParameter(child, "child");
            MultiTabBottomSheetBehavior<V> multiTabBottomSheetBehavior = this.LIZ;
            if (multiTabBottomSheetBehavior.d) {
                i3 = multiTabBottomSheetBehavior.j;
            } else {
                i3 = multiTabBottomSheetBehavior.f11365m;
            }
            if (multiTabBottomSheetBehavior.e) {
                expandedOffset = multiTabBottomSheetBehavior.getExpandedOffset();
            } else {
                expandedOffset = multiTabBottomSheetBehavior.f11365m;
            }
            return RangesKt___RangesKt.coerceIn(i, expandedOffset, i3);
        }

        public final View LIZ(int i, int i2, int i3, View view) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            View viewLIZ;
            if (view.getVisibility() == 0) {
                ViewDragHelper viewDragHelper = this.LIZ.o;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.isViewUnder(view, i, i2) || (view.getParent() instanceof ViewPager)) {
                    if (view.canScrollVertically(i3)) {
                        return view;
                    }
                    if (view instanceof ViewGroup) {
                        if (view instanceof ViewPager) {
                            ViewPager viewPager = (ViewPager) view;
                            int currentItem = viewPager.getCurrentItem();
                            int childCount = viewPager.getChildCount();
                            for (int i4 = 0; i4 < childCount; i4++) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i4);
                                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                                ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                                try {
                                    Field declaredField = layoutParams2.getClass().getDeclaredField("position");
                                    declaredField.setAccessible(true);
                                    Object obj = declaredField.get(layoutParams2);
                                    if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Number) obj).intValue()) {
                                        break;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.con.MultiTabBottomSheetBehavior$dragCallback$1", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewLIZ = LIZ(i, i2, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                                return viewLIZ;
                            }
                        } else {
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int childCount2 = viewGroup.getChildCount() - 1; -1 < childCount2; childCount2--) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount2);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                                View viewLIZ2 = LIZ(i - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft(), i2 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTop(), i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                                if (viewLIZ2 != null) {
                                    return viewLIZ2;
                                }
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

    public static final class Companion {
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.k;
        }
        return 0;
    }

    public static final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hxT
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new MultiTabBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new MultiTabBottomSheetBehavior.SavedState(source);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final MultiTabBottomSheetBehavior.SavedState createFromParcel(Parcel source, ClassLoader loader) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(loader, "loader");
                return new MultiTabBottomSheetBehavior.SavedState(source);
            }
        };
        public final int a;
        public final int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            this.a = source.readInt();
            this.b = source.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            super.writeToParcel(dest, i);
            dest.writeInt(this.a);
            dest.writeInt(this.b);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState, int i, int i2) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
            this.a = i;
            this.b = i2;
        }
    }

    public final void dispatchOnSlide(int i) {
        View view;
        WeakReference<View> weakReference = this.n;
        if (weakReference != null && (view = weakReference.get()) != null) {
            Iterator<InterfaceC1228270hxW> it = this.w.iterator();
            while (it.hasNext()) {
                it.next().LIZ(view, i);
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
            this.f11365m = this.j - i;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 5) && (weakReference = this.n) != null && (view = weakReference.get()) != null) {
            view.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        View view;
        if (this.a != i) {
            this.a = i;
            WeakReference<View> weakReference = this.n;
            if (weakReference != null && (view = weakReference.get()) != null) {
                Iterator<InterfaceC1228270hxW> it = this.w.iterator();
                while (it.hasNext()) {
                    it.next().onStateChanged(view, i);
                }
            }
        }
    }

    public final void setState(final int i) {
        if (this.a == i) {
            return;
        }
        WeakReference<View> weakReference = this.n;
        if (weakReference == null) {
            if (i == 4 || i == 3 || i == 6 || (this.d && i == 5)) {
                this.a = i;
                return;
            }
            return;
        }
        final View view = weakReference.get();
        if (view != null) {
            if (view.getParent() != null && view.getParent().isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
                TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.0hxU
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ MultiTabBottomSheetBehavior<V> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.startSettlingAnimation(view, i);
                    }
                });
            } else {
                startSettlingAnimation(view, i);
            }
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
        return new SavedState(parcelableOnSaveInstanceState, i2, i);
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        if (i == 4) {
            expandedOffset = this.f11365m;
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
            ViewCompat.postOnAnimation(view, new RunnableC1228230hxS(this, view, i));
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
        setPeekHeight(savedState.b);
        int i = savedState.a;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(float r9, android.view.View r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.multitab.container.MultiTabBottomSheetBehavior.LJFF(float, android.view.View, boolean):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ViewDragHelper viewDragHelper;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f && child.isShown()) {
            int actionMasked = event.getActionMasked();
            this.p = (int) event.getX();
            this.q = (int) event.getY();
            ViewDragHelper viewDragHelper2 = null;
            if (actionMasked == 0) {
                this.s = -1;
                VelocityTracker velocityTracker = this.u;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.u = null;
            }
            if (this.u == null) {
                this.u = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.u;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.s = -1;
                    if (!this.f11366t) {
                        this.f11366t = true;
                        return false;
                    }
                }
            } else {
                this.s = event.getPointerId(event.getActionIndex());
                this.r = (int) event.getY();
                ViewDragHelper viewDragHelper3 = this.o;
                if (viewDragHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper2 = viewDragHelper3;
                }
                viewDragHelper2.abort();
                this.v = false;
                if (!parent.isPointInChildBounds(child, this.p, this.r)) {
                    this.f11366t = false;
                }
            }
            if (!this.f11366t || (viewDragHelper = this.o) == null || !viewDragHelper.shouldInterceptTouchEvent(event)) {
                return false;
            }
            return true;
        }
        this.f11366t = false;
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
        int height = parent.getHeight();
        this.j = height;
        if (this.g) {
            if (this.h == 0) {
                this.h = 20;
            }
            this.i = Math.max(this.h, height - ((parent.getWidth() * 9) / 16));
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
        this.f11365m = iMax;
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
            ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(parent, this.x);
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
        if (!this.f || !child.isShown()) {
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
            VelocityTracker velocityTracker = this.u;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.u = null;
        }
        if (this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.u;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(event);
        }
        ViewDragHelper viewDragHelper2 = this.o;
        if (viewDragHelper2 != null) {
            try {
                viewDragHelper2.processTouchEvent(event);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mul.con.mul114", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (this.f11366t && actionMasked == 2) {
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
        return this.f11366t;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (child.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        if (Intrinsics.areEqual(target, (Object) null) && this.v) {
            VelocityTracker velocityTracker = this.u;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, 0);
                yVelocity = velocityTracker.getYVelocity(this.s);
            } else {
                yVelocity = 0.0f;
            }
            LJFF(yVelocity, child, true);
            this.v = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f && Intrinsics.areEqual(target, (Object) null)) {
            if (this.a != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.v = false;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 1 || !Intrinsics.areEqual(target, (Object) null)) {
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
            int i5 = this.f11365m;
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
        this.v = true;
    }
}
