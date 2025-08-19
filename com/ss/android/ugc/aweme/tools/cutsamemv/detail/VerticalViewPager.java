package com.ss.android.ugc.aweme.tools.cutsamemv.detail;

import X.C1EX8;
import X.C1EXA;
import X.C1EXB;
import X.C1EXC;
import X.C1EXD;
import X.C1EXE;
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
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class VerticalViewPager extends ViewGroup {
    public static final int[] H0 = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 L0 = new AComparatorS98S0000000_49(17);
    public static final C1EXD P0 = new Interpolator() { // from class: X.1EXD
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final Field V0;
    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public int H;
    public VelocityTracker I;

    /* renamed from: J, reason: collision with root package name */
    public int f13091J;
    public int K;
    public int L;
    public int M;
    public EdgeEffectCompat N;

    /* renamed from: O, reason: collision with root package name */
    public EdgeEffectCompat f13092O;
    public boolean P;
    public boolean Q;
    public int R;
    public final List<ViewPager.OnPageChangeListener> S;
    public Method T;
    public final C1EXB U;
    public int V;
    public boolean W;
    public boolean a;
    public int b;
    public final ArrayList<C1EXA> c;
    public final C1EXA d;
    public final Rect e;
    public PagerAdapter f;
    public int g;
    public int h;
    public Parcelable i;
    public ClassLoader j;
    public Scroller k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1EXC f13093m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f13094t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public void setOnAdapterChangeListener(C1EXE c1exe) {
    }

    public PagerAdapter getAdapter() {
        return this.f;
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getExpectedAdapterCount() {
        return this.b;
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getPageMargin() {
        return this.n;
    }

    public final void LJIILJJIL() throws Resources.NotFoundException {
        LJIILL(this.g);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EX8();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final boolean LJIIZILJ() {
        this.H = -1;
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
        return this.N.onRelease() | this.f13092O.onRelease();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.o;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.U);
        Scroller scroller = this.k;
        if (scroller != null && !scroller.isFinished()) {
            this.k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.g;
        PagerAdapter pagerAdapter = this.f;
        if (pagerAdapter != null) {
            savedState.b = pagerAdapter.saveState();
        }
        return savedState;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1EKn
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final VerticalViewPager.SavedState[] newArray(int i) {
                return new VerticalViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final VerticalViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new VerticalViewPager.SavedState(parcel, classLoader);
            }
        });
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

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeParcelable(this.b, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.a = parcel.readInt();
            this.b = parcel.readParcelable(classLoader);
            this.c = classLoader;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EXD] */
    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            V0 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.ver1", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final C1EXA LJIIIIZZ() {
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        float f;
        int i;
        int clientHeight = getClientHeight();
        float f2 = 0.0f;
        if (clientHeight > 0) {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / clientHeight;
            f = this.n / clientHeight;
        } else {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0.0f;
            f = 0.0f;
        }
        C1EXA c1exa = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.c.size()) {
            C1EXA c1exa2 = this.c.get(i2);
            if (!z && c1exa2.LIZIZ != (i = i3 + 1)) {
                c1exa2 = this.d;
                c1exa2.LJ = f2 + f3 + f;
                c1exa2.LIZIZ = i;
                c1exa2.LIZLLL = this.f.getPageWidth(i);
                i2--;
            }
            f2 = c1exa2.LJ;
            float f4 = c1exa2.LIZLLL + f2 + f;
            if (!z && fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f2) {
                return c1exa;
            }
            if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= f4 && i2 != this.c.size() - 1) {
                i3 = c1exa2.LIZIZ;
                f3 = c1exa2.LIZLLL;
                i2++;
                z = false;
                c1exa = c1exa2;
            } else {
                return c1exa2;
            }
        }
        return c1exa;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.l = true;
        if (!this.k.isFinished() && this.k.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.k.getCurrX();
            int currY = this.k.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJIIL(currY)) {
                    this.k.abortAnimation();
                    scrollTo(currX, 0);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LIZLLL(true);
    }

    public final void LJ() throws Resources.NotFoundException {
        boolean z;
        int count = this.f.getCount();
        this.b = count;
        if (this.c.size() < (this.x * 2) + 1 && this.c.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.g;
        int i = 0;
        boolean z2 = false;
        while (i < this.c.size()) {
            C1EXA c1exa = this.c.get(i);
            int itemPosition = this.f.getItemPosition(c1exa.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.c.remove(i);
                    i--;
                    if (!z2) {
                        this.f.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f.destroyItem((ViewGroup) this, c1exa.LIZIZ, c1exa.LIZ);
                    int i2 = this.g;
                    if (i2 == c1exa.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c1exa.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.g) {
                            iMax = itemPosition;
                        }
                        c1exa.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.c, L0);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1EX8 c1ex8 = (C1EX8) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4).getLayoutParams();
                if (!c1ex8.LIZ) {
                    c1ex8.LIZJ = 0.0f;
                }
            }
            LJIJI(iMax, false, true, 0);
            requestLayout();
        }
    }

    public void setCanTouch(boolean z) {
        this.a = z;
    }

    public void setDefaultItem(int i) {
        this.g = i;
    }

    public void setDisableScroll(boolean z) {
        this.W = z;
    }

    public void setScroller(Scroller scroller) {
        this.k = scroller;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.v != z) {
            this.v = z;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setCurrentItemWithDefaultVelocity(int i) throws Resources.NotFoundException {
        this.w = false;
        LJIJI(i, true, true, 1);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EX8) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EX8(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.u) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
        } else {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.w = false;
        LJIJI(i, !this.P, false, 0);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            i = 1;
        }
        if (i != this.x) {
            this.x = i;
            LJIILJJIL();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.n;
        this.n = i;
        int height = getHeight();
        LJIILLIIL(height, height, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.o) {
            return false;
        }
        return true;
    }

    public final C1EXA LJIIIZ(int i) {
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            C1EXA c1exa = this.c.get(i2);
            if (c1exa.LIZIZ == i) {
                return c1exa;
            }
        }
        return null;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.o = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final C1EXA LJII(View view) {
        for (int i = 0; i < this.c.size(); i++) {
            C1EXA c1exa = this.c.get(i);
            if (this.f.isViewFromObject(view, c1exa.LIZ)) {
                return c1exa;
            }
        }
        return null;
    }

    public final void LJIIJJI(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.E = motionEvent.getY(i);
            this.H = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C1EXA c1exaLJII;
        for (int i = 0; i < getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c1exaLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c1exaLJII.LIZIZ == this.g) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.f == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (i < 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= ((int) (clientHeight * this.r))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= ((int) (clientHeight * this.s))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1EXA c1exaLJII;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c1exaLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c1exaLJII.LIZIZ == this.g && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
        PagerAdapter pagerAdapter = this.f;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.b, savedState.c);
            LJIJI(savedState.a, false, true, 0);
        } else {
            this.h = savedState.a;
            this.i = savedState.b;
            this.j = savedState.c;
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.T == null) {
            try {
                this.T = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.ver1", "sechidra3ordena2com12", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.T, this, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.cut.de.ver1", "sechidra3ordena2com12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setScrollState(int i) {
        if (this.V == i) {
            return;
        }
        this.V = i;
        List<ViewPager.OnPageChangeListener> list = this.S;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.S).iterator();
            while (it.hasNext()) {
                ((ViewPager.OnPageChangeListener) it.next()).onPageScrollStateChanged(i);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        if (this.V == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            if (!this.k.isFinished()) {
                this.k.abortAnimation();
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int currX = this.k.getCurrX();
                int currY = this.k.getCurrY();
                if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                    scrollTo(currX, currY);
                    if (currY != iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                        LJIIL(currY);
                    }
                }
            }
        } else {
            z2 = false;
        }
        this.w = false;
        for (int i = 0; i < this.c.size(); i++) {
            C1EXA c1exa = this.c.get(i);
            if (c1exa.LIZJ) {
                c1exa.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.U);
            } else {
                this.U.run();
            }
        }
    }

    public final boolean LJIIL(int i) {
        if (this.c.size() == 0) {
            if (this.P) {
                return false;
            }
            this.Q = false;
            LJIIJ(0, 0.0f, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C1EXA c1exaLJIIIIZZ = LJIIIIZZ();
        int clientHeight = getClientHeight();
        int i2 = this.n;
        int i3 = clientHeight + i2;
        float f = i2;
        float f2 = clientHeight;
        int i4 = c1exaLJIIIIZZ.LIZIZ;
        float f3 = ((i / f2) - c1exaLJIIIIZZ.LJ) / (c1exaLJIIIIZZ.LIZLLL + (f / f2));
        this.Q = false;
        LJIIJ(i4, f3, (int) (i3 * f3));
        if (this.Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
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
                    } else {
                        zLIZIZ = LIZIZ(66);
                    }
                } else {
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.View r4 = r6.findFocus()
            r3 = 1
            r2 = 0
            if (r4 == r6) goto L29
            if (r4 == 0) goto L2a
            android.view.ViewParent r1 = r4.getParent()
        Le:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L19
            if (r1 == r6) goto L2a
            android.view.ViewParent r1 = r1.getParent()
            goto Le
        L19:
            android.view.ViewParent r1 = r4.getParent()
        L1d:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L29
            r1.getClass()
            android.view.ViewParent r1 = r1.getParent()
            goto L1d
        L29:
            r4 = 0
        L2a:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r5 = r0.findNextFocus(r6, r4, r7)
            r1 = 130(0x82, float:1.82E-43)
            r0 = 33
            if (r5 == 0) goto L9c
            if (r5 == r4) goto L9c
            if (r7 != r0) goto L6a
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJI(r0, r5)
            int r1 = r0.top
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJI(r0, r4)
            int r0 = r0.top
            if (r4 == 0) goto L65
            if (r1 < r0) goto L65
            int r0 = r6.g
            if (r0 <= 0) goto Lc7
            int r0 = r0 - r3
            r6.w = r2
            r6.LJIJI(r0, r3, r2, r2)
        L5a:
            r2 = r3
        L5b:
            if (r2 == 0) goto L64
            int r0 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r0)
        L64:
            return r2
        L65:
            boolean r2 = r5.requestFocus()
            goto L5b
        L6a:
            if (r7 != r1) goto L64
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJI(r0, r5)
            int r1 = r0.bottom
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJI(r0, r4)
            int r0 = r0.bottom
            if (r4 == 0) goto L97
            if (r1 > r0) goto L97
            androidx.viewpager.widget.PagerAdapter r0 = r6.f
            if (r0 == 0) goto Lc7
            int r1 = r6.g
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lc7
            int r0 = r6.g
            int r0 = r0 + 1
            r6.w = r2
            r6.LJIJI(r0, r3, r2, r2)
            goto L5a
        L97:
            boolean r2 = r5.requestFocus()
            goto L5b
        L9c:
            if (r7 == r0) goto Lbc
            if (r7 == r3) goto Lbc
            if (r7 == r1) goto La5
            r0 = 2
            if (r7 != r0) goto L64
        La5:
            androidx.viewpager.widget.PagerAdapter r0 = r6.f
            if (r0 == 0) goto Lc7
            int r1 = r6.g
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lc7
            int r0 = r6.g
            int r0 = r0 + 1
            r6.w = r2
            r6.LJIJI(r0, r3, r2, r2)
            goto L5a
        Lbc:
            int r0 = r6.g
            if (r0 <= 0) goto Lc7
            int r0 = r0 - r3
            r6.w = r2
            r6.LJIJI(r0, r3, r2, r2)
            goto L5a
        Lc7:
            r3 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager.LIZIZ(int):boolean");
    }

    public final boolean LJIILIIL(float f) {
        boolean z;
        float f2 = this.E - f;
        this.E = f;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + f2;
        float clientHeight = getClientHeight();
        float f3 = this.r * clientHeight;
        float f4 = this.s * clientHeight;
        boolean zOnPull = false;
        if (this.c.size() <= 0) {
            return false;
        }
        C1EXA c1exa = this.c.get(0);
        ArrayList<C1EXA> arrayList = this.c;
        boolean z2 = true;
        C1EXA c1exa2 = arrayList.get(arrayList.size() - 1);
        if (c1exa.LIZIZ != 0) {
            f3 = c1exa.LJ * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (c1exa2.LIZIZ != this.f.getCount() - 1) {
            f4 = c1exa2.LJ * clientHeight;
            z2 = false;
        }
        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f3) {
            if (z) {
                zOnPull = this.N.onPull(Math.abs(f3 - fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
        } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f4) {
            if (z2) {
                zOnPull = this.f13092O.onPull(Math.abs(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - f4) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f4;
        }
        int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        this.D += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
        scrollTo(getScrollX(), i);
        LJIIL(i);
        return zOnPull;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        try {
            super.draw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.ver1", "dra", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, "VerticalViewPager");
        }
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f) != null && pagerAdapter.getCount() > 1)) {
            if (!this.N.isFinished()) {
                int iSave = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.r * height);
                this.N.setSize(width, height);
                zDraw = false | this.N.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f13092O.isFinished()) {
                int iSave2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.s + 1.0f)) * height2);
                this.f13092O.setSize(width2, height2);
                zDraw |= this.f13092O.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.N.finish();
        this.f13092O.finish();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.n > 0 && this.o != null && this.c.size() > 0 && this.f != null) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            float height = getHeight();
            float f2 = this.n / height;
            int i2 = 0;
            C1EXA c1exa = this.c.get(0);
            float f3 = c1exa.LJ;
            int size = this.c.size();
            int i3 = this.c.get(size - 1).LIZIZ;
            for (int i4 = c1exa.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c1exa.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c1exa = this.c.get(i2);
                }
                if (i4 == i) {
                    float f4 = c1exa.LJ;
                    float f5 = c1exa.LIZLLL;
                    f = (f4 + f5) * height;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.f.getPageWidth(i4);
                    f = (f3 + pageWidth) * height;
                    f3 += pageWidth + f2;
                }
                int i5 = this.n;
                if (i5 + f > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                    this.o.setBounds(this.p, (int) f, this.q, (int) (i5 + f + 0.5f));
                    this.o.draw(canvas);
                }
                if (f > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + r8) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1EXC] */
    public void setAdapter(PagerAdapter pagerAdapter) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        PagerAdapter pagerAdapter2 = this.f;
        if (pagerAdapter2 != null) {
            try {
                Field field = V0;
                if (field != null) {
                    field.set(pagerAdapter2, null);
                }
                this.f.startUpdate((ViewGroup) this);
                for (int i = 0; i < this.c.size(); i++) {
                    C1EXA c1exa = this.c.get(i);
                    this.f.destroyItem((ViewGroup) this, c1exa.LIZIZ, c1exa.LIZ);
                }
                this.f.finishUpdate((ViewGroup) this);
                this.c.clear();
                int i2 = 0;
                while (i2 < getChildCount()) {
                    if (!((C1EX8) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).getLayoutParams()).LIZ) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                        i2--;
                    }
                    i2++;
                }
                this.g = 0;
                scrollTo(0, 0);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.ver1", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        this.f = pagerAdapter;
        this.b = 0;
        if (pagerAdapter != null) {
            if (this.f13093m == null) {
                this.f13093m = new DataSetObserver() { // from class: X.1EXC
                    @Override // android.database.DataSetObserver
                    public final void onChanged() throws Resources.NotFoundException {
                        this.LIZ.LJ();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() throws Resources.NotFoundException {
                        this.LIZ.LJ();
                    }
                };
            }
            PagerAdapter pagerAdapter3 = this.f;
            C1EXC c1exc = this.f13093m;
            try {
                Field field2 = V0;
                if (field2 != null) {
                    field2.set(pagerAdapter3, c1exc);
                }
                this.w = false;
                boolean z = this.P;
                this.P = true;
                this.b = this.f.getCount();
                if (this.h >= 0) {
                    this.f.restoreState(this.i, this.j);
                    LJIJI(this.h, false, true, 0);
                    this.h = -1;
                    this.i = null;
                    this.j = null;
                    return;
                }
                if (!z) {
                    LJIILJJIL();
                } else {
                    requestLayout();
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.cut.de.ver1", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00df A[Catch: IllegalStateException -> 0x0171, IllegalArgumentException -> 0x018a, TryCatch #3 {IllegalArgumentException -> 0x018a, IllegalStateException -> 0x0171, blocks: (B:5:0x000c, B:7:0x0012, B:10:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0028, B:17:0x002e, B:28:0x0049, B:29:0x005a, B:30:0x006c, B:32:0x0070, B:62:0x0144, B:33:0x007b, B:35:0x007f, B:37:0x0088, B:38:0x008e, B:42:0x00b1, B:44:0x00b9, B:45:0x00bc, B:47:0x00c4, B:48:0x00c8, B:50:0x00d8, B:54:0x00ef, B:51:0x00db, B:53:0x00df, B:55:0x00f4, B:57:0x00f8, B:59:0x0119, B:60:0x013e, B:63:0x0148), top: B:88:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0144 A[Catch: IllegalStateException -> 0x0171, IllegalArgumentException -> 0x018a, TryCatch #3 {IllegalArgumentException -> 0x018a, IllegalStateException -> 0x0171, blocks: (B:5:0x000c, B:7:0x0012, B:10:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0028, B:17:0x002e, B:28:0x0049, B:29:0x005a, B:30:0x006c, B:32:0x0070, B:62:0x0144, B:33:0x007b, B:35:0x007f, B:37:0x0088, B:38:0x008e, B:42:0x00b1, B:44:0x00b9, B:45:0x00bc, B:47:0x00c4, B:48:0x00c8, B:50:0x00d8, B:54:0x00ef, B:51:0x00db, B:53:0x00df, B:55:0x00f4, B:57:0x00f8, B:59:0x0119, B:60:0x013e, B:63:0x0148), top: B:88:0x000c }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0348 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9 A[PHI: r2 r12 r15
      0x00d9: PHI (r2v15 int) = (r2v14 int), (r2v9 int), (r2v17 int) binds: [B:53:0x00ce, B:50:0x00b8, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r12v11 int) = (r12v1 int), (r12v10 int), (r12v13 int) binds: [B:53:0x00ce, B:50:0x00b8, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00d9: PHI (r15v4 float) = (r15v2 float), (r15v3 float), (r15v1 float) binds: [B:53:0x00ce, B:50:0x00b8, B:43:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0182 A[PHI: r8 r10
      0x0182: PHI (r8v17 float) = (r8v15 float), (r8v16 float), (r8v14 float) binds: [B:92:0x0177, B:89:0x015d, B:82:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0182: PHI (r10v9 int) = (r10v7 int), (r10v8 int), (r10v6 int) binds: [B:92:0x0177, B:89:0x015d, B:82:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager.LJIILL(int):void");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public final C1EXA LIZ(int i, int i2) {
        C1EXA c1exa = new C1EXA();
        c1exa.LIZIZ = i;
        c1exa.LIZ = this.f.instantiateItem((ViewGroup) this, i);
        c1exa.LIZLLL = this.f.getPageWidth(i);
        if (i2 >= 0 && i2 < this.c.size()) {
            this.c.add(i2, c1exa);
            return c1exa;
        }
        this.c.add(c1exa);
        return c1exa;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1EXA c1exaLJII;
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
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c1exaLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c1exaLJII.LIZIZ == this.g && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    public final Rect LJI(Rect rect, View view) {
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

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new ArrayList<>();
        this.d = new C1EXA();
        this.e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.P = true;
        this.S = new ArrayList();
        this.U = new C1EXB(this);
        this.V = 0;
        this.W = false;
        this.a = true;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.k = new Scroller(context2, P0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.C = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.f13091J = (int) (400.0f * f);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.N = new EdgeEffectCompat(context2);
        this.f13092O = new EdgeEffectCompat(context2);
        this.L = (int) (25.0f * f);
        this.M = (int) (2.0f * f);
        this.A = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWV
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
                PagerAdapter pagerAdapter = this.a.f;
                if (pagerAdapter != null && pagerAdapter.getCount() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfoCompat.setScrollable(z);
                if (this.a.canScrollVertically(1)) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
                if (this.a.canScrollVertically(-1)) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onInitializeAccessibilityEvent(android.view.View r4, android.view.accessibility.AccessibilityEvent r5) {
                /*
                    r3 = this;
                    super.onInitializeAccessibilityEvent(r4, r5)
                    java.lang.Class<androidx.viewpager.widget.ViewPager> r0 = androidx.viewpager.widget.ViewPager.class
                    java.lang.String r0 = r0.getName()
                    r5.setClassName(r0)
                    androidx.core.view.accessibility.AccessibilityRecordCompat r2 = androidx.core.view.accessibility.AccessibilityRecordCompat.obtain()
                    com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.f
                    if (r0 == 0) goto L44
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L44
                L1d:
                    r2.setScrollable(r0)
                    int r1 = r5.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L43
                    com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.f
                    if (r0 == 0) goto L43
                    int r0 = r0.getCount()
                    r2.setItemCount(r0)
                    com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager r0 = r3.a
                    int r0 = r0.g
                    r2.setFromIndex(r0)
                    com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager r0 = r3.a
                    int r0 = r0.g
                    r2.setToIndex(r0)
                L43:
                    return
                L44:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWV.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) throws Resources.NotFoundException {
                if (super.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i != 8192 || !this.a.canScrollVertically(-1)) {
                        return false;
                    }
                    VerticalViewPager verticalViewPager = this.a;
                    verticalViewPager.setCurrentItem(verticalViewPager.g - 1);
                    return true;
                }
                if (!this.a.canScrollVertically(1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager2 = this.a;
                verticalViewPager2.setCurrentItem(verticalViewPager2.g + 1);
                return true;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLW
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
        C1EX8 c1ex8;
        C1EX8 c1ex82;
        boolean z;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.B = Math.min(measuredHeight / 10, this.A);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && (c1ex82 = (C1EX8) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()) != null && c1ex82.LIZ) {
                int i6 = c1ex82.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c1ex82).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = measuredWidth;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = measuredWidth;
                }
                int i11 = ((ViewGroup.LayoutParams) c1ex82).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingTop;
                    }
                } else {
                    i11 = paddingTop;
                    i5 = i3;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    paddingTop -= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                } else if (z2) {
                    measuredWidth -= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.f13094t = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.u = true;
        LJIILJJIL();
        this.u = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8 && ((c1ex8 = (C1EX8) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()) == null || !c1ex8.LIZ)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.measure(this.f13094t, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * c1ex8.LIZJ), 1073741824));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, byte] */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EX8 c1ex8 = (C1EX8) layoutParams;
        ?? r1 = c1ex8.LIZ ? (byte) 1 : (byte) 0;
        c1ex8.LIZ = r1;
        if (this.u) {
            if (r1 == 0) {
                c1ex8.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1EXA c1exaLJII;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c1exaLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c1exaLJII.LIZIZ == this.g) {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r10, float r11, int r12) {
        /*
            r9 = this;
            int r0 = r9.R
            if (r0 <= 0) goto L6b
            int r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
            int r5 = r9.getPaddingTop()
            int r7 = r9.getPaddingBottom()
            int r6 = r9.getHeight()
            int r4 = r9.getChildCount()
            r3 = 0
        L19:
            if (r3 >= r4) goto L6b
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r3)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            X.1EX8 r1 = (X.C1EX8) r1
            boolean r0 = r1.LIZ
            if (r0 == 0) goto L46
            int r0 = r1.LIZIZ
            r1 = r0 & 112(0x70, float:1.57E-43)
            r0 = 16
            if (r1 == r0) goto L4f
            r0 = 48
            if (r1 == r0) goto L49
            r0 = 80
            if (r1 == r0) goto L5c
            r0 = r5
        L3a:
            int r5 = r5 + r8
            int r1 = r2.getTop()
            int r5 = r5 - r1
            if (r5 == 0) goto L45
            r2.offsetTopAndBottom(r5)
        L45:
            r5 = r0
        L46:
            int r3 = r3 + 1
            goto L19
        L49:
            int r0 = r2.getHeight()
            int r0 = r0 + r5
            goto L3a
        L4f:
            int r0 = r2.getMeasuredHeight()
            int r0 = r6 - r0
            int r0 = r0 / 2
            int r1 = java.lang.Math.max(r0, r5)
            goto L68
        L5c:
            int r1 = r6 - r7
            int r0 = r2.getMeasuredHeight()
            int r1 = r1 - r0
            int r0 = r2.getMeasuredHeight()
            int r7 = r7 + r0
        L68:
            r0 = r5
            r5 = r1
            goto L3a
        L6b:
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r9.S
            if (r0 == 0) goto L8f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8f
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r9.S
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L7f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r1.next()
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = (androidx.viewpager.widget.ViewPager.OnPageChangeListener) r0
            r0.onPageScrolled(r10, r11, r12)
            goto L7f
        L8f:
            r0 = 1
            r9.Q = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager.LJIIJ(int, float, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.n;
            LJIILLIIL(i2, i4, i5, i5);
        }
    }

    public final int LJFF(int i, float f, int i2, int i3) {
        float f2;
        if (Math.abs(i3) > this.L && Math.abs(i2) > this.f13091J) {
            if (i2 <= 0) {
                i++;
            }
        } else {
            if (i >= this.g) {
                f2 = 0.6f;
            } else {
                f2 = 0.4f;
            }
            i = (int) (i + f + f2);
        }
        if (this.c.size() > 0) {
            return Math.max(this.c.get(0).LIZIZ, Math.min(i, this.c.get(r1.size() - 1).LIZIZ));
        }
        return i;
    }

    public final void LJIILLIIL(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.c.isEmpty()) {
            if (!this.k.isFinished()) {
                this.k.setFinalY(getCurrentItem() * getClientHeight());
                return;
            }
            scrollTo(getScrollX(), (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3)));
            return;
        }
        C1EXA c1exaLJIIIZ = LJIIIZ(this.g);
        if (c1exaLJIIIZ != null) {
            fMin = Math.min(c1exaLJIIIZ.LJ, this.s);
        } else {
            fMin = 0.0f;
        }
        int paddingTop = (int) (fMin * ((i - getPaddingTop()) - getPaddingBottom()));
        if (paddingTop == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
            return;
        }
        LIZLLL(false);
        scrollTo(getScrollX(), paddingTop);
    }

    public final void LJIJI(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        List<ViewPager.OnPageChangeListener> list;
        PagerAdapter pagerAdapter = this.f;
        boolean z3 = false;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.g == i && this.c.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.f.getCount()) {
                i = this.f.getCount() - 1;
            }
            int i3 = this.x;
            int i4 = this.g;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.c.size(); i5++) {
                    this.c.get(i5).LIZJ = true;
                }
            }
            if (this.g != i) {
                z3 = true;
            }
            if (this.P) {
                this.g = i;
                if (z3 && (list = this.S) != null && !((ArrayList) list).isEmpty()) {
                    Iterator it = ((ArrayList) this.S).iterator();
                    while (it.hasNext()) {
                        ((ViewPager.OnPageChangeListener) it.next()).onPageSelected(i);
                    }
                }
                requestLayout();
                return;
            }
            LJIILL(i);
            LJIJ(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public final void LJIJ(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        int clientHeight;
        List<ViewPager.OnPageChangeListener> list;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int iAbs;
        List<ViewPager.OnPageChangeListener> list2;
        C1EXA c1exaLJIIIZ = LJIIIZ(i);
        if (c1exaLJIIIZ != null) {
            clientHeight = (int) (getClientHeight() * Math.max(this.r, Math.min(c1exaLJIIIZ.LJ, this.s)));
        } else {
            clientHeight = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.k;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.l) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.k.getCurrY();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.k.getStartY();
                    }
                    this.k.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                }
                int scrollX = getScrollX();
                int i3 = -scrollX;
                int i4 = clientHeight - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i3 == 0 && i4 == 0) {
                    LIZLLL(false);
                    LJIILJJIL();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientHeight2 = getClientHeight();
                    float f = clientHeight2;
                    float f2 = clientHeight2 / 2;
                    float fSin = f2 + (((float) Math.sin((float) ((Math.min(1.0f, (Math.abs(i3) * 1.0f) / f) - 0.5f) * 0.4712389167638204d))) * f2);
                    int iAbs2 = Math.abs(i2);
                    if (iAbs2 > 0) {
                        iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                    } else {
                        iAbs = (int) (((Math.abs(i3) / ((f * this.f.getPageWidth(this.g)) + this.n)) + 1.0f) * 100.0f);
                    }
                    int iMin = Math.min(iAbs, 600);
                    this.l = false;
                    this.k.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i3, i4, iMin);
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
            if (z2 && (list2 = this.S) != null && !((ArrayList) list2).isEmpty()) {
                Iterator it = ((ArrayList) this.S).iterator();
                while (it.hasNext()) {
                    ((ViewPager.OnPageChangeListener) it.next()).onPageSelected(i);
                }
                return;
            }
            return;
        }
        if (z2 && (list = this.S) != null && !((ArrayList) list).isEmpty()) {
            Iterator it2 = ((ArrayList) this.S).iterator();
            while (it2.hasNext()) {
                ((ViewPager.OnPageChangeListener) it2.next()).onPageSelected(i);
            }
        }
        LIZLLL(false);
        scrollTo(0, clientHeight);
        LJIIL(clientHeight);
    }

    public static boolean LIZJ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i5 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && (i4 = i2 + scrollX) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                    return true;
                }
            }
        }
        if (z && ViewCompat.canScrollVertically(view, -i)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.VerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
