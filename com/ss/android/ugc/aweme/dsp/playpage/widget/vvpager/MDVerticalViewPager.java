package com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager;

import X.C1EXL;
import X.C1EXP;
import X.C1EXR;
import X.C1EY5;
import X.C1EYM;
import X.C2287101EXh;
import X.C2287241EXv;
import X.RunnableC2287161EXn;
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
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class MDVerticalViewPager extends ViewGroup {
    public static final int[] U = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 V = new AComparatorS98S0000000_49(12);
    public static final C1EY5 W = new Interpolator() { // from class: X.1EY5
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public VelocityTracker G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f9642J;
    public int K;
    public EdgeEffectCompat L;
    public EdgeEffectCompat M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f9643O;
    public int P;
    public ViewPager.OnPageChangeListener Q;
    public Method R;
    public final RunnableC2287161EXn S;
    public int T;
    public int a;
    public final ArrayList<C2287101EXh> b;
    public final C2287101EXh c;
    public final Rect d;
    public PagerAdapter e;
    public int f;
    public int g;
    public Parcelable h;
    public ClassLoader i;
    public C1EXP j;
    public C2287241EXv k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f9644m;
    public int n;
    public int o;
    public float p;
    public float q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9645t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public void setOnAdapterChangeListener(C1EYM c1eym) {
    }

    public PagerAdapter getAdapter() {
        return this.e;
    }

    public int getCurrentItem() {
        return this.f;
    }

    public int getOffscreenPageLimit() {
        return this.v;
    }

    public int getPageMargin() {
        return this.l;
    }

    public final void LJIILL() throws Resources.NotFoundException {
        LJIILLIIL(this.f);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EXL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.S);
        super.onDetachedFromWindow();
    }

    public final void LJFF() {
        this.w = false;
        this.x = false;
        VelocityTracker velocityTracker = this.G;
        if (velocityTracker != null) {
            try {
                velocityTracker.recycle();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.vvp.mdv", "enddra2", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.G = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9644m;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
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

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1EKh
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final MDVerticalViewPager.SavedState[] newArray(int i) {
                return new MDVerticalViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final MDVerticalViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new MDVerticalViewPager.SavedState(parcel, classLoader);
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

    public final C2287101EXh LJIIIIZZ() {
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        float f;
        int i;
        int clientHeight = getClientHeight();
        float f2 = 0.0f;
        if (clientHeight > 0) {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / clientHeight;
            f = this.l / clientHeight;
        } else {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0.0f;
            f = 0.0f;
        }
        C2287101EXh c2287101EXh = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.b.size()) {
            C2287101EXh c2287101EXh2 = this.b.get(i2);
            if (!z && c2287101EXh2.LIZIZ != (i = i3 + 1)) {
                c2287101EXh2 = this.c;
                c2287101EXh2.LJ = f2 + f3 + f;
                c2287101EXh2.LIZIZ = i;
                c2287101EXh2.LIZLLL = this.e.getPageWidth(i);
                i2--;
            }
            f2 = c2287101EXh2.LJ;
            float f4 = c2287101EXh2.LIZLLL + f2 + f;
            if (!z && fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f2) {
                return c2287101EXh;
            }
            if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= f4 && i2 != this.b.size() - 1) {
                i3 = c2287101EXh2.LIZIZ;
                f3 = c2287101EXh2.LIZLLL;
                i2++;
                z = false;
                c2287101EXh = c2287101EXh2;
            } else {
                return c2287101EXh2;
            }
        }
        return c2287101EXh;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (!this.j.isFinished() && this.j.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.j.getCurrX();
            int currY = this.j.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJIILIIL(currY)) {
                    this.j.abortAnimation();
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
        int count = this.e.getCount();
        this.a = count;
        if (this.b.size() < (this.v * 2) + 1 && this.b.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.f;
        int i = 0;
        boolean z2 = false;
        while (i < this.b.size()) {
            C2287101EXh c2287101EXh = this.b.get(i);
            int itemPosition = this.e.getItemPosition(c2287101EXh.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.b.remove(i);
                    i--;
                    if (!z2) {
                        this.e.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.e.destroyItem((ViewGroup) this, c2287101EXh.LIZIZ, c2287101EXh.LIZ);
                    int i2 = this.f;
                    if (i2 == c2287101EXh.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c2287101EXh.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.f) {
                            iMax = itemPosition;
                        }
                        c2287101EXh.LIZIZ = itemPosition;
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
                C1EXL c1exl = (C1EXL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4).getLayoutParams();
                if (!c1exl.LIZ) {
                    c1exl.LIZJ = 0.0f;
                }
            }
            LJIJJ(iMax, false, true, 0);
            requestLayout();
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.Q = onPageChangeListener;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f9645t != z) {
            this.f9645t = z;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1EXL(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EXL) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EXL(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.s) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
        } else {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
    }

    public void setAutoScroll(Boolean bool) {
        C1EXP c1exp = this.j;
        boolean zBooleanValue = bool.booleanValue();
        c1exp.LIZJ = zBooleanValue;
        c1exp.LIZ.LIZJ = zBooleanValue;
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.u = false;
        LJIJJ(i, !this.N, false, 0);
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 2) {
            i = 2;
        }
        if (i != this.v) {
            this.v = i;
            LJIILL();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.l;
        this.l = i;
        int height = getHeight();
        LJIIZILJ(height, height, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    public void setScrollState(int i) {
        if (this.T == i) {
            return;
        }
        this.T = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.Q;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f9644m) {
            return false;
        }
        return true;
    }

    public final C2287101EXh LJIIIZ(int i) {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            C2287101EXh c2287101EXh = this.b.get(i2);
            if (c2287101EXh.LIZIZ == i) {
                return c2287101EXh;
            }
        }
        return null;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.f9644m = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final C2287101EXh LJII(View view) {
        for (int i = 0; i < this.b.size(); i++) {
            C2287101EXh c2287101EXh = this.b.get(i);
            if (this.e.isViewFromObject(view, c2287101EXh.LIZ)) {
                return c2287101EXh;
            }
        }
        return null;
    }

    public final boolean LJIIJ(int i) {
        if (this.e == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (i < 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= ((int) (clientHeight * this.p))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= ((int) (clientHeight * this.q))) {
            return false;
        }
        return true;
    }

    public final void LJIIL(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.F) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.C = MotionEventCompat.getY(motionEvent, i);
            this.F = MotionEventCompat.getPointerId(motionEvent, i);
            VelocityTracker velocityTracker = this.G;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C2287101EXh c2287101EXhLJII;
        for (int i = 0; i < getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287101EXhLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287101EXhLJII.LIZIZ == this.f) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2287101EXh c2287101EXhLJII;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287101EXhLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287101EXhLJII.LIZIZ == this.f && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
            LJIJJ(savedState.a, false, true, 0);
        } else {
            this.g = savedState.a;
            this.h = savedState.b;
            this.i = savedState.c;
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.R == null) {
            try {
                this.R = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.vvp.mdv", "sechidra3ordena2com12", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.R, this, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla9.w.vvp.mdv", "sechidra3ordena2com12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        if (this.T == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            this.j.abortAnimation();
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.j.getCurrX();
            int currY = this.j.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
            }
        } else {
            z2 = false;
        }
        this.u = false;
        for (int i = 0; i < this.b.size(); i++) {
            C2287101EXh c2287101EXh = this.b.get(i);
            if (c2287101EXh.LIZJ) {
                c2287101EXh.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.S);
            } else {
                this.S.run();
            }
        }
    }

    public final boolean LJIILIIL(int i) {
        if (this.b.size() == 0) {
            this.f9643O = false;
            LJIIJJI(0, 0.0f, 0);
            if (this.f9643O) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2287101EXh c2287101EXhLJIIIIZZ = LJIIIIZZ();
        int clientHeight = getClientHeight();
        int i2 = this.l;
        int i3 = clientHeight + i2;
        float f = i2;
        float f2 = clientHeight;
        int i4 = c2287101EXhLJIIIIZZ.LIZIZ;
        float f3 = ((i / f2) - c2287101EXhLJIIIIZZ.LJ) / (c2287101EXhLJIIIIZZ.LIZLLL + (f / f2));
        this.f9643O = false;
        LJIIJJI(i4, f3, (int) (i3 * f3));
        if (this.f9643O) {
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bf  */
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
            if (r5 == 0) goto L98
            if (r5 == r4) goto L98
            if (r7 != r0) goto L68
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r5)
            int r1 = r0.top
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r4)
            int r0 = r0.top
            if (r4 == 0) goto L63
            if (r1 < r0) goto L63
            int r0 = r6.f
            if (r0 <= 0) goto Lbf
            int r0 = r0 - r3
            r6.LJIJI(r0, r3)
        L58:
            r2 = r3
        L59:
            if (r2 == 0) goto L62
            int r0 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r0)
        L62:
            return r2
        L63:
            boolean r2 = r5.requestFocus()
            goto L59
        L68:
            if (r7 != r1) goto L62
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r5)
            int r1 = r0.bottom
            android.graphics.Rect r0 = r6.d
            android.graphics.Rect r0 = r6.LJI(r0, r4)
            int r0 = r0.bottom
            if (r4 == 0) goto L93
            if (r1 > r0) goto L93
            androidx.viewpager.widget.PagerAdapter r0 = r6.e
            if (r0 == 0) goto Lbf
            int r1 = r6.f
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lbf
            int r0 = r6.f
            int r0 = r0 + 1
            r6.LJIJI(r0, r3)
            goto L58
        L93:
            boolean r2 = r5.requestFocus()
            goto L59
        L98:
            if (r7 == r0) goto Lb6
            if (r7 == r3) goto Lb6
            if (r7 == r1) goto La1
            r0 = 2
            if (r7 != r0) goto L62
        La1:
            androidx.viewpager.widget.PagerAdapter r0 = r6.e
            if (r0 == 0) goto Lbf
            int r1 = r6.f
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lbf
            int r0 = r6.f
            int r0 = r0 + 1
            r6.LJIJI(r0, r3)
            goto L58
        Lb6:
            int r0 = r6.f
            if (r0 <= 0) goto Lbf
            int r0 = r0 - r3
            r6.LJIJI(r0, r3)
            goto L58
        Lbf:
            r3 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager.LIZIZ(int):boolean");
    }

    public final boolean LJIILJJIL(float f) {
        boolean z;
        float f2 = this.C - f;
        this.C = f;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + f2;
        float clientHeight = getClientHeight();
        float f3 = this.p * clientHeight;
        float f4 = this.q * clientHeight;
        boolean zOnPull = false;
        C2287101EXh c2287101EXh = this.b.get(0);
        ArrayList<C2287101EXh> arrayList = this.b;
        boolean z2 = true;
        C2287101EXh c2287101EXh2 = arrayList.get(arrayList.size() - 1);
        if (c2287101EXh.LIZIZ != 0) {
            f3 = c2287101EXh.LJ * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (c2287101EXh2.LIZIZ != this.e.getCount() - 1) {
            f4 = c2287101EXh2.LJ * clientHeight;
            z2 = false;
        }
        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f3) {
            if (z) {
                zOnPull = this.L.onPull(Math.abs(f3 - fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
        } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f4) {
            if (z2) {
                zOnPull = this.M.onPull(Math.abs(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - f4) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f4;
        }
        int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        this.B += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
        scrollTo(getScrollX(), i);
        LJIILIIL(i);
        return zOnPull;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.e) != null && pagerAdapter.getCount() > 1)) {
            if (!this.L.isFinished()) {
                int iSave = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.p * height);
                this.L.setSize(width, height);
                zDraw = false | this.L.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.M.isFinished()) {
                int iSave2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.q + 1.0f)) * height2);
                this.M.setSize(width2, height2);
                zDraw |= this.M.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.L.finish();
        this.M.finish();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.l > 0 && this.f9644m != null && this.b.size() > 0 && this.e != null) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            float height = getHeight();
            float f2 = this.l / height;
            int i2 = 0;
            C2287101EXh c2287101EXh = this.b.get(0);
            float f3 = c2287101EXh.LJ;
            int size = this.b.size();
            int i3 = this.b.get(size - 1).LIZIZ;
            for (int i4 = c2287101EXh.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c2287101EXh.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c2287101EXh = this.b.get(i2);
                }
                if (i4 == i) {
                    float f4 = c2287101EXh.LJ;
                    float f5 = c2287101EXh.LIZLLL;
                    f = (f4 + f5) * height;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.e.getPageWidth(i4);
                    f = (f3 + pageWidth) * height;
                    f3 += pageWidth + f2;
                }
                int i5 = this.l;
                if (i5 + f > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                    this.f9644m.setBounds(this.n, (int) f, this.o, (int) (i5 + f + 0.5f));
                    this.f9644m.draw(canvas);
                }
                if (f > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + r8) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1EXv] */
    public void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        PagerAdapter pagerAdapter2 = this.e;
        if (pagerAdapter2 != null) {
            pagerAdapter2.unregisterDataSetObserver(this.k);
            this.e.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.b.size(); i++) {
                C2287101EXh c2287101EXh = this.b.get(i);
                this.e.destroyItem((ViewGroup) this, c2287101EXh.LIZIZ, c2287101EXh.LIZ);
            }
            this.e.finishUpdate((ViewGroup) this);
            this.b.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C1EXL) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).getLayoutParams()).LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                    i2--;
                }
                i2++;
            }
            this.f = 0;
            scrollTo(0, 0);
        }
        this.e = pagerAdapter;
        this.a = 0;
        if (pagerAdapter != null) {
            if (this.k == null) {
                this.k = new DataSetObserver() { // from class: X.1EXv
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
            this.e.registerDataSetObserver(this.k);
            this.u = false;
            boolean z = this.N;
            this.N = true;
            this.a = this.e.getCount();
            if (this.g >= 0) {
                this.e.restoreState(this.h, this.i);
                LJIJJ(this.g, false, true, 0);
                this.g = -1;
                this.h = null;
                this.i = null;
                return;
            }
            if (!z) {
                LJIILL();
            } else {
                requestLayout();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x017e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager.onTouchEvent(android.view.MotionEvent):boolean");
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
    public final void LJIILLIIL(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager.LJIILLIIL(int):void");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public final void LJIJI(int i, boolean z) throws Resources.NotFoundException {
        this.u = false;
        LJIJJ(i, z, false, 0);
    }

    public final C2287101EXh LIZ(int i, int i2) {
        C2287101EXh c2287101EXh = new C2287101EXh();
        c2287101EXh.LIZIZ = i;
        c2287101EXh.LIZ = this.e.instantiateItem((ViewGroup) this, i);
        c2287101EXh.LIZLLL = this.e.getPageWidth(i);
        if (i2 >= 0 && i2 < this.b.size()) {
            this.b.add(i2, c2287101EXh);
            return c2287101EXh;
        }
        this.b.add(c2287101EXh);
        return c2287101EXh;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2287101EXh c2287101EXhLJII;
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
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287101EXhLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287101EXhLJII.LIZIZ == this.f && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestFocus(i, rect)) {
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

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1D5e] */
    public MDVerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList<>();
        this.c = new C2287101EXh();
        this.d = new Rect();
        this.g = -1;
        this.h = null;
        this.i = null;
        this.p = -3.4028235E38f;
        this.q = Float.MAX_VALUE;
        this.v = 2;
        this.F = -1;
        this.N = true;
        this.S = new RunnableC2287161EXn(this);
        this.T = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.j = new C1EXP(context2, new C1EXR(new Interpolator() { // from class: X.1D5e
            public final InterpolatorC836940Wld LIZ = new InterpolatorC836940Wld(19);

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return this.LIZ.getInterpolation(f);
            }
        }));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.A = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.H = (int) (400.0f * f);
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.L = new EdgeEffectCompat(context2);
        this.M = new EdgeEffectCompat(context2);
        this.f9642J = (int) (25.0f * f);
        this.K = (int) (2.0f * f);
        this.y = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWW
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
                PagerAdapter pagerAdapter = this.a.e;
                if (pagerAdapter != null && pagerAdapter.getCount() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfoCompat.setScrollable(z);
                if (this.a.LJIIJ(1)) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
                if (this.a.LJIIJ(-1)) {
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
                    com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L44
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L44
                L1d:
                    r2.setScrollable(r0)
                    int r1 = r5.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L43
                    com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.e
                    if (r0 == 0) goto L43
                    int r0 = r0.getCount()
                    r2.setItemCount(r0)
                    com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager r0 = r3.a
                    int r0 = r0.f
                    r2.setFromIndex(r0)
                    com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager r0 = r3.a
                    int r0 = r0.f
                    r2.setToIndex(r0)
                L43:
                    return
                L44:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWW.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) throws Resources.NotFoundException {
                if (super.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && this.a.LJIIJ(-1)) {
                        MDVerticalViewPager mDVerticalViewPager = this.a;
                        mDVerticalViewPager.setCurrentItem(mDVerticalViewPager.f - 1);
                        return true;
                    }
                    return false;
                }
                if (this.a.LJIIJ(1)) {
                    MDVerticalViewPager mDVerticalViewPager2 = this.a;
                    mDVerticalViewPager2.setCurrentItem(mDVerticalViewPager2.f + 1);
                    return true;
                }
                return false;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    public final void LJIJJLI(int i, int i2) throws Resources.NotFoundException {
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int i3 = -scrollX;
        int i4 = i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (i3 == 0 && i4 == 0) {
            LIZLLL(false);
            LJIILL();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        float f = clientHeight;
        float f2 = clientHeight / 2;
        float fSin = f2 + (((float) Math.sin((float) ((Math.min(1.0f, (Math.abs(i3) * 1.0f) / f) - 0.5f) * 0.4712389167638204d))) * f2);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i3) / ((f * this.e.getPageWidth(this.f)) + this.l)) + 1.0f) * 100.0f);
        }
        this.j.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i3, i4, Math.min(iAbs, 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C1EXL c1exl;
        C1EXL c1exl2;
        boolean z;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.z = Math.min(measuredHeight / 10, this.y);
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
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && (c1exl2 = (C1EXL) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()) != null && c1exl2.LIZ) {
                int i6 = c1exl2.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c1exl2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = measuredWidth;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = measuredWidth;
                }
                int i11 = ((ViewGroup.LayoutParams) c1exl2).height;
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
        this.r = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.s = true;
        LJIILL();
        this.s = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8 && ((c1exl = (C1EXL) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()) == null || !c1exl.LIZ)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.measure(this.r, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * c1exl.LIZJ), 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EXL c1exl = (C1EXL) layoutParams;
        boolean z = c1exl.LIZ;
        c1exl.LIZ = z;
        if (this.s) {
            if (!z) {
                c1exl.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r10, float r11, int r12) {
        /*
            r9 = this;
            int r0 = r9.P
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
            X.1EXL r1 = (X.C1EXL) r1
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
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r9.Q
            if (r0 == 0) goto L72
            r0.onPageScrolled(r10, r11, r12)
        L72:
            r0 = 1
            r9.f9643O = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager.LJIIJJI(int, float, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2287101EXh c2287101EXhLJII;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287101EXhLJII = LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287101EXhLJII.LIZIZ == this.f) {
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

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.l;
            LJIIZILJ(i2, i4, i5, i5);
        }
    }

    public final void LJIJ(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        int clientHeight;
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        C2287101EXh c2287101EXhLJIIIZ = LJIIIZ(i);
        if (c2287101EXhLJIIIZ != null) {
            clientHeight = (int) (getClientHeight() * Math.max(this.p, Math.min(c2287101EXhLJIIIZ.LJ, this.q)));
        } else {
            clientHeight = 0;
        }
        if (z) {
            LJIJJLI(clientHeight, i2);
            if (z2 && (onPageChangeListener2 = this.Q) != null) {
                onPageChangeListener2.onPageSelected(i);
                return;
            }
            return;
        }
        if (z2 && (onPageChangeListener = this.Q) != null) {
            onPageChangeListener.onPageSelected(i);
        }
        LIZLLL(false);
        scrollTo(0, clientHeight);
        LJIILIIL(clientHeight);
    }

    public final void LJIJJ(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        ViewPager.OnPageChangeListener onPageChangeListener;
        PagerAdapter pagerAdapter = this.e;
        boolean z3 = false;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.f == i && this.b.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.e.getCount()) {
                i = this.e.getCount() - 1;
            }
            int i3 = this.v;
            int i4 = this.f;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.b.size(); i5++) {
                    this.b.get(i5).LIZJ = true;
                }
            }
            if (this.f != i) {
                z3 = true;
            }
            if (this.N) {
                this.f = i;
                if (z3 && (onPageChangeListener = this.Q) != null) {
                    onPageChangeListener.onPageSelected(i);
                }
                requestLayout();
                return;
            }
            LJIILLIIL(i);
            LJIJ(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public final void LJIIZILJ(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.b.isEmpty()) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3));
            scrollTo(getScrollX(), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            if (!this.j.isFinished()) {
                this.j.startScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, (int) (LJIIIZ(this.f).LJ * i), this.j.getDuration() - this.j.timePassed());
                return;
            }
            return;
        }
        C2287101EXh c2287101EXhLJIIIZ = LJIIIZ(this.f);
        if (c2287101EXhLJIIIZ != null) {
            fMin = Math.min(c2287101EXhLJIIIZ.LJ, this.q);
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
