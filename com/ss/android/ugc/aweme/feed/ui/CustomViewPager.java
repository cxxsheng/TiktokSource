package com.ss.android.ugc.aweme.feed.ui;

import X.C1EWY;
import X.C2286771EWa;
import X.C2286791EWc;
import X.InterfaceC2207861BMn;
import X.InterpolatorC2286801EWd;
import X.RunnableC2286781EWb;
import Y.AComparatorS98S0000000_49;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.CustomViewPager;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class CustomViewPager extends ViewGroup implements InterfaceC2207861BMn {
    public static final int[] T = {R.attr.layout_gravity};
    public static final Field U;
    public static final AComparatorS98S0000000_49 V;
    public static final InterpolatorC2286801EWd W;
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public VelocityTracker H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f10086J;
    public EdgeEffect K;
    public EdgeEffect L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f10087O;
    public List<ViewPager.OnPageChangeListener> P;
    public ViewPager.OnPageChangeListener Q;
    public final RunnableC2286781EWb R;
    public int S;
    public int a;
    public final ArrayList<C2286771EWa> b;
    public final C2286771EWa c;
    public final Rect d;
    public PagerAdapter e;
    public int f;
    public int g;
    public Parcelable h;
    public ClassLoader i;
    public Scroller j;
    public boolean k;
    public C2286791EWc l;

    /* renamed from: m, reason: collision with root package name */
    public int f10088m;
    public Drawable n;
    public int o;
    public int p;
    public float q;
    public float r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10089t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public int z;

    /* loaded from: classes43.dex */
    public @interface DecorView {
    }

    public void LJIIJ(int i, int i2, int i3, int i4, boolean z, float f, float f2) {
    }

    public PagerAdapter getAdapter() {
        return this.e;
    }

    @Override // X.InterfaceC2207861BMn
    public int getCurrentItem() {
        return this.f;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.f10088m;
    }

    public final void LJIILLIIL() throws Resources.NotFoundException {
        LJIIZILJ(this.f);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EWY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final boolean LJIILIIL() throws Resources.NotFoundException {
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null && this.f < pagerAdapter.getCount() - 1) {
            setCurrentItem(this.f + 1, true);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.R);
        Scroller scroller = this.j;
        if (scroller != null && !scroller.isFinished()) {
            this.j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null) {
            savedState.b = pagerAdapter.saveState();
        }
        return savedState;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EKZ
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new CustomViewPager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new CustomViewPager.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final CustomViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new CustomViewPager.SavedState(parcel, classLoader);
            }
        };
        public int a;
        public Parcelable b;
        public final ClassLoader c;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            sb.append(this.a);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeParcelable(this.b, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.a = parcel.readInt();
            this.b = parcel.readParcelable(classLoader);
            this.c = classLoader;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EWd] */
    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            U = declaredField;
            declaredField.setAccessible(true);
            V = new AComparatorS98S0000000_49(13);
            W = new Interpolator() { // from class: X.1EWd
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f - 1.0f;
                    return (f2 * f2 * f2 * f2 * f2) + 1.0f;
                }
            };
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.CustomViewPager", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final boolean LJIJJ() {
        this.G = -1;
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.H = null;
        }
        this.K.onRelease();
        this.L.onRelease();
        if (!this.K.isFinished() && !this.L.isFinished()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.k = true;
        if (!this.j.isFinished() && this.j.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.j.getCurrX();
            int currY = this.j.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJIILJJIL(currX)) {
                    this.j.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LIZLLL(true);
    }

    public final void LJFF() throws Resources.NotFoundException {
        boolean z;
        int count = this.e.getCount();
        this.a = count;
        if (this.b.size() < (this.w * 2) + 1 && this.b.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.f;
        int i = 0;
        boolean z2 = false;
        while (i < this.b.size()) {
            C2286771EWa c2286771EWa = this.b.get(i);
            int itemPosition = this.e.getItemPosition(c2286771EWa.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.b.remove(i);
                    i--;
                    if (!z2) {
                        this.e.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.e.destroyItem((ViewGroup) this, c2286771EWa.LIZIZ, c2286771EWa.LIZ);
                    int i2 = this.f;
                    if (i2 == c2286771EWa.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c2286771EWa.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.f) {
                            iMax = itemPosition;
                        }
                        c2286771EWa.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.e.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.b, V);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1EWY c1ewy = (C1EWY) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4).getLayoutParams();
                if (!c1ewy.LIZ) {
                    c1ewy.LIZJ = 0.0f;
                }
            }
            LJIL(iMax, false, true);
            requestLayout();
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.Q = onPageChangeListener;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.u != z) {
            this.u = z;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public final void LJIJ(int i) {
        scrollTo(getClientWidth() * i, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EWY) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EWY(getContext(), attributeSet);
    }

    @Override // X.InterfaceC2207861BMn
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        List<ViewPager.OnPageChangeListener> list = this.P;
        if (list != null) {
            ((ArrayList) list).remove(onPageChangeListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f10089t) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
        } else {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.v = false;
        LJIL(i, !this.M, false);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            i = 1;
        }
        if (i != this.w) {
            this.w = i;
            LJIILLIIL();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f10088m;
        this.f10088m = i;
        int width = getWidth();
        LJIJI(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.n) {
            return false;
        }
        return true;
    }

    public final C2286771EWa LJIIIZ(int i) {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            C2286771EWa c2286771EWa = this.b.get(i2);
            if (c2286771EWa.LIZIZ == i) {
                return c2286771EWa;
            }
        }
        return null;
    }

    @Override // X.InterfaceC2207861BMn
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (this.P == null) {
            this.P = new ArrayList();
        }
        this.P.add(onPageChangeListener);
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final void LJI(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.Q;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.P;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.P).get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageSelected(i);
                }
            }
        }
    }

    public final C2286771EWa LJIIIIZZ(View view) {
        for (int i = 0; i < this.b.size(); i++) {
            C2286771EWa c2286771EWa = this.b.get(i);
            if (this.e.isViewFromObject(view, c2286771EWa.LIZ)) {
                return c2286771EWa;
            }
        }
        return null;
    }

    public final void LJIIL(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.G) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.C = motionEvent.getX(i);
            this.D = motionEvent.getY(i);
            this.G = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C2286771EWa c2286771EWaLJIIIIZZ;
        for (int i = 0; i < getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2286771EWaLJIIIIZZ = LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2286771EWaLJIIIIZZ.LIZIZ == this.f) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (clientWidth * this.q))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || scrollX >= ((int) (clientWidth * this.r))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2286771EWa c2286771EWaLJIIIIZZ;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2286771EWaLJIIIIZZ = LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2286771EWaLJIIIIZZ.LIZIZ == this.f && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.b, savedState.c);
            LJIL(savedState.a, false, true);
        } else {
            this.g = savedState.a;
            this.h = savedState.b;
            this.i = savedState.c;
        }
    }

    public void setScrollState(int i) {
        if (this.S == i) {
            return;
        }
        this.S = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.Q;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.P;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.P).get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i);
                }
            }
        }
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        if (this.S == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            if (!this.j.isFinished()) {
                this.j.abortAnimation();
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int currX = this.j.getCurrX();
                int currY = this.j.getCurrY();
                if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        LJIILJJIL(currX);
                    }
                }
            }
        } else {
            z2 = false;
        }
        this.v = false;
        for (int i = 0; i < this.b.size(); i++) {
            C2286771EWa c2286771EWa = this.b.get(i);
            if (c2286771EWa.LIZJ) {
                c2286771EWa.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.R);
            } else {
                this.R.run();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) throws Resources.NotFoundException {
        boolean zLIZIZ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zLIZIZ = LIZIZ(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zLIZIZ = LIZIZ(1);
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zLIZIZ = LJIILIIL();
                    } else {
                        zLIZIZ = LIZIZ(66);
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        int i = this.f;
                        if (i > 0) {
                            setCurrentItem(i - 1, true);
                            return true;
                        }
                        return false;
                    }
                    zLIZIZ = LIZIZ(17);
                }
                if (!zLIZIZ) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.View r3 = r6.findFocus()
            r5 = 1
            r2 = 0
            if (r3 == r6) goto L29
            if (r3 == 0) goto L2a
            android.view.ViewParent r1 = r3.getParent()
        Le:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L19
            if (r1 == r6) goto L2a
            android.view.ViewParent r1 = r1.getParent()
            goto Le
        L19:
            android.view.ViewParent r1 = r3.getParent()
        L1d:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L29
            r1.getClass()
            android.view.ViewParent r1 = r1.getParent()
            goto L1d
        L29:
            r3 = 0
        L2a:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r4 = r0.findNextFocus(r6, r3, r7)
            r1 = 66
            r0 = 17
            if (r4 == 0) goto L88
            if (r4 == r3) goto L88
            if (r7 != r0) goto L68
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJII(r0, r4)
            int r1 = r0.left
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJII(r0, r3)
            int r0 = r0.left
            if (r3 == 0) goto L63
            if (r1 < r0) goto L63
            int r0 = r6.f
            if (r0 <= 0) goto L9f
            int r0 = r0 - r5
            r6.setCurrentItem(r0, r5)
        L58:
            r2 = r5
        L59:
            if (r2 == 0) goto L62
            int r0 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r0)
        L62:
            return r2
        L63:
            boolean r2 = r4.requestFocus()
            goto L59
        L68:
            if (r7 != r1) goto L62
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJII(r0, r4)
            int r1 = r0.left
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJII(r0, r3)
            int r0 = r0.left
            if (r3 == 0) goto L83
            if (r1 > r0) goto L83
            boolean r2 = r6.LJIILIIL()
            goto L59
        L83:
            boolean r2 = r4.requestFocus()
            goto L59
        L88:
            if (r7 == r0) goto L96
            if (r7 == r5) goto L96
            if (r7 == r1) goto L91
            r0 = 2
            if (r7 != r0) goto L62
        L91:
            boolean r2 = r6.LJIILIIL()
            goto L59
        L96:
            int r0 = r6.f
            if (r0 <= 0) goto L9f
            int r0 = r0 - r5
            r6.setCurrentItem(r0, r5)
            goto L58
        L9f:
            r5 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.CustomViewPager.LIZIZ(int):boolean");
    }

    public final boolean LJIILJJIL(int i) {
        float scrollX;
        float f;
        int i2;
        float f2 = 0.0f;
        if (this.b.size() == 0) {
            if (this.M) {
                return false;
            }
            this.N = false;
            LJIIJJI(0, 0.0f, 0);
            if (this.N) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        int clientWidth = getClientWidth();
        if (clientWidth > 0) {
            scrollX = getScrollX() / clientWidth;
            f = this.f10088m / clientWidth;
        } else {
            scrollX = 0.0f;
            f = 0.0f;
        }
        int i3 = -1;
        C2286771EWa c2286771EWa = null;
        int i4 = 0;
        boolean z = true;
        float f3 = 0.0f;
        while (i4 < this.b.size()) {
            C2286771EWa c2286771EWa2 = this.b.get(i4);
            if (!z && c2286771EWa2.LIZIZ != (i2 = i3 + 1)) {
                c2286771EWa2 = this.c;
                c2286771EWa2.LJ = f2 + f3 + f;
                c2286771EWa2.LIZIZ = i2;
                c2286771EWa2.LIZLLL = this.e.getPageWidth(i2);
                i4--;
            }
            f2 = c2286771EWa2.LJ;
            float f4 = c2286771EWa2.LIZLLL + f2 + f;
            if (!z && scrollX < f2) {
                break;
            }
            if (scrollX >= f4 && i4 != this.b.size() - 1) {
                i3 = c2286771EWa2.LIZIZ;
                f3 = c2286771EWa2.LIZLLL;
                i4++;
                z = false;
                c2286771EWa = c2286771EWa2;
            } else {
                c2286771EWa = c2286771EWa2;
                break;
            }
        }
        int clientWidth2 = getClientWidth();
        int i5 = this.f10088m;
        int i6 = clientWidth2 + i5;
        float f5 = i5;
        float f6 = clientWidth2;
        int i7 = c2286771EWa.LIZIZ;
        float f7 = ((i / f6) - c2286771EWa.LJ) / (c2286771EWa.LIZLLL + (f5 / f6));
        this.N = false;
        LJIIJJI(i7, f7, (int) (i6 * f7));
        if (this.N) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.e) != null && pagerAdapter.getCount() > 1)) {
            if (!this.K.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.q * width);
                this.K.setSize(height, width);
                zDraw = false | this.K.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.L.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
                this.L.setSize(height2, width2);
                zDraw |= this.L.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.K.finish();
        this.L.finish();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.f10088m > 0 && this.n != null && this.b.size() > 0 && this.e != null) {
            int scrollX = getScrollX();
            float width = getWidth();
            float f2 = this.f10088m / width;
            int i2 = 0;
            C2286771EWa c2286771EWa = this.b.get(0);
            float f3 = c2286771EWa.LJ;
            int size = this.b.size();
            int i3 = this.b.get(size - 1).LIZIZ;
            for (int i4 = c2286771EWa.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c2286771EWa.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c2286771EWa = this.b.get(i2);
                }
                if (i4 == i) {
                    float f4 = c2286771EWa.LJ;
                    float f5 = c2286771EWa.LIZLLL;
                    f = (f4 + f5) * width;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.e.getPageWidth(i4);
                    f = (f3 + pageWidth) * width;
                    f3 += pageWidth + f2;
                }
                if (this.f10088m + f > scrollX) {
                    this.n.setBounds(Math.round(f), this.o, Math.round(this.f10088m + f), this.p);
                    this.n.draw(canvas);
                }
                if (f > scrollX + r9) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1EWc] */
    @Override // X.InterfaceC2207861BMn
    public void setAdapter(PagerAdapter pagerAdapter) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        PagerAdapter pagerAdapter2 = this.e;
        if (pagerAdapter2 != null) {
            try {
                Field field = U;
                if (field != null) {
                    field.set(pagerAdapter2, null);
                }
                this.e.startUpdate((ViewGroup) this);
                for (int i = 0; i < this.b.size(); i++) {
                    C2286771EWa c2286771EWa = this.b.get(i);
                    this.e.destroyItem((ViewGroup) this, c2286771EWa.LIZIZ, c2286771EWa.LIZ);
                }
                this.e.finishUpdate((ViewGroup) this);
                this.b.clear();
                int i2 = 0;
                while (i2 < getChildCount()) {
                    if (!((C1EWY) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).getLayoutParams()).LIZ) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                        i2--;
                    }
                    i2++;
                }
                this.f = 0;
                scrollTo(0, 0);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.CustomViewPager", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        this.e = pagerAdapter;
        this.a = 0;
        if (pagerAdapter != null) {
            if (this.l == null) {
                this.l = new DataSetObserver() { // from class: X.1EWc
                    @Override // android.database.DataSetObserver
                    public final void onChanged() throws Resources.NotFoundException {
                        this.LIZ.LJFF();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() throws Resources.NotFoundException {
                        this.LIZ.LJFF();
                    }
                };
            }
            PagerAdapter pagerAdapter3 = this.e;
            C2286791EWc c2286791EWc = this.l;
            try {
                Field field2 = U;
                if (field2 != null) {
                    field2.set(pagerAdapter3, c2286791EWc);
                }
                this.v = false;
                boolean z = this.M;
                this.M = true;
                this.a = this.e.getCount();
                if (this.g >= 0) {
                    this.e.restoreState(this.h, this.i);
                    LJIL(this.g, false, true);
                    this.g = -1;
                    this.h = null;
                    this.i = null;
                    return;
                }
                if (!z) {
                    LJIILLIIL();
                } else {
                    requestLayout();
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.CustomViewPager", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.CustomViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0150  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.CustomViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d5 A[PHI: r2 r11 r14
      0x00d5: PHI (r2v15 int) = (r2v14 int), (r2v8 int), (r2v17 int) binds: [B:52:0x00ca, B:49:0x00b4, B:42:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r11v11 int) = (r11v1 int), (r11v10 int), (r11v13 int) binds: [B:52:0x00ca, B:49:0x00b4, B:42:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r14v4 float) = (r14v2 float), (r14v3 float), (r14v1 float) binds: [B:52:0x00ca, B:49:0x00b4, B:42:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017c A[PHI: r3 r4
      0x017c: PHI (r3v34 float) = (r3v32 float), (r3v33 float), (r3v31 float) binds: [B:89:0x0171, B:86:0x0157, B:79:0x0139] A[DONT_GENERATE, DONT_INLINE]
      0x017c: PHI (r4v28 int) = (r4v26 int), (r4v27 int), (r4v25 int) binds: [B:89:0x0171, B:86:0x0157, B:79:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.CustomViewPager.LJIIZILJ(int):void");
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    @Override // X.InterfaceC2207861BMn
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        this.v = false;
        LJIL(i, z, false);
    }

    public final C2286771EWa LIZ(int i, int i2) {
        C2286771EWa c2286771EWa = new C2286771EWa();
        c2286771EWa.LIZIZ = i;
        c2286771EWa.LIZ = this.e.instantiateItem((ViewGroup) this, i);
        c2286771EWa.LIZLLL = this.e.getPageWidth(i);
        if (i2 >= 0 && i2 < this.b.size()) {
            this.b.add(i2, c2286771EWa);
            return c2286771EWa;
        }
        this.b.add(c2286771EWa);
        return c2286771EWa;
    }

    public final void LJIILL(float f, float f2) {
        float f3 = this.C - f;
        this.C = f;
        float f4 = this.D - f2;
        this.D = f2;
        float scrollX = getScrollX() + f3;
        int i = (int) scrollX;
        this.C += scrollX - i;
        this.D += (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + f4) - ((int) r3);
        LJ(f3, f4, i);
        LJIILJJIL(i);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2286771EWa c2286771EWaLJIIIIZZ;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            childCount = -1;
            i3 = -1;
        }
        while (i2 != childCount) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2286771EWaLJIIIIZZ = LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2286771EWaLJIIIIZZ.LIZIZ == this.f && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    public final Rect LJII(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        Object parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            View view2 = (View) parent;
            rect.left += view2.getLeft();
            rect.right += view2.getRight();
            rect.top += view2.getTop();
            rect.bottom += view2.getBottom();
            parent = view2.getParent();
        }
        return rect;
    }

    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList<>();
        this.c = new C2286771EWa();
        this.d = new Rect();
        this.g = -1;
        this.h = null;
        this.i = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.M = true;
        this.R = new RunnableC2286781EWb(this);
        this.S = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.j = new Scroller(context2, W);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.B = viewConfiguration.getScaledPagingTouchSlop();
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.K = new EdgeEffect(context2);
        this.L = new EdgeEffect(context2);
        this.f10086J = (int) (2.0f * f);
        this.z = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWY
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(CustomViewPager.class.getName());
                PagerAdapter pagerAdapter = this.a.e;
                if (pagerAdapter != null && pagerAdapter.getCount() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfoCompat.setScrollable(z);
                if (this.a.canScrollHorizontally(1)) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
                if (this.a.canScrollHorizontally(-1)) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
                /*
                    r2 = this;
                    super.onInitializeAccessibilityEvent(r3, r4)
                    java.lang.Class<com.ss.android.ugc.aweme.feed.ui.CustomViewPager> r0 = com.ss.android.ugc.aweme.feed.ui.CustomViewPager.class
                    java.lang.String r0 = r0.getName()
                    r4.setClassName(r0)
                    com.ss.android.ugc.aweme.feed.ui.CustomViewPager r0 = r2.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L40
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L40
                L19:
                    r4.setScrollable(r0)
                    int r1 = r4.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L3f
                    com.ss.android.ugc.aweme.feed.ui.CustomViewPager r0 = r2.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L3f
                    int r0 = r0.getCount()
                    r4.setItemCount(r0)
                    com.ss.android.ugc.aweme.feed.ui.CustomViewPager r0 = r2.a
                    int r0 = r0.f
                    r4.setFromIndex(r0)
                    com.ss.android.ugc.aweme.feed.ui.CustomViewPager r0 = r2.a
                    int r0 = r0.f
                    r4.setToIndex(r0)
                L3f:
                    return
                L40:
                    r0 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWY.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) throws Resources.NotFoundException {
                if (super.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i != 8192 || !this.a.canScrollHorizontally(-1)) {
                        return false;
                    }
                    CustomViewPager customViewPager = this.a;
                    customViewPager.setCurrentItem(customViewPager.f - 1);
                    return true;
                }
                if (!this.a.canScrollHorizontally(1)) {
                    return false;
                }
                CustomViewPager customViewPager2 = this.a;
                customViewPager2.setCurrentItem(customViewPager2.f + 1);
                return true;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLV
            public final Rect a = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
                if (windowInsetsCompatOnApplyWindowInsets.isConsumed()) {
                    return windowInsetsCompatOnApplyWindowInsets;
                }
                Rect rect = this.a;
                rect.left = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetLeft();
                rect.top = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetTop();
                rect.right = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetRight();
                rect.bottom = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetBottom();
                int childCount = this.b.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.b, i), windowInsetsCompatOnApplyWindowInsets);
                    rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C1EWY c1ewy;
        C1EWY c1ewy2;
        boolean z;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.A = Math.min(measuredWidth / 10, this.z);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && (c1ewy2 = (C1EWY) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()) != null && c1ewy2.LIZ) {
                int i6 = c1ewy2.LIZIZ;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                if (i8 != 48 && i8 != 80) {
                    z = false;
                } else {
                    z = true;
                }
                if (i7 != 3 && i7 != 5) {
                    z2 = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else if (z2) {
                    i3 = 1073741824;
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c1ewy2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c1ewy2).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = measuredHeight;
                    }
                } else {
                    i11 = measuredHeight;
                    i5 = i3;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    measuredHeight -= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.s = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f10089t = true;
        LJIILLIIL();
        this.f10089t = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8 && ((c1ewy = (C1EWY) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()) == null || !c1ewy.LIZ)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c1ewy.LIZJ), 1073741824), this.s);
            }
        }
    }

    public void LJ(float f, float f2, int i) {
        scrollTo(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EWY c1ewy = (C1EWY) layoutParams;
        boolean z2 = c1ewy.LIZ;
        if (view.getClass().getAnnotation(DecorView.class) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z2 | z;
        c1ewy.LIZ = z3;
        if (this.f10089t) {
            if (!z3) {
                c1ewy.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    public final void LJIL(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        PagerAdapter pagerAdapter = this.e;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.f == i && this.b.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.e.getCount()) {
                i = this.e.getCount() - 1;
            }
            int i2 = this.w;
            int i3 = this.f;
            if (i > i3 + i2 || i < i3 - i2) {
                for (int i4 = 0; i4 < this.b.size(); i4++) {
                    this.b.get(i4).LIZJ = true;
                }
            }
            if (this.f == i) {
                z3 = false;
            }
            if (this.M) {
                this.f = i;
                if (z3) {
                    LJI(i);
                }
                requestLayout();
                return;
            }
            LJIIZILJ(i);
            LJIJJLI(i, z, 0, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2286771EWa c2286771EWaLJIIIIZZ;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2286771EWaLJIIIIZZ = LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2286771EWaLJIIIIZZ.LIZIZ == this.f) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addFocusables(arrayList, i, i2);
                }
            }
            if (descendantFocusability == 262144 && size != arrayList.size()) {
                return;
            }
        }
        if (!isFocusable()) {
            return;
        }
        if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.f10087O
            r3 = 0
            r2 = 1
            if (r0 <= 0) goto L69
            int r10 = r11.getScrollX()
            int r6 = r11.getPaddingLeft()
            int r9 = r11.getPaddingRight()
            int r8 = r11.getWidth()
            int r5 = r11.getChildCount()
            r4 = 0
        L1b:
            if (r4 >= r5) goto L69
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r11, r4)
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            X.1EWY r7 = (X.C1EWY) r7
            boolean r0 = r7.LIZ
            if (r0 == 0) goto L44
            int r0 = r7.LIZIZ
            r7 = r0 & 7
            if (r7 == r2) goto L4d
            r0 = 3
            if (r7 == r0) goto L47
            r0 = 5
            if (r7 == r0) goto L5a
            r0 = r6
        L38:
            int r6 = r6 + r10
            int r7 = r1.getLeft()
            int r6 = r6 - r7
            if (r6 == 0) goto L43
            r1.offsetLeftAndRight(r6)
        L43:
            r6 = r0
        L44:
            int r4 = r4 + 1
            goto L1b
        L47:
            int r0 = r1.getWidth()
            int r0 = r0 + r6
            goto L38
        L4d:
            int r0 = r1.getMeasuredWidth()
            int r0 = r8 - r0
            int r0 = r0 / 2
            int r7 = java.lang.Math.max(r0, r6)
            goto L66
        L5a:
            int r7 = r8 - r9
            int r0 = r1.getMeasuredWidth()
            int r7 = r7 - r0
            int r0 = r1.getMeasuredWidth()
            int r9 = r9 + r0
        L66:
            r0 = r6
            r6 = r7
            goto L38
        L69:
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r11.Q
            if (r0 == 0) goto L70
            r0.onPageScrolled(r12, r13, r14)
        L70:
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r11.P
            if (r0 == 0) goto L8e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
        L7a:
            if (r3 >= r1) goto L8e
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r11.P
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = (androidx.viewpager.widget.ViewPager.OnPageChangeListener) r0
            if (r0 == 0) goto L8b
            r0.onPageScrolled(r12, r13, r14)
        L8b:
            int r3 = r3 + 1
            goto L7a
        L8e:
            r11.N = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.CustomViewPager.LJIIJJI(int, float, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f10088m;
            LJIJI(i, i3, i5, i5);
        }
    }

    public final void LJIJI(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.b.isEmpty()) {
            if (!this.j.isFinished()) {
                this.j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            return;
        }
        C2286771EWa c2286771EWaLJIIIZ = LJIIIZ(this.f);
        if (c2286771EWaLJIIIZ != null) {
            fMin = Math.min(c2286771EWaLJIIIZ.LJ, this.r);
        } else {
            fMin = 0.0f;
        }
        int paddingLeft = (int) (fMin * ((i - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft == getScrollX()) {
            return;
        }
        LIZLLL(false);
        scrollTo(paddingLeft, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    public final void LJIJJLI(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        int clientWidth;
        int scrollX;
        int iAbs;
        C2286771EWa c2286771EWaLJIIIZ = LJIIIZ(i);
        if (c2286771EWaLJIIIZ != null) {
            clientWidth = (int) (getClientWidth() * Math.max(this.q, Math.min(c2286771EWaLJIIIZ.LJ, this.r)));
        } else {
            clientWidth = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.j;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.k) {
                        scrollX = this.j.getCurrX();
                    } else {
                        scrollX = this.j.getStartX();
                    }
                    this.j.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    scrollX = getScrollX();
                }
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int i3 = clientWidth - scrollX;
                int i4 = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i3 == 0 && i4 == 0) {
                    LIZLLL(false);
                    LJIILLIIL();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth2 = getClientWidth();
                    float f = clientWidth2;
                    float f2 = clientWidth2 / 2;
                    float fSin = f2 + (((float) Math.sin((Math.min(1.0f, (Math.abs(i3) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2);
                    int iAbs2 = Math.abs(0);
                    if (iAbs2 > 0) {
                        iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                    } else {
                        iAbs = (int) (((Math.abs(i3) / ((f * this.e.getPageWidth(this.f)) + this.f10088m)) + 1.0f) * 100.0f);
                    }
                    int iMin = Math.min(iAbs, 600);
                    this.k = false;
                    this.j.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i3, i4, iMin);
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
            if (z2) {
                LJI(i);
                return;
            }
            return;
        }
        if (z2) {
            LJI(i);
        }
        LIZLLL(false);
        scrollTo(clientWidth, 0);
        LJIILJJIL(clientWidth);
    }

    public boolean LIZJ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i5 = i2 + scrollX;
                if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r16, int r17, int r18, int r19, int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.CustomViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
