package com.ss.android.ugc.aweme.live.view;

import X.C1EBR;
import X.C1EBS;
import X.C1EBU;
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
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.view.BottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public boolean A;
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
    public ViewDragHelper f11066m;
    public boolean n;
    public int o;
    public boolean p;
    public int q;
    public WeakReference<V> r;
    public WeakReference<View> s;

    /* renamed from: t, reason: collision with root package name */
    public C1EBU f11067t;
    public VelocityTracker u;
    public int v;
    public int w;
    public boolean x;
    public Map<View, Integer> y;
    public final C1EBR z;

    public final int getExpandedOffset() {
        if (this.a) {
            return this.g;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EBR] */
    public BottomSheetBehavior() {
        this.a = true;
        this.l = 4;
        this.A = true;
        this.z = new ViewDragHelper.Callback() { // from class: X.1EBR
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.j) {
                    return bottomSheetBehavior.q;
                }
                return bottomSheetBehavior.i;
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
                View view2;
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                int i2 = bottomSheetBehavior.l;
                if (i2 == 1 || bottomSheetBehavior.x) {
                    return false;
                }
                if ((i2 == 3 && bottomSheetBehavior.v == i && (view2 = bottomSheetBehavior.s.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.r) == null || reference.get() != view) {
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
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.j) {
                    i3 = bottomSheetBehavior.q;
                } else {
                    i3 = bottomSheetBehavior.i;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i = 0;
                int i2 = 6;
                if (f2 < 0.0f) {
                    BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                    if (bottomSheetBehavior.a) {
                        i = bottomSheetBehavior.g;
                    } else {
                        int top = view.getTop();
                        int i3 = this.LIZ.h;
                        if (top > i3) {
                            i = i3;
                        }
                    }
                    i2 = 3;
                } else {
                    BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
                    if (!bottomSheetBehavior2.j || !bottomSheetBehavior2.shouldHide(view, f2) || (view.getTop() <= this.LIZ.i && Math.abs(f) >= Math.abs(f2))) {
                        if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                            i = this.LIZ.i;
                        } else {
                            int top2 = view.getTop();
                            BottomSheetBehavior bottomSheetBehavior3 = this.LIZ;
                            if (bottomSheetBehavior3.a) {
                                if (Math.abs(top2 - bottomSheetBehavior3.g) < Math.abs(top2 - this.LIZ.i)) {
                                    i = this.LIZ.g;
                                    i2 = 3;
                                } else {
                                    i = this.LIZ.i;
                                }
                            } else {
                                int i4 = bottomSheetBehavior3.h;
                                if (top2 < i4) {
                                    if (top2 < Math.abs(top2 - bottomSheetBehavior3.i)) {
                                        i2 = 3;
                                    } else {
                                        i = this.LIZ.h;
                                    }
                                } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.LIZ.i)) {
                                    i = this.LIZ.h;
                                } else {
                                    i = this.LIZ.i;
                                }
                            }
                        }
                        i2 = 4;
                    } else {
                        i = this.LIZ.q;
                        i2 = 5;
                    }
                }
                if (this.LIZ.f11066m.settleCapturedViewAt(view.getLeft(), i)) {
                    this.LIZ.setStateInternal(2);
                    BottomSheetBehavior bottomSheetBehavior4 = this.LIZ;
                    Objects.requireNonNull(bottomSheetBehavior4);
                    ViewCompat.postOnAnimation(view, new C1EBS(bottomSheetBehavior4, view, i2));
                    return;
                }
                this.LIZ.setStateInternal(i2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public final void dispatchOnSlide(int i) {
        C1EBU c1ebu;
        V v = this.r.get();
        if (v != null && (c1ebu = this.f11067t) != null) {
            if (i > this.i) {
                c1ebu.LIZ(v);
            } else {
                c1ebu.LIZ(v);
            }
        }
    }

    public final View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view) && (view instanceof RecyclerView)) {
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
        C1EBU c1ebu;
        if (this.l != i) {
            this.l = i;
            if (i != 6 && i != 3) {
                if (i == 5 || i == 4) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            V v = this.r.get();
            if (v != null && (c1ebu = this.f11067t) != null) {
                c1ebu.LIZIZ(v, i);
            }
        }
    }

    public final void setState(final int i) {
        if (i != this.l) {
            WeakReference<V> weakReference = this.r;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.j && i == 5)) {
                    this.l = i;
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBT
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
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.r;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                ViewGroup viewGroup = (ViewGroup) parent;
                int childCount = viewGroup.getChildCount();
                if (z) {
                    if (this.y != null) {
                        return;
                    } else {
                        this.y = new HashMap(childCount);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != this.r.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.y;
                            if (map != null && map.containsKey(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                                ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.y.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).intValue());
                            }
                        } else {
                            this.y.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
                            ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 4);
                        }
                    }
                }
                if (!z) {
                    this.y = null;
                }
            }
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EBc
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new BottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new BottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final BottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new BottomSheetBehavior.SavedState(parcel, classLoader);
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
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.l);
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

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.i;
        } else if (i == 6) {
            expandedOffset = this.h;
            if (this.a && expandedOffset <= (i2 = this.g)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.j && i == 5) {
            expandedOffset = this.q;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (this.f11066m.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new C1EBS(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EBR] */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.a = true;
        this.l = 4;
        this.A = true;
        this.z = new ViewDragHelper.Callback() { // from class: X.1EBR
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.j) {
                    return bottomSheetBehavior.q;
                }
                return bottomSheetBehavior.i;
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
                View view2;
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                int i22 = bottomSheetBehavior.l;
                if (i22 == 1 || bottomSheetBehavior.x) {
                    return false;
                }
                if ((i22 == 3 && bottomSheetBehavior.v == i2 && (view2 = bottomSheetBehavior.s.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.r) == null || reference.get() != view) {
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
                BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.j) {
                    i3 = bottomSheetBehavior.q;
                } else {
                    i3 = bottomSheetBehavior.i;
                }
                return MathUtils.clamp(i2, expandedOffset, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int i2 = 0;
                int i22 = 6;
                if (f2 < 0.0f) {
                    BottomSheetBehavior bottomSheetBehavior = this.LIZ;
                    if (bottomSheetBehavior.a) {
                        i2 = bottomSheetBehavior.g;
                    } else {
                        int top = view.getTop();
                        int i3 = this.LIZ.h;
                        if (top > i3) {
                            i2 = i3;
                        }
                    }
                    i22 = 3;
                } else {
                    BottomSheetBehavior bottomSheetBehavior2 = this.LIZ;
                    if (!bottomSheetBehavior2.j || !bottomSheetBehavior2.shouldHide(view, f2) || (view.getTop() <= this.LIZ.i && Math.abs(f) >= Math.abs(f2))) {
                        if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                            i2 = this.LIZ.i;
                        } else {
                            int top2 = view.getTop();
                            BottomSheetBehavior bottomSheetBehavior3 = this.LIZ;
                            if (bottomSheetBehavior3.a) {
                                if (Math.abs(top2 - bottomSheetBehavior3.g) < Math.abs(top2 - this.LIZ.i)) {
                                    i2 = this.LIZ.g;
                                    i22 = 3;
                                } else {
                                    i2 = this.LIZ.i;
                                }
                            } else {
                                int i4 = bottomSheetBehavior3.h;
                                if (top2 < i4) {
                                    if (top2 < Math.abs(top2 - bottomSheetBehavior3.i)) {
                                        i22 = 3;
                                    } else {
                                        i2 = this.LIZ.h;
                                    }
                                } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.LIZ.i)) {
                                    i2 = this.LIZ.h;
                                } else {
                                    i2 = this.LIZ.i;
                                }
                            }
                        }
                        i22 = 4;
                    } else {
                        i2 = this.LIZ.q;
                        i22 = 5;
                    }
                }
                if (this.LIZ.f11066m.settleCapturedViewAt(view.getLeft(), i2)) {
                    this.LIZ.setStateInternal(2);
                    BottomSheetBehavior bottomSheetBehavior4 = this.LIZ;
                    Objects.requireNonNull(bottomSheetBehavior4);
                    ViewCompat.postOnAnimation(view, new C1EBS(bottomSheetBehavior4, view, i22));
                    return;
                }
                this.LIZ.setStateInternal(i22);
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
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        if (this.a != z) {
            this.a = z;
            if (this.r != null) {
                if (z) {
                    this.i = Math.max(this.q - this.f, this.g);
                } else {
                    this.i = this.q - this.f;
                }
            }
            setStateInternal((this.a && this.l == 6) ? 3 : this.l);
        }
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

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!this.A || !v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.l == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.f11066m;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.v = -1;
            VelocityTracker velocityTracker = this.u;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.u = null;
            }
        }
        if (this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        this.u.addMovement(motionEvent);
        if (actionMasked == 2 && !this.n && Math.abs(this.w - motionEvent.getY()) > this.f11066m.getTouchSlop()) {
            this.f11066m.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.n;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z;
        View view;
        ViewDragHelper viewDragHelper;
        if (!this.A) {
            return false;
        }
        if (!v.isShown()) {
            this.n = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        View view2 = null;
        if (actionMasked == 0) {
            this.v = -1;
            VelocityTracker velocityTracker = this.u;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.u = null;
            }
        }
        if (this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        this.u.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.x = false;
                this.v = -1;
                if (this.n) {
                    this.n = false;
                    return false;
                }
            }
        } else {
            int x = (int) motionEvent.getX();
            this.w = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.s;
            if (weakReference != null && (view = weakReference.get()) != null && coordinatorLayout.isPointInChildBounds(view, x, this.w)) {
                this.v = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.x = true;
            }
            if (this.v == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.w)) {
                z = true;
            } else {
                z = false;
            }
            this.n = z;
        }
        if (!this.n && (viewDragHelper = this.f11066m) != null && viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.s;
        if (weakReference2 != null) {
            view2 = weakReference2.get();
        }
        boolean zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY());
        if (actionMasked != 2 || view2 == null || this.n || this.l == 1 || zIsPointInChildBounds || this.f11066m == null || Math.abs(this.w - motionEvent.getY()) <= this.f11066m.getTouchSlop()) {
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
        if (this.f11066m == null) {
            this.f11066m = ViewDragHelper.create(coordinatorLayout, this.z);
        }
        this.r = new WeakReference<>(v);
        this.s = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9) {
        /*
            r5 = this;
            boolean r0 = r5.A
            if (r0 != 0) goto L5
            return
        L5:
            int r1 = r7.getTop()
            int r0 = r5.getExpandedOffset()
            r4 = 3
            if (r1 != r0) goto L14
            r5.setStateInternal(r4)
        L13:
            return
        L14:
            java.lang.ref.WeakReference<android.view.View> r0 = r5.s
            java.lang.Object r0 = r0.get()
            if (r8 != r0) goto L13
            boolean r0 = r5.p
            if (r0 == 0) goto L13
            int r0 = r5.o
            r2 = 0
            if (r0 <= 0) goto L48
            int r3 = r5.getExpandedOffset()
        L29:
            androidx.customview.widget.ViewDragHelper r1 = r5.f11066m
            int r0 = r7.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r7, r0, r3)
            if (r0 == 0) goto L44
            r0 = 2
            r5.setStateInternal(r0)
            X.1EBS r0 = new X.1EBS
            r0.<init>(r5, r7, r4)
            androidx.core.view.ViewCompat.postOnAnimation(r7, r0)
        L41:
            r5.p = r2
            return
        L44:
            r5.setStateInternal(r4)
            goto L41
        L48:
            boolean r0 = r5.j
            if (r0 == 0) goto L6b
            android.view.VelocityTracker r3 = r5.u
            if (r3 != 0) goto L5b
            r0 = 0
        L51:
            boolean r0 = r5.shouldHide(r7, r0)
            if (r0 == 0) goto L6b
            int r3 = r5.q
            r4 = 5
            goto L29
        L5b:
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r5.b
            r3.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r5.u
            int r0 = r5.v
            float r0 = r1.getYVelocity(r0)
            goto L51
        L6b:
            int r0 = r5.o
            if (r0 != 0) goto Lb5
            int r3 = r7.getTop()
            boolean r0 = r5.a
            if (r0 == 0) goto L8b
            int r0 = r5.g
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r5.i
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 >= r0) goto Lb8
            int r3 = r5.g
            goto L29
        L8b:
            int r0 = r5.h
            if (r3 >= r0) goto L9b
            int r0 = r5.i
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            if (r3 >= r0) goto Lad
            r3 = 0
            goto L29
        L9b:
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r5.i
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 >= r0) goto Lb2
            int r3 = r5.h
            goto Laf
        Lad:
            int r3 = r5.h
        Laf:
            r4 = 6
            goto L29
        Lb2:
            int r3 = r5.i
            goto Lba
        Lb5:
            int r3 = r5.i
            goto Lba
        Lb8:
            int r3 = r5.i
        Lba:
            r4 = 4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (!this.A || view != this.s.get()) {
            return false;
        }
        if (this.l == 3 && !super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        if (!this.A) {
            return false;
        }
        this.o = 0;
        this.p = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (this.A && i3 != 1 && view == this.s.get()) {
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
}
