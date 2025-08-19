package com.bytedance.ies.bullet.container.popup.ui.draggable;

import X.C1552560qOZ;
import X.C2281601ECd;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.ui.AnimController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public int A;
    public C2281601ECd B;
    public boolean C;
    public int D;
    public boolean E;
    public int F;
    public int G;
    public WeakReference<V> H;
    public WeakReference<View> I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList<BottomSheetCallback> f7565J;
    public VelocityTracker K;
    public int L;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7566O;
    public boolean P;
    public Map<View, Integer> Q;
    public final C1552560qOZ R;
    public AnimController S;
    public int a;
    public boolean b;
    public final float c;
    public int d;
    public boolean e;
    public int f;
    public boolean g;
    public BottomSheetBehavior<V>.c h;
    public ValueAnimator i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f7567m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7568t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    /* loaded from: classes26.dex */
    public static abstract class BottomSheetCallback {
        public void onBottomSheetChangeMarginTop(View view, int i) {
        }

        public void onBottomSheetDismissed() {
        }

        public void onBottomSheetSizeChanged(View view) {
        }

        public void onEnterInProgressUpdate(float f) {
        }

        public void onExitOutProgressUpdate(float f) {
        }

        public abstract void onSlide(View view, float f);

        public abstract void onStateChanged(View view, int i);

        public void onStateUpdate(View view, int i) {
        }
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.k;
        }
        return this.j;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.H = null;
        this.B = null;
    }

    public BottomSheetBehavior() {
        this.b = true;
        this.f7567m = 0.5f;
        this.q = true;
        this.z = 5;
        this.A = 4;
        this.f7565J = new ArrayList<>();
        this.R = new C1552560qOZ(this);
    }

    public final void calculateCollapsedOffset() {
        int iMax;
        if (this.e) {
            iMax = Math.max(this.f, this.G - ((this.F * 9) / 16));
        } else {
            iMax = this.d;
        }
        if (this.b) {
            this.n = Math.max(this.G - iMax, this.k);
        } else {
            this.n = this.G - iMax;
        }
    }

    public class c implements Runnable {
        public CallbackRunnable _d_p;
        public final View a;
        public boolean b;
        public int c;

        /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r10 = this;
                com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior r0 = com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.this
                X.1ECd r4 = r0.B
                r2 = 0
                if (r4 == 0) goto L78
                int r0 = r4.LIZ
                r3 = 2
                if (r0 != r3) goto L6c
                android.widget.OverScroller r0 = r4.LJIILL
                boolean r9 = r0.computeScrollOffset()
                android.widget.OverScroller r0 = r4.LJIILL
                int r7 = r0.getCurrX()
                android.widget.OverScroller r0 = r4.LJIILL
                int r6 = r0.getCurrY()
                android.view.View r0 = r4.LJIIZILJ
                int r0 = r0.getLeft()
                int r8 = r7 - r0
                android.view.View r0 = r4.LJIIZILJ
                int r0 = r0.getTop()
                int r5 = r6 - r0
                if (r8 == 0) goto L35
                android.view.View r0 = r4.LJIIZILJ
                androidx.core.view.ViewCompat.offsetLeftAndRight(r0, r8)
            L35:
                if (r5 == 0) goto L43
                X.1ECh r1 = r4.LJIILLIIL
                android.view.View r0 = r4.LJIIZILJ
                r1.LIZ(r5, r0)
                android.view.View r0 = r4.LJIIZILJ
                androidx.core.view.ViewCompat.offsetTopAndBottom(r0, r5)
            L43:
                if (r8 != 0) goto L47
                if (r5 == 0) goto L4e
            L47:
                X.1ECh r1 = r4.LJIILLIIL
                android.view.View r0 = r4.LJIIZILJ
                r1.LIZJ(r0, r6, r5)
            L4e:
                if (r9 == 0) goto L65
                android.widget.OverScroller r0 = r4.LJIILL
                int r0 = r0.getFinalX()
                if (r7 != r0) goto L6c
                android.widget.OverScroller r0 = r4.LJIILL
                int r0 = r0.getFinalY()
                if (r6 != r0) goto L6c
                android.widget.OverScroller r0 = r4.LJIILL
                r0.abortAnimation()
            L65:
                android.view.ViewGroup r1 = r4.LJIJI
                X.1ECg r0 = r4.LJIJJLI
                t.TimonTransmit.android_view_View_post(r1, r0)
            L6c:
                int r0 = r4.LIZ
                if (r0 != r3) goto L78
                android.view.View r0 = r10.a
                androidx.core.view.ViewCompat.postOnAnimation(r0, r10)
            L75:
                r10.b = r2
                return
            L78:
                com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior r1 = com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.this
                int r0 = r10.c
                r1.setStateInternal(r0)
                goto L75
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.c.run():void");
        }

        public c(View view, int i) {
            this.a = view;
            this.c = i;
        }
    }

    public final void LJFF(BottomSheetCallback bottomSheetCallback) {
        if (!this.f7565J.contains(bottomSheetCallback)) {
            this.f7565J.add(bottomSheetCallback);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.H = null;
        this.B = null;
    }

    public final void setFitToContents(boolean z) {
        int i;
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.H != null) {
            calculateCollapsedOffset();
        }
        if (this.b && this.A == 6) {
            i = 3;
        } else {
            i = this.A;
        }
        setStateInternal(i);
    }

    public final void setHideable(boolean z) {
        if (this.o != z) {
            this.o = z;
            if (!z && this.A == 5) {
                setState(4);
            }
        }
    }

    public final void setState(int i) {
        if (4 == this.A) {
            return;
        }
        if (this.H == null) {
            this.A = 4;
        } else {
            LJIIIIZZ(4);
        }
    }

    public static <V extends View> BottomSheetBehavior<V> LJI(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) behavior;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public final void LJIIIIZZ(final int i) {
        final V v = this.H.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1ECf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.LJII(i, v);
                }
            });
        } else {
            LJII(i, v);
        }
    }

    public final View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if ((view instanceof CoordinatorLayout) && this.P) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i));
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
            return null;
        }
        return null;
    }

    public final void setPeekHeight(int i) {
        V v;
        if (i == -1) {
            if (!this.e) {
                this.e = true;
            } else {
                return;
            }
        } else {
            if (!this.e && this.d == i) {
                return;
            }
            this.e = false;
            this.d = Math.max(0, i);
        }
        if (this.H != null) {
            calculateCollapsedOffset();
            if (this.A == 4 && (v = this.H.get()) != null) {
                v.requestLayout();
            }
        }
    }

    public final void dispatchOnSlide(int i) {
        float f;
        float expandedOffset;
        V v = this.H.get();
        AnimController animController = this.S;
        if (animController != null && animController.LIZ == AnimController.AnimProcessType.DONE) {
            v.getLayoutParams().height = this.G - i;
            v.requestLayout();
        } else if (v == null) {
            return;
        }
        if (!this.f7565J.isEmpty()) {
            int i2 = this.n;
            if (i <= i2 && i2 != getExpandedOffset()) {
                int i3 = this.n;
                f = i3 - i;
                expandedOffset = i3 - getExpandedOffset();
            } else {
                int i4 = this.n;
                f = i4 - i;
                expandedOffset = this.G - i4;
            }
            float f2 = f / expandedOffset;
            for (int i5 = 0; i5 < this.f7565J.size(); i5++) {
                this.f7565J.get(i5).onSlide(v, f2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0050 A[LOOP:1: B:23:0x0048->B:25:0x0050, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStateInternal(int r6) {
        /*
            r5 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r5.H
            r4 = 0
            if (r0 == 0) goto L24
            r2 = 0
        L6:
            java.util.ArrayList<com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback> r0 = r5.f7565J
            int r0 = r0.size()
            if (r2 >= r0) goto L24
            java.util.ArrayList<com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback> r0 = r5.f7565J
            java.lang.Object r1 = r0.get(r2)
            com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback r1 = (com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback) r1
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r5.H
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            r1.onStateUpdate(r0, r6)
            int r2 = r2 + 1
            goto L6
        L24:
            int r0 = r5.A
            if (r0 != r6) goto L29
            return
        L29:
            r5.z = r0
            r5.A = r6
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r5.H
            if (r0 != 0) goto L32
            return
        L32:
            java.lang.Object r3 = r0.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 != 0) goto L3b
            return
        L3b:
            r2 = 3
            r1 = 1
            if (r6 != r2) goto L5e
            r5.updateImportantForAccessibility(r1)
        L42:
            boolean r0 = r5.g
            if (r0 == r1) goto L48
            r5.g = r1
        L48:
            java.util.ArrayList<com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback> r0 = r5.f7565J
            int r0 = r0.size()
            if (r4 >= r0) goto L72
            java.util.ArrayList<com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback> r0 = r5.f7565J
            java.lang.Object r0 = r0.get(r4)
            com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback r0 = (com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback) r0
            r0.onStateChanged(r3, r6)
            int r4 = r4 + 1
            goto L48
        L5e:
            r0 = 6
            if (r6 == r0) goto L6d
            r0 = 5
            if (r6 == r0) goto L6d
            r0 = 4
            if (r6 == r0) goto L6d
            r0 = 2
            if (r6 == r0) goto L48
            if (r6 != r2) goto L70
            goto L42
        L6d:
            r5.updateImportantForAccessibility(r4)
        L70:
            r1 = 0
            goto L42
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.setStateInternal(int):void");
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.H;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int childCount = viewGroup.getChildCount();
        if (z) {
            if (this.Q == null) {
                this.Q = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this.H.get() && z) {
                this.Q.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
            }
        }
        if (!z) {
            this.Q = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1ECe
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
        public final int b;
        public final int c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public SavedState(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.a = bottomSheetBehavior.A;
            this.b = bottomSheetBehavior.d;
            this.c = bottomSheetBehavior.s;
            this.d = bottomSheetBehavior.b;
            this.e = bottomSheetBehavior.o;
            this.f = bottomSheetBehavior.p;
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            boolean z;
            boolean z2;
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            if (parcel.readInt() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.d = z;
            if (parcel.readInt() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.e = z2;
            this.f = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeInt(this.f ? 1 : 0);
        }
    }

    public final void LJII(int i, View view) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.n;
        } else if (i == 6) {
            expandedOffset = this.l;
            if (this.b && expandedOffset <= (i2 = this.k)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.o && i == 5) {
            expandedOffset = this.G;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        LJIIIZ(view, i, expandedOffset, false);
    }

    public final boolean shouldHide(View view, float f) {
        int iMax;
        if (this.p) {
            return true;
        }
        if ((this.z == 3 && view.getTop() - this.j >= this.w) || (this.z == 4 && view.getTop() - this.n >= this.v)) {
            return true;
        }
        if (view.getTop() < this.n) {
            return false;
        }
        if (this.e) {
            iMax = Math.max(this.f, this.G - ((this.F * 9) / 16));
        } else {
            iMax = this.d;
        }
        if (Math.abs((view.getTop() + (f * 0.1f)) - this.n) / iMax > 0.5f) {
            return true;
        }
        return false;
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.b = true;
        this.f7567m = 0.5f;
        this.q = true;
        this.z = 5;
        this.A = 4;
        this.f7565J = new ArrayList<>();
        this.R = new C1552560qOZ(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.i.addUpdateListener(new AUListenerS205S0100000_20(this, 14));
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            setPeekHeight(i);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        setHideable(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setFitToContents(true);
        this.p = false;
        this.q = true;
        this.a = 0;
        this.f7567m = 0.5f;
        if (this.H != null) {
            this.l = (int) (this.G * (1.0f - 0.5f));
        }
        this.j = 0;
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.d = savedState.b;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = savedState.d;
            }
            if (i == -1 || (i & 4) == 4) {
                this.o = savedState.e;
            }
            if (i == -1 || (i & 8) == 8) {
                this.p = savedState.f;
            }
        }
        int i2 = savedState.a;
        if (i2 != 1 && i2 != 2) {
            this.A = i2;
        } else {
            this.A = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.H == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            this.H = new WeakReference<>(v);
            if (ViewCompat.getImportantForAccessibility(v) == 0) {
                ViewCompat.setImportantForAccessibility(v, 1);
            }
        }
        if (this.B == null) {
            this.B = new C2281601ECd(coordinatorLayout.getContext(), coordinatorLayout, this.R);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.F = coordinatorLayout.getWidth();
        int height = coordinatorLayout.getHeight();
        this.G = height;
        int i2 = this.s;
        if (i2 > 0) {
            this.j = height - i2;
        } else {
            this.j = 0;
        }
        this.k = Math.max(0, height - v.getHeight());
        this.l = (int) (this.G * (1.0f - this.f7567m));
        calculateCollapsedOffset();
        int i3 = this.A;
        if (i3 == 3) {
            ViewCompat.offsetTopAndBottom(v, getExpandedOffset());
        } else if (i3 == 6) {
            ViewCompat.offsetTopAndBottom(v, this.l);
        } else if (this.o && i3 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.G);
        } else if (i3 == 4) {
            ViewCompat.offsetTopAndBottom(v, this.n);
        } else if (i3 == 1 || i3 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        this.I = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017c  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r20, V r21, android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x007f, code lost:
    
        r7.LJIIJ();
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f3  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r16, V r17, android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r5.LJIIIZ(r4, r9, (int) r5.LJIIJJI.getXVelocity(r5.LIZJ), (int) r5.LJIIJJI.getYVelocity(r5.LIZJ)) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(android.view.View r7, int r8, int r9, boolean r10) {
        /*
            r6 = this;
            r3 = 0
            if (r10 == 0) goto L51
            X.1ECd r5 = r6.B
            int r4 = r7.getLeft()
            boolean r0 = r5.LJIJ
            if (r0 == 0) goto L74
            android.view.VelocityTracker r1 = r5.LJIIJJI
            int r0 = r5.LIZJ
            float r0 = r1.getXVelocity(r0)
            int r2 = (int) r0
            android.view.VelocityTracker r1 = r5.LJIIJJI
            int r0 = r5.LIZJ
            float r0 = r1.getYVelocity(r0)
            int r0 = (int) r0
            boolean r0 = r5.LJIIIZ(r4, r9, r2, r0)
            if (r0 == 0) goto L6d
        L25:
            r0 = 2
            r6.setStateInternal(r0)
            r2 = 1
            if (r8 == r0) goto L36
            r0 = 3
            if (r8 != r0) goto L30
            r3 = 1
        L30:
            boolean r0 = r6.g
            if (r0 == r3) goto L36
            r6.g = r3
        L36:
            com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior<V>$c r0 = r6.h
            if (r0 != 0) goto L41
            com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$c r0 = new com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$c
            r0.<init>(r7, r8)
            r6.h = r0
        L41:
            com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior<V>$c r1 = r6.h
            boolean r0 = r1.b
            if (r0 != 0) goto L71
            r1.c = r8
            androidx.core.view.ViewCompat.postOnAnimation(r7, r1)
            com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior<V>$c r0 = r6.h
            r0.b = r2
            return
        L51:
            X.1ECd r2 = r6.B
            int r1 = r7.getLeft()
            r2.LJIIZILJ = r7
            r0 = -1
            r2.LIZJ = r0
            boolean r0 = r2.LJIIIZ(r1, r9, r3, r3)
            if (r0 != 0) goto L25
            int r0 = r2.LIZ
            if (r0 != 0) goto L6d
            android.view.View r0 = r2.LJIIZILJ
            if (r0 == 0) goto L6d
            r0 = 0
            r2.LJIIZILJ = r0
        L6d:
            r6.setStateInternal(r8)
            return
        L71:
            r1.c = r8
            return
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.LJIIIZ(android.view.View, int, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.View r7, int r8) {
        /*
            r4 = this;
            int r1 = r6.getTop()
            int r0 = r4.getExpandedOffset()
            r3 = 3
            if (r1 != r0) goto Lf
            r4.setStateInternal(r3)
            return
        Lf:
            java.lang.ref.WeakReference<android.view.View> r0 = r4.I
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r0.get()
            if (r7 != r0) goto L2d
            boolean r0 = r4.E
            if (r0 == 0) goto L2d
            int r0 = r4.D
            if (r0 <= 0) goto L31
            boolean r0 = r4.b
            if (r0 == 0) goto L2e
            int r1 = r4.k
        L27:
            r0 = 0
            r4.LJIIIZ(r6, r3, r1, r0)
            r4.E = r0
        L2d:
            return
        L2e:
            int r1 = r4.j
            goto L27
        L31:
            boolean r0 = r4.o
            if (r0 == 0) goto L54
            android.view.VelocityTracker r2 = r4.K
            if (r2 != 0) goto L44
            r0 = 0
        L3a:
            boolean r0 = r4.shouldHide(r6, r0)
            if (r0 == 0) goto L54
            int r1 = r4.G
            r3 = 5
            goto L27
        L44:
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r4.c
            r2.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r4.K
            int r0 = r4.L
            float r0 = r1.getYVelocity(r0)
            goto L3a
        L54:
            int r0 = r4.D
            if (r0 != 0) goto L8b
            int r2 = r6.getTop()
            boolean r0 = r4.b
            if (r0 == 0) goto L74
            int r0 = r4.k
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.n
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto L95
            int r1 = r4.k
            goto L27
        L74:
            int r0 = r4.j
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r4.n
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r1 >= r0) goto L88
            int r1 = r4.j
            goto L27
        L88:
            int r1 = r4.n
            goto L97
        L8b:
            boolean r0 = r4.b
            if (r0 == 0) goto L92
            int r1 = r4.n
            goto L97
        L92:
            int r1 = r4.n
            goto L97
        L95:
            int r1 = r4.n
        L97:
            r3 = 4
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.I;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        if (this.A == 3 && !super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.I = new WeakReference<>(view2);
        this.D = 0;
        this.E = false;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        View view2;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.I;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view != view2) {
            return;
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
                if (!this.q) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.n;
            if (i4 > i5 && !this.o) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.offsetTopAndBottom(v, -i6);
                setStateInternal(4);
            } else {
                if (!this.q) {
                    return;
                }
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.D = i2;
        this.E = true;
    }
}
