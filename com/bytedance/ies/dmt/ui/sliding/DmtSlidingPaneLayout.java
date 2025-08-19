package com.bytedance.ies.dmt.ui.sliding;

import X.C0XNL;
import X.C2283431EJe;
import X.InterfaceC2283461EJh;
import X.RunnableC2283441EJf;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public class DmtSlidingPaneLayout extends ViewGroup {
    public static int v = 1920;
    public int a;
    public int b;
    public Drawable c;
    public Drawable d;
    public boolean e;
    public View f;
    public float g;
    public float h;
    public int i;
    public boolean j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f7579m;
    public InterfaceC2283461EJh n;
    public final ViewDragHelper o;
    public boolean p;
    public boolean q;
    public final Rect r;
    public final ArrayList<RunnableC2283441EJf> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7580t;
    public final Paint u;

    public boolean LIZJ() {
        return false;
    }

    public boolean LIZLLL() {
        return false;
    }

    public boolean LJ() {
        return false;
    }

    public boolean LJFF() {
        return false;
    }

    public int getCoveredFadeColor() {
        return this.b;
    }

    public DragSettleStrategy getDragSettleStrategy() {
        return DragSettleStrategy.AUTO;
    }

    public int getParallaxDistance() {
        return this.k;
    }

    public int getSliderFadeColor() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2283431EJe();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q = true;
    }

    public final boolean LJIIJJI() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        if (this.e && this.g != 1.0f) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.o.continueSettling(true)) {
            if (!this.e) {
                this.o.abort();
            } else {
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean zLJIIL;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.e) {
            zLJIIL = LJIIL();
        } else {
            zLJIIL = this.p;
        }
        savedState.a = zLJIIL;
        return savedState;
    }

    public final void LJIILJJIL() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
            if (LJFF() && i == 0) {
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q = true;
        int size = this.s.size();
        for (int i = 0; i < size; i++) {
            this.s.get(i).run();
        }
        this.s.clear();
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EJg
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new DmtSlidingPaneLayout.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new DmtSlidingPaneLayout.SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final DmtSlidingPaneLayout.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new DmtSlidingPaneLayout.SavedState(parcel);
            }
        };
        public boolean a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            boolean z;
            super(parcel, null);
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a ? 1 : 0);
        }
    }

    public static void setHeight(int i) {
        v = i;
    }

    public void setCoveredFadeColor(int i) {
        this.b = i;
    }

    public void setEnableMask(boolean z) {
        this.f7580t = z;
    }

    public void setPanelSlideListener(InterfaceC2283461EJh interfaceC2283461EJh) {
        this.n = interfaceC2283461EJh;
    }

    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.c = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.d = drawable;
    }

    public void setSliderFadeColor(int i) {
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        RemoveViewLancet.addHookInfoIfEnabled(this, view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeViewAt(i);
    }

    public void setParallaxDistance(int i) {
        this.k = i;
        requestLayout();
    }

    /* loaded from: classes13.dex */
    public enum DragSettleStrategy {
        AUTO(0),
        END(1);

        public int value;

        public static DragSettleStrategy find(int i) {
            if (i != 1) {
                return AUTO;
            }
            return END;
        }

        DragSettleStrategy(int i) {
            this.value = i;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C2283431EJe) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2283431EJe(getContext(), attributeSet);
    }

    public void setShadowResource(int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i));
    }

    public static int LJIIIIZZ(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "navigation_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public static int LJIIIZ(Context context) {
        Resources resources;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier((resources = context.getResources()), "status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public final boolean LJIIJ(View view) {
        if (view == null) {
            return false;
        }
        C2283431EJe c2283431EJeLJII = LJII(view);
        if (!this.e || !c2283431EJeLJII.LIZJ || this.g <= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C2283431EJe((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C2283431EJe(layoutParams);
    }

    public final C2283431EJe LJII(View view) {
        if (view != null && view.getParent() == this) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof C2283431EJe) {
                return (C2283431EJe) layoutParams;
            }
            return (C2283431EJe) generateLayoutParams(layoutParams);
        }
        return (C2283431EJe) generateDefaultLayoutParams();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.a) {
            if (this.q || LJIILL(1.0f)) {
                this.p = true;
            }
        } else if (this.q || LJIILL(0.0f)) {
            this.p = false;
        }
        this.p = savedState.a;
    }

    public DmtSlidingPaneLayout(Context context) {
        super(context, null, 0);
        this.u = new Paint();
        this.a = -858993460;
        this.q = true;
        this.r = new Rect();
        this.s = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CVm
            public final Rect a = new Rect();

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(DmtSlidingPaneLayout.class.getName());
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain(accessibilityNodeInfoCompat);
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompatObtain);
                Rect rect = this.a;
                accessibilityNodeInfoCompatObtain.getBoundsInParent(rect);
                accessibilityNodeInfoCompat.setBoundsInParent(rect);
                accessibilityNodeInfoCompatObtain.getBoundsInScreen(rect);
                accessibilityNodeInfoCompat.setBoundsInScreen(rect);
                accessibilityNodeInfoCompat.setVisibleToUser(accessibilityNodeInfoCompatObtain.isVisibleToUser());
                accessibilityNodeInfoCompat.setPackageName(accessibilityNodeInfoCompatObtain.getPackageName());
                accessibilityNodeInfoCompat.setClassName(accessibilityNodeInfoCompatObtain.getClassName());
                accessibilityNodeInfoCompat.setContentDescription(accessibilityNodeInfoCompatObtain.getContentDescription());
                accessibilityNodeInfoCompat.setEnabled(accessibilityNodeInfoCompatObtain.isEnabled());
                accessibilityNodeInfoCompat.setClickable(accessibilityNodeInfoCompatObtain.isClickable());
                accessibilityNodeInfoCompat.setFocusable(accessibilityNodeInfoCompatObtain.isFocusable());
                accessibilityNodeInfoCompat.setFocused(accessibilityNodeInfoCompatObtain.isFocused());
                accessibilityNodeInfoCompat.setAccessibilityFocused(accessibilityNodeInfoCompatObtain.isAccessibilityFocused());
                accessibilityNodeInfoCompat.setSelected(accessibilityNodeInfoCompatObtain.isSelected());
                accessibilityNodeInfoCompat.setLongClickable(accessibilityNodeInfoCompatObtain.isLongClickable());
                accessibilityNodeInfoCompat.addAction(accessibilityNodeInfoCompatObtain.getActions());
                accessibilityNodeInfoCompat.setMovementGranularities(accessibilityNodeInfoCompatObtain.getMovementGranularities());
                accessibilityNodeInfoCompatObtain.recycle();
                accessibilityNodeInfoCompat.setClassName(DmtSlidingPaneLayout.class.getName());
                accessibilityNodeInfoCompat.setSource(view);
                Object parentForAccessibility = ViewCompat.getParentForAccessibility(view);
                if (parentForAccessibility instanceof View) {
                    accessibilityNodeInfoCompat.setParent((View) parentForAccessibility);
                }
                int childCount = this.b.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.b.getChildAt(i);
                    if (!this.b.LJIIJ(childAt) && childAt.getVisibility() == 0) {
                        ViewCompat.setImportantForAccessibility(childAt, 1);
                        accessibilityNodeInfoCompat.addChild(childAt);
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                if (!this.b.LJIIJ(view)) {
                    return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
                }
                return false;
            }
        });
        ViewCompat.setImportantForAccessibility(this, 1);
        final DragSettleStrategy dragSettleStrategy = getDragSettleStrategy();
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(this, 0.5f, new ViewDragHelper.Callback(dragSettleStrategy) { // from class: X.1EJd
            public final DmtSlidingPaneLayout.DragSettleStrategy LIZ;

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View view) {
                return this.LIZIZ.i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (this.LIZIZ.o.getViewDragState() == 0) {
                    DmtSlidingPaneLayout dmtSlidingPaneLayout = this.LIZIZ;
                    if (dmtSlidingPaneLayout.g == 0.0f) {
                        dmtSlidingPaneLayout.LJIILLIIL(dmtSlidingPaneLayout.f);
                        DmtSlidingPaneLayout dmtSlidingPaneLayout2 = this.LIZIZ;
                        View view = dmtSlidingPaneLayout2.f;
                        InterfaceC2283461EJh interfaceC2283461EJh = dmtSlidingPaneLayout2.n;
                        if (interfaceC2283461EJh != null && view != null) {
                            interfaceC2283461EJh.LIZ(view);
                        }
                        dmtSlidingPaneLayout2.sendAccessibilityEvent(32);
                        this.LIZIZ.p = false;
                        return;
                    }
                    View view2 = dmtSlidingPaneLayout.f;
                    InterfaceC2283461EJh interfaceC2283461EJh2 = dmtSlidingPaneLayout.n;
                    if (interfaceC2283461EJh2 != null && view2 != null) {
                        interfaceC2283461EJh2.LIZIZ(view2);
                    }
                    dmtSlidingPaneLayout.sendAccessibilityEvent(32);
                    this.LIZIZ.p = true;
                }
            }

            {
                this.LIZ = dragSettleStrategy;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onEdgeDragStarted(int i, int i2) {
                DmtSlidingPaneLayout dmtSlidingPaneLayout = this.LIZIZ;
                dmtSlidingPaneLayout.o.captureChildView(dmtSlidingPaneLayout.f, i2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewCaptured(View view, int i) {
                this.LIZIZ.LJIILJJIL();
                this.LIZIZ.n.LIZJ(view);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                C2283431EJe c2283431EJeLJII = this.LIZIZ.LJII(view);
                if (!this.LIZIZ.j && c2283431EJeLJII.LIZIZ) {
                    return true;
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i, int i2) {
                return view.getTop();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i, int i2) {
                DmtSlidingPaneLayout dmtSlidingPaneLayout = this.LIZIZ;
                C2283431EJe c2283431EJeLJII = dmtSlidingPaneLayout.LJII(dmtSlidingPaneLayout.f);
                if (this.LIZIZ.LJIIJJI()) {
                    int width = this.LIZIZ.getWidth() - ((this.LIZIZ.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).rightMargin) + this.LIZIZ.f.getWidth());
                    return Math.max(Math.min(i, width), width - this.LIZIZ.i);
                }
                int paddingLeft = this.LIZIZ.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).leftMargin;
                return Math.min(Math.max(i, paddingLeft), this.LIZIZ.i + paddingLeft);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f2, float f3) {
                int paddingLeft;
                this.LIZIZ.n.LJI();
                C2283431EJe c2283431EJeLJII = this.LIZIZ.LJII(view);
                if (this.LIZIZ.LJIIJJI()) {
                    int paddingRight = this.LIZIZ.getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).rightMargin;
                    if (f2 < 0.0f || (f2 == 0.0f && ((this.LIZIZ.g > 0.5f && this.LIZ == DmtSlidingPaneLayout.DragSettleStrategy.AUTO) || (this.LIZIZ.g > 0.0f && this.LIZ == DmtSlidingPaneLayout.DragSettleStrategy.END)))) {
                        paddingRight += this.LIZIZ.i;
                    }
                    paddingLeft = (this.LIZIZ.getWidth() - paddingRight) - this.LIZIZ.f.getWidth();
                } else {
                    paddingLeft = ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).leftMargin + this.LIZIZ.getPaddingLeft();
                    if (f2 > 0.0f || (f2 == 0.0f && ((this.LIZIZ.g > 0.5f && this.LIZ == DmtSlidingPaneLayout.DragSettleStrategy.AUTO) || (this.LIZIZ.g > 0.0f && this.LIZ == DmtSlidingPaneLayout.DragSettleStrategy.END)))) {
                        paddingLeft += this.LIZIZ.i;
                    }
                }
                this.LIZIZ.o.settleCapturedViewAt(paddingLeft, view.getTop());
                this.LIZIZ.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                int paddingLeft;
                int i5;
                DmtSlidingPaneLayout dmtSlidingPaneLayout = this.LIZIZ;
                if (dmtSlidingPaneLayout.f == null) {
                    dmtSlidingPaneLayout.g = 0.0f;
                } else {
                    boolean zLJIIJJI = dmtSlidingPaneLayout.LJIIJJI();
                    C2283431EJe c2283431EJeLJII = dmtSlidingPaneLayout.LJII(dmtSlidingPaneLayout.f);
                    int width = dmtSlidingPaneLayout.f.getWidth();
                    if (zLJIIJJI) {
                        i = (dmtSlidingPaneLayout.getWidth() - i) - width;
                        paddingLeft = dmtSlidingPaneLayout.getPaddingRight();
                        i5 = ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).rightMargin;
                    } else {
                        paddingLeft = dmtSlidingPaneLayout.getPaddingLeft();
                        i5 = ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).leftMargin;
                    }
                    float f2 = (i - (paddingLeft + i5)) / dmtSlidingPaneLayout.i;
                    dmtSlidingPaneLayout.g = f2;
                    if (dmtSlidingPaneLayout.k != 0) {
                        dmtSlidingPaneLayout.LJIILIIL(f2);
                    }
                    if (c2283431EJeLJII.LIZJ) {
                        dmtSlidingPaneLayout.LIZIZ(dmtSlidingPaneLayout.f, dmtSlidingPaneLayout.g, dmtSlidingPaneLayout.a);
                    }
                    View view2 = dmtSlidingPaneLayout.f;
                    InterfaceC2283461EJh interfaceC2283461EJh = dmtSlidingPaneLayout.n;
                    if (interfaceC2283461EJh != null && view2 != null) {
                        interfaceC2283461EJh.LIZLLL(dmtSlidingPaneLayout.g, view2);
                    }
                }
                this.LIZIZ.invalidate();
            }
        });
        this.o = viewDragHelperCreate;
        viewDragHelperCreate.setMinVelocity(f * 400.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(float r11) {
        /*
            r10 = this;
            boolean r9 = r10.LJIIJJI()
            android.view.View r0 = r10.f
            X.1EJe r1 = r10.LJII(r0)
            boolean r0 = r1.LIZJ
            r7 = 0
            if (r0 == 0) goto L52
            if (r9 == 0) goto L4f
            int r0 = r1.rightMargin
        L13:
            if (r0 > 0) goto L52
            r8 = 1
        L16:
            int r6 = r10.getChildCount()
        L1a:
            if (r7 >= r6) goto L54
            android.view.View r5 = r10.getChildAt(r7)
            android.view.View r0 = r10.f
            if (r5 == r0) goto L49
            float r0 = r10.h
            r4 = 1065353216(0x3f800000, float:1.0)
            float r1 = r4 - r0
            int r3 = r10.k
            float r0 = (float) r3
            float r1 = r1 * r0
            int r2 = (int) r1
            r10.h = r11
            float r1 = r4 - r11
            float r0 = (float) r3
            float r1 = r1 * r0
            int r0 = (int) r1
            int r2 = r2 - r0
            if (r9 == 0) goto L3a
            int r2 = -r2
        L3a:
            r5.offsetLeftAndRight(r2)
            if (r8 == 0) goto L49
            float r1 = r10.h
            if (r9 == 0) goto L4c
            float r1 = r1 - r4
        L44:
            int r0 = r10.b
            r10.LIZIZ(r5, r1, r0)
        L49:
            int r7 = r7 + 1
            goto L1a
        L4c:
            float r1 = r4 - r1
            goto L44
        L4f:
            int r0 = r1.leftMargin
            goto L13
        L52:
            r8 = 0
            goto L16
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout.LJIILIIL(float):void");
    }

    public final boolean LJIILL(float f) {
        int paddingLeft;
        if (!this.e) {
            return false;
        }
        boolean zLJIIJJI = LJIIJJI();
        C2283431EJe c2283431EJeLJII = LJII(this.f);
        if (zLJIIJJI) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).rightMargin) + (f * this.i)) + this.f.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).leftMargin + (f * this.i));
        }
        ViewDragHelper viewDragHelper = this.o;
        View view = this.f;
        if (!viewDragHelper.smoothSlideViewTo(view, paddingLeft, view.getTop())) {
            return false;
        }
        LJIILJJIL();
        ViewCompat.postInvalidateOnAnimation(this);
        return true;
    }

    public final void LJIILLIIL(View view) {
        int paddingLeft;
        int width;
        int left;
        int right;
        int top;
        int bottom;
        int i;
        int i2;
        int i3;
        int iLJIIIIZZ;
        Context context = getContext();
        while (context != null) {
            if (context instanceof Activity) {
                break;
            } else if (!(context instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        context = null;
        boolean zLJIIJJI = LJIIJJI();
        if (zLJIIJJI) {
            paddingLeft = getWidth() - getPaddingRight();
            width = getPaddingLeft();
        } else {
            paddingLeft = getPaddingLeft();
            width = getWidth() - getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view != null && view.isOpaque()) {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
            if (LIZJ()) {
                if (LIZLLL()) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        iLJIIIIZZ = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                } else {
                    iLJIIIIZZ = LJIIIIZZ(context);
                }
                bottom += iLJIIIIZZ;
            }
        } else {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != view) {
                if (childAt.getVisibility() != 8) {
                    if (zLJIIJJI) {
                        i = width;
                    } else {
                        i = paddingLeft;
                    }
                    int iMax = Math.max(i, childAt.getLeft());
                    int iMax2 = Math.max(paddingTop, childAt.getTop());
                    if (zLJIIJJI) {
                        i2 = paddingLeft;
                    } else {
                        i2 = width;
                    }
                    int iMin = Math.min(i2, childAt.getRight());
                    int iMin2 = Math.min(height, childAt.getBottom());
                    if (iMax >= left && iMax2 >= top && iMin <= right && iMin2 <= bottom) {
                        i3 = 4;
                    } else {
                        i3 = 0;
                    }
                    if (LJ() && i4 == 0) {
                        i3 = 4;
                    }
                    childAt.setVisibility(i3);
                }
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        View childAt;
        int right;
        int i;
        super.draw(canvas);
        if (LJIIJJI()) {
            drawable = this.d;
        } else {
            drawable = this.c;
        }
        if (getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            if (drawable != null) {
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (LJIIJJI()) {
                    right = childAt.getRight();
                    i = intrinsicWidth + right;
                } else {
                    int left = childAt.getLeft();
                    right = left - intrinsicWidth;
                    i = left;
                }
                drawable.setBounds(right, top, i, bottom);
                drawable.draw(canvas);
            }
            if (this.f7580t) {
                this.u.setColor(Color.argb((int) ((1.0f - this.g) * 87.0f), 0, 0, 0));
                int bottom2 = childAt.getBottom();
                if (LJIIJJI()) {
                    int right2 = childAt.getRight();
                    WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                    canvas.drawRect(new Rect(right2, 0, displayMetrics.widthPixels, bottom2), this.u);
                    return;
                }
                canvas.drawRect(new Rect(0, 0, childAt.getLeft(), bottom2), this.u);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = true;
        if (!this.e && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.p = !this.o.isViewUnder(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.e || (this.j && actionMasked != 0)) {
            this.o.cancel();
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
            if (actionMasked != 3 && actionMasked != 1) {
                if (actionMasked != 0) {
                    if (actionMasked == 2) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float fAbs = Math.abs(x - this.l);
                        float fAbs2 = Math.abs(y - this.f7579m);
                        if (fAbs > this.o.getTouchSlop() && fAbs2 > fAbs) {
                            this.o.cancel();
                            this.j = true;
                        }
                    }
                } else {
                    this.j = false;
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    this.l = x2;
                    this.f7579m = y2;
                    if (this.o.isViewUnder(this.f, (int) x2, (int) y2) && LJIIJ(this.f)) {
                        z = true;
                    }
                    if (!this.o.shouldInterceptTouchEvent(motionEvent) && !z) {
                        z2 = false;
                    }
                    zOnInterceptTouchEvent = z2;
                }
                z = false;
                if (!this.o.shouldInterceptTouchEvent(motionEvent)) {
                    z2 = false;
                }
                zOnInterceptTouchEvent = z2;
            } else {
                this.o.cancel();
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.sli7.dmt4", "com_bytedance_ies_dmt_ui_sliding_DmtSlidingPaneLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (!this.e) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            this.o.processTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 && LJIIJ(this.f)) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f = x - this.l;
                    float f2 = y - this.f7579m;
                    int touchSlop = this.o.getTouchSlop();
                    if ((f * f) + (f2 * f2) < touchSlop * touchSlop && this.o.isViewUnder(this.f, (int) x, (int) y) && (this.q || LJIILL(0.0f))) {
                        this.p = false;
                    }
                }
            } else {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                this.l = x2;
                this.f7579m = y2;
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.sli7.dmt4", "com_bytedance_ies_dmt_ui_sliding_DmtSlidingPaneLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        boolean z;
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.e) {
            if (view == this.f) {
                z = true;
            } else {
                z = false;
            }
            this.p = z;
        }
    }

    public int LJI(int i, Activity activity) {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect);
        if (rect.height() == 0) {
            return v;
        }
        Rect rect2 = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect2);
        return rect2.height();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[PHI: r15
      0x0085: PHI (r15v2 float) = (r15v1 float), (r15v3 float) binds: [B:31:0x007d, B:33:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout.onMeasure(int, int):void");
    }

    public final void LIZIZ(View view, float f, int i) {
        C2283431EJe c2283431EJeLJII = LJII(view);
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & ViewCompat.MEASURED_SIZE_MASK);
            if (c2283431EJeLJII.LIZLLL == null) {
                c2283431EJeLJII.LIZLLL = new Paint();
            }
            c2283431EJeLJII.LIZLLL.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, c2283431EJeLJII.LIZLLL);
            }
            ViewCompat.setLayerPaint(view, LJII(view).LIZLLL);
            return;
        }
        if (view.getLayerType() == 0) {
            return;
        }
        Paint paint = c2283431EJeLJII.LIZLLL;
        if (paint != null) {
            paint.setColorFilter(null);
        }
        RunnableC2283441EJf runnableC2283441EJf = new RunnableC2283441EJf(this, view);
        this.s.add(runnableC2283441EJf);
        ViewCompat.postOnAnimation(this, runnableC2283441EJf);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        C2283431EJe c2283431EJeLJII = LJII(view);
        int iSave = canvas.save();
        if (this.e && !c2283431EJeLJII.LIZIZ && this.f != null) {
            canvas.getClipBounds(this.r);
            if (LJIIJJI()) {
                Rect rect = this.r;
                rect.left = Math.max(rect.left, this.f.getRight());
            } else {
                Rect rect2 = this.r;
                rect2.right = Math.min(rect2.right, this.f.getLeft());
            }
            canvas.clipRect(this.r);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.q = true;
        }
    }

    public final boolean LIZ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        int i5 = i;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i2 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= childAt.getTop() && i4 < childAt.getBottom() && LIZ(childAt, true, i5, i6 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z) {
            if (!LJIIJJI()) {
                i5 = -i5;
            }
            if (view.canScrollHorizontally(i5)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int paddingRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        float f;
        boolean zLJIIJJI = LJIIJJI();
        if (zLJIIJJI) {
            this.o.setEdgeTrackingEnabled(2);
        } else {
            this.o.setEdgeTrackingEnabled(1);
        }
        int i10 = i3 - i;
        if (zLJIIJJI) {
            paddingLeft = getPaddingRight();
            paddingRight = getPaddingLeft();
        } else {
            paddingLeft = getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.q) {
            if (this.e && this.p) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.g = f;
        }
        int i11 = paddingLeft;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C2283431EJe c2283431EJeLJII = LJII(childAt);
                int measuredWidth = childAt.getMeasuredWidth();
                if (c2283431EJeLJII.LIZIZ) {
                    int i13 = i10 - paddingRight;
                    int iMin = (Math.min(paddingLeft, i13) - i11) - (((ViewGroup.MarginLayoutParams) c2283431EJeLJII).leftMargin + ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).rightMargin);
                    this.i = iMin;
                    if (zLJIIJJI) {
                        i9 = ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).rightMargin;
                    } else {
                        i9 = ((ViewGroup.MarginLayoutParams) c2283431EJeLJII).leftMargin;
                    }
                    if (i11 + i9 + iMin + (measuredWidth / 2) > i13) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c2283431EJeLJII.LIZJ = z2;
                    int i14 = (int) (iMin * this.g);
                    i11 += i9 + i14;
                    this.g = i14 / iMin;
                    i5 = 0;
                } else if (this.e && (i6 = this.k) != 0) {
                    i5 = (int) ((1.0f - this.g) * i6);
                    i11 = paddingLeft;
                } else {
                    i11 = paddingLeft;
                    i5 = 0;
                }
                if (zLJIIJJI) {
                    i8 = (i10 - i11) + i5;
                    i7 = i8 - measuredWidth;
                } else {
                    i7 = i11 - i5;
                    i8 = i7 + measuredWidth;
                }
                childAt.layout(i7, paddingTop, i8, childAt.getMeasuredHeight() + paddingTop);
                paddingLeft += childAt.getWidth();
            }
        }
        if (this.q) {
            if (this.e) {
                if (this.k != 0) {
                    LJIILIIL(this.g);
                }
                if (LJII(this.f).LIZJ) {
                    LIZIZ(this.f, this.g, this.a);
                }
            } else {
                for (int i15 = 0; i15 < childCount; i15++) {
                    LIZIZ(getChildAt(i15), 0.0f, this.a);
                }
            }
            LJIILLIIL(this.f);
        }
        this.q = false;
    }
}
