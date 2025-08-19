package com.bytedance.android.livesdk.pannel;

import X.AnonymousClass1847;
import X.C1ECC;
import X.C1ECD;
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
import com.bytedance.android.livesdk.pannel.BottomSheetBehavior;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class BottomSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    public int A;
    public boolean B;
    public boolean C;
    public Map<View, Integer> D;
    public final C1ECC E;
    public boolean g;
    public final float h;
    public int i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6889m;
    public int n;
    public int o;
    public int p;
    public ViewDragHelper q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6890t;
    public int u;
    public WeakReference<V> v;
    public WeakReference<View> w;
    public WeakReference<ViewParent> x;
    public VelocityTracker y;
    public int z;

    public final int getExpandedOffset() {
        if (this.g) {
            return this.f6889m;
        }
        return 0;
    }

    public final boolean LJI() {
        if (this.e.LIZ() && this.e.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final void dispatchOnSlide(int i) {
        AnonymousClass1847 anonymousClass1847;
        WeakReference<V> weakReference = this.v;
        if (weakReference == null) {
            Intrinsics.throwNpe();
        }
        V v = weakReference.get();
        if (v != null && (anonymousClass1847 = this.b) != null) {
            if (i > this.o) {
                int i2 = this.o;
                anonymousClass1847.LIZ(v, (i2 - i) / (this.u - i2));
            } else {
                int i3 = this.o;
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
            this.o = this.u - i;
        }
        if (this.p == 4 && (weakReference = this.v) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        AnonymousClass1847 anonymousClass1847;
        if (this.p != i) {
            this.p = i;
            if (i != 6 && i != 3) {
                if (i == 5 || i == 4) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            WeakReference<V> weakReference = this.v;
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
        if (i != this.p) {
            WeakReference<V> weakReference = this.v;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.a && i == 5)) {
                    this.p = i;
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1ECG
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
        WeakReference<V> weakReference = this.v;
        if (weakReference != null) {
            V v = weakReference.get();
            if (v != null) {
                ViewParent parent = v.getParent();
                if (parent instanceof CoordinatorLayout) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int childCount = viewGroup.getChildCount();
                    if (z) {
                        if (this.D != null) {
                            return;
                        } else {
                            this.D = new HashMap(childCount);
                        }
                    }
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        Intrinsics.checkExpressionValueIsNotNull(childAt, "parent.getChildAt(i)");
                        WeakReference<V> weakReference2 = this.v;
                        if (weakReference2 == null || childAt != weakReference2.get()) {
                            if (!z) {
                                Map<View, Integer> map = this.D;
                                if (map != null && map.containsKey(childAt)) {
                                    Map<View, Integer> map2 = this.D;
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
                                Map<View, Integer> map3 = this.D;
                                if (map3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                                ViewCompat.setImportantForAccessibility(childAt, 4);
                            }
                        }
                    }
                    if (!z) {
                        this.D = null;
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
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.p);
    }

    public final boolean shouldHide(View view, float f) {
        if (this.c) {
            float f2 = f * 0.1f;
            if (f2 > LivePhotoEditExperiments.DEFAULT) {
                return true;
            }
            if (f2 >= -30 && (this.u - (view.getTop() + f2)) / view.getHeight() < 0.5f) {
                return true;
            }
            return false;
        }
        if (view.getTop() >= this.o && Math.abs((view.getTop() + (f * 0.1f)) - this.o) / this.i > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.o;
        } else if (i == 6) {
            expandedOffset = this.n;
            if (this.g && expandedOffset <= (i2 = this.f6889m)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.a && i == 5) {
            expandedOffset = this.u;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        ViewDragHelper viewDragHelper = this.q;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new C1ECD(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1ECC] */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        this.g = true;
        this.p = 4;
        this.E = new ViewDragHelper.Callback() { // from class: X.1ECC
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.a) {
                    return bottomSheetBehavior.u;
                }
                return bottomSheetBehavior.o;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i3) {
                if (i3 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean tryCaptureView(android.view.View r6, int r7) {
                /*
                    r5 = this;
                    com.bytedance.android.livesdk.pannel.BottomSheetBehavior r2 = r5.LIZ
                    int r1 = r2.p
                    r4 = 0
                    r0 = 1
                    if (r1 == r0) goto L16
                    boolean r0 = r2.B
                    if (r0 != 0) goto L10
                    boolean r0 = r2.C
                    if (r0 == 0) goto L17
                L10:
                    boolean r0 = r2.LJI()
                    if (r0 != 0) goto L17
                L16:
                    return r4
                L17:
                    com.bytedance.android.livesdk.pannel.BottomSheetBehavior r2 = r5.LIZ
                    int r1 = r2.p
                    r0 = 3
                    if (r1 != r0) goto L60
                    int r0 = r2.z
                    if (r0 != r7) goto L60
                    java.lang.ref.WeakReference<android.view.View> r0 = r2.w
                    if (r0 != 0) goto L29
                    kotlin.jvm.internal.Intrinsics.throwNpe()
                L29:
                    java.lang.Object r3 = r0.get()
                    android.view.View r3 = (android.view.View) r3
                    com.bytedance.android.livesdk.pannel.BottomSheetBehavior r0 = r5.LIZ
                    boolean r0 = r0.LJI()
                    r2 = -1
                    if (r0 == 0) goto L5e
                    com.bytedance.android.livesdk.pannel.BottomSheetBehavior r0 = r5.LIZ
                    java.lang.ref.WeakReference<android.view.ViewParent> r0 = r0.x
                    if (r0 != 0) goto L41
                    kotlin.jvm.internal.Intrinsics.throwNpe()
                L41:
                    java.lang.Object r1 = r0.get()
                    android.view.ViewParent r1 = (android.view.ViewParent) r1
                    if (r1 == 0) goto L5e
                    boolean r0 = r1 instanceof android.view.ViewGroup
                    if (r0 == 0) goto L5e
                    android.view.View r1 = (android.view.View) r1
                    boolean r1 = r1.canScrollVertically(r2)
                L53:
                    if (r3 == 0) goto L60
                    boolean r0 = r3.canScrollVertically(r2)
                    if (r0 != 0) goto L5d
                    if (r1 == 0) goto L60
                L5d:
                    return r4
                L5e:
                    r1 = 0
                    goto L53
                L60:
                    com.bytedance.android.livesdk.pannel.BottomSheetBehavior r0 = r5.LIZ
                    java.lang.ref.WeakReference<V extends android.view.View> r0 = r0.v
                    if (r0 == 0) goto L16
                    java.lang.Object r0 = r0.get()
                    if (r0 != r6) goto L16
                    r4 = 1
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1ECC.tryCaptureView(android.view.View, int):boolean");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i3, int i4) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i3, int i4) {
                int i5;
                int expandedOffset = this.LIZ.getExpandedOffset();
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.a) {
                    i5 = bottomSheetBehavior.u;
                } else {
                    i5 = bottomSheetBehavior.o;
                }
                return MathUtils.clamp(i3, expandedOffset, i5);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                byte b;
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                int i3 = 0;
                if (bottomSheetBehavior.c) {
                    if (bottomSheetBehavior.shouldHide(view, f2)) {
                        i3 = this.LIZ.u;
                        b = (byte) 5;
                    } else {
                        BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
                        if (bottomSheetBehavior2.g) {
                            i3 = bottomSheetBehavior2.f6889m;
                        }
                        b = (byte) 3;
                    }
                } else if (f2 < 0.0f) {
                    if (bottomSheetBehavior.g) {
                        i3 = bottomSheetBehavior.f6889m;
                        b = (byte) 3;
                    } else {
                        int top = view.getTop();
                        int i4 = this.LIZ.n;
                        if (top > i4) {
                            b = (byte) 6;
                            i3 = i4;
                        } else {
                            b = (byte) 3;
                        }
                    }
                } else if (!bottomSheetBehavior.a || !bottomSheetBehavior.shouldHide(view, f2) || (view.getTop() <= this.LIZ.o && Math.abs(f) >= Math.abs(f2))) {
                    if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                        i3 = this.LIZ.o;
                        b = (byte) 4;
                    } else {
                        int top2 = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior3 = this.LIZ;
                        if (bottomSheetBehavior3.g) {
                            if (Math.abs(top2 - bottomSheetBehavior3.f6889m) < Math.abs(top2 - this.LIZ.o)) {
                                i3 = this.LIZ.f6889m;
                                b = (byte) 3;
                            } else {
                                i3 = this.LIZ.o;
                                b = (byte) 4;
                            }
                        } else {
                            int i5 = bottomSheetBehavior3.n;
                            if (top2 < i5) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehavior3.o)) {
                                    i3 = this.LIZ.n;
                                }
                                b = (byte) 3;
                            } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.LIZ.o)) {
                                i3 = this.LIZ.n;
                            } else {
                                i3 = this.LIZ.o;
                                b = (byte) 4;
                            }
                            b = (byte) 6;
                        }
                    }
                } else {
                    i3 = this.LIZ.u;
                    b = (byte) 5;
                }
                if (b == 5) {
                    this.LIZ.setStateInternal(b);
                    return;
                }
                ViewDragHelper viewDragHelper = this.LIZ.q;
                if (viewDragHelper != null && viewDragHelper.settleCapturedViewAt(view.getLeft(), i3)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new C1ECD(this.LIZ, view, b));
                } else {
                    this.LIZ.setStateInternal(b);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i3, int i4, int i5, int i6) {
                this.LIZ.dispatchOnSlide(i4);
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
            if (this.v != null) {
                this.o = Math.max(this.u - this.l, this.f6889m);
            }
            if (this.g && this.p == 6) {
                i = 3;
            } else {
                i = this.p;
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
            this.p = i;
        } else {
            this.p = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (v == null) {
            Intrinsics.throwNpe();
        }
        if (v.isShown()) {
            int actionMasked = motionEvent.getActionMasked();
            if (this.p == 1 && actionMasked == 0) {
                return true;
            }
            ViewDragHelper viewDragHelper = this.q;
            if (viewDragHelper != null) {
                viewDragHelper.processTouchEvent(motionEvent);
            }
            if (actionMasked == 0) {
                this.z = -1;
                VelocityTracker velocityTracker = this.y;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.y = null;
                }
            }
            if (this.y == null) {
                this.y = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.y;
            if (velocityTracker2 == null) {
                Intrinsics.throwNpe();
            }
            velocityTracker2.addMovement(motionEvent);
            ViewDragHelper viewDragHelper2 = this.q;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.r && Math.abs(this.A - motionEvent.getY()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            if (!this.r) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.BottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout r9, V r10, int r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.BottomSheetBehavior.onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cb  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r9, V r10, android.view.View r11, int r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.pannel.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.w;
        if (weakReference == null) {
            Intrinsics.throwNpe();
        }
        if (view == weakReference.get()) {
            if (this.p != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.s = 0;
        this.f6890t = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1) {
            WeakReference<View> weakReference = this.w;
            if (weakReference == null) {
                Intrinsics.throwNpe();
            }
            if (view == weakReference.get()) {
                if (v == null) {
                    Intrinsics.throwNpe();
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
                } else if (i2 < 0 && !view.canScrollVertically(-1) && !this.d.LIZIZ()) {
                    int i5 = this.o;
                    if (i4 > i5 && !this.a) {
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
                this.s = i2;
                this.f6890t = true;
                if (LJI() && this.p == 3 && i2 < 0 && iArr[1] == 0) {
                    this.f6890t = false;
                }
            }
        }
    }
}
