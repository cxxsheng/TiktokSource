package dmt.viewpager;

import X.C07KB;
import X.C0O9V;
import X.C1BR3;
import X.C1CS6;
import X.C1CS8;
import X.C1CSD;
import X.C21314118Mm;
import X.C2232981CLd;
import X.C2286901EWn;
import X.C2286921EWp;
import X.C2286941EWr;
import X.InterfaceC20227013yT;
import X.InterfaceC21648519hA;
import X.InterpolatorC2286961EWt;
import X.RunnableC2286931EWq;
import Y.AComparatorS98S0000000_49;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import com.ss.android.ugc.aweme.experiment.ViewPagerConfigurationScrollFix;
import com.ss.android.ugc.aweme.experiment.ViewPagerSlideVelocityOpt;
import com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.lancet.refact.CustomViewPagerInvoker;
import com.ss.android.ugc.aweme.lancet.refact.JatoBoostInvoker;
import com.ss.android.ugc.aweme.setting.FoldViewPagerScrollFix;
import dmt.viewpager.DmtViewPager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class DmtViewPager extends ViewGroup implements C1CS6 {
    public Drawable A;
    public int B;
    public int C;
    public boolean C1;
    public final RunnableC2286931EWq C2;
    public float D;
    public float E;
    public int F;
    public boolean G;
    public int G2;
    public boolean H;
    public int H0;
    public int H1;
    public int H2;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f14255J;
    public boolean K;
    public boolean L;
    public int L0;
    public int L1;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f14256O;
    public float P;
    public boolean P0;
    public int P1;
    public final C1CS8 P2;
    public float Q;
    public float R;
    public float S;
    public int T;
    public boolean T1;
    public final C2232981CLd T2;
    public VelocityTracker U;
    public int V;
    public long V0;
    public List<ViewPager.OnPageChangeListener> V1;
    public InterfaceC20227013yT V2;
    public int W;
    public boolean a;
    public boolean b;
    public EdgeEffect b1;
    public List<C1BR3> b2;
    public boolean c;
    public float d;
    public float e;
    public boolean f;
    public float g;
    public EdgeEffect g1;
    public List<InterfaceC21648519hA> g2;
    public float h;
    public double i;
    public double j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f14257m;
    public int n;
    public final ArrayList<C2286921EWp> o;
    public final C2286921EWp p;
    public boolean p1;
    public List<C0O9V> p2;
    public final Rect q;
    public PagerAdapter r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f14258t;
    public Parcelable u;
    public boolean u1;
    public List<C0O9V> u2;
    public ClassLoader v;
    public int v1;
    public ViewPager.OnPageChangeListener v2;
    public Scroller w;
    public boolean x;
    public boolean x1;
    public List<C07KB> x2;
    public C2286941EWr y;
    public long y1;
    public boolean y2;
    public int z;
    public static final int[] o3 = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 C3 = new AComparatorS98S0000000_49(18);
    public static final InterpolatorC2286961EWt G3 = new Interpolator() { // from class: X.1EWt
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* loaded from: classes14.dex */
    public @interface DecorView {
    }

    public void LJIILIIL() {
    }

    public boolean LJIILLIIL() {
        return this instanceof RecycleLazyViewPager;
    }

    public boolean LJIIZILJ() {
        return false;
    }

    public int LJIJI() {
        return 0;
    }

    public boolean LJJIFFI() {
        return false;
    }

    public void LJJIII(int i) {
    }

    public void canScrollMonitor(boolean z, View view) {
    }

    public Map<View, Integer> getViewIndexMap() {
        return null;
    }

    public RenderNode updateDisplayListIfDirty() {
        return dmt_viewpager_DmtViewPager_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyDmt(this);
    }

    public boolean LJI() {
        return this.I;
    }

    public PagerAdapter getAdapter() {
        return this.r;
    }

    public int getCurrentItem() {
        return this.s;
    }

    public int getOffscreenPageLimit() {
        return this.f14255J;
    }

    public float getOptPagerDegreeFractionForLeft() {
        return this.d;
    }

    public float getOptPagerDegreeFractionForRight() {
        return this.e;
    }

    public boolean getOptPagerEnableSlideChange() {
        return this.f;
    }

    public float getOptPagerSlideLeftSizePercent() {
        return this.g;
    }

    public float getOptPagerSlideRightSizePercent() {
        return this.h;
    }

    public int getPageMargin() {
        return this.z;
    }

    public int getPositionForSaveInstanceState() {
        return this.s;
    }

    @Override // X.C1CS6
    public C1CSD getViewPagerSyncStrategy() {
        return this.P2;
    }

    public final void LJJIJIIJI() throws Resources.NotFoundException {
        LJJIJIIJIL(this.s);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2286901EWn();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p1 = true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private float getDefaultWidthFactor() {
        if (this.f14255J <= 0) {
            return 1.0f;
        }
        return 2.0f;
    }

    public boolean LJJIIJZLJL() throws Resources.NotFoundException {
        int i = this.s;
        if (i > 0) {
            LJJJ(i - 1, true);
            return true;
        }
        return false;
    }

    public final boolean LJJIIZ() throws Resources.NotFoundException {
        PagerAdapter pagerAdapter = this.r;
        if (pagerAdapter != null && this.s < pagerAdapter.getCount() - 1) {
            LJJJ(this.s + 1, true);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.C2);
        Scroller scroller = this.w;
        if (scroller != null && !scroller.isFinished()) {
            this.w.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = getPositionForSaveInstanceState();
        PagerAdapter pagerAdapter = this.r;
        if (pagerAdapter != null) {
            savedState.b = pagerAdapter.saveState();
        }
        return savedState;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.1EKY
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new DmtViewPager.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new DmtViewPager.SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final DmtViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new DmtViewPager.SavedState(parcel, classLoader);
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

    public final boolean LJ() {
        if (this.K) {
            return false;
        }
        this.P0 = true;
        setScrollState(1);
        this.P = 0.0f;
        this.R = 0.0f;
        VelocityTracker velocityTracker = this.U;
        if (velocityTracker == null) {
            this.U = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.U.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.V0 = jUptimeMillis;
        return true;
    }

    public final boolean LJJIL() {
        this.T = -1;
        this.K = false;
        this.L = false;
        VelocityTracker velocityTracker = this.U;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.U = null;
        }
        this.b1.onRelease();
        this.g1.onRelease();
        if (!this.b1.isFinished() && !this.g1.isFinished()) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() throws Resources.NotFoundException {
        if (this.P0) {
            if (this.r != null) {
                VelocityTracker velocityTracker = this.U;
                velocityTracker.computeCurrentVelocity(1000, this.W);
                int xVelocity = (int) velocityTracker.getXVelocity(this.T);
                this.I = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C2286921EWp c2286921EWpLJIL = LJIL();
                LJJJI(LJIIIZ(c2286921EWpLJIL.LIZIZ, ((scrollX / clientWidth) - c2286921EWpLJIL.LJ) / c2286921EWpLJIL.LIZLLL, xVelocity, (int) (this.P - this.R)), xVelocity, 0, true, true);
            }
            this.K = false;
            this.L = false;
            VelocityTracker velocityTracker2 = this.U;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.U = null;
            }
            this.P0 = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final C2286921EWp LJIL() {
        float scrollX;
        float f;
        int i;
        int clientWidth = getClientWidth();
        float f2 = 0.0f;
        if (clientWidth > 0) {
            scrollX = getScrollX() / clientWidth;
            f = this.z / clientWidth;
        } else {
            scrollX = 0.0f;
            f = 0.0f;
        }
        C2286921EWp c2286921EWp = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.o.size()) {
            C2286921EWp c2286921EWp2 = this.o.get(i2);
            if (!z && c2286921EWp2.LIZIZ != (i = i3 + 1)) {
                c2286921EWp2 = this.p;
                c2286921EWp2.LJ = f2 + f3 + f;
                c2286921EWp2.LIZIZ = i;
                c2286921EWp2.LIZLLL = this.r.getPageWidth(i);
                i2--;
            }
            f2 = c2286921EWp2.LJ;
            float f4 = c2286921EWp2.LIZLLL + f2 + f;
            if (!z && scrollX < f2) {
                return c2286921EWp;
            }
            if (scrollX >= f4 && i2 != this.o.size() - 1) {
                i3 = c2286921EWp2.LIZIZ;
                f3 = c2286921EWp2.LIZLLL;
                i2++;
                z = false;
                c2286921EWp = c2286921EWp2;
            } else {
                return c2286921EWp2;
            }
        }
        return c2286921EWp;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.x = true;
        if (!this.w.isFinished() && this.w.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.w.getCurrX();
            int currY = this.w.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJJIIZI(currX, 0)) {
                    this.w.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LJII(true);
    }

    public final void LJIIIIZZ() throws Resources.NotFoundException {
        boolean z;
        int count = this.r.getCount();
        this.n = count;
        if (this.o.size() < (this.f14255J * 2) + 1 && this.o.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.s;
        int i = 0;
        boolean z2 = false;
        while (i < this.o.size()) {
            C2286921EWp c2286921EWp = this.o.get(i);
            int itemPosition = this.r.getItemPosition(c2286921EWp.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.o.remove(i);
                    i--;
                    if (!z2) {
                        this.r.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.r.destroyItem((ViewGroup) this, c2286921EWp.LIZIZ, c2286921EWp.LIZ);
                    int i2 = this.s;
                    if (i2 == c2286921EWp.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c2286921EWp.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.s) {
                            iMax = itemPosition;
                        }
                        c2286921EWp.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.r.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.o, C3);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                C2286901EWn c2286901EWn = (C2286901EWn) childAt.getLayoutParams();
                if ((!LJIIZILJ() || LJIJJLI(childAt) != null) && !c2286901EWn.LIZ) {
                    c2286901EWn.LIZJ = 0.0f;
                }
            }
            LJJJI(iMax, 0, 2, false, true);
            requestLayout();
        }
    }

    public final void LJJI() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.w = new Scroller(context, G3);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f14256O = viewConfiguration.getScaledPagingTouchSlop();
        if (ViewPagerSlideVelocityOpt.LIZ().LIZ() && ViewPagerSlideVelocityOpt.LIZ().LIZJ() > 0) {
            this.V = (int) (ViewPagerSlideVelocityOpt.LIZ().LIZJ() * f);
        } else if (!this.c) {
            this.V = (int) (400.0f * f);
        } else {
            this.V = (int) (300.0f * f);
        }
        this.W = viewConfiguration.getScaledMaximumFlingVelocity();
        this.b1 = new EdgeEffect(context);
        this.g1 = new EdgeEffect(context);
        if (ViewPagerSlideVelocityOpt.LIZ().LIZ() && ViewPagerSlideVelocityOpt.LIZ().LIZIZ() > 0) {
            this.H0 = (int) (ViewPagerSlideVelocityOpt.LIZ().LIZIZ() * f);
        } else {
            this.H0 = (int) (25.0f * f);
        }
        this.L0 = (int) (2.0f * f);
        this.M = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWX
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(C1CWX.class.getName());
                PagerAdapter pagerAdapter = this.a.r;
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
                    java.lang.Class<X.1CWX> r0 = X.C1CWX.class
                    java.lang.String r0 = r0.getName()
                    r4.setClassName(r0)
                    dmt.viewpager.DmtViewPager r0 = r2.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.r
                    if (r0 == 0) goto L40
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L40
                L19:
                    r4.setScrollable(r0)
                    int r1 = r4.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L3f
                    dmt.viewpager.DmtViewPager r0 = r2.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.r
                    if (r0 == 0) goto L3f
                    int r0 = r0.getCount()
                    r4.setItemCount(r0)
                    dmt.viewpager.DmtViewPager r0 = r2.a
                    int r0 = r0.s
                    r4.setFromIndex(r0)
                    dmt.viewpager.DmtViewPager r0 = r2.a
                    int r0 = r0.s
                    r4.setToIndex(r0)
                L3f:
                    return
                L40:
                    r0 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWX.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                    DmtViewPager dmtViewPager = this.a;
                    dmtViewPager.setCurrentItem(dmtViewPager.s - 1);
                    return true;
                }
                if (!this.a.canScrollHorizontally(1)) {
                    return false;
                }
                DmtViewPager dmtViewPager2 = this.a;
                dmtViewPager2.setCurrentItem(dmtViewPager2.s + 1);
                return true;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        if (this.y2) {
            ViewCompat.setOnApplyWindowInsetsListener(this, null);
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(this, this.T2);
        }
        if (context.getResources() != null && context.getResources().getConfiguration() != null) {
            this.H2 = context.getResources().getConfiguration().screenWidthDp;
        }
    }

    public void setCanTouchBeforeScrollIdle(boolean z) {
        this.b = z;
    }

    public void setCurrentItemWithoutScroll(int i) {
        this.s = i;
    }

    public void setDefaultGutterSize(int i) {
        this.M = i;
    }

    public void setInLayoutMeasureOpt(boolean z) {
        this.k = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.v2 = onPageChangeListener;
    }

    public void setOnPageScrollChangeListener(InterfaceC20227013yT interfaceC20227013yT) {
        this.V2 = interfaceC20227013yT;
    }

    public void setScroller(Scroller scroller) {
        this.w = scroller;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.H != z) {
            this.H = z;
        }
    }

    @Override // X.C1CS6
    public final View LIZ(int i) {
        return getChildAt(i);
    }

    public void LJJIJLIJ(ViewPager.OnPageChangeListener onPageChangeListener) {
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            list.remove(onPageChangeListener);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setOptPagerDegreeFraction(float f) {
        this.d = f;
        this.e = f;
    }

    public int LJIJJ(float f) {
        return this.r.getCount() - 1;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C2286901EWn) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        if (this.y2) {
            return windowInsets;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2286901EWn(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.P2.LJIIL();
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.P2.LJII();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.G) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
            return;
        }
        try {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.view.View
    public void setClipBounds(Rect rect) {
        super.setClipBounds(rect);
        this.P2.LJII();
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
        super.setClipChildren(z);
        this.P2.LJII();
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.P2.LJII();
    }

    public void setCurrentItem(int i) throws Resources.NotFoundException {
        this.I = false;
        LJJJI(i, 0, 0, !this.p1, false);
    }

    public void setMaxSettleDuration(int i) {
        if (i < 0 || i > 600) {
            i = 600;
        }
        this.f14257m = i;
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            i = 1;
        }
        if (i != this.f14255J) {
            this.f14255J = i;
            LJJIJIIJI();
        }
    }

    public void setOptSkipRegisterInsetListener(boolean z) {
        this.y2 = z;
        if (z) {
            ViewCompat.setOnApplyWindowInsetsListener(this, null);
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(this, this.T2);
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.z;
        this.z = i;
        int width = getWidth();
        LJJIJIL(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.A) {
            return false;
        }
        return true;
    }

    public void LIZJ(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (this.V1 == null) {
            this.V1 = new ArrayList();
        }
        this.V1.add(onPageChangeListener);
    }

    public final C2286921EWp LJJ(int i) {
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            C2286921EWp c2286921EWp = this.o.get(i2);
            if (c2286921EWp.LIZIZ == i) {
                return c2286921EWp;
            }
        }
        return null;
    }

    public void setMinFlingDistance(int i) {
        if (i > 0) {
            this.H0 = i;
        } else {
            this.H0 = (int) (getContext().getResources().getDisplayMetrics().density * 25.0f);
        }
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.A = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.G2 == i) {
            return;
        }
        this.G2 = i;
        LJIIL(i);
        if (i == 0) {
            this.P2.LJI();
        } else {
            this.P2.LIZLLL();
        }
    }

    public static RenderNode dmt_viewpager_DmtViewPager_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyDmt(DmtViewPager dmtViewPager) {
        if (!C21314118Mm.LJFF) {
            return super.updateDisplayListIfDirty();
        }
        Intrinsics.checkNotNull(dmtViewPager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
        C1CSD viewPagerSyncStrategy = dmtViewPager.getViewPagerSyncStrategy();
        viewPagerSyncStrategy.LIZJ();
        try {
            return super.updateDisplayListIfDirty();
        } finally {
            viewPagerSyncStrategy.LIZ();
        }
    }

    public void LJIIJJI(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.v2;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            this.T1 = true;
            int size = ((ArrayList) list).size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.V1).get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageSelected(i);
                }
            }
            this.T1 = false;
        }
    }

    public void LJIIL(int i) {
        if (i == 0) {
            this.a = true;
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.v2;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            this.T1 = true;
            int size = ((ArrayList) list).size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.V1).get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i);
                }
            }
            this.T1 = false;
        }
    }

    public final C2286921EWp LJIJJLI(View view) {
        for (int i = 0; i < this.o.size(); i++) {
            C2286921EWp c2286921EWp = this.o.get(i);
            if (this.r.isViewFromObject(view, c2286921EWp.LIZ)) {
                return c2286921EWp;
            }
        }
        return null;
    }

    public final void LJJIIJ(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.T) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.P = motionEvent.getX(i);
            this.T = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.U;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C2286921EWp c2286921EWpLJIJJLI;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c2286921EWpLJIJJLI = LJIJJLI(childAt)) != null && c2286921EWpLJIJJLI.LIZIZ == this.s) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.r == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (clientWidth * this.D))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || scrollX >= ((int) (clientWidth * this.E))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2286921EWp c2286921EWpLJIJJLI;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c2286921EWpLJIJJLI = LJIJJLI(childAt)) != null && c2286921EWpLJIJJLI.LIZIZ == this.s && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.p2 != null) {
            for (int i = 0; i < ((ArrayList) this.p2).size(); i++) {
                ((C0O9V) ((ArrayList) this.p2).get(i)).onEvent(motionEvent);
            }
        }
        if (motionEvent.getPointerCount() > 1 && !this.a) {
            motionEvent.setAction(1);
        }
        if (!this.a) {
            return true;
        }
        this.L1++;
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.r;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.b, savedState.c);
            LJJJI(savedState.a, 0, 0, false, true);
        } else {
            this.f14258t = savedState.a;
            this.u = savedState.b;
            this.v = savedState.c;
        }
    }

    public void setLivePreviewScrollableAngle(double d) {
        if (d > 0.0d && d < 180.0d) {
            this.i = d;
            this.j = Math.tan(Math.toRadians(90.0d - (d / 2.0d)));
        } else {
            this.i = -1.0d;
            this.j = 1.0d;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) throws Resources.NotFoundException {
        boolean zLIZLLL;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zLIZLLL = LIZLLL(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zLIZLLL = LIZLLL(1);
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zLIZLLL = LJJIIZ();
                    } else {
                        zLIZLLL = LIZLLL(66);
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zLIZLLL = LJJIIJZLJL();
                } else {
                    zLIZLLL = LIZLLL(17);
                }
                if (!zLIZLLL) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        int i = this.H2;
        int i2 = configuration.screenWidthDp;
        if (i != i2) {
            this.H2 = i2;
            if (this instanceof MainScrollableViewPager) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.o.size()) {
                        break;
                    }
                    C2286921EWp c2286921EWp = this.o.get(i3);
                    if (c2286921EWp.LIZIZ == this.s) {
                        LJFF(c2286921EWp, i3, LJJ(this.s));
                        LJJIZ(this.s, 0, 0, false, false);
                        break;
                    }
                    i3++;
                }
            }
            LJJIII(this.H2);
            if (FoldViewPagerScrollFix.INSTANCE.getEnable()) {
                LJJIZ(this.s, 0, 0, false, false);
            }
        }
        this.l = false;
        if (Build.BRAND.equalsIgnoreCase("VIVO") && Build.MODEL.equalsIgnoreCase("V2178A")) {
            LJJIZ(this.s, 0, 0, false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.View r3 = r6.findFocus()
            r5 = 1
            r2 = 0
            r4 = 0
            if (r3 == r6) goto L2a
            if (r3 == 0) goto L2b
            android.view.ViewParent r1 = r3.getParent()
        Lf:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L1a
            if (r1 == r6) goto L2b
            android.view.ViewParent r1 = r1.getParent()
            goto Lf
        L1a:
            android.view.ViewParent r1 = r3.getParent()
        L1e:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2a
            r1.getClass()
            android.view.ViewParent r1 = r1.getParent()
            goto L1e
        L2a:
            r3 = r4
        L2b:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r4 = r0.findNextFocus(r6, r3, r7)
            r1 = 66
            r0 = 17
            if (r4 == 0) goto L84
            if (r4 == r3) goto L84
            if (r7 != r0) goto L64
            android.graphics.Rect r0 = r6.q
            android.graphics.Rect r0 = r6.LJIJ(r0, r4)
            int r1 = r0.left
            android.graphics.Rect r0 = r6.q
            android.graphics.Rect r0 = r6.LJIJ(r0, r3)
            int r0 = r0.left
            if (r3 == 0) goto L5f
            if (r1 < r0) goto L5f
            boolean r2 = r6.LJJIIJZLJL()
        L55:
            if (r2 == 0) goto L5e
            int r0 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r0)
        L5e:
            return r2
        L5f:
            boolean r2 = r4.requestFocus()
            goto L55
        L64:
            if (r7 != r1) goto L5e
            android.graphics.Rect r0 = r6.q
            android.graphics.Rect r0 = r6.LJIJ(r0, r4)
            int r1 = r0.left
            android.graphics.Rect r0 = r6.q
            android.graphics.Rect r0 = r6.LJIJ(r0, r3)
            int r0 = r0.left
            if (r3 == 0) goto L7f
            if (r1 > r0) goto L7f
            boolean r2 = r6.LJJIIZ()
            goto L55
        L7f:
            boolean r2 = r4.requestFocus()
            goto L55
        L84:
            if (r7 == r0) goto L92
            if (r7 == r5) goto L92
            if (r7 == r1) goto L8d
            r0 = 2
            if (r7 != r0) goto L5e
        L8d:
            boolean r2 = r6.LJJIIZ()
            goto L55
        L92:
            boolean r2 = r6.LJJIIJZLJL()
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.viewpager.DmtViewPager.LIZLLL(int):boolean");
    }

    public final void LJII(boolean z) {
        boolean z2;
        if (this.G2 == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            if (!this.w.isFinished()) {
                this.w.abortAnimation();
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int currX = this.w.getCurrX();
                int currY = this.w.getCurrY();
                if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        LJJIIZI(currX, 0);
                    }
                }
            } else if (this.w.getCurrX() != getScrollX() && getScrollX() % getMeasuredWidth() != 0) {
                scrollTo(this.w.getCurrX(), this.w.getCurrY());
            }
        } else {
            z2 = false;
        }
        this.I = false;
        for (int i = 0; i < this.o.size(); i++) {
            C2286921EWp c2286921EWp = this.o.get(i);
            if (c2286921EWp.LIZJ) {
                c2286921EWp.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                LJIILIIL();
                ViewCompat.postOnAnimation(this, this.C2);
            } else {
                this.C2.run();
            }
        }
    }

    public final void LJIILL(float f) {
        if (this.P0) {
            if (this.r == null) {
                return;
            }
            this.P += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.D * clientWidth;
            float f3 = this.E * clientWidth;
            C2286921EWp c2286921EWp = this.o.get(0);
            C2286921EWp c2286921EWp2 = this.o.get(r1.size() - 1);
            if (c2286921EWp.LIZIZ != 0) {
                f2 = c2286921EWp.LJ * clientWidth;
            }
            if (c2286921EWp2.LIZIZ != this.r.getCount() - 1) {
                f3 = c2286921EWp2.LJ * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.P += scrollX - i;
            scrollTo(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            LJJIIZI(i, 0);
            MotionEvent motionEventObtain = MotionEvent.obtain(this.V0, SystemClock.uptimeMillis(), 2, this.P, 0.0f, 0);
            this.U.addMovement(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final boolean LJJIJ(float f) {
        boolean z;
        boolean z2;
        float f2 = this.P - f;
        this.P = f;
        float scrollX = getScrollX() + f2;
        int clientWidth = getClientWidth();
        boolean z3 = true;
        int size = this.o.size() - 1;
        float f3 = this.D;
        float f4 = this.E;
        int i = this.o.get(0).LIZIZ;
        ArrayList<C2286921EWp> arrayList = this.o;
        int i2 = arrayList.get(arrayList.size() - 1).LIZIZ;
        int iLJIJI = LJIJI();
        if (iLJIJI > 0 && iLJIJI < this.o.size()) {
            f3 = this.o.get(iLJIJI).LJ;
        } else {
            iLJIJI = 0;
        }
        int iLJIJJ = LJIJJ(scrollX);
        if (iLJIJJ != this.r.getCount() - 1 && iLJIJJ >= i && iLJIJJ <= i2) {
            size = iLJIJJ - i;
            f4 = this.o.get(size).LJ;
        }
        float f5 = clientWidth;
        float f6 = f3 * f5;
        float f7 = f4 * f5;
        C2286921EWp c2286921EWp = this.o.get(iLJIJI);
        C2286921EWp c2286921EWp2 = this.o.get(size);
        if (c2286921EWp.LIZIZ != iLJIJI) {
            f6 = c2286921EWp.LJ * f5;
            z = false;
        } else {
            z = true;
        }
        if (c2286921EWp2.LIZIZ != iLJIJJ) {
            f7 = c2286921EWp2.LJ * f5;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f6) {
            if (z) {
                this.b1.onPull(Math.abs(f6 - scrollX) / f5);
            } else {
                z3 = false;
            }
            scrollX = f6;
        } else if (scrollX > f7) {
            if (z2) {
                this.g1.onPull(Math.abs(scrollX - f7) / f5);
            } else {
                z3 = false;
            }
            scrollX = f7;
        } else {
            z3 = false;
        }
        int i3 = (int) scrollX;
        this.P += scrollX - i3;
        scrollTo(i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        LJJIIZI(i3, 0);
        return z3;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.r) != null && pagerAdapter.getCount() > 1)) {
            if (!this.b1.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.D * width);
                this.b1.setSize(height, width);
                zDraw = false | this.b1.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.g1.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.E + 1.0f)) * width2);
                this.g1.setSize(height2, width2);
                zDraw |= this.g1.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.b1.finish();
        this.g1.finish();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.z > 0 && this.A != null && this.o.size() > 0 && this.r != null) {
            int scrollX = getScrollX();
            float width = getWidth();
            float f2 = this.z / width;
            int i2 = 0;
            C2286921EWp c2286921EWp = this.o.get(0);
            float f3 = c2286921EWp.LJ;
            int size = this.o.size();
            int i3 = this.o.get(size - 1).LIZIZ;
            for (int i4 = c2286921EWp.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c2286921EWp.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c2286921EWp = this.o.get(i2);
                }
                if (i4 == i) {
                    float f4 = c2286921EWp.LJ;
                    float f5 = c2286921EWp.LIZLLL;
                    f = (f4 + f5) * width;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.r.getPageWidth(i4);
                    f = (f3 + pageWidth) * width;
                    f3 += pageWidth + f2;
                }
                if (this.z + f > scrollX) {
                    this.A.setBounds(Math.round(f), this.B, Math.round(this.z + f), this.C);
                    this.A.draw(canvas);
                }
                if (f > scrollX + r9) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.1EWr] */
    public void setAdapter(PagerAdapter pagerAdapter) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        JatoBoostInvoker.createIJatoBoostInvokerbyMonsterPlugin(false).invoke(this);
        PagerAdapter pagerAdapter2 = this.r;
        if (pagerAdapter2 != null) {
            LJJJIL(pagerAdapter2, null);
            this.r.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.o.size(); i++) {
                C2286921EWp c2286921EWp = this.o.get(i);
                this.r.destroyItem((ViewGroup) this, c2286921EWp.LIZIZ, c2286921EWp.LIZ);
            }
            this.r.finishUpdate((ViewGroup) this);
            this.o.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C2286901EWn) getChildAt(i2).getLayoutParams()).LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                    i2--;
                }
                i2++;
            }
            this.s = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.r;
        this.r = pagerAdapter;
        this.n = 0;
        if (pagerAdapter != null) {
            if (this.y == null) {
                this.y = new DataSetObserver() { // from class: X.1EWr
                    @Override // android.database.DataSetObserver
                    public final void onChanged() throws Resources.NotFoundException {
                        this.LIZ.LJIIIIZZ();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() throws Resources.NotFoundException {
                        this.LIZ.LJIIIIZZ();
                    }
                };
            }
            LJJJIL(this.r, this.y);
            this.I = false;
            boolean z = this.p1;
            this.p1 = true;
            this.n = this.r.getCount();
            if (this.f14258t >= 0) {
                this.r.restoreState(this.u, this.v);
                LJJJI(this.f14258t, 0, 0, false, true);
                this.f14258t = -1;
                this.u = null;
                this.v = null;
            } else if (!z) {
                LJJIJIIJI();
            } else {
                requestLayout();
            }
            CustomViewPagerInvoker.createICustomViewPagerInvokerbyMonsterPlugin(false).invoke(this);
        }
        List<C07KB> list = this.x2;
        if (list != null && !((ArrayList) list).isEmpty()) {
            int size = ((ArrayList) this.x2).size();
            for (int i3 = 0; i3 < size; i3++) {
                ((C07KB) ((ArrayList) this.x2).get(i3)).LIZ(pagerAdapter3, pagerAdapter);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.1CLd] */
    public DmtViewPager(Context context) {
        super(context);
        this.a = true;
        this.b = true;
        this.d = 0.5f;
        this.e = 0.5f;
        this.g = 0.4f;
        this.h = 0.6f;
        this.i = -1.0d;
        this.j = 1.0d;
        this.l = true;
        this.f14257m = 600;
        this.o = new ArrayList<>();
        this.p = new C2286921EWp();
        this.q = new Rect();
        this.f14258t = -1;
        this.u = null;
        this.v = null;
        this.D = -3.4028235E38f;
        this.E = Float.MAX_VALUE;
        this.f14255J = 1;
        this.T = -1;
        this.p1 = true;
        this.x1 = false;
        this.y1 = 0L;
        this.C1 = false;
        this.H1 = -1;
        this.P1 = 0;
        this.T1 = false;
        this.y2 = false;
        this.C2 = new RunnableC2286931EWq(this);
        this.G2 = 0;
        this.H2 = 0;
        this.P2 = new C1CS8(this, this);
        this.T2 = new OnApplyWindowInsetsListener() { // from class: X.1CLd
            public final Rect a = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                SystemClock.currentThreadTimeMillis();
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
                    WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(this.b.getChildAt(i), windowInsetsCompatOnApplyWindowInsets);
                    rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
            }
        };
        LJJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.viewpager.DmtViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d5 A[PHI: r7 r8 r15
      0x00d5: PHI (r7v9 int) = (r7v1 int), (r7v8 int), (r7v11 int) binds: [B:52:0x00ca, B:49:0x00b4, B:42:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r8v4 int) = (r8v3 int), (r8v2 int), (r8v6 int) binds: [B:52:0x00ca, B:49:0x00b4, B:42:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r15v4 float) = (r15v2 float), (r15v3 float), (r15v1 float) binds: [B:52:0x00ca, B:49:0x00b4, B:42:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.viewpager.DmtViewPager.LJJIJIIJIL(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.viewpager.DmtViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public int LJJIJL(int i, int i2) {
        return getCurrentItem() * i;
    }

    public void LJJJ(int i, boolean z) throws Resources.NotFoundException {
        this.I = false;
        LJJJI(i, 0, 0, z, false);
    }

    public static void LJJJIL(PagerAdapter pagerAdapter, C2286941EWr c2286941EWr) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = PagerAdapter.class.getDeclaredMethod("setViewPagerObserver", DataSetObserver.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, pagerAdapter, new Object[]{c2286941EWr});
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final C2286921EWp LIZIZ(int i, int i2) {
        C2286921EWp c2286921EWp = new C2286921EWp();
        c2286921EWp.LIZIZ = i;
        c2286921EWp.LIZ = this.r.instantiateItem((ViewGroup) this, i);
        c2286921EWp.LIZLLL = this.r.getPageWidth(i);
        if (i2 >= 0 && i2 < this.o.size()) {
            this.o.add(i2, c2286921EWp);
            return c2286921EWp;
        }
        this.o.add(c2286921EWp);
        return c2286921EWp;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2286921EWp c2286921EWpLJIJJLI;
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
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (c2286921EWpLJIJJLI = LJIJJLI(childAt)) != null && c2286921EWpLJIJJLI.LIZIZ == this.s && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    public final Rect LJIJ(Rect rect, View view) {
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

    public final boolean LJJIIZI(int i, int i2) {
        if (this.o.size() == 0) {
            if (this.p1) {
                return false;
            }
            this.u1 = false;
            LJJII(0.0f, 0, 0, i2);
            if (this.u1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2286921EWp c2286921EWpLJIL = LJIL();
        int clientWidth = getClientWidth();
        int i3 = this.z;
        int i4 = clientWidth + i3;
        float f = i3;
        float f2 = clientWidth;
        int i5 = c2286921EWpLJIL.LIZIZ;
        float f3 = ((i / f2) - c2286921EWpLJIL.LJ) / (c2286921EWpLJIL.LIZLLL + (f / f2));
        this.u1 = false;
        LJJII(f3, i5, (int) (i4 * f3), i2);
        if (this.u1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.1CLd] */
    public DmtViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.b = true;
        this.d = 0.5f;
        this.e = 0.5f;
        this.g = 0.4f;
        this.h = 0.6f;
        this.i = -1.0d;
        this.j = 1.0d;
        this.l = true;
        this.f14257m = 600;
        this.o = new ArrayList<>();
        this.p = new C2286921EWp();
        this.q = new Rect();
        this.f14258t = -1;
        this.u = null;
        this.v = null;
        this.D = -3.4028235E38f;
        this.E = Float.MAX_VALUE;
        this.f14255J = 1;
        this.T = -1;
        this.p1 = true;
        this.x1 = false;
        this.y1 = 0L;
        this.C1 = false;
        this.H1 = -1;
        this.P1 = 0;
        this.T1 = false;
        this.y2 = false;
        this.C2 = new RunnableC2286931EWq(this);
        this.G2 = 0;
        this.H2 = 0;
        this.P2 = new C1CS8(this, this);
        this.T2 = new OnApplyWindowInsetsListener() { // from class: X.1CLd
            public final Rect a = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                SystemClock.currentThreadTimeMillis();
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
                    WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(this.b.getChildAt(i), windowInsetsCompatOnApplyWindowInsets);
                    rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
            }
        };
        LJJI();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C2286901EWn c2286901EWn;
        C2286901EWn c2286901EWn2;
        boolean z;
        int i3;
        this.P2.LIZIZ();
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.N = Math.min(measuredWidth / 10, this.M);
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
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c2286901EWn2 = (C2286901EWn) childAt.getLayoutParams()) != null && c2286901EWn2.LIZ) {
                int i6 = c2286901EWn2.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c2286901EWn2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c2286901EWn2).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = measuredHeight;
                    }
                } else {
                    i11 = measuredHeight;
                    i5 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.F = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.G = true;
        LJJIJIIJI();
        this.G = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c2286901EWn = (C2286901EWn) childAt2.getLayoutParams()) == null || !c2286901EWn.LIZ)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c2286901EWn.LIZJ), 1073741824), this.F);
                if (this.k && c2286901EWn.LIZLLL) {
                    c2286901EWn.LIZLLL = false;
                }
            }
        }
        this.P2.LJIIJ();
    }

    /* loaded from: classes40.dex */
    public enum DFrame {
        NONE(0),
        DELAY_3_FRAME(3),
        DELAY_5_FRAME(5),
        DELAY_7_FRAME(7);

        public final int frame;
        public static DFrame[] sDFrameValues = {NONE, DELAY_3_FRAME, DELAY_5_FRAME, DELAY_7_FRAME};

        DFrame(int i) {
            this.frame = i;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C2286901EWn c2286901EWn = (C2286901EWn) layoutParams;
        boolean z2 = c2286901EWn.LIZ;
        if (view.getClass().getAnnotation(DecorView.class) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z2 | z;
        c2286901EWn.LIZ = z3;
        if (this.G) {
            if (!z3) {
                c2286901EWn.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2286921EWp c2286921EWpLJIJJLI;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c2286921EWpLJIJJLI = LJIJJLI(childAt)) != null && c2286921EWpLJIJJLI.LIZIZ == this.s) {
                    childAt.addFocusables(arrayList, i, i2);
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

    public final void LJFF(C2286921EWp c2286921EWp, int i, C2286921EWp c2286921EWp2) {
        float f;
        float f2;
        float f3;
        int i2;
        int i3;
        C2286921EWp c2286921EWp3;
        C2286921EWp c2286921EWp4;
        int count = this.r.getCount();
        int clientWidth = getClientWidth();
        PagerAdapter pagerAdapter = this.r;
        if (pagerAdapter != null && (this instanceof MainScrollableViewPager)) {
            c2286921EWp.LIZLLL = pagerAdapter.getPageWidth(i);
        }
        if (clientWidth > 0) {
            f = this.z / clientWidth;
        } else {
            f = 0.0f;
        }
        if (c2286921EWp2 != null) {
            int i4 = c2286921EWp2.LIZIZ;
            int i5 = c2286921EWp.LIZIZ;
            if (i4 < i5) {
                float pageWidth = c2286921EWp2.LJ + c2286921EWp2.LIZLLL + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= c2286921EWp.LIZIZ && i7 < this.o.size()) {
                    C2286921EWp c2286921EWp5 = this.o.get(i7);
                    while (true) {
                        c2286921EWp4 = c2286921EWp5;
                        if (i6 <= c2286921EWp4.LIZIZ || i7 >= this.o.size() - 1) {
                            break;
                        }
                        i7++;
                        c2286921EWp5 = this.o.get(i7);
                    }
                    while (i6 < c2286921EWp4.LIZIZ) {
                        pageWidth += this.r.getPageWidth(i6) + f;
                        i6++;
                    }
                    c2286921EWp4.LJ = pageWidth;
                    pageWidth += c2286921EWp4.LIZLLL + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.o.size() - 1;
                float pageWidth2 = c2286921EWp2.LJ;
                while (true) {
                    i4--;
                    if (i4 < c2286921EWp.LIZIZ || size < 0) {
                        break;
                    }
                    C2286921EWp c2286921EWp6 = this.o.get(size);
                    while (true) {
                        c2286921EWp3 = c2286921EWp6;
                        if (i4 >= c2286921EWp3.LIZIZ || size <= 0) {
                            break;
                        }
                        size--;
                        c2286921EWp6 = this.o.get(size);
                    }
                    while (i4 > c2286921EWp3.LIZIZ) {
                        pageWidth2 -= this.r.getPageWidth(i4) + f;
                        i4--;
                    }
                    pageWidth2 -= c2286921EWp3.LIZLLL + f;
                    c2286921EWp3.LJ = pageWidth2;
                }
            }
        }
        int size2 = this.o.size();
        float pageWidth3 = c2286921EWp.LJ;
        int i8 = c2286921EWp.LIZIZ;
        int i9 = i8 - 1;
        if (i8 == 0) {
            f2 = pageWidth3;
        } else {
            f2 = -3.4028235E38f;
        }
        this.D = f2;
        int i10 = count - 1;
        if (i8 == i10) {
            f3 = (c2286921EWp.LIZLLL + pageWidth3) - 1.0f;
        } else {
            f3 = Float.MAX_VALUE;
        }
        this.E = f3;
        int i11 = i - 1;
        while (i11 >= 0) {
            C2286921EWp c2286921EWp7 = this.o.get(i11);
            if (this instanceof MainScrollableViewPager) {
                c2286921EWp7.LIZLLL = this.r.getPageWidth(i11);
            }
            while (true) {
                i3 = c2286921EWp7.LIZIZ;
                if (i9 <= i3) {
                    break;
                }
                pageWidth3 -= this.r.getPageWidth(i9) + f;
                i9--;
            }
            pageWidth3 -= c2286921EWp7.LIZLLL + f;
            c2286921EWp7.LJ = pageWidth3;
            if (i3 == 0) {
                this.D = pageWidth3;
            }
            i11--;
            i9--;
        }
        float pageWidth4 = c2286921EWp.LJ + c2286921EWp.LIZLLL + f;
        int i12 = c2286921EWp.LIZIZ + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            C2286921EWp c2286921EWp8 = this.o.get(i13);
            if (this instanceof MainScrollableViewPager) {
                c2286921EWp8.LIZLLL = this.r.getPageWidth(i13);
            }
            while (true) {
                i2 = c2286921EWp8.LIZIZ;
                if (i12 >= i2) {
                    break;
                }
                pageWidth4 += this.r.getPageWidth(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.E = (c2286921EWp8.LIZLLL + pageWidth4) - 1.0f;
            }
            c2286921EWp8.LJ = pageWidth4;
            pageWidth4 += c2286921EWp8.LIZLLL + f;
            i13++;
            i12++;
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        InterfaceC20227013yT interfaceC20227013yT = this.V2;
        if (interfaceC20227013yT != null) {
            interfaceC20227013yT.LIZ(i, i2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.z;
            LJJIJIL(i, i3, i5, i5);
        }
        this.l = true;
    }

    public void LJIIJ(float f, int i, int i2, int i3) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.v2;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
        List<ViewPager.OnPageChangeListener> list = this.V1;
        if (list != null) {
            this.T1 = true;
            int size = ((ArrayList) list).size();
            for (int i4 = 0; i4 < size; i4++) {
                ViewPager.OnPageChangeListener onPageChangeListener2 = (ViewPager.OnPageChangeListener) ((ArrayList) this.V1).get(i4);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrolled(i, f, i2);
                }
            }
            this.T1 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJII(float r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            int r0 = r10.v1
            r5 = 1
            if (r0 <= 0) goto L68
            int r9 = r10.getScrollX()
            int r4 = r10.getPaddingLeft()
            int r8 = r10.getPaddingRight()
            int r7 = r10.getWidth()
            int r3 = r10.getChildCount()
            r2 = 0
        L1a:
            if (r2 >= r3) goto L68
            android.view.View r1 = r10.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r6 = r1.getLayoutParams()
            X.1EWn r6 = (X.C2286901EWn) r6
            boolean r0 = r6.LIZ
            if (r0 == 0) goto L43
            int r0 = r6.LIZIZ
            r6 = r0 & 7
            if (r6 == r5) goto L4c
            r0 = 3
            if (r6 == r0) goto L46
            r0 = 5
            if (r6 == r0) goto L59
            r0 = r4
        L37:
            int r4 = r4 + r9
            int r6 = r1.getLeft()
            int r4 = r4 - r6
            if (r4 == 0) goto L42
            r1.offsetLeftAndRight(r4)
        L42:
            r4 = r0
        L43:
            int r2 = r2 + 1
            goto L1a
        L46:
            int r0 = r1.getWidth()
            int r0 = r0 + r4
            goto L37
        L4c:
            int r0 = r1.getMeasuredWidth()
            int r0 = r7 - r0
            int r0 = r0 / 2
            int r6 = java.lang.Math.max(r0, r4)
            goto L65
        L59:
            int r6 = r7 - r8
            int r0 = r1.getMeasuredWidth()
            int r6 = r6 - r0
            int r0 = r1.getMeasuredWidth()
            int r8 = r8 + r0
        L65:
            r0 = r4
            r4 = r6
            goto L37
        L68:
            r10.LJIIJ(r11, r12, r13, r14)
            r10.u1 = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.viewpager.DmtViewPager.LJJII(float, int, int, int):void");
    }

    public final int LJIIIZ(int i, float f, int i2, int i3) {
        float f2;
        boolean z;
        boolean z2;
        if (Math.abs(i3) > this.H0 && Math.abs(i2) > this.V) {
            if (i2 <= 0) {
                i++;
            }
            z2 = true;
        } else {
            int i4 = this.s;
            float f3 = 0.4f;
            if (i >= i4) {
                f2 = 0.4f;
            } else {
                f2 = 0.6f;
            }
            if (this.c) {
                if (i >= i4) {
                    f3 = 0.6f;
                }
                f2 = f3;
            }
            if (i >= i4) {
                z = true;
            } else {
                z = false;
            }
            if (this.f) {
                if (z) {
                    f2 = this.g;
                } else {
                    f2 = this.h;
                }
            }
            i += (int) (f + f2);
            z2 = false;
        }
        if (this.o.size() > 0) {
            C2286921EWp c2286921EWp = this.o.get(0);
            ArrayList<C2286921EWp> arrayList = this.o;
            i = Math.max(c2286921EWp.LIZIZ, Math.min(i, arrayList.get(arrayList.size() - 1).LIZIZ));
        }
        List<C1BR3> list = this.b2;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i5 = 0; i5 < size; i5++) {
                C1BR3 c1br3 = (C1BR3) ((ArrayList) this.b2).get(i5);
                if (c1br3 != null) {
                    c1br3.LIZ(z2);
                }
            }
        }
        return i;
    }

    public final void LJJIJIL(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.o.isEmpty()) {
            if (this.w.isFinished() || (((Number) ViewPagerConfigurationScrollFix.LIZ.getValue()).intValue() > 0 && !this.l)) {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                return;
            }
            this.w.setFinalX(LJJIJL(getClientWidth(), this.r.getCount()));
            return;
        }
        C2286921EWp c2286921EWpLJJ = LJJ(this.s);
        if (c2286921EWpLJJ != null) {
            fMin = Math.min(c2286921EWpLJJ.LJ, this.E);
        } else {
            fMin = 0.0f;
        }
        int paddingLeft = (int) (fMin * ((i - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft == getScrollX()) {
            return;
        }
        LJII(false);
        scrollTo(paddingLeft, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        int i4;
        boolean z2 = true;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= childAt.getTop() && i4 < childAt.getBottom() && canScroll(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (!z || !view.canScrollHorizontally(-i)) {
            z2 = false;
        }
        canScrollMonitor(z2, view);
        return z2;
    }

    public final void LJJIZ(int i, int i2, int i3, boolean z, boolean z2) throws Resources.NotFoundException {
        int clientWidth;
        int scrollX;
        int iAbs;
        CapabilityScheduler.requestOptimizedScene(CustomScene.DY_FEED_SCROLL, 1500);
        C2286921EWp c2286921EWpLJJ = LJJ(i);
        if (c2286921EWpLJJ != null) {
            clientWidth = (int) (getClientWidth() * Math.max(this.D, Math.min(c2286921EWpLJJ.LJ, this.E)));
        } else {
            clientWidth = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.w;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.x) {
                        scrollX = this.w.getCurrX();
                    } else {
                        scrollX = this.w.getStartX();
                    }
                    this.w.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    scrollX = getScrollX();
                }
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int i4 = clientWidth - scrollX;
                int i5 = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i4 == 0 && i5 == 0) {
                    LJII(false);
                    LJJIJIIJI();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth2 = getClientWidth();
                    float f = clientWidth2;
                    float f2 = clientWidth2 / 2;
                    float fSin = f2 + (((float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2);
                    int iAbs2 = Math.abs(i2);
                    if (iAbs2 > 0) {
                        iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                    } else {
                        iAbs = (int) (((Math.abs(i4) / ((f * this.r.getPageWidth(this.s)) + this.z)) + 1.0f) * 100.0f);
                    }
                    int iMin = Math.min(iAbs, this.f14257m);
                    this.x = false;
                    this.w.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i4, i5, iMin);
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
            if (z2) {
                LJIIJJI(i);
                return;
            }
            return;
        }
        if (z2) {
            LJIIJJI(i);
        }
        LJII(false);
        scrollTo(clientWidth, 0);
        LJJIIZI(clientWidth, i3);
    }

    public final void LJJJI(int i, int i2, int i3, boolean z, boolean z2) throws Resources.NotFoundException {
        boolean z3;
        boolean z4;
        C1CS8 c1cs8 = this.P2;
        boolean z5 = true;
        if (!z && this.G2 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        c1cs8.LJFF(z3);
        PagerAdapter pagerAdapter = this.r;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.s == i && this.o.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.r.getCount()) {
                i = this.r.getCount() - 1;
            }
            int i4 = this.f14255J;
            int i5 = this.s;
            if (i > i5 + i4 || i < i5 - i4) {
                for (int i6 = 0; i6 < this.o.size(); i6++) {
                    this.o.get(i6).LIZJ = true;
                }
            }
            if (this.s == i && !LJJIFFI()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!this.b && z) {
                z5 = false;
            }
            this.a = z5;
            if (this.p1) {
                this.s = i;
                if (z4) {
                    LJIIJJI(i);
                }
                requestLayout();
                return;
            }
            LJJIJIIJIL(i);
            LJJIZ(i, i2, i3, z, z4);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r18, int r19, int r20, int r21, int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.viewpager.DmtViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
