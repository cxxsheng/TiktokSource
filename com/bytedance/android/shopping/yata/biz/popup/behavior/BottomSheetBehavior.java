package com.bytedance.android.shopping.yata.biz.popup.behavior;

import X.C1EBJ;
import X.C1EBK;
import X.InterfaceC212666184f;
import android.content.Context;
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
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.yata.biz.popup.behavior.BottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class BottomSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    public int A;
    public boolean B;
    public Map<View, Integer> C;
    public final C1EBJ D;
    public boolean h;
    public final float i;
    public int j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7295m;
    public int n;
    public int o;
    public int p;
    public int q;
    public ViewDragHelper r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f7296t;
    public boolean u;
    public int v;
    public WeakReference<V> w;
    public WeakReference<View> x;
    public VelocityTracker y;
    public int z;

    public final boolean LJI() {
        getClass();
        return false;
    }

    public final int getExpandedOffset() {
        if (this.h) {
            return this.n;
        }
        return 0;
    }

    public final void dispatchOnSlide(int i) {
        WeakReference<V> weakReference = this.w;
        V v = null;
        if (weakReference != null) {
            v = weakReference.get();
        }
        if ((v instanceof View) && v != null) {
            if (i > this.p) {
                InterfaceC212666184f interfaceC212666184f = this.b;
                if (interfaceC212666184f != null) {
                    interfaceC212666184f.LIZ(v);
                    return;
                }
                return;
            }
            InterfaceC212666184f interfaceC212666184f2 = this.b;
            if (interfaceC212666184f2 == null) {
                return;
            }
            interfaceC212666184f2.LIZ(v);
        }
    }

    @Override // com.bytedance.android.shopping.yata.biz.popup.behavior.SheetBaseBehavior
    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.k) {
                this.k = true;
            } else {
                return;
            }
        } else {
            if (!this.k && this.j == i) {
                return;
            }
            this.k = false;
            this.j = Math.max(0, i);
            this.p = this.v - i;
        }
        if (this.q == 4 && (weakReference = this.w) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        InterfaceC212666184f interfaceC212666184f;
        if (this.q != i) {
            this.q = i;
            if (i != 6 && i != 3) {
                if (i == 4 || i == 5) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            WeakReference<V> weakReference = this.w;
            Intrinsics.checkNotNull(weakReference);
            V v = weakReference.get();
            if (v != null && (interfaceC212666184f = this.b) != null) {
                Intrinsics.checkNotNull(interfaceC212666184f);
                interfaceC212666184f.onStateChanged(v, i);
            }
        }
    }

    @Override // com.bytedance.android.shopping.yata.biz.popup.behavior.SheetBaseBehavior
    public final void setState(final int i) {
        if (i != this.q) {
            WeakReference<V> weakReference = this.w;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.a && i == 5)) {
                    this.q = i;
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBL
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
        Map<View, Integer> map;
        Integer num;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null) {
            V v = weakReference.get();
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type android.view.View");
            ViewParent parent = v.getParent();
            if (parent instanceof CoordinatorLayout) {
                ViewGroup viewGroup = (ViewGroup) parent;
                int childCount = viewGroup.getChildCount();
                if (z) {
                    if (this.C != null) {
                        return;
                    } else {
                        this.C = new HashMap(childCount);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    WeakReference<V> weakReference2 = this.w;
                    if (weakReference2 == null || childAt != weakReference2.get()) {
                        if (!z) {
                            Map<View, Integer> map2 = this.C;
                            if (map2 != null && map2.containsKey(childAt) && (map = this.C) != null && (num = map.get(childAt)) != null) {
                                ViewCompat.setImportantForAccessibility(childAt, num.intValue());
                            }
                        } else {
                            Map<View, Integer> map3 = this.C;
                            if (map3 != null) {
                                map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            ViewCompat.setImportantForAccessibility(childAt, 4);
                        }
                    }
                }
                if (!z) {
                    this.C = null;
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        return new SavedState(super.onSaveInstanceState(parent, child), this.q);
    }

    public final boolean shouldHide(View child, float f) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.c) {
            float f2 = f * 0.1f;
            if (f2 > 500.0f) {
                return true;
            }
            if (f2 >= -30.0f && (this.v - (child.getTop() + f2)) / child.getHeight() < 0.5f) {
                return true;
            }
            return false;
        }
        if (child.getTop() >= this.p && Math.abs((child.getTop() + (f * 0.1f)) - this.p) / this.j > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View child, int i) {
        int expandedOffset;
        int i2;
        Intrinsics.checkNotNullParameter(child, "child");
        if (i == 4) {
            expandedOffset = this.p;
        } else if (i == 6) {
            expandedOffset = this.o;
            if (this.h && expandedOffset <= (i2 = this.n)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.a && i == 5) {
            expandedOffset = this.v;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        ViewDragHelper viewDragHelper = this.r;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, child.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new C1EBK(this, child, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EBJ] */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = true;
        this.q = 4;
        this.D = new ViewDragHelper.Callback(this) { // from class: X.1EBJ
            public final /* synthetic */ BottomSheetBehavior<View> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i3) {
                if (i3 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<View> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.a) {
                    return bottomSheetBehavior.v;
                }
                return bottomSheetBehavior.p;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<View> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.q != 1) {
                    if (!bottomSheetBehavior.B) {
                        bottomSheetBehavior.getClass();
                        BottomSheetBehavior<View> bottomSheetBehavior2 = this.LIZ;
                        View view = null;
                        if (bottomSheetBehavior2.q == 3 && bottomSheetBehavior2.z == i3) {
                            WeakReference<View> weakReference = bottomSheetBehavior2.x;
                            if (weakReference != null) {
                                view = weakReference.get();
                            }
                            this.LIZ.getClass();
                            this.LIZ.LJI();
                            if (view != null && view.canScrollVertically(-1)) {
                                return false;
                            }
                        }
                        Reference reference = this.LIZ.w;
                        if (reference != null && reference.get() == child) {
                            return true;
                        }
                    } else {
                        bottomSheetBehavior.LJI();
                    }
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i3, int i4) {
                int i5;
                Intrinsics.checkNotNullParameter(child, "child");
                int expandedOffset = this.LIZ.getExpandedOffset();
                BottomSheetBehavior<View> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.a) {
                    i5 = bottomSheetBehavior.v;
                } else {
                    i5 = bottomSheetBehavior.p;
                }
                return MathUtils.clamp(i3, expandedOffset, i5);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                boolean z;
                int i3;
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                BottomSheetBehavior<View> bottomSheetBehavior = this.LIZ;
                int i4 = 5;
                if (bottomSheetBehavior.c) {
                    if (bottomSheetBehavior.shouldHide(releasedChild, f2)) {
                        i3 = this.LIZ.v;
                    } else {
                        BottomSheetBehavior<View> bottomSheetBehavior2 = this.LIZ;
                        if (bottomSheetBehavior2.h) {
                            i3 = bottomSheetBehavior2.n;
                        } else {
                            i3 = 0;
                        }
                        i4 = 3;
                    }
                } else if (f2 < 0.0f) {
                    if (bottomSheetBehavior.h) {
                        i3 = bottomSheetBehavior.n;
                        i4 = 3;
                    } else {
                        int top = releasedChild.getTop();
                        i3 = this.LIZ.o;
                        if (top > i3) {
                            i4 = 6;
                        } else {
                            i4 = 3;
                            i3 = 0;
                        }
                    }
                } else if (!bottomSheetBehavior.a || !bottomSheetBehavior.shouldHide(releasedChild, f2) || (releasedChild.getTop() <= this.LIZ.p && Math.abs(f) >= Math.abs(f2))) {
                    if (f2 == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i4 = 4;
                    if (!z && Math.abs(f) <= Math.abs(f2)) {
                        i3 = this.LIZ.p;
                    } else {
                        int top2 = releasedChild.getTop();
                        BottomSheetBehavior<View> bottomSheetBehavior3 = this.LIZ;
                        if (bottomSheetBehavior3.h) {
                            if (Math.abs(top2 - bottomSheetBehavior3.n) < Math.abs(top2 - this.LIZ.p)) {
                                i3 = this.LIZ.n;
                                i4 = 3;
                            } else {
                                i3 = this.LIZ.p;
                            }
                        } else {
                            int i5 = bottomSheetBehavior3.o;
                            if (top2 < i5) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehavior3.p)) {
                                    i3 = this.LIZ.o;
                                }
                                i4 = 3;
                                i3 = 0;
                            } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.LIZ.p)) {
                                i3 = this.LIZ.o;
                            } else {
                                i3 = this.LIZ.p;
                            }
                            i4 = 6;
                        }
                    }
                } else {
                    i3 = this.LIZ.v;
                }
                ViewDragHelper viewDragHelper = this.LIZ.r;
                if (viewDragHelper != null && viewDragHelper.settleCapturedViewAt(releasedChild.getLeft(), i3)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(releasedChild, new C1EBK(this.LIZ, releasedChild, i4));
                } else {
                    this.LIZ.setStateInternal(i4);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i3, int i4, int i5, int i6) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.dispatchOnSlide(i4);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i2);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (!this.h) {
            this.h = true;
            if (this.w != null) {
                this.p = Math.max(this.v - this.f7295m, this.n);
            }
            if (this.h && this.q == 6) {
                i = 3;
            } else {
                i = this.q;
            }
            setStateInternal(i);
        }
        this.c = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.i = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        SavedState savedState = (SavedState) state;
        if (savedState.getSuperState() != null) {
            Parcelable superState = savedState.getSuperState();
            Intrinsics.checkNotNull(superState);
            super.onRestoreInstanceState(parent, child, superState);
        }
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.q = i;
        } else {
            this.q = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Unit unit;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (child.isShown()) {
            int actionMasked = event.getActionMasked();
            if (this.q == 1 && actionMasked == 0) {
                return true;
            }
            try {
                ViewDragHelper viewDragHelper = this.r;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(event);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.y.biz.po.beh.BottomSheetBehavior", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (actionMasked == 0) {
                this.z = -1;
                VelocityTracker velocityTracker = this.y;
                if (velocityTracker != null) {
                    Intrinsics.checkNotNull(velocityTracker);
                    velocityTracker.recycle();
                    this.y = null;
                }
            }
            if (this.y == null) {
                this.y = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.y;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            ViewDragHelper viewDragHelper2 = this.r;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.s && Math.abs(this.A - event.getY()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
            if (!this.s) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.yata.biz.popup.behavior.BottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (ViewCompat.getFitsSystemWindows(parent) && !ViewCompat.getFitsSystemWindows(child)) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        try {
            parent.onLayoutChild(child, i);
            this.v = parent.getHeight();
            if (this.k) {
                if (this.l == 0) {
                    this.l = parent.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
                }
                this.f7295m = Math.max(this.l, this.v - ((parent.getWidth() * 9) / 16));
            } else {
                this.f7295m = this.j;
            }
            int iMax = Math.max(0, this.v - child.getHeight());
            this.n = iMax;
            int i2 = this.v;
            this.o = i2 / 2;
            if (this.h) {
                this.p = Math.max(i2 - this.f7295m, iMax);
            } else {
                this.p = i2 - this.f7295m;
            }
            int i3 = this.q;
            if (i3 == 3) {
                ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
            } else if (i3 == 6) {
                ViewCompat.offsetTopAndBottom(child, this.o);
            } else if (this.a && i3 == 5) {
                ViewCompat.offsetTopAndBottom(child, this.v);
            } else if (i3 == 4) {
                ViewCompat.offsetTopAndBottom(child, this.p);
            } else if (i3 == 1 || i3 == 2) {
                ViewCompat.offsetTopAndBottom(child, top - child.getTop());
            }
            if (this.r == null) {
                this.r = ViewDragHelper.create(parent, this.D);
            }
            this.w = new WeakReference<>(child);
            this.x = new WeakReference<>(findScrollingChild(child));
            LJI();
            return true;
        } catch (Exception e) {
            String strLJFF = "olaychi1";
            CatcherTrace.reportThrowable(e, "c.b.a.sh.y.biz.po.beh.BottomSheetBehavior", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.efx);
                Intrinsics.checkNotNull(viewGroup);
                strLJFF = LJFF(viewGroup);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.y.biz.po.beh.BottomSheetBehavior", strLJFF, "java/lang/Exception", ProfileManager.VERSION);
                strLJFF = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid state in BottomSheetBehavior: ");
            sb.append(strLJFF);
            sb.append(" Real exception: ");
            sb.append(e);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.yata.biz.popup.behavior.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference<View> weakReference = this.x;
        Intrinsics.checkNotNull(weakReference);
        if (target == weakReference.get()) {
            if (this.q != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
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
        this.f7296t = 0;
        this.u = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 != 1) {
            WeakReference<View> weakReference = this.x;
            Intrinsics.checkNotNull(weakReference);
            if (target == weakReference.get()) {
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
                } else if (i2 < 0 && !target.canScrollVertically(-1) && !this.e.LIZ.d) {
                    int i5 = this.p;
                    if (i4 > i5 && !this.a) {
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
                this.f7296t = i2;
                this.u = true;
                LJI();
            }
        }
    }
}
