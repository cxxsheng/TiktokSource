package com.bytedance.android.livesdk.widget;

import X.AbstractC212649183o;
import X.C0WF0;
import X.C2281361EBf;
import X.InterfaceC1461790o2A;
import X.InterfaceC212660183z;
import X.RunnableC2281371EBg;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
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
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LiveBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public InterfaceC212660183z A;
    public boolean B;
    public final C2281361EBf C;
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
    public ViewDragHelper f6938m;
    public boolean n;
    public int o;
    public boolean p;
    public int q;
    public WeakReference<V> r;
    public WeakReference<View> s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC212649183o f6939t;
    public VelocityTracker u;
    public int v;
    public int w;
    public boolean x;
    public Map<View, Integer> y;
    public InterfaceC1461790o2A z;

    public final int getExpandedOffset() {
        if (this.a) {
            return this.g;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EBf] */
    public LiveBottomSheetBehavior() {
        this.a = true;
        this.l = 4;
        this.z = new InterfaceC1461790o2A() { // from class: X.1EBk
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return false;
            }
        };
        this.A = new InterfaceC212660183z() { // from class: X.1EBj
            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LJ() {
                return true;
            }
        };
        this.B = false;
        this.C = new ViewDragHelper.Callback() { // from class: X.1EBf
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                LiveBottomSheetBehavior liveBottomSheetBehavior = this.LIZ;
                if (liveBottomSheetBehavior.j) {
                    return liveBottomSheetBehavior.q;
                }
                return liveBottomSheetBehavior.i;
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
                LiveBottomSheetBehavior liveBottomSheetBehavior = this.LIZ;
                int i2 = liveBottomSheetBehavior.l;
                if (i2 == 1 || liveBottomSheetBehavior.x) {
                    return false;
                }
                if ((i2 == 3 && liveBottomSheetBehavior.v == i && (view2 = liveBottomSheetBehavior.s.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.r) == null || reference.get() != view) {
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
                LiveBottomSheetBehavior liveBottomSheetBehavior = this.LIZ;
                if (liveBottomSheetBehavior.j) {
                    i3 = liveBottomSheetBehavior.q;
                } else {
                    i3 = liveBottomSheetBehavior.i;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00db  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r6, float r7, float r8) {
                /*
                    Method dump skipped, instructions count: 232
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2281361EBf.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
        new SparseBooleanArray();
    }

    public static class LiveBottomSheetException extends RuntimeException {
        public LiveBottomSheetException(String str) {
            super(str);
        }
    }

    public final void dispatchOnSlide(int i) {
        AbstractC212649183o abstractC212649183o;
        V v = this.r.get();
        if (v != null && (abstractC212649183o = this.f6939t) != null) {
            if (i > this.i) {
                abstractC212649183o.LIZ(v, (r2 - i) / (this.q - r2));
            } else {
                abstractC212649183o.LIZ(v, (r2 - i) / (r2 - getExpandedOffset()));
            }
        }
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
        AbstractC212649183o abstractC212649183o;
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
            if (v != null && (abstractC212649183o = this.f6939t) != null) {
                abstractC212649183o.LIZIZ(v, i);
            }
        }
    }

    public final String LJFF(ViewGroup viewGroup) {
        Resources resources = viewGroup.getResources();
        if (viewGroup.getId() != -1 && resources != null && R.id._0_p_res_0x7f0ab13d != viewGroup.getId()) {
            return resources.getResourceEntryName(viewGroup.getId());
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                return LJFF((ViewGroup) childAt);
            }
            if (childAt.getId() != -1) {
                return resources.getResourceEntryName(childAt.getId());
            }
        }
        return "";
    }

    public final View findScrollingChild(View view) {
        View viewFindScrollingChild;
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewPager) {
            View viewLIZ = C0WF0.LIZ((ViewPager) view);
            if (viewLIZ == null || (viewFindScrollingChild = findScrollingChild(viewLIZ)) == null || viewFindScrollingChild.getVisibility() != 0) {
                return null;
            }
            return viewFindScrollingChild;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingChild2 = findScrollingChild(viewGroup.getChildAt(i));
                if (viewFindScrollingChild2 != null) {
                    return viewFindScrollingChild2;
                }
            }
        }
        return null;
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBi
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
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != this.r.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.y;
                            if (map != null && map.containsKey(childAt)) {
                                ViewCompat.setImportantForAccessibility(childAt, this.y.get(childAt).intValue());
                            }
                        } else {
                            this.y.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            ViewCompat.setImportantForAccessibility(childAt, 4);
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
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EBh
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new LiveBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new LiveBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final LiveBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new LiveBottomSheetBehavior.SavedState(parcel, classLoader);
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
            float f2 = f * 0.1f;
            if (f2 > 500.0f) {
                return true;
            }
            if (f2 >= -30.0f && (this.q - (view.getTop() + f2)) / view.getHeight() < 0.5f) {
                return true;
            }
            return false;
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
        if (this.f6938m.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC2281371EBg(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EBf] */
    public LiveBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        this.a = true;
        this.l = 4;
        this.z = new InterfaceC1461790o2A() { // from class: X.1EBk
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i3) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return false;
            }
        };
        this.A = new InterfaceC212660183z() { // from class: X.1EBj
            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LJ() {
                return true;
            }
        };
        this.B = false;
        this.C = new ViewDragHelper.Callback() { // from class: X.1EBf
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                LiveBottomSheetBehavior liveBottomSheetBehavior = this.LIZ;
                if (liveBottomSheetBehavior.j) {
                    return liveBottomSheetBehavior.q;
                }
                return liveBottomSheetBehavior.i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i3) {
                if (i3 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i3) {
                Reference reference;
                View view2;
                LiveBottomSheetBehavior liveBottomSheetBehavior = this.LIZ;
                int i22 = liveBottomSheetBehavior.l;
                if (i22 == 1 || liveBottomSheetBehavior.x) {
                    return false;
                }
                if ((i22 == 3 && liveBottomSheetBehavior.v == i3 && (view2 = liveBottomSheetBehavior.s.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.r) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i3, int i22) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i3, int i22) {
                int i32;
                int expandedOffset = this.LIZ.getExpandedOffset();
                LiveBottomSheetBehavior liveBottomSheetBehavior = this.LIZ;
                if (liveBottomSheetBehavior.j) {
                    i32 = liveBottomSheetBehavior.q;
                } else {
                    i32 = liveBottomSheetBehavior.i;
                }
                return MathUtils.clamp(i3, expandedOffset, i32);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View v, float v2, float v3) {
                /*
                    Method dump skipped, instructions count: 232
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2281361EBf.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i3, int i22, int i32, int i4) {
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        new SparseBooleanArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i2);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.j = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (!this.a) {
            this.a = true;
            if (this.r != null) {
                this.i = Math.max(this.q - this.f, this.g);
            }
            if (this.a && this.l == 6) {
                i = 3;
            } else {
                i = this.l;
            }
            setStateInternal(i);
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveBottomSheetBehavior$onRestoreInstanceState state cannot be cast to com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior$SavedState. \n current state class name is ");
            sb.append(parcelable.getClass().getName());
            SafetyGuard.ensureNotReachHere(new SecurityException(StringBuilderCache.release(sb)));
            return;
        }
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
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.l == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.f6938m;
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
        if (actionMasked == 2 && !this.n && Math.abs(this.w - motionEvent.getY()) > this.f6938m.getTouchSlop()) {
            this.f6938m.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        if (r4 != 3) goto L32;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveBottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        ViewGroup viewGroup;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        int top = v.getTop();
        try {
            coordinatorLayout.onLayoutChild(v, i);
        } catch (Exception e) {
            String strLJFF = "olaychi1";
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv284", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, R.id._0_p_res_0x7f0ab13d);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.w.liv284", strLJFF, "java/lang/Exception", ProfileManager.VERSION);
            }
            if (viewGroup != null) {
                strLJFF = LJFF(viewGroup);
            } else {
                strLJFF = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid state in BottomSheetBehavior: ");
            sb.append(strLJFF);
            sb.append("\n Real exception: ");
            sb.append(e.toString());
            LiveBottomSheetException liveBottomSheetException = new LiveBottomSheetException(StringBuilderCache.release(sb));
            SafetyGuard.ensureNotReachHere(liveBottomSheetException, "LiveBottomSheetBehavior onLayoutChild error");
            if (new SettingKey<Boolean>() { // from class: X.12Cd
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                throw liveBottomSheetException;
            }
        }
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
        if (this.f6938m == null) {
            this.f6938m = ViewDragHelper.create(coordinatorLayout, this.C);
        }
        this.r = new WeakReference<>(v);
        this.s = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int expandedOffset;
        float yVelocity;
        int i2 = 3;
        if (v.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        if (view != this.s.get() || !this.p) {
            return;
        }
        if (this.o > 30) {
            expandedOffset = getExpandedOffset();
        } else {
            if (this.j) {
                VelocityTracker velocityTracker = this.u;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.b);
                    yVelocity = this.u.getYVelocity(this.v);
                }
                if (shouldHide(v, yVelocity)) {
                    setStateInternal(5);
                    return;
                }
            }
            if (this.k) {
                expandedOffset = getExpandedOffset();
            } else {
                if (this.o == 0) {
                    int top = v.getTop();
                    if (this.a) {
                        if (Math.abs(top - this.g) < Math.abs(top - this.i)) {
                            expandedOffset = this.g;
                        } else {
                            expandedOffset = this.i;
                        }
                    } else {
                        int i3 = this.h;
                        if (top < i3) {
                            if (top < Math.abs(top - this.i)) {
                                expandedOffset = 0;
                            } else {
                                expandedOffset = this.h;
                            }
                        } else if (Math.abs(top - i3) < Math.abs(top - this.i)) {
                            expandedOffset = this.h;
                        } else {
                            expandedOffset = this.i;
                        }
                        i2 = 6;
                    }
                } else {
                    expandedOffset = this.i;
                }
                i2 = 4;
            }
        }
        if (this.f6938m.smoothSlideViewTo(v, v.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(v, new RunnableC2281371EBg(this, v, i2));
        } else {
            setStateInternal(i2);
        }
        this.p = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        if (view == this.s.get()) {
            if (this.l != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.o = 0;
        this.p = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1 && view == this.s.get()) {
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
            } else if (i2 < 0 && !view.canScrollVertically(-1) && !this.z.LIZIZ()) {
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
