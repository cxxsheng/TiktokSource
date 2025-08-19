package com.bytedance.android.livesdk.pannel;

import X.AnonymousClass1847;
import X.C1ECB;
import X.C1ECE;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.pannel.RightSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class RightSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    public Map<View, Integer> A;
    public final C1ECB B;
    public boolean g;
    public final float h;
    public int i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6891m;
    public int n;
    public int o;
    public ViewDragHelper p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f6892t;
    public WeakReference<V> u;
    public WeakReference<View> v;
    public VelocityTracker w;
    public int x;
    public int y;
    public boolean z;

    public final int getExpandedOffset() {
        if (this.g) {
            return this.l;
        }
        return 0;
    }

    public final void dispatchOnSlide(int i) {
        AnonymousClass1847 anonymousClass1847;
        WeakReference<V> weakReference = this.u;
        if (weakReference == null) {
            Intrinsics.throwNpe();
        }
        V v = weakReference.get();
        if (v != null && (anonymousClass1847 = this.b) != null) {
            if (i > this.n) {
                int i2 = this.n;
                anonymousClass1847.LIZ(v, (i2 - i) / (this.f6892t - i2));
            } else {
                int i3 = this.n;
                anonymousClass1847.LIZ(v, (i3 - i) / (i3 - getExpandedOffset()));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior
    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.j) {
                this.j = true;
            } else {
                return;
            }
        } else {
            if (!this.j && this.i == i) {
                return;
            }
            this.j = false;
            this.i = Math.max(0, i);
            this.n = this.f6892t - i;
        }
        if (this.o == 4 && (weakReference = this.u) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        AnonymousClass1847 anonymousClass1847;
        if (this.o != i) {
            this.o = i;
            if (i != 6 && i != 3) {
                if (i == 5 || i == 4) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            WeakReference<V> weakReference = this.u;
            if (weakReference == null) {
                Intrinsics.throwNpe();
            }
            V v = weakReference.get();
            if (v != null && (anonymousClass1847 = this.b) != null) {
                anonymousClass1847.onStateChanged(v, i);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseBehavior
    public final void setState(final int i) {
        if (i != this.o) {
            WeakReference<V> weakReference = this.u;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.a && i == 5)) {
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1ECH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.startSettlingAnimation(v, i);
                    }
                });
            } else {
                startSettlingAnimation(v, i);
            }
        }
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.u;
        if (weakReference != null) {
            V v = weakReference.get();
            if (v != null) {
                ViewParent parent = v.getParent();
                if (parent instanceof CoordinatorLayout) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int childCount = viewGroup.getChildCount();
                    if (z) {
                        if (this.A != null) {
                            return;
                        } else {
                            this.A = new HashMap(childCount);
                        }
                    }
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        Intrinsics.checkExpressionValueIsNotNull(childAt, "parent.getChildAt(i)");
                        WeakReference<V> weakReference2 = this.u;
                        if (weakReference2 == null || childAt != weakReference2.get()) {
                            if (!z) {
                                Map<View, Integer> map = this.A;
                                if (map != null && map.containsKey(childAt)) {
                                    Map<View, Integer> map2 = this.A;
                                    if (map2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    Integer num = map2.get(childAt);
                                    if (num == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    ViewCompat.setImportantForAccessibility(childAt, num.intValue());
                                }
                            } else {
                                Map<View, Integer> map3 = this.A;
                                if (map3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                                ViewCompat.setImportantForAccessibility(childAt, 4);
                            }
                        }
                    }
                    if (!z) {
                        this.A = null;
                        return;
                    }
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.o);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.c) {
            float f2 = f * 0.1f;
            if (f2 > LivePhotoEditExperiments.DEFAULT) {
                return true;
            }
            if (f2 >= -30 && (this.f6892t - (view.getLeft() + f2)) / view.getWidth() < 0.5f) {
                return true;
            }
            return false;
        }
        if (view.getLeft() >= this.n && Math.abs((view.getLeft() + (f * 0.1f)) - this.n) / this.i > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.n;
        } else if (i == 6) {
            expandedOffset = this.f6891m;
            if (this.g && expandedOffset <= (i2 = this.l)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.a && i == 5) {
            expandedOffset = this.f6892t;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        ViewDragHelper viewDragHelper = this.p;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, expandedOffset, view.getTop())) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new C1ECE(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1ECB] */
    public RightSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        this.g = true;
        this.o = 4;
        this.B = new ViewDragHelper.Callback() { // from class: X.1ECB
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i3) {
                if (i3 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View view) {
                Context context2 = view.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "child.context");
                Resources resources = context2.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "child.context.resources");
                return resources.getDisplayMetrics().widthPixels;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i3) {
                RightSheetBehavior rightSheetBehavior = this.LIZ;
                int i4 = rightSheetBehavior.o;
                if (i4 == 1 || rightSheetBehavior.z) {
                    return false;
                }
                if (i4 == 3 && rightSheetBehavior.x == i3) {
                    WeakReference<View> weakReference = rightSheetBehavior.v;
                    if (weakReference == null) {
                        Intrinsics.throwNpe();
                    }
                    View view2 = weakReference.get();
                    if (view2 != null && view2.canScrollHorizontally(-1)) {
                        return false;
                    }
                }
                Reference reference = this.LIZ.u;
                if (reference == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i3, int i4) {
                return view.getTop();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i3, int i4) {
                return RangesKt___RangesKt.coerceAtLeast(this.LIZ.f6892t - view.getWidth(), i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                byte b;
                RightSheetBehavior rightSheetBehavior = this.LIZ;
                int i3 = 0;
                if (rightSheetBehavior.c) {
                    if (rightSheetBehavior.shouldHide(view, f)) {
                        i3 = this.LIZ.f6892t;
                        b = (byte) 5;
                    } else {
                        RightSheetBehavior rightSheetBehavior2 = this.LIZ;
                        if (rightSheetBehavior2.g) {
                            i3 = rightSheetBehavior2.l;
                        }
                        b = (byte) 3;
                    }
                } else if (f < 0.0f) {
                    if (rightSheetBehavior.g) {
                        i3 = rightSheetBehavior.l;
                        b = (byte) 3;
                    } else {
                        int top = view.getTop();
                        int i4 = this.LIZ.f6891m;
                        if (top > i4) {
                            b = (byte) 6;
                            i3 = i4;
                        } else {
                            b = (byte) 3;
                        }
                    }
                } else if (!rightSheetBehavior.a || !rightSheetBehavior.shouldHide(view, f2) || (view.getTop() <= this.LIZ.n && Math.abs(f) >= Math.abs(f2))) {
                    if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                        i3 = this.LIZ.n;
                        b = (byte) 4;
                    } else {
                        int top2 = view.getTop();
                        RightSheetBehavior rightSheetBehavior3 = this.LIZ;
                        if (rightSheetBehavior3.g) {
                            if (Math.abs(top2 - rightSheetBehavior3.l) < Math.abs(top2 - this.LIZ.n)) {
                                i3 = this.LIZ.l;
                                b = (byte) 3;
                            } else {
                                i3 = this.LIZ.n;
                                b = (byte) 4;
                            }
                        } else {
                            int i5 = rightSheetBehavior3.f6891m;
                            if (top2 < i5) {
                                if (top2 >= Math.abs(top2 - rightSheetBehavior3.n)) {
                                    i3 = this.LIZ.f6891m;
                                }
                                b = (byte) 3;
                            } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.LIZ.n)) {
                                i3 = this.LIZ.f6891m;
                            } else {
                                i3 = this.LIZ.n;
                                b = (byte) 4;
                            }
                            b = (byte) 6;
                        }
                    }
                } else {
                    i3 = this.LIZ.f6892t;
                    b = (byte) 5;
                }
                if (b == 5) {
                    this.LIZ.setStateInternal(b);
                    return;
                }
                ViewDragHelper viewDragHelper = this.LIZ.p;
                if (viewDragHelper != null && viewDragHelper.settleCapturedViewAt(i3, view.getTop())) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new C1ECE(this.LIZ, view, b));
                } else {
                    this.LIZ.setStateInternal(b);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i3, int i4, int i5, int i6) {
                this.LIZ.dispatchOnSlide(i3);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i2);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (!this.g) {
            this.g = true;
            if (this.u != null) {
                this.n = Math.max(this.f6892t - this.k, this.l);
            }
            if (this.g && this.o == 6) {
                i = 3;
            } else {
                i = this.o;
            }
            setStateInternal(i);
        }
        this.c = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration configuration = ViewConfiguration.get(context);
        Intrinsics.checkExpressionValueIsNotNull(configuration, "configuration");
        this.h = configuration.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.getSuperState() != null) {
            Parcelable superState = savedState.getSuperState();
            if (superState == null) {
                Intrinsics.throwNpe();
            }
            super.onRestoreInstanceState(coordinatorLayout, v, superState);
        }
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.o = i;
        } else {
            this.o = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (v == null) {
            Intrinsics.throwNpe();
        }
        if (v.isShown()) {
            int actionMasked = motionEvent.getActionMasked();
            if (this.o == 1 && actionMasked == 0) {
                return true;
            }
            ViewDragHelper viewDragHelper = this.p;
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
            VelocityTracker velocityTracker2 = this.w;
            if (velocityTracker2 == null) {
                Intrinsics.throwNpe();
            }
            velocityTracker2.addMovement(motionEvent);
            ViewDragHelper viewDragHelper2 = this.p;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.q && Math.abs(this.y - motionEvent.getX()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            if (!this.q) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (v == null) {
            return false;
        }
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        v.getLeft();
        try {
            coordinatorLayout.onLayoutChild(v, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pannel.rig2", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, R.id._0_p_res_0x7f0ab13d);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "parent.findViewById(R.id…live_design_bottom_sheet)");
                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (viewGroup != null) {
                    LJFF(viewGroup);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.pannel.rig2", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        int width = coordinatorLayout.getWidth();
        this.f6892t = width;
        if (this.j) {
            this.k = (width * 9) / 16;
        } else {
            this.k = this.i;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, width - v.getWidth());
        this.l = iCoerceAtLeast;
        int i2 = this.f6892t;
        this.f6891m = i2 / 2;
        if (this.g) {
            this.n = Math.max(i2 - this.k, iCoerceAtLeast);
        } else {
            this.n = i2 - this.k;
        }
        if (this.p == null) {
            this.p = ViewDragHelper.create(coordinatorLayout, this.B);
        }
        this.u = new WeakReference<>(v);
        this.v = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.RightSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r9, V r10, android.view.View r11, int r12) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.RightSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.v;
        if (weakReference == null) {
            Intrinsics.throwNpe();
        }
        if (view == weakReference.get()) {
            if (this.o != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.r = 0;
        this.s = false;
        if ((i & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1) {
            WeakReference<View> weakReference = this.v;
            if (weakReference == null) {
                Intrinsics.throwNpe();
            }
            if (view == weakReference.get()) {
                if (v == null) {
                    Intrinsics.throwNpe();
                }
                int left = v.getLeft();
                int i4 = left - i;
                if (i > 0) {
                    if (i4 < getExpandedOffset()) {
                        int expandedOffset = left - getExpandedOffset();
                        iArr[0] = expandedOffset;
                        ViewCompat.offsetLeftAndRight(v, -expandedOffset);
                        setStateInternal(3);
                    } else {
                        iArr[0] = i;
                        ViewCompat.offsetLeftAndRight(v, -i);
                        setStateInternal(1);
                    }
                } else if (i < 0 && !view.canScrollHorizontally(-1) && !this.d.LIZIZ()) {
                    int i5 = this.n;
                    if (i4 > i5 && !this.a) {
                        int i6 = left - i5;
                        iArr[0] = i6;
                        ViewCompat.offsetLeftAndRight(v, -i6);
                        setStateInternal(4);
                    } else {
                        iArr[0] = i;
                        ViewCompat.offsetLeftAndRight(v, -i);
                        setStateInternal(1);
                    }
                }
                dispatchOnSlide(v.getLeft());
                this.r = i;
                this.s = true;
            }
        }
    }
}
