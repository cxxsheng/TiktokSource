package com.ss.android.ugc.aweme.teen.commonfeed.ui.widget;

import X.AbstractC2139508Jq;
import X.C1EXM;
import X.C1EXQ;
import X.C1EYA;
import X.C1EYO;
import X.C2287121EXj;
import X.C2287271EXy;
import X.RunnableC2287191EXq;
import Y.AComparatorS98S0000000_49;
import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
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
import androidx.core.view.VelocityTrackerCompat;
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
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class VerticalViewPager extends AbstractC2139508Jq {
    public static final int[] g1 = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 p1 = new AComparatorS98S0000000_49(15);
    public static final C1EYA u1 = new Interpolator() { // from class: X.1EYA
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final C1EXQ v1 = new Comparator<View>() { // from class: X.1EXQ
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            C1EXM c1exm = (C1EXM) view.getLayoutParams();
            C1EXM c1exm2 = (C1EXM) view2.getLayoutParams();
            boolean z = c1exm.LIZ;
            if (z != c1exm2.LIZ) {
                if (z) {
                    return 1;
                }
                return -1;
            }
            return c1exm.LJ - c1exm2.LJ;
        }
    };
    public static final Field x1;
    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public int H;
    public int H0;
    public VelocityTracker I;

    /* renamed from: J, reason: collision with root package name */
    public int f12939J;
    public int K;
    public int L;
    public ArrayList<View> L0;
    public int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public long f12940O;
    public EdgeEffectCompat P;
    public final RunnableC2287191EXq P0;
    public EdgeEffectCompat Q;
    public boolean R;
    public boolean S;
    public int T;
    public final List<ViewPager.OnPageChangeListener> U;
    public ViewPager.PageTransformer V;
    public int V0;
    public Method W;
    public boolean a;
    public int b;
    public boolean b1;
    public final ArrayList<C2287121EXj> c;
    public final C2287121EXj d;
    public final Rect e;
    public PagerAdapter f;
    public int g;
    public int h;
    public Parcelable i;
    public ClassLoader j;
    public Scroller k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C2287271EXy f12941m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f12942t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public void setOnAdapterChangeListener(C1EYO c1eyo) {
    }

    @Override // X.InterfaceC1965107g6
    public final boolean LIZJ() {
        return this.N;
    }

    @Override // X.AbstractC2139508Jq
    public final boolean LJI() {
        return this.b1;
    }

    @Override // X.AbstractC2139608Jr
    public PagerAdapter getAdapter() {
        return this.f;
    }

    @Override // X.AbstractC2139608Jr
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

    public final void LJIJJLI() {
        LJIL(this.g);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EXM();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final boolean LJJI() {
        this.H = -1;
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
        return this.P.onRelease() | this.Q.onRelease();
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
        TimonTransmit.android_view_View_removeCallbacks(this, this.P0);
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
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1EKl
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EYA] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1EXQ] */
    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            x1 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.ver1", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1965107g6
    public final boolean LIZLLL() {
        if (this.y) {
            return false;
        }
        this.N = true;
        setScrollState(1);
        this.G = 0.0f;
        this.E = 0.0f;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker == null) {
            this.I = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.I.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.f12940O = jUptimeMillis;
        return true;
    }

    public final void LJJIII() {
        if (this.H0 != 0) {
            ArrayList<View> arrayList = this.L0;
            if (arrayList == null) {
                this.L0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.L0.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i));
            }
            Collections.sort(this.L0, v1);
        }
    }

    @Override // X.InterfaceC1965107g6
    public final void LJ() {
        if (this.N) {
            if (this.f != null) {
                VelocityTracker velocityTracker = this.I;
                velocityTracker.computeCurrentVelocity(1000, this.K);
                int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.H);
                this.w = true;
                int clientHeight = getClientHeight();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                C2287121EXj c2287121EXjLJIILL = LJIILL();
                LJJII(LJIIL(c2287121EXjLJIILL.LIZIZ, ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY / clientHeight) - c2287121EXjLJIILL.LJ) / c2287121EXjLJIILL.LIZLLL, yVelocity, (int) (this.E - this.G)), true, true, yVelocity);
            }
            this.y = false;
            this.z = false;
            VelocityTracker velocityTracker2 = this.I;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.I = null;
            }
            this.N = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final C2287121EXj LJIILL() {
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
        C2287121EXj c2287121EXj = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.c.size()) {
            C2287121EXj c2287121EXj2 = this.c.get(i2);
            if (!z && c2287121EXj2.LIZIZ != (i = i3 + 1)) {
                c2287121EXj2 = this.d;
                c2287121EXj2.LJ = f2 + f3 + f;
                c2287121EXj2.LIZIZ = i;
                c2287121EXj2.LIZLLL = this.f.getPageWidth(i);
                i2--;
            }
            f2 = c2287121EXj2.LJ;
            float f4 = c2287121EXj2.LIZLLL + f2 + f;
            if (!z && fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f2) {
                return c2287121EXj;
            }
            if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= f4 && i2 != this.c.size() - 1) {
                i3 = c2287121EXj2.LIZIZ;
                f3 = c2287121EXj2.LIZLLL;
                i2++;
                z = false;
                c2287121EXj = c2287121EXj2;
            } else {
                return c2287121EXj2;
            }
        }
        return c2287121EXj;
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
                if (!LJIJI(currY)) {
                    this.k.abortAnimation();
                    scrollTo(currX, 0);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LJIIJ(true);
    }

    public final void LJIIJJI() {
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
            C2287121EXj c2287121EXj = this.c.get(i);
            int itemPosition = this.f.getItemPosition(c2287121EXj.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.c.remove(i);
                    i--;
                    if (!z2) {
                        this.f.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f.destroyItem((ViewGroup) this, c2287121EXj.LIZIZ, c2287121EXj.LIZ);
                    int i2 = this.g;
                    if (i2 == c2287121EXj.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c2287121EXj.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.g) {
                            iMax = itemPosition;
                        }
                        c2287121EXj.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.c, p1);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1EXM c1exm = (C1EXM) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4).getLayoutParams();
                if (!c1exm.LIZ) {
                    c1exm.LIZJ = 0.0f;
                }
            }
            LJJII(iMax, false, true, 0);
            requestLayout();
        }
    }

    public void setCanTouch(boolean z) {
        this.a = z;
    }

    public void setDisableScroll(boolean z) {
        this.b1 = z;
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

    public void setCurrentItemWithDefaultVelocity(int i) {
        this.w = false;
        LJJII(i, true, true, 1);
    }

    @Override // X.AbstractC2139608Jr
    public final void LJFF(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener == null) {
            return;
        }
        ((ArrayList) this.U).add(onPageChangeListener);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EXM) && super.checkLayoutParams(layoutParams)) {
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
        return new C1EXM(getContext(), attributeSet);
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

    public void setCurrentItem(int i) {
        this.w = false;
        LJJII(i, !this.R, false, 0);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            i = 1;
        }
        if (i != this.x) {
            this.x = i;
            LJIJJLI();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.n;
        this.n = i;
        int height = getHeight();
        LJJ(height, height, i, i2);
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

    public final C2287121EXj LJIILLIIL(int i) {
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            C2287121EXj c2287121EXj = this.c.get(i2);
            if (c2287121EXj.LIZIZ == i) {
                return c2287121EXj;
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

    public final C2287121EXj LJIILJJIL(View view) {
        for (int i = 0; i < this.c.size(); i++) {
            C2287121EXj c2287121EXj = this.c.get(i);
            if (this.f.isViewFromObject(view, c2287121EXj.LIZ)) {
                return c2287121EXj;
            }
        }
        return null;
    }

    public final void LJIJ(MotionEvent motionEvent) {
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
        C2287121EXj c2287121EXjLJIILJJIL;
        for (int i = 0; i < getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287121EXjLJIILJJIL = LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287121EXjLJIILJJIL.LIZIZ == this.g) {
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
        C2287121EXj c2287121EXjLJIILJJIL;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287121EXjLJIILJJIL = LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287121EXjLJIILJJIL.LIZIZ == this.g && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.f;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.b, savedState.c);
            LJJII(savedState.a, false, true, 0);
        } else {
            this.h = savedState.a;
            this.i = savedState.b;
            this.j = savedState.c;
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.W == null) {
            try {
                this.W = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.ver1", "sechidra3ordena2com12", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.W, this, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.com12.ui.w.ver1", "sechidra3ordena2com12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIJ(boolean z) {
        boolean z2;
        if (this.V0 == 2) {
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
                        LJIJI(currY);
                    }
                }
            }
        } else {
            z2 = false;
        }
        this.w = false;
        for (int i = 0; i < this.c.size(); i++) {
            C2287121EXj c2287121EXj = this.c.get(i);
            if (c2287121EXj.LIZJ) {
                c2287121EXj.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.P0);
            } else {
                this.P0.run();
            }
        }
    }

    public final boolean LJIJI(int i) {
        if (this.c.size() == 0) {
            if (this.R) {
                return false;
            }
            this.S = false;
            LJIIZILJ(0, 0.0f, 0);
            if (this.S) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2287121EXj c2287121EXjLJIILL = LJIILL();
        int clientHeight = getClientHeight();
        int i2 = this.n;
        int i3 = clientHeight + i2;
        float f = i2;
        float f2 = clientHeight;
        int i4 = c2287121EXjLJIILL.LIZIZ;
        float f3 = ((i / f2) - c2287121EXjLJIILL.LJ) / (c2287121EXjLJIILL.LIZLLL + (f / f2));
        this.S = false;
        LJIIZILJ(i4, f3, (int) (i3 * f3));
        if (this.S) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zLJIIIIZZ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zLJIIIIZZ = LJIIIIZZ(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zLJIIIIZZ = LJIIIIZZ(1);
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else {
                        zLJIIIIZZ = LJIIIIZZ(66);
                    }
                } else {
                    zLJIIIIZZ = LJIIIIZZ(17);
                }
                if (!zLJIIIIZZ) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public void setScrollState(int i) {
        boolean z;
        int i2;
        if (this.V0 == i) {
            return;
        }
        this.V0 = i;
        if (this.V != null) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (z) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                ViewCompat.setLayerType(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3), i2, null);
            }
        }
        List<ViewPager.OnPageChangeListener> list = this.U;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.U).iterator();
            while (it.hasNext()) {
                ((ViewPager.OnPageChangeListener) it.next()).onPageScrollStateChanged(i);
            }
        }
    }

    @Override // X.InterfaceC1965107g6
    public final void LIZIZ(float f) {
        if (this.N) {
            if (this.f == null) {
                return;
            }
            try {
                this.E += f;
                float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - f;
                float clientHeight = getClientHeight();
                float f2 = this.r * clientHeight;
                float f3 = this.s * clientHeight;
                C2287121EXj c2287121EXj = this.c.get(0);
                C2287121EXj c2287121EXj2 = this.c.get(r1.size() - 1);
                if (c2287121EXj.LIZIZ != 0) {
                    f2 = c2287121EXj.LJ * clientHeight;
                }
                if (c2287121EXj2.LIZIZ != this.f.getCount() - 1) {
                    f3 = c2287121EXj2.LJ * clientHeight;
                }
                if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f2) {
                    fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f2;
                } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f3) {
                    fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
                }
                int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                this.E += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
                scrollTo(getScrollX(), i);
                LJIJI(i);
                MotionEvent motionEventObtain = MotionEvent.obtain(this.f12940O, SystemClock.uptimeMillis(), 2, 0.0f, this.E, 0);
                if (this.I == null) {
                    this.I = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.I;
                if (velocityTracker == null) {
                    return;
                }
                velocityTracker.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.ver1", "fakdra2b", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                return;
            }
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(int r7) {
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
            android.graphics.Rect r0 = r6.LJIILIIL(r0, r5)
            int r1 = r0.top
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJIILIIL(r0, r4)
            int r0 = r0.top
            if (r4 == 0) goto L65
            if (r1 < r0) goto L65
            int r0 = r6.g
            if (r0 <= 0) goto Lc7
            int r0 = r0 - r3
            r6.w = r2
            r6.LJJII(r0, r3, r2, r2)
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
            android.graphics.Rect r0 = r6.LJIILIIL(r0, r5)
            int r1 = r0.bottom
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJIILIIL(r0, r4)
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
            r6.LJJII(r0, r3, r2, r2)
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
            r6.LJJII(r0, r3, r2, r2)
            goto L5a
        Lbc:
            int r0 = r6.g
            if (r0 <= 0) goto Lc7
            int r0 = r0 - r3
            r6.w = r2
            r6.LJJII(r0, r3, r2, r2)
            goto L5a
        Lc7:
            r3 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager.LJIIIIZZ(int):boolean");
    }

    public final boolean LJIJJ(float f) {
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
        C2287121EXj c2287121EXj = this.c.get(0);
        ArrayList<C2287121EXj> arrayList = this.c;
        boolean z2 = true;
        C2287121EXj c2287121EXj2 = arrayList.get(arrayList.size() - 1);
        if (c2287121EXj.LIZIZ != 0) {
            f3 = c2287121EXj.LJ * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (c2287121EXj2.LIZIZ != this.f.getCount() - 1) {
            f4 = c2287121EXj2.LJ * clientHeight;
            z2 = false;
        }
        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f3) {
            if (z) {
                zOnPull = this.P.onPull(Math.abs(f3 - fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
        } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f4) {
            if (z2) {
                zOnPull = this.Q.onPull(Math.abs(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - f4) / clientHeight);
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f4;
        }
        int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        this.D += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
        scrollTo(getScrollX(), i);
        LJIJI(i);
        return zOnPull;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        try {
            super.draw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.ver1", "dra", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f) != null && pagerAdapter.getCount() > 1)) {
            if (!this.P.isFinished()) {
                int iSave = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.r * height);
                this.P.setSize(width, height);
                zDraw = false | this.P.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.Q.isFinished()) {
                int iSave2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.s + 1.0f)) * height2);
                this.Q.setSize(width2, height2);
                zDraw |= this.Q.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.P.finish();
        this.Q.finish();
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
            C2287121EXj c2287121EXj = this.c.get(0);
            float f3 = c2287121EXj.LJ;
            int size = this.c.size();
            int i3 = this.c.get(size - 1).LIZIZ;
            for (int i4 = c2287121EXj.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c2287121EXj.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c2287121EXj = this.c.get(i2);
                }
                if (i4 == i) {
                    float f4 = c2287121EXj.LJ;
                    float f5 = c2287121EXj.LIZLLL;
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

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1EXy] */
    public void setAdapter(PagerAdapter pagerAdapter) throws IllegalAccessException, IllegalArgumentException {
        PagerAdapter pagerAdapter2 = this.f;
        if (pagerAdapter2 != null) {
            try {
                Field field = x1;
                if (field != null) {
                    field.set(pagerAdapter2, null);
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.ver1", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
            this.f.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.c.size(); i++) {
                C2287121EXj c2287121EXj = this.c.get(i);
                this.f.destroyItem((ViewGroup) this, c2287121EXj.LIZIZ, c2287121EXj.LIZ);
            }
            this.f.finishUpdate((ViewGroup) this);
            this.c.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C1EXM) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).getLayoutParams()).LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                    i2--;
                }
                i2++;
            }
            this.g = 0;
            scrollTo(0, 0);
        }
        this.f = pagerAdapter;
        this.b = 0;
        if (pagerAdapter != null) {
            if (this.f12941m == null) {
                this.f12941m = new DataSetObserver() { // from class: X.1EXy
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        this.LIZ.LJIIJJI();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() {
                        this.LIZ.LJIIJJI();
                    }
                };
            }
            PagerAdapter pagerAdapter3 = this.f;
            C2287271EXy c2287271EXy = this.f12941m;
            try {
                Field field2 = x1;
                if (field2 != null) {
                    field2.set(pagerAdapter3, c2287271EXy);
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.com12.ui.w.ver1", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
            this.w = false;
            boolean z = this.R;
            this.R = true;
            this.b = this.f.getCount();
            if (this.h >= 0) {
                this.f.restoreState(this.i, this.j);
                LJJII(this.h, false, true, 0);
                this.h = -1;
                this.i = null;
                this.j = null;
                return;
            }
            if (!z) {
                LJIJJLI();
            } else {
                requestLayout();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3 A[Catch: IllegalStateException -> 0x0175, IllegalArgumentException -> 0x018e, TryCatch #3 {IllegalArgumentException -> 0x018e, IllegalStateException -> 0x0175, blocks: (B:5:0x000c, B:7:0x0010, B:9:0x0016, B:12:0x001e, B:14:0x0022, B:16:0x0028, B:18:0x002c, B:19:0x0032, B:30:0x004d, B:31:0x005e, B:32:0x0070, B:34:0x0074, B:64:0x0148, B:35:0x007f, B:37:0x0083, B:39:0x008c, B:40:0x0092, B:44:0x00b5, B:46:0x00bd, B:47:0x00c0, B:49:0x00c8, B:50:0x00cc, B:52:0x00dc, B:56:0x00f3, B:53:0x00df, B:55:0x00e3, B:57:0x00f8, B:59:0x00fc, B:61:0x011d, B:62:0x0142, B:65:0x014c), top: B:90:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0148 A[Catch: IllegalStateException -> 0x0175, IllegalArgumentException -> 0x018e, TryCatch #3 {IllegalArgumentException -> 0x018e, IllegalStateException -> 0x0175, blocks: (B:5:0x000c, B:7:0x0010, B:9:0x0016, B:12:0x001e, B:14:0x0022, B:16:0x0028, B:18:0x002c, B:19:0x0032, B:30:0x004d, B:31:0x005e, B:32:0x0070, B:34:0x0074, B:64:0x0148, B:35:0x007f, B:37:0x0083, B:39:0x008c, B:40:0x0092, B:44:0x00b5, B:46:0x00bd, B:47:0x00c0, B:49:0x00c8, B:50:0x00cc, B:52:0x00dc, B:56:0x00f3, B:53:0x00df, B:55:0x00e3, B:57:0x00f8, B:59:0x00fc, B:61:0x011d, B:62:0x0142, B:65:0x014c), top: B:90:0x000c }] */
    @Override // X.AbstractC2139508Jq, X.AbstractC2139608Jr, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0350 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df A[PHI: r2 r12 r15
      0x00df: PHI (r2v15 int) = (r2v14 int), (r2v9 int), (r2v17 int) binds: [B:55:0x00d4, B:52:0x00be, B:45:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r12v11 int) = (r12v1 int), (r12v10 int), (r12v13 int) binds: [B:55:0x00d4, B:52:0x00be, B:45:0x00a6] A[DONT_GENERATE, DONT_INLINE]
      0x00df: PHI (r15v4 float) = (r15v2 float), (r15v3 float), (r15v1 float) binds: [B:55:0x00d4, B:52:0x00be, B:45:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0188 A[PHI: r8 r10
      0x0188: PHI (r8v17 float) = (r8v15 float), (r8v16 float), (r8v14 float) binds: [B:94:0x017d, B:91:0x0163, B:84:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r10v9 int) = (r10v7 int), (r10v8 int), (r10v6 int) binds: [B:94:0x017d, B:91:0x0163, B:84:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager.LJIL(int):void");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.H0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C1EXM) this.L0.get(i2).getLayoutParams()).LJFF;
    }

    public final C2287121EXj LJII(int i, int i2) {
        C2287121EXj c2287121EXj = new C2287121EXj();
        c2287121EXj.LIZIZ = i;
        c2287121EXj.LIZ = this.f.instantiateItem((ViewGroup) this, i);
        c2287121EXj.LIZLLL = this.f.getPageWidth(i);
        if (i2 >= 0 && i2 < this.c.size()) {
            this.c.add(i2, c2287121EXj);
            return c2287121EXj;
        }
        this.c.add(c2287121EXj);
        return c2287121EXj;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2287121EXj c2287121EXjLJIILJJIL;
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
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287121EXjLJIILJJIL = LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287121EXjLJIILJJIL.LIZIZ == this.g && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    public final Rect LJIILIIL(Rect rect, View view) {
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
        this.d = new C2287121EXj();
        this.e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.x = 1;
        this.H = -1;
        this.R = true;
        this.U = new ArrayList();
        this.P0 = new RunnableC2287191EXq(this);
        this.V0 = 0;
        this.b1 = false;
        this.a = true;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.k = new Scroller(context2, u1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.C = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.f12939J = (int) (400.0f * f);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.P = new EdgeEffectCompat(context2);
        this.Q = new EdgeEffectCompat(context2);
        this.L = (int) (25.0f * f);
        this.M = (int) (2.0f * f);
        this.A = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWT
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
                    com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r0 = r3.a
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
                    com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.f
                    if (r0 == 0) goto L43
                    int r0 = r0.getCount()
                    r2.setItemCount(r0)
                    com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r0 = r3.a
                    int r0 = r0.g
                    r2.setFromIndex(r0)
                    com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r0 = r3.a
                    int r0 = r0.g
                    r2.setToIndex(r0)
                L43:
                    return
                L44:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWT.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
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
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLT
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
    public final void onMeasure(int i, int i2) {
        C1EXM c1exm;
        C1EXM c1exm2;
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
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 && (c1exm2 = (C1EXM) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()) != null && c1exm2.LIZ) {
                int i6 = c1exm2.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c1exm2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = measuredWidth;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = measuredWidth;
                }
                int i11 = ((ViewGroup.LayoutParams) c1exm2).height;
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
        this.f12942t = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.u = true;
        LJIJJLI();
        this.u = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8 && ((c1exm = (C1EXM) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()) == null || !c1exm.LIZ)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.measure(this.f12942t, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * c1exm.LIZJ), 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EXM c1exm = (C1EXM) layoutParams;
        boolean z = c1exm.LIZ;
        c1exm.LIZ = z;
        if (this.u) {
            if (!z) {
                c1exm.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2287121EXj c2287121EXjLJIILJJIL;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (c2287121EXjLJIILJJIL = LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && c2287121EXjLJIILJJIL.LIZIZ == this.g) {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r11, float r12, int r13) {
        /*
            r10 = this;
            int r0 = r10.T
            r5 = 0
            if (r0 <= 0) goto L6c
            int r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r10)
            int r6 = r10.getPaddingTop()
            int r8 = r10.getPaddingBottom()
            int r7 = r10.getHeight()
            int r4 = r10.getChildCount()
            r3 = 0
        L1a:
            if (r3 >= r4) goto L6c
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r10, r3)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            X.1EXM r1 = (X.C1EXM) r1
            boolean r0 = r1.LIZ
            if (r0 == 0) goto L47
            int r0 = r1.LIZIZ
            r1 = r0 & 112(0x70, float:1.57E-43)
            r0 = 16
            if (r1 == r0) goto L50
            r0 = 48
            if (r1 == r0) goto L4a
            r0 = 80
            if (r1 == r0) goto L5d
            r0 = r6
        L3b:
            int r6 = r6 + r9
            int r1 = r2.getTop()
            int r6 = r6 - r1
            if (r6 == 0) goto L46
            r2.offsetTopAndBottom(r6)
        L46:
            r6 = r0
        L47:
            int r3 = r3 + 1
            goto L1a
        L4a:
            int r0 = r2.getHeight()
            int r0 = r0 + r6
            goto L3b
        L50:
            int r0 = r2.getMeasuredHeight()
            int r0 = r7 - r0
            int r0 = r0 / 2
            int r1 = java.lang.Math.max(r0, r6)
            goto L69
        L5d:
            int r1 = r7 - r8
            int r0 = r2.getMeasuredHeight()
            int r1 = r1 - r0
            int r0 = r2.getMeasuredHeight()
            int r8 = r8 + r0
        L69:
            r0 = r6
            r6 = r1
            goto L3b
        L6c:
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r10.U
            if (r0 == 0) goto L90
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L90
            java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener> r0 = r10.U
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L80:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r1.next()
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = (androidx.viewpager.widget.ViewPager.OnPageChangeListener) r0
            r0.onPageScrolled(r11, r12, r13)
            goto L80
        L90:
            androidx.viewpager.widget.ViewPager$PageTransformer r0 = r10.V
            if (r0 == 0) goto Lc0
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r10)
            int r3 = r10.getChildCount()
        L9c:
            if (r5 >= r3) goto Lc0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r10, r5)
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            X.1EXM r0 = (X.C1EXM) r0
            boolean r0 = r0.LIZ
            if (r0 != 0) goto Lbd
            int r0 = r2.getTop()
            int r0 = r0 - r4
            float r1 = (float) r0
            int r0 = r10.getClientHeight()
            float r0 = (float) r0
            float r1 = r1 / r0
            androidx.viewpager.widget.ViewPager$PageTransformer r0 = r10.V
            r0.transformPage(r2, r1)
        Lbd:
            int r5 = r5 + 1
            goto L9c
        Lc0:
            r0 = 1
            r10.S = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager.LJIIZILJ(int, float, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.n;
            LJJ(i2, i4, i5, i5);
        }
    }

    public final int LJIIL(int i, float f, int i2, int i3) {
        float f2;
        if (Math.abs(i3) > this.L && Math.abs(i2) > this.f12939J) {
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

    public final void LJJ(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.c.isEmpty()) {
            if (!this.k.isFinished()) {
                this.k.setFinalY(getCurrentItem() * getClientHeight());
                return;
            }
            scrollTo(getScrollX(), (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3)));
            return;
        }
        C2287121EXj c2287121EXjLJIILLIIL = LJIILLIIL(this.g);
        if (c2287121EXjLJIILLIIL != null) {
            fMin = Math.min(c2287121EXjLJIILLIIL.LJ, this.s);
        } else {
            fMin = 0.0f;
        }
        int paddingTop = (int) (fMin * ((i - getPaddingTop()) - getPaddingBottom()));
        if (paddingTop == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
            return;
        }
        LJIIJ(false);
        scrollTo(getScrollX(), paddingTop);
    }

    public final void LJJII(int i, boolean z, boolean z2, int i2) {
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
            if (this.R) {
                this.g = i;
                if (z3 && (list = this.U) != null && !((ArrayList) list).isEmpty()) {
                    Iterator it = ((ArrayList) this.U).iterator();
                    while (it.hasNext()) {
                        ((ViewPager.OnPageChangeListener) it.next()).onPageSelected(i);
                    }
                }
                requestLayout();
                return;
            }
            LJIL(i);
            LJJIFFI(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public final void LJJIFFI(int i, boolean z, int i2, boolean z2) {
        int clientHeight;
        List<ViewPager.OnPageChangeListener> list;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int iAbs;
        List<ViewPager.OnPageChangeListener> list2;
        C2287121EXj c2287121EXjLJIILLIIL = LJIILLIIL(i);
        if (c2287121EXjLJIILLIIL != null) {
            clientHeight = (int) (getClientHeight() * Math.max(this.r, Math.min(c2287121EXjLJIILLIIL.LJ, this.s)));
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
                    LJIIJ(false);
                    LJIJJLI();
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
            if (z2 && (list2 = this.U) != null && !((ArrayList) list2).isEmpty()) {
                Iterator it = ((ArrayList) this.U).iterator();
                while (it.hasNext()) {
                    ((ViewPager.OnPageChangeListener) it.next()).onPageSelected(i);
                }
                return;
            }
            return;
        }
        if (z2 && (list = this.U) != null && !((ArrayList) list).isEmpty()) {
            Iterator it2 = ((ArrayList) this.U).iterator();
            while (it2.hasNext()) {
                ((ViewPager.OnPageChangeListener) it2.next()).onPageSelected(i);
            }
        }
        LJIIJ(false);
        scrollTo(0, clientHeight);
        LJIJI(clientHeight);
    }

    public final boolean LJIIIZ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i5 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && (i4 = i2 + scrollX) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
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
    public final void onLayout(boolean r18, int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
