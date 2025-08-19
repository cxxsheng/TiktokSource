package com.bytedance.android.livesdk.widget;

import X.C060Z;
import X.C080E;
import X.C1131404Nx;
import X.C1149404Uv;
import X.C1EXX;
import X.C1EY2;
import X.C1EY3;
import X.C1EY4;
import X.C1EYC;
import X.C1EYD;
import X.C1EYE;
import X.C1EYF;
import X.C1EYL;
import X.C2084407zL;
import X.C2084907zQ;
import X.C2085107zS;
import X.C2287091EXg;
import X.C2287231EXu;
import X.C274760Aj1;
import X.C275330Ajw;
import X.C284330AyS;
import X.C914910Zo6;
import X.C918020Zt7;
import X.C937350aOI;
import X.InterfaceC834780Wi9;
import X.RunnableC2287041EXb;
import Y.AComparatorS98S0000000_49;
import Y.AObserverS275S0100000_49;
import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_DRAW_TOUCH_EVENT_OPT;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent;
import com.bytedance.android.livesdk.config.LiveScrollSwitchConfigHelper;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LiveVerticalViewPager extends ViewGroup implements IMotionEventViewGroupParent {
    public static final int[] B4 = {R.attr.layout_gravity};
    public static final AComparatorS98S0000000_49 C4 = new AComparatorS98S0000000_49(5);
    public static final C1EY2 D4 = new Interpolator() { // from class: X.1EY2
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final C1EY3 E4 = new Interpolator() { // from class: X.1EY3
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2) + 1.0f;
        }
    };
    public static final C1EY4 F4 = new Interpolator() { // from class: X.1EY4
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return ((-f2) * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final Field G4;
    public boolean A;
    public final ArrayList<IMotionEventViewGroupParent.OnDispatchTouchEventListener> A4;
    public boolean B;
    public C2287231EXu C;
    public boolean C1;
    public boolean C2;
    public C1EYF C3;
    public int D;
    public Drawable E;
    public int F;
    public int G;
    public int G2;
    public MoveDistanceCallBack G3;
    public float H;
    public int H0;
    public boolean H1;
    public final int H2;
    public Method H3;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public int f6949J;
    public boolean K;
    public boolean L;
    public final Boolean L0;
    public C1EYE L1;
    public boolean M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6950O;
    public boolean P;
    public VelocityTracker P0;
    public C1EYE P1;
    public boolean P2;
    public ICommonTouchListener P3;
    public int Q;
    public int R;
    public int S;
    public float T;
    public boolean T1;
    public final boolean T2;
    public float U;
    public float V;
    public int V0;
    public boolean V1;
    public IPageScrollFinishedListener V2;
    public float V3;
    public float W;
    public int a;
    public double b;
    public int b1;
    public C1EYD b2;
    public boolean b4;
    public double c;
    public double d;
    public final boolean e;
    public double f;
    public double g;
    public int g1;
    public boolean g2;
    public double h;
    public boolean i;
    public int j;
    public int k;
    public boolean k4;
    public MediatorLiveData l;
    public final boolean l4;

    /* renamed from: m, reason: collision with root package name */
    public final Observer<Pair<Double, Double>> f6951m;
    public final RunnableC2287041EXb m4;
    public boolean n;
    public int n4;
    public boolean o;
    public ViewPager.OnPageChangeListener o3;
    public int o4;
    public boolean p;
    public int p1;
    public boolean p2;
    public int p4;
    public final ArrayList<C2287091EXg> q;
    public int q4;
    public final C2287091EXg r;
    public float r4;
    public final Rect s;
    public float s4;

    /* renamed from: t, reason: collision with root package name */
    public PagerAdapter f6952t;
    public int t4;
    public int u;
    public float u1;
    public boolean u2;
    public long u4;
    public int v;
    public float v1;
    public int v2;
    public float v4;
    public int w;
    public float w4;
    public Parcelable x;
    public boolean x1;
    public boolean x2;
    public boolean x4;
    public ClassLoader y;
    public long y1;
    public boolean y2;
    public OnDispatchTouchListener y4;
    public Scroller z;
    public final ArrayList<C1EYC> z4;

    /* loaded from: classes52.dex */
    public interface IExtPageChangeListener extends ViewPager.OnPageChangeListener {
        void Zg(boolean z);

        boolean handleDetermineTargetPage(int i);
    }

    /* loaded from: classes52.dex */
    public interface IPageScrollFinishedListener {
        void onScrollFinished(int i);
    }

    /* loaded from: classes52.dex */
    public interface MoveDistanceCallBack {
        void moveDistance(float f, float f2);
    }

    public ViewGroup getViewGroup() {
        return this;
    }

    public void removeDispatchTouchListener() {
        this.y4 = null;
    }

    public void setOnAdapterChangeListener(C1EYL c1eyl) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent
    public float getViewTouchSlop() {
        return this.S;
    }

    public PagerAdapter getAdapter() {
        return this.f6952t;
    }

    public int getCurrentItem() {
        return this.u;
    }

    public float getInitialMotionY() {
        return this.W;
    }

    public int getOffscreenPageLimit() {
        return this.N;
    }

    public int getPageMargin() {
        return this.D;
    }

    public int getPreItem() {
        return this.v;
    }

    public int getScrollSource() {
        return this.o4;
    }

    public int getScrollState() {
        return this.n4;
    }

    public double getTanValue() {
        return this.c;
    }

    public int getWatchedIndex() {
        return this.q4;
    }

    public final void LJIJJ() {
        LJIJJLI(this.u);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EXX();
    }

    private float getClickFactor() {
        Map<String, String> map = DrawScrollStrategy.LIZ;
        if (DrawScrollStrategy.LIZJ) {
            return DrawScrollStrategy.LJII;
        }
        return 1.0f;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private float getDownDistance() {
        Map<String, String> map = DrawScrollStrategy.LIZ;
        if (DrawScrollStrategy.LIZJ) {
            return DrawScrollStrategy.LJFF;
        }
        return this.v1;
    }

    private int getFlingDistance() {
        Map<String, String> map = DrawScrollStrategy.LIZ;
        if (DrawScrollStrategy.LIZJ) {
            return DrawScrollStrategy.LJIIIIZZ;
        }
        return this.g1;
    }

    private int getFlingVelocity() {
        Map<String, String> map = DrawScrollStrategy.LIZ;
        if (DrawScrollStrategy.LIZJ) {
            return DrawScrollStrategy.LJ;
        }
        return this.V0;
    }

    private float getUpDistance() {
        Map<String, String> map = DrawScrollStrategy.LIZ;
        if (DrawScrollStrategy.LIZJ) {
            return DrawScrollStrategy.LJI;
        }
        return this.u1;
    }

    private boolean getFilterClick() {
        Map<String, String> map = DrawScrollStrategy.LIZ;
        boolean z = false;
        if (!DrawScrollStrategy.LIZJ) {
            return false;
        }
        if (DrawScrollStrategy.LJII == 1.0f) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent
    public final MotionEvent createLastPosMotionEvent() {
        return MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), this.t4, this.r4, this.s4, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.E;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.u;
        PagerAdapter pagerAdapter = this.f6952t;
        if (pagerAdapter != null) {
            savedState.b = pagerAdapter.saveState();
        }
        return savedState;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1EKf
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final LiveVerticalViewPager.SavedState[] newArray(int i) {
                return new LiveVerticalViewPager.SavedState[i];
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public final LiveVerticalViewPager.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new LiveVerticalViewPager.SavedState(parcel, classLoader);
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

    public final void LIZLLL() {
        if (this.f6950O) {
            return;
        }
        this.x1 = true;
        setScrollState(1);
        this.U = 0.0f;
        this.W = 0.0f;
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker == null) {
            this.P0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.P0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.y1 = jUptimeMillis;
    }

    public final boolean LJJ() {
        this.H0 = -1;
        this.f6950O = false;
        this.P = false;
        setIgnoreSpeed(false);
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        C1EYE c1eye = this.L1;
        c1eye.LIZ.onRelease();
        boolean zIsFinished = c1eye.LIZ.isFinished();
        C1EYE c1eye2 = this.P1;
        c1eye2.LIZ.onRelease();
        return zIsFinished | c1eye2.LIZ.isFinished();
    }

    public int getNextItem() {
        int i = -1;
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            if (this.q.get(i2).LIZIZ == this.u) {
                if (i2 >= this.q.size() - 1) {
                    i = this.u;
                } else {
                    i = this.q.get(i2 + 1).LIZIZ;
                }
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MediatorLiveData mediatorLiveData;
        if (!this.n && (mediatorLiveData = this.l) != null) {
            mediatorLiveData.removeObserver(this.f6951m);
            this.l = null;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.m4);
        Scroller scroller = this.z;
        if (scroller != null && !scroller.isFinished()) {
            this.z.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EY2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1EY3] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1EY4] */
    static {
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            G4 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv22", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    private int getClickPosition() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i = measuredWidth / 3;
        int i2 = 2;
        int i3 = (measuredWidth * 2) / 3;
        int i4 = measuredHeight / 3;
        int i5 = (measuredHeight * 2) / 3;
        float f = this.V;
        if (0.0f <= f && f <= i) {
            i2 = 1;
        } else if (i >= f || f > i3) {
            i2 = 3;
        }
        float f2 = this.W;
        if (0.0f <= f2 && f2 <= i4) {
            return i2;
        }
        if (i4 < f2 && f2 <= i5) {
            return i2 + 3;
        }
        return i2 + 6;
    }

    public final boolean LJIIIIZZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        if (Build.VERSION.SDK_INT < 31 || (edgeEffect = this.L1.LIZ) == null || (edgeEffect2 = this.P1.LIZ) == null) {
            return true;
        }
        EdgeEffect[] edgeEffectArr = {edgeEffect, edgeEffect2};
        try {
            Field declaredField = EdgeEffect.class.getDeclaredField("mEdgeEffectType");
            declaredField.setAccessible(true);
            int i = 0;
            do {
                EdgeEffect edgeEffect3 = edgeEffectArr[i];
                if (edgeEffect3 != null) {
                    declaredField.setInt(edgeEffect3, 0);
                }
                i++;
            } while (i < 2);
            return true;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.edg2", "chaefty", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.w.edg2", "chaefty", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        } catch (RuntimeException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.w.edg2", "chaefty", "java/lang/RuntimeException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return false;
        }
    }

    public final void LJIIIZ() {
        if (this.x1) {
            if (this.f6952t != null) {
                VelocityTracker velocityTracker = this.P0;
                velocityTracker.computeCurrentVelocity(1000, this.b1);
                int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.H0);
                this.M = true;
                int clientHeight = getClientHeight();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                C2287091EXg c2287091EXgLJIILIIL = LJIILIIL();
                LJJIII(LJII(c2287091EXgLJIILIIL.LIZIZ, ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY / clientHeight) - c2287091EXgLJIILIIL.LJ) / c2287091EXgLJIILIIL.LIZLLL, yVelocity, (int) (this.U - this.W)), true, true, yVelocity);
            }
            this.f6950O = false;
            this.P = false;
            setIgnoreSpeed(false);
            VelocityTracker velocityTracker2 = this.P0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.P0 = null;
            }
            this.x1 = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final C2287091EXg LJIILIIL() {
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        float f;
        int i;
        int clientHeight = getClientHeight();
        float f2 = 0.0f;
        if (clientHeight > 0) {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / clientHeight;
            f = this.D / clientHeight;
        } else {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0.0f;
            f = 0.0f;
        }
        C2287091EXg c2287091EXg = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.q.size()) {
            C2287091EXg c2287091EXg2 = this.q.get(i2);
            if (!z && c2287091EXg2.LIZIZ != (i = i3 + 1)) {
                c2287091EXg2 = this.r;
                c2287091EXg2.LJ = f2 + f3 + f;
                c2287091EXg2.LIZIZ = i;
                c2287091EXg2.LIZLLL = this.f6952t.getPageWidth(i);
                i2--;
            }
            f2 = c2287091EXg2.LJ;
            float f4 = c2287091EXg2.LIZLLL + f2 + f;
            if (!z && fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f2) {
                return c2287091EXg;
            }
            if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= f4 && i2 != this.q.size() - 1) {
                i3 = c2287091EXg2.LIZIZ;
                f3 = c2287091EXg2.LIZLLL;
                i2++;
                z = false;
                c2287091EXg = c2287091EXg2;
            } else {
                return c2287091EXg2;
            }
        }
        return c2287091EXg;
    }

    public final int LJJI() {
        float fLJI;
        int clientHeight = getClientHeight();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        C2287091EXg c2287091EXgLJIILIIL = LJIILIIL();
        float f = clientHeight;
        int i = c2287091EXgLJIILIIL.LIZIZ;
        float f2 = ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY / f) - c2287091EXgLJIILIIL.LJ) / (c2287091EXgLJIILIIL.LIZLLL + (this.D / f));
        if (i >= this.u) {
            LiveScrollSwitchConfigHelper.INSTANCE.getClass();
            fLJI = LiveScrollSwitchConfigHelper.LIZ().LIZ();
        } else {
            LiveScrollSwitchConfigHelper.INSTANCE.getClass();
            fLJI = LiveScrollSwitchConfigHelper.LIZ().LJI();
        }
        int i2 = (int) (i + f2 + fLJI);
        if (this.q.size() > 0) {
            return Math.max(this.q.get(0).LIZIZ, Math.min(i2, this.q.get(r1.size() - 1).LIZIZ));
        }
        return i2;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.A = true;
        if (!this.z.isFinished() && this.z.computeScrollOffset()) {
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.z.getCurrX();
            int currY = this.z.getCurrY();
            if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(currX, currY);
                if (!LJIJ(currY)) {
                    this.z.abortAnimation();
                    scrollTo(currX, 0);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LJFF(true);
    }

    public final void LJI() {
        boolean z;
        int count = this.f6952t.getCount();
        if (this.q.size() < (this.N * 2) + 1 && this.q.size() < count) {
            z = true;
        } else {
            z = false;
        }
        int iMax = this.u;
        int i = 0;
        boolean z2 = false;
        while (i < this.q.size()) {
            C2287091EXg c2287091EXg = this.q.get(i);
            int itemPosition = this.f6952t.getItemPosition(c2287091EXg.LIZ);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.q.remove(i);
                    i--;
                    if (!z2) {
                        this.f6952t.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f6952t.destroyItem((ViewGroup) this, c2287091EXg.LIZIZ, c2287091EXg.LIZ);
                    int i2 = this.u;
                    if (i2 == c2287091EXg.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c2287091EXg.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.u) {
                            iMax = itemPosition;
                        }
                        c2287091EXg.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f6952t.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.q, C4);
        if (C1149404Uv.LIZ.booleanValue()) {
            this.u2 = true;
        }
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1EXX c1exx = (C1EXX) getChildAt(i4).getLayoutParams();
                if (!c1exx.LIZ) {
                    c1exx.LIZJ = 0.0f;
                }
            }
            if (C914910Zo6.LIZ.getValue().booleanValue()) {
                this.u2 = true;
            }
            LJJIII(iMax, false, true, 0);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int iLJ;
        MediatorLiveData mediatorLiveData;
        super.onAttachedToWindow();
        this.g2 = true;
        LiveScrollSwitchConfigHelper.INSTANCE.getClass();
        if (LiveScrollSwitchConfigHelper.LIZ().LIZJ()) {
            iLJ = LiveScrollSwitchConfigHelper.LIZ().LJ();
        } else {
            iLJ = 600;
        }
        this.a = iLJ;
        if (!this.n && (mediatorLiveData = this.l) != null) {
            mediatorLiveData.observeForever(this.f6951m);
        } else {
            Double value = C060Z.LIZ.getValue();
            if (value.doubleValue() > 0.0d && value.doubleValue() < 180.0d) {
                double dDoubleValue = value.doubleValue();
                this.b = dDoubleValue;
                this.c = Math.tan(Math.toRadians(90.0d - (dDoubleValue / 2.0d)));
            }
        }
        Double value2 = new SettingKey<Double>() { // from class: X.0Zt6
            {
                Double.valueOf(-1.0d);
            }
        }.getValue();
        if (value2.doubleValue() > 0.0d && value2.doubleValue() < 180.0d) {
            double dDoubleValue2 = value2.doubleValue();
            this.g = dDoubleValue2;
            this.h = Math.tan(Math.toRadians(90.0d - (dDoubleValue2 / 2.0d)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Current landScrollAngle is ");
            sb.append(this.g);
            ALogger.i("InnerSlideStrategyHelper", StringBuilderCache.release(sb));
        }
    }

    public final void LJIILL() {
        int iLIZLLL;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        LiveScrollSwitchConfigHelper.INSTANCE.getClass();
        if (LiveScrollSwitchConfigHelper.LIZ().LIZJ()) {
            iLIZLLL = LiveScrollSwitchConfigHelper.LIZ().LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        if (iLIZLLL == 1) {
            ALogger.e("LiveVerticalViewPager", "S_INTERPOLATOR_1");
            this.z = new Scroller(context, E4);
        } else if (LiveScrollSwitchConfigHelper.LIZ().LIZJ() && LiveScrollSwitchConfigHelper.LIZ().LIZLLL() == 2) {
            this.z = new Scroller(context, F4);
            ALogger.e("LiveVerticalViewPager", "S_INTERPOLATOR_2");
        } else {
            this.z = new Scroller(context, D4);
            ALogger.e("LiveVerticalViewPager", "S_INTERPOLATOR");
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.S = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        DrawScrollStrategy.LJ = (int) (DrawScrollStrategy.LIZLLL() * f);
        DrawScrollStrategy.LJFF = DrawScrollStrategy.LIZIZ();
        DrawScrollStrategy.LJI = DrawScrollStrategy.LJ();
        DrawScrollStrategy.LJII = DrawScrollStrategy.LIZ();
        DrawScrollStrategy.LJIIIIZZ = (int) (DrawScrollStrategy.LIZJ() * f);
        DrawScrollStrategy.LIZLLL = f;
        this.V0 = (int) (400.0f * f);
        this.v1 = 0.6f;
        this.u1 = 0.4f;
        this.g1 = (int) (25.0f * f);
        this.b1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.L1 = new C1EYE(context);
        this.P1 = new C1EYE(context);
        this.p1 = (int) (2.0f * f);
        this.Q = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWP
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                boolean z;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
                PagerAdapter pagerAdapter = this.a.f6952t;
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
                    com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.f6952t
                    if (r0 == 0) goto L44
                    int r1 = r0.getCount()
                    r0 = 1
                    if (r1 <= r0) goto L44
                L1d:
                    r2.setScrollable(r0)
                    int r1 = r5.getEventType()
                    r0 = 4096(0x1000, float:5.74E-42)
                    if (r1 != r0) goto L43
                    com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.f6952t
                    if (r0 == 0) goto L43
                    int r0 = r0.getCount()
                    r2.setItemCount(r0)
                    com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r3.a
                    int r0 = r0.u
                    r2.setFromIndex(r0)
                    com.bytedance.android.livesdk.widget.LiveVerticalViewPager r0 = r3.a
                    int r0 = r0.u
                    r2.setToIndex(r0)
                L43:
                    return
                L44:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWP.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                    LiveVerticalViewPager liveVerticalViewPager = this.a;
                    liveVerticalViewPager.setCurrentItem(liveVerticalViewPager.u - 1);
                    return true;
                }
                if (!this.a.canScrollVertically(1)) {
                    return false;
                }
                LiveVerticalViewPager liveVerticalViewPager2 = this.a;
                liveVerticalViewPager2.setCurrentItem(liveVerticalViewPager2.u + 1);
                return true;
            }
        });
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        if (C2085107zS.LIZ.getValue().booleanValue()) {
            ALogger.d("LiveVerticalViewPager", "set inset listener null");
            ViewCompat.setOnApplyWindowInsetsListener(this, null);
        } else {
            ALogger.d("LiveVerticalViewPager", "set inset listener origin");
            ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: X.1CLa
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
                        WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(this.b.getChildAt(i), windowInsetsCompatOnApplyWindowInsets);
                        rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                        rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                        rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                        rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                    }
                    return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
                }
            });
        }
    }

    public void setCanChangePage(boolean z) {
        this.p = z;
    }

    public void setCanScroll(boolean z) {
        this.C1 = z;
    }

    public void setCanScrollByRecord(boolean z) {
        this.H1 = z;
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
        super.setClipChildren(z);
    }

    public void setCommonTouchListener(ICommonTouchListener iCommonTouchListener) {
        this.P3 = iCommonTouchListener;
    }

    public void setDispatchTouchListener(OnDispatchTouchListener onDispatchTouchListener) {
        this.y4 = onDispatchTouchListener;
    }

    public void setIgnoreSpeed(boolean z) {
        this.x2 = z;
    }

    public void setIsLandSlideEnable(boolean z) {
        this.i = z;
    }

    public void setIsPortrait(boolean z) {
        this.y2 = z;
    }

    public void setMoveDistanceCallBack(MoveDistanceCallBack moveDistanceCallBack) {
        this.G3 = moveDistanceCallBack;
    }

    public void setNestedOutSide(boolean z) {
        this.n = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.o3 = onPageChangeListener;
    }

    public void setOverScrollListener(C1EYD c1eyd) {
        this.b2 = c1eyd;
    }

    public void setPageScrollFinishedListener(IPageScrollFinishedListener iPageScrollFinishedListener) {
        this.V2 = iPageScrollFinishedListener;
    }

    public void setTouchInterceptListener(C1EYF c1eyf) {
        this.C3 = c1eyf;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.L != z) {
            this.L = z;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent
    public final boolean dispatchCustomTouchEvent(MotionEvent motionEvent) {
        this.o4 = 1;
        return dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent
    public final void registerDispatchTouchEventListener(IMotionEventViewGroupParent.OnDispatchTouchEventListener onDispatchTouchEventListener) {
        if (onDispatchTouchEventListener != null) {
            this.A4.add(onDispatchTouchEventListener);
        }
    }

    public void setCurrentItemWithDefaultVelocity(int i) {
        this.M = false;
        LJJIII(i, true, true, 1);
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent
    public final void unregisterDispatchTouchEventListener(IMotionEventViewGroupParent.OnDispatchTouchEventListener onDispatchTouchEventListener) {
        if (onDispatchTouchEventListener != null) {
            this.A4.remove(onDispatchTouchEventListener);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EXX) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EXX(getContext(), attributeSet);
    }

    public void setCurrentItem(int i) {
        this.M = false;
        LJJIII(i, !this.g2, false, 0);
    }

    public void setPageMargin(int i) {
        int i2 = this.D;
        this.D = i;
        int height = getHeight();
        LJIL(height, height, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    public void setScrollState(int i) {
        if (this.n4 == i) {
            return;
        }
        this.n4 = i;
        ViewPager.OnPageChangeListener onPageChangeListener = this.o3;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.E) {
            return false;
        }
        return true;
    }

    public final C2287091EXg LJIILJJIL(int i) {
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            C2287091EXg c2287091EXg = this.q.get(i2);
            if (c2287091EXg.LIZIZ == i) {
                return c2287091EXg;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        if (C2085107zS.LIZ.getValue().booleanValue()) {
            return windowInsets;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    public void setOffscreenPageLimit(int i) {
        if (!C1149404Uv.LIZ.booleanValue() && i < 1) {
            i = 1;
        }
        if (i != this.N) {
            this.N = i;
            LJIJJ();
        }
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.E = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final C2287091EXg LJIIL(View view) {
        for (int i = 0; i < this.q.size(); i++) {
            C2287091EXg c2287091EXg = this.q.get(i);
            if (this.f6952t.isViewFromObject(view, c2287091EXg.LIZ)) {
                return c2287091EXg;
            }
        }
        return null;
    }

    public final void LJIIZILJ(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.H0) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.U = MotionEventCompat.getY(motionEvent, i);
            this.H0 = MotionEventCompat.getPointerId(motionEvent, i);
            VelocityTracker velocityTracker = this.P0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C2287091EXg c2287091EXgLJIIL;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c2287091EXgLJIIL = LJIIL(childAt)) != null && c2287091EXgLJIIL.LIZIZ == this.u) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.f6952t == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (i < 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= ((int) (clientHeight * this.H))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= ((int) (clientHeight * this.I))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2287091EXg c2287091EXgLJIIL;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c2287091EXgLJIIL = LJIIL(childAt)) != null && c2287091EXgLJIIL.LIZIZ == this.u && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
        PagerAdapter pagerAdapter = this.f6952t;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.b, savedState.c);
            LJJIII(savedState.a, false, true, 0);
        } else {
            this.w = savedState.a;
            this.x = savedState.b;
            this.y = savedState.c;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        try {
            if (this.K) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
            } else {
                RemoveViewLancet.addHookInfoIfEnabled(this, view);
                super.removeView(view);
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv22", "remv", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALogger.e("ttlive_exception", e);
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.H3 == null) {
            try {
                this.H3 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv22", "sechidra3ordena2com12", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.H3, this, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.w.liv22", "sechidra3ordena2com12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_touch_conflict:");
        C2084407zL c2084407zL = new SettingKey<Boolean>() { // from class: X.07zL
            {
                Boolean bool = Boolean.TRUE;
            }
        };
        sb.append(c2084407zL.getValue());
        ALogger.e("LiveVerticalViewPager", StringBuilderCache.release(sb));
        if (isEnabled() && !z && this.f6950O && c2084407zL.getValue().booleanValue()) {
            LJJIFFI(this.u, true, 0, false);
        }
        super.setEnabled(z);
    }

    public final boolean LJIJ(int i) {
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        IPageScrollFinishedListener iPageScrollFinishedListener;
        boolean z = false;
        if (this.q.size() == 0) {
            if (this.g2) {
                return false;
            }
            this.p2 = false;
            LJIILLIIL(0, 0.0f, 0);
            if (this.p2) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2287091EXg c2287091EXgLJIILIIL = LJIILIIL();
        int clientHeight = getClientHeight();
        int i2 = this.D;
        float f = clientHeight;
        int i3 = c2287091EXgLJIILIIL.LIZIZ;
        float f2 = ((i / f) - c2287091EXgLJIILIIL.LJ) / (c2287091EXgLJIILIIL.LIZLLL + (i2 / f));
        this.p2 = false;
        LJIILLIIL(i3, f2, (int) ((clientHeight + i2) * f2));
        if (clientHeight > 0) {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / f;
        } else {
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0.0f;
        }
        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY % 1.0f == 0.0f) {
            z = true;
        }
        if (this.n4 == 2 && z && (iPageScrollFinishedListener = this.V2) != null) {
            iPageScrollFinishedListener.onScrollFinished(i3);
        }
        if (this.p2) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zLIZJ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zLIZJ = LIZJ(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zLIZJ = LIZJ(1);
                            } else {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    } else {
                        zLIZJ = LIZJ(66);
                    }
                } else {
                    zLIZJ = LIZJ(17);
                }
                if (!zLIZJ) {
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
    public final boolean LIZJ(int r7) {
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
            android.graphics.Rect r0 = r6.s
            android.graphics.Rect r0 = r6.LJIIJJI(r0, r5)
            int r1 = r0.top
            android.graphics.Rect r0 = r6.s
            android.graphics.Rect r0 = r6.LJIIJJI(r0, r4)
            int r0 = r0.top
            if (r4 == 0) goto L63
            if (r1 < r0) goto L63
            int r0 = r6.u
            if (r0 <= 0) goto Lbf
            int r0 = r0 - r3
            r6.LJJII(r0, r3)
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
            android.graphics.Rect r0 = r6.s
            android.graphics.Rect r0 = r6.LJIIJJI(r0, r5)
            int r1 = r0.bottom
            android.graphics.Rect r0 = r6.s
            android.graphics.Rect r0 = r6.LJIIJJI(r0, r4)
            int r0 = r0.bottom
            if (r4 == 0) goto L93
            if (r1 > r0) goto L93
            androidx.viewpager.widget.PagerAdapter r0 = r6.f6952t
            if (r0 == 0) goto Lbf
            int r1 = r6.u
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lbf
            int r0 = r6.u
            int r0 = r0 + 1
            r6.LJJII(r0, r3)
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
            androidx.viewpager.widget.PagerAdapter r0 = r6.f6952t
            if (r0 == 0) goto Lbf
            int r1 = r6.u
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lbf
            int r0 = r6.u
            int r0 = r0 + 1
            r6.LJJII(r0, r3)
            goto L58
        Lb6:
            int r0 = r6.u
            if (r0 <= 0) goto Lbf
            int r0 = r0 - r3
            r6.LJJII(r0, r3)
            goto L58
        Lbf:
            r3 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.LIZJ(int):boolean");
    }

    public final void LJFF(boolean z) {
        boolean z2;
        if (this.n4 == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            if (!this.z.isFinished()) {
                this.z.abortAnimation();
                int scrollX = getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int currX = this.z.getCurrX();
                int currY = this.z.getCurrY();
                if (scrollX != currX || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                    scrollTo(currX, currY);
                    if (currY != iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                        LJIJ(currY);
                    }
                }
            } else if (this.z.getCurrY() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
                scrollTo(this.z.getCurrX(), this.z.getCurrY());
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                ObservableCompat.LIZJ(300L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.Observer<Long>() { // from class: X.1EUR
                    public Disposable a;
                    public int b = 2;

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                        this.a = disposable;
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(Long l) {
                        if (this.c.z.getCurrY() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.c)) {
                            this.b--;
                            Disposable disposable = this.a;
                            if (disposable != null && !disposable.isDisposed() && this.b <= 0) {
                                this.a.dispose();
                                return;
                            }
                            return;
                        }
                        LiveVerticalViewPager liveVerticalViewPager = this.c;
                        liveVerticalViewPager.scrollTo(liveVerticalViewPager.z.getCurrX(), this.c.z.getCurrY());
                    }
                });
            }
        } else {
            z2 = false;
        }
        this.M = false;
        for (int i = 0; i < this.q.size(); i++) {
            C2287091EXg c2287091EXg = this.q.get(i);
            if (c2287091EXg.LIZJ) {
                c2287091EXg.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.m4);
            } else {
                this.m4.run();
            }
        }
    }

    public final void LJIIJ(float f) {
        if (this.x1) {
            if (this.f6952t == null) {
                return;
            }
            this.U += f;
            float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - f;
            float clientHeight = getClientHeight();
            float f2 = this.H * clientHeight;
            float f3 = this.I * clientHeight;
            C2287091EXg c2287091EXg = this.q.get(0);
            C2287091EXg c2287091EXg2 = this.q.get(r1.size() - 1);
            if (c2287091EXg.LIZIZ != 0) {
                f2 = c2287091EXg.LJ * clientHeight;
            }
            if (c2287091EXg2.LIZIZ != this.f6952t.getCount() - 1) {
                f3 = c2287091EXg2.LJ * clientHeight;
            }
            if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f2) {
                fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f2;
            } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f3) {
                fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
            }
            int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            this.U += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
            scrollTo(getScrollX(), i);
            LJIJ(i);
            MotionEvent motionEventObtain = MotionEvent.obtain(this.y1, SystemClock.uptimeMillis(), 2, 0.0f, this.U, 0);
            this.P0.addMovement(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final boolean LJIJI(float f) {
        boolean z;
        boolean z2;
        float f2 = (this.U - f) * this.V3;
        this.U = f;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + f2;
        float clientHeight = getClientHeight();
        float f3 = this.H * clientHeight;
        float f4 = this.I * clientHeight;
        boolean z3 = false;
        C2287091EXg c2287091EXg = this.q.get(0);
        ArrayList<C2287091EXg> arrayList = this.q;
        C2287091EXg c2287091EXg2 = arrayList.get(arrayList.size() - 1);
        if (c2287091EXg.LIZIZ != 0) {
            f3 = c2287091EXg.LJ * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (c2287091EXg2.LIZIZ != this.f6952t.getCount() - 1) {
            f4 = c2287091EXg2.LJ * clientHeight;
            z2 = false;
        } else {
            z2 = true;
        }
        if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < f3) {
            if (z) {
                this.L1.LIZ.onPull(Math.abs(f3 - fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) / clientHeight);
                z3 = true;
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f3;
        } else if (fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > f4) {
            if (z2) {
                this.P1.LIZ.onPull(Math.abs(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - f4) / clientHeight);
                z3 = true;
            }
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = f4;
        }
        int i = (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        this.T += fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - i;
        if (this.o) {
            scrollTo(getScrollX(), i);
            LJIJ(i);
        }
        return z3;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean zDraw;
        PagerAdapter pagerAdapter;
        try {
            super.draw(canvas);
            int overScrollMode = ViewCompat.getOverScrollMode(this);
            if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f6952t) != null && pagerAdapter.getCount() > 1)) {
                if (!this.L1.LIZ.isFinished()) {
                    int iSave = canvas.save();
                    int height = getHeight();
                    int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    canvas.translate(getPaddingLeft(), this.H * height);
                    this.L1.LIZ.setSize(width, height);
                    zDraw = this.L1.LIZ.draw(canvas);
                    canvas.restoreToCount(iSave);
                    if (!this.T1) {
                        this.T1 = true;
                        if (this.b2 != null) {
                            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1EXs
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1EYD c1eyd = this.a.b2;
                                    if (c1eyd == null) {
                                        return;
                                    }
                                    c1eyd.LIZIZ();
                                }
                            });
                        }
                    }
                } else {
                    zDraw = false;
                }
                if (!this.P1.LIZ.isFinished()) {
                    int iSave2 = canvas.save();
                    int height2 = getHeight();
                    int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    canvas.rotate(180.0f);
                    canvas.translate((-width2) - getPaddingLeft(), (-(this.I + 1.0f)) * height2);
                    this.P1.LIZ.setSize(width2, height2);
                    zDraw |= this.P1.LIZ.draw(canvas);
                    canvas.restoreToCount(iSave2);
                    if (!this.V1) {
                        this.V1 = true;
                        if (this.b2 != null) {
                            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1EXt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1EYD c1eyd = this.a.b2;
                                    if (c1eyd == null) {
                                        return;
                                    }
                                    c1eyd.LIZ();
                                }
                            });
                        }
                    }
                }
                if (zDraw) {
                    ViewCompat.postInvalidateOnAnimation(this);
                    return;
                }
            } else {
                this.L1.LIZ.finish();
                this.P1.LIZ.finish();
            }
            if (this.T1) {
                this.T1 = false;
            }
            if (this.V1) {
                this.V1 = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.liv22", "dra", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveVerticalViewPager", th);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.D > 0 && this.E != null && this.q.size() > 0 && this.f6952t != null) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            float height = getHeight();
            float f2 = this.D / height;
            int i2 = 0;
            C2287091EXg c2287091EXg = this.q.get(0);
            float f3 = c2287091EXg.LJ;
            int size = this.q.size();
            int i3 = this.q.get(size - 1).LIZIZ;
            for (int i4 = c2287091EXg.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c2287091EXg.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c2287091EXg = this.q.get(i2);
                }
                if (i4 == i) {
                    float f4 = c2287091EXg.LJ;
                    float f5 = c2287091EXg.LIZLLL;
                    f = (f4 + f5) * height;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.f6952t.getPageWidth(i4);
                    f = (f3 + pageWidth) * height;
                    f3 += pageWidth + f2;
                }
                int i5 = this.D;
                if (i5 + f > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                    this.E.setBounds(this.F, (int) f, this.G, (int) (i5 + f + 0.5f));
                    this.E.draw(canvas);
                }
                if (f > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + r8) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.1EXu] */
    public void setAdapter(PagerAdapter pagerAdapter) throws IllegalAccessException, IllegalArgumentException {
        PagerAdapter pagerAdapter2 = this.f6952t;
        if (pagerAdapter2 != null) {
            try {
                G4.set(pagerAdapter2, null);
                this.f6952t.startUpdate((ViewGroup) this);
                for (int i = 0; i < this.q.size(); i++) {
                    C2287091EXg c2287091EXg = this.q.get(i);
                    this.f6952t.destroyItem((ViewGroup) this, c2287091EXg.LIZIZ, c2287091EXg.LIZ);
                }
                this.f6952t.finishUpdate((ViewGroup) this);
                this.q.clear();
                int i2 = 0;
                while (i2 < getChildCount()) {
                    if (!((C1EXX) getChildAt(i2).getLayoutParams()).LIZ) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                        i2--;
                    }
                    i2++;
                }
                this.u = 0;
                this.v = 0;
                scrollTo(0, 0);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv22", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        this.f6952t = pagerAdapter;
        if (pagerAdapter != null) {
            if (this.C == null) {
                this.C = new DataSetObserver() { // from class: X.1EXu
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        this.LIZ.LJI();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() {
                        this.LIZ.LJI();
                    }
                };
            }
            try {
                G4.set(this.f6952t, this.C);
                this.M = false;
                boolean z = this.g2;
                this.g2 = true;
                this.f6952t.getCount();
                if (this.w >= 0) {
                    this.f6952t.restoreState(this.x, this.y);
                    LJJIII(this.w, false, true, 0);
                    this.w = -1;
                    this.x = null;
                    this.y = null;
                    return;
                }
                if (!z) {
                    LJIJJ();
                } else {
                    requestLayout();
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.w.liv22", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
        }
    }

    public LiveVerticalViewPager(Context context) {
        super(context);
        this.a = 600;
        this.b = -1.0d;
        this.c = 1.0d;
        this.d = 1.0d;
        this.e = C2084907zQ.LIZ.getValue().booleanValue();
        this.f = 1.0d;
        this.g = -1.0d;
        this.h = -1.0d;
        this.i = false;
        this.l = C284330AyS.LIZ();
        this.f6951m = new AObserverS275S0100000_49(this, 11);
        this.o = true;
        this.p = true;
        this.q = new ArrayList<>();
        this.r = new C2287091EXg();
        this.s = new Rect();
        this.w = -1;
        this.x = null;
        this.y = null;
        this.H = -3.4028235E38f;
        this.I = Float.MAX_VALUE;
        this.N = 1;
        this.H0 = -1;
        this.L0 = Boolean.valueOf(LIVE_DRAW_TOUCH_EVENT_OPT.INSTANCE.getValue().LIZ());
        this.u1 = 0.4f;
        this.v1 = 0.6f;
        this.C1 = true;
        this.H1 = true;
        this.T1 = false;
        this.V1 = false;
        this.b2 = null;
        this.g2 = true;
        this.u2 = false;
        this.x2 = false;
        this.y2 = true;
        this.C2 = false;
        this.G2 = -1;
        Integer value = C1131404Nx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.H2 = value.intValue();
        this.P2 = false;
        this.T2 = C275330Ajw.LIZ.getValue().LIZIZ();
        this.V3 = 1.0f;
        this.b4 = false;
        this.k4 = false;
        this.l4 = C080E.LIZ.getValue().booleanValue();
        this.m4 = new RunnableC2287041EXb(this);
        this.n4 = 0;
        this.o4 = 0;
        this.p4 = 0;
        this.q4 = 0;
        this.r4 = 0.0f;
        this.s4 = 0.0f;
        this.t4 = 0;
        this.u4 = 0L;
        this.v4 = 0.0f;
        this.w4 = 0.0f;
        this.x4 = false;
        this.y4 = null;
        this.z4 = new ArrayList<>();
        this.A4 = new ArrayList<>();
        LJIILL();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049 A[LOOP:0: B:19:0x0043->B:21:0x0049, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd A[LOOP:1: B:43:0x00d7->B:45:0x00dd, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0162 A[Catch: IllegalArgumentException -> 0x0265, TryCatch #0 {IllegalArgumentException -> 0x0265, blocks: (B:16:0x002a, B:18:0x002e, B:19:0x0031, B:21:0x0035, B:23:0x003b, B:26:0x0042, B:28:0x0046, B:30:0x004c, B:32:0x0050, B:33:0x0056, B:44:0x0071, B:45:0x0082, B:46:0x0094, B:48:0x0098, B:49:0x00a1, B:129:0x022e, B:50:0x00ad, B:52:0x00b1, B:54:0x00ba, B:55:0x00c0, B:57:0x00de, B:59:0x00e4, B:61:0x00e8, B:75:0x010d, B:78:0x0116, B:80:0x011e, B:81:0x0121, B:83:0x012a, B:84:0x012e, B:90:0x0145, B:92:0x0149, B:94:0x014d, B:95:0x0152, B:97:0x015b, B:87:0x013d, B:64:0x00f2, B:66:0x00f8, B:68:0x00fc, B:98:0x015e, B:100:0x0162, B:102:0x0179, B:104:0x017d, B:106:0x0181, B:107:0x018c, B:108:0x0198, B:111:0x01a3, B:113:0x01ab, B:115:0x01af, B:116:0x01c3, B:118:0x01c7, B:120:0x01de, B:122:0x01e2, B:124:0x0212, B:125:0x0219, B:126:0x021f, B:130:0x0232), top: B:145:0x002a }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0226 A[PHI: r6 r7
      0x0226: PHI (r6v24 float) = (r6v22 float), (r6v23 float), (r6v21 float) binds: [B:126:0x021b, B:111:0x01d1, B:104:0x01b3] A[DONT_GENERATE, DONT_INLINE]
      0x0226: PHI (r7v15 int) = (r7v13 int), (r7v14 int), (r7v12 int) binds: [B:126:0x021b, B:111:0x01d1, B:104:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014b A[PHI: r2 r12 r17
      0x014b: PHI (r2v16 int) = (r2v15 int), (r2v10 int), (r2v18 int) binds: [B:75:0x0140, B:60:0x00f9, B:53:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r12v22 int) = (r12v1 int), (r12v21 int), (r12v24 int) binds: [B:75:0x0140, B:60:0x00f9, B:53:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r17v4 float) = (r17v2 float), (r17v3 float), (r17v1 float) binds: [B:75:0x0140, B:60:0x00f9, B:53:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r20) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.LJIJJLI(int):void");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public final void LJJII(int i, boolean z) {
        this.M = false;
        LJJIII(i, z, false, 0);
    }

    public void setBlockTouchArea(int i, int i2) {
        this.j = i;
        this.k = i2;
    }

    public void setDampingFactor(float f, boolean z) {
        this.V3 = f;
        this.o = z;
    }

    public final C2287091EXg LIZIZ(int i, int i2) {
        C2287091EXg c2287091EXg = new C2287091EXg();
        c2287091EXg.LIZIZ = i;
        c2287091EXg.LIZ = this.f6952t.instantiateItem((ViewGroup) this, i);
        c2287091EXg.LIZLLL = this.f6952t.getPageWidth(i);
        if (i2 >= 0 && i2 < this.q.size()) {
            this.q.add(i2, c2287091EXg);
            return c2287091EXg;
        }
        this.q.add(c2287091EXg);
        return c2287091EXg;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2287091EXg c2287091EXgLJIIL;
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
            if (childAt.getVisibility() == 0 && (c2287091EXgLJIIL = LJIIL(childAt)) != null && c2287091EXgLJIIL.LIZIZ == this.u && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    public final Rect LJIIJJI(Rect rect, View view) {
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

    public static /* synthetic */ void LIZ(LiveVerticalViewPager liveVerticalViewPager, Pair pair) {
        liveVerticalViewPager.getClass();
        if (pair == null) {
            ALogger.i("InnerSlideStrategyHelper", "NPE angle");
            return;
        }
        Double d = (Double) pair.getFirst();
        Double d2 = (Double) pair.getSecond();
        if (d == null || d2 == null) {
            return;
        }
        if (d.doubleValue() > 0.0d && d.doubleValue() < 180.0d) {
            double dDoubleValue = d.doubleValue();
            liveVerticalViewPager.b = dDoubleValue;
            double dTan = Math.tan(Math.toRadians(90.0d - (dDoubleValue / 2.0d)));
            liveVerticalViewPager.c = dTan;
            liveVerticalViewPager.f = dTan;
        }
        if (liveVerticalViewPager.e) {
            liveVerticalViewPager.d = Math.tan(Math.toRadians(90.0d - ((liveVerticalViewPager.b / 2.0d) + d2.doubleValue())));
        } else {
            liveVerticalViewPager.d = liveVerticalViewPager.c;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current scrollAngle is ");
        sb.append(liveVerticalViewPager.b);
        sb.append("tanValue:");
        sb.append(liveVerticalViewPager.c);
        sb.append("areaTanValue");
        sb.append(liveVerticalViewPager.d);
        ALogger.i("InnerSlideStrategyHelper", StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        C1EXX c1exx;
        C1EXX c1exx2;
        boolean z;
        int i3;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.R = Math.min(measuredHeight / 10, this.Q);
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
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c1exx2 = (C1EXX) childAt.getLayoutParams()) != null && c1exx2.LIZ) {
                int i6 = c1exx2.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c1exx2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = measuredWidth;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = measuredWidth;
                }
                int i11 = ((ViewGroup.LayoutParams) c1exx2).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingTop;
                    }
                } else {
                    i11 = paddingTop;
                    i5 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    paddingTop -= childAt.getMeasuredHeight();
                } else if (z2) {
                    measuredWidth -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.f6949J = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.K = true;
        if (this.l4 && this.k4 && this.b4) {
            ALogger.i("SkipMeasureOpt", "onMeasure skip populate");
            this.b4 = false;
        } else {
            LJIJJ();
        }
        this.K = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c1exx = (C1EXX) childAt2.getLayoutParams()) == null || !c1exx.LIZ)) {
                childAt2.measure(this.f6949J, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * c1exx.LIZJ), 1073741824));
            }
        }
    }

    public LiveVerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 600;
        this.b = -1.0d;
        this.c = 1.0d;
        this.d = 1.0d;
        this.e = C2084907zQ.LIZ.getValue().booleanValue();
        this.f = 1.0d;
        this.g = -1.0d;
        this.h = -1.0d;
        this.i = false;
        this.l = C284330AyS.LIZ();
        this.f6951m = new AObserverS275S0100000_49(this, 11);
        this.o = true;
        this.p = true;
        this.q = new ArrayList<>();
        this.r = new C2287091EXg();
        this.s = new Rect();
        this.w = -1;
        this.x = null;
        this.y = null;
        this.H = -3.4028235E38f;
        this.I = Float.MAX_VALUE;
        this.N = 1;
        this.H0 = -1;
        this.L0 = Boolean.valueOf(LIVE_DRAW_TOUCH_EVENT_OPT.INSTANCE.getValue().LIZ());
        this.u1 = 0.4f;
        this.v1 = 0.6f;
        this.C1 = true;
        this.H1 = true;
        this.T1 = false;
        this.V1 = false;
        this.b2 = null;
        this.g2 = true;
        this.u2 = false;
        this.x2 = false;
        this.y2 = true;
        this.C2 = false;
        this.G2 = -1;
        Integer value = C1131404Nx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.H2 = value.intValue();
        this.P2 = false;
        this.T2 = C275330Ajw.LIZ.getValue().LIZIZ();
        this.V3 = 1.0f;
        this.b4 = false;
        this.k4 = false;
        this.l4 = C080E.LIZ.getValue().booleanValue();
        this.m4 = new RunnableC2287041EXb(this);
        this.n4 = 0;
        this.o4 = 0;
        this.p4 = 0;
        this.q4 = 0;
        this.r4 = 0.0f;
        this.s4 = 0.0f;
        this.t4 = 0;
        this.u4 = 0L;
        this.v4 = 0.0f;
        this.w4 = 0.0f;
        this.x4 = false;
        this.y4 = null;
        this.z4 = new ArrayList<>();
        this.A4 = new ArrayList<>();
        LJIILL();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EXX c1exx = (C1EXX) layoutParams;
        boolean z = c1exx.LIZ;
        c1exx.LIZ = z;
        if (this.K) {
            if (!z) {
                c1exx.LIZLLL = true;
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
    public final void LJIILLIIL(int r10, float r11, int r12) {
        /*
            r9 = this;
            int r0 = r9.v2
            if (r0 <= 0) goto L6b
            int r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
            int r5 = r9.getPaddingTop()
            int r7 = r9.getPaddingBottom()
            int r6 = r9.getHeight()
            int r4 = r9.getChildCount()
            r3 = 0
        L19:
            if (r3 >= r4) goto L6b
            android.view.View r2 = r9.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            X.1EXX r1 = (X.C1EXX) r1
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
            androidx.viewpager.widget.ViewPager$OnPageChangeListener r0 = r9.o3
            if (r0 == 0) goto L72
            r0.onPageScrolled(r10, r11, r12)
        L72:
            r0 = 1
            r9.p2 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.LJIILLIIL(int, float, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2287091EXg c2287091EXgLJIIL;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c2287091EXgLJIIL = LJIIL(childAt)) != null && c2287091EXgLJIIL.LIZIZ == this.u) {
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

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged:h ");
        sb.append(i2);
        sb.append(" oldh:");
        sb.append(i4);
        printStream.println(StringBuilderCache.release(sb));
        if (i2 != i4) {
            int i5 = this.D;
            LJIL(i2, i4, i5, i5);
        }
    }

    public final void LJIL(int i, int i2, int i3, int i4) {
        float fMin;
        if (i2 > 0 && !this.q.isEmpty()) {
            if (!this.z.isFinished()) {
                this.z.setFinalY(getCurrentItem() * getClientHeight());
                return;
            }
            scrollTo(getScrollX(), (int) ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3)));
            return;
        }
        C2287091EXg c2287091EXgLJIILJJIL = LJIILJJIL(this.u);
        if (c2287091EXgLJIILJJIL != null) {
            fMin = Math.min(c2287091EXgLJIILJJIL.LJ, this.I);
        } else {
            fMin = 0.0f;
        }
        int paddingTop = (int) (fMin * ((i - getPaddingTop()) - getPaddingBottom()));
        if (paddingTop == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
            return;
        }
        LJFF(false);
        scrollTo(getScrollX(), paddingTop);
    }

    public final void LJJIII(int i, boolean z, boolean z2, int i2) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        PagerAdapter pagerAdapter = this.f6952t;
        boolean z3 = false;
        if (pagerAdapter != null && pagerAdapter.getCount() > 0) {
            if (!z2 && this.u == i && this.q.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            this.v = this.u;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f6952t.getCount()) {
                i = this.f6952t.getCount() - 1;
            }
            int i3 = this.N;
            int i4 = this.u;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.q.size(); i5++) {
                    this.q.get(i5).LIZJ = true;
                }
            }
            if (this.u != i) {
                z3 = true;
            }
            if (this.g2) {
                this.u = i;
                if (z3 && (onPageChangeListener = this.o3) != null) {
                    onPageChangeListener.onPageSelected(i);
                }
                requestLayout();
                return;
            }
            LJIJJLI(i);
            LJJIFFI(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJII(int r6, float r7, int r8, int r9) {
        /*
            r5 = this;
            float r1 = (float) r9
            float r0 = r5.V3
            float r1 = r1 * r0
            int r1 = (int) r1
            boolean r0 = r5.getFilterClick()
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r0 == 0) goto L83
            int r0 = r5.u
            if (r0 != 0) goto L83
            int r1 = java.lang.Math.abs(r1)
            int r0 = r5.getFlingDistance()
            if (r1 <= r0) goto L63
            int r0 = java.lang.Math.abs(r8)
            float r2 = (float) r0
            int r0 = r5.getFlingVelocity()
            float r1 = (float) r0
            float r0 = r5.getClickFactor()
            float r1 = r1 * r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L63
            float r0 = r5.V3
            double r1 = (double) r0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto L63
            if (r8 <= 0) goto La1
        L37:
            java.util.ArrayList<X.1EXg> r0 = r5.q
            int r0 = r0.size()
            if (r0 <= 0) goto L62
            java.util.ArrayList<X.1EXg> r1 = r5.q
            r0 = 0
            java.lang.Object r2 = r1.get(r0)
            X.1EXg r2 = (X.C2287091EXg) r2
            java.util.ArrayList<X.1EXg> r1 = r5.q
            int r0 = r1.size()
            int r0 = r0 + (-1)
            java.lang.Object r0 = r1.get(r0)
            X.1EXg r0 = (X.C2287091EXg) r0
            int r1 = r2.LIZIZ
            int r0 = r0.LIZIZ
            int r0 = java.lang.Math.min(r6, r0)
            int r6 = java.lang.Math.max(r1, r0)
        L62:
            return r6
        L63:
            int r0 = r5.u
            if (r6 < r0) goto L79
            float r0 = r5.getDownDistance()
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = r2 - r0
            float r0 = r5.getClickFactor()
            float r1 = r1 * r0
            float r2 = r2 - r1
        L75:
            float r0 = (float) r6
            float r0 = r0 + r7
            float r0 = r0 + r2
            goto Laf
        L79:
            float r0 = r5.getUpDistance()
            float r2 = r5.getClickFactor()
            float r2 = r2 * r0
            goto L75
        L83:
            int r1 = java.lang.Math.abs(r1)
            int r0 = r5.getFlingDistance()
            if (r1 <= r0) goto La4
            int r1 = java.lang.Math.abs(r8)
            int r0 = r5.getFlingVelocity()
            if (r1 <= r0) goto La4
            float r0 = r5.V3
            double r1 = (double) r0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto La4
            if (r8 <= 0) goto La1
            goto L37
        La1:
            int r6 = r6 + 1
            goto L37
        La4:
            int r0 = r5.u
            if (r6 < r0) goto Lb1
            float r1 = r5.getDownDistance()
        Lac:
            float r0 = (float) r6
            float r0 = r0 + r7
            float r0 = r0 + r1
        Laf:
            int r6 = (int) r0
            goto L37
        Lb1:
            float r1 = r5.getUpDistance()
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.LJII(int, float, int, int):int");
    }

    public final void LJJIFFI(int i, boolean z, int i2, boolean z2) {
        int clientHeight;
        ViewPager.OnPageChangeListener onPageChangeListener;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int iAbs;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        C918020Zt7 c918020Zt7 = new SettingKey<C937350aOI>() { // from class: X.0Zt7
            {
                new C937350aOI();
                new C937350aOI();
            }
        };
        if (c918020Zt7.getValue().LIZ) {
            int i3 = c918020Zt7.getValue().LIZJ;
            IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
            if (iMiddlewareHostAction != null) {
                iMiddlewareHostAction.startVBoost(1, i3);
            }
        }
        C2287091EXg c2287091EXgLJIILJJIL = LJIILJJIL(i);
        if (c2287091EXgLJIILJJIL != null) {
            clientHeight = (int) (getClientHeight() * Math.max(this.H, Math.min(c2287091EXgLJIILJJIL.LJ, this.I)));
        } else {
            clientHeight = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.z;
                if (scroller != null && !scroller.isFinished()) {
                    if (this.A) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.z.getCurrY();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.z.getStartY();
                    }
                    this.z.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                }
                int scrollX = getScrollX();
                int i4 = -scrollX;
                int i5 = clientHeight - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i4 == 0 && i5 == 0) {
                    LJFF(false);
                    LJIJJ();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientHeight2 = getClientHeight();
                    float fLIZIZ = 1.0f;
                    float f = clientHeight2;
                    float f2 = clientHeight2 / 2;
                    float fSin = f2 + (((float) Math.sin((float) ((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.4712389167638204d))) * f2);
                    int iAbs2 = Math.abs(i2);
                    if (iAbs2 > 0) {
                        iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                    } else {
                        iAbs = (int) (((Math.abs(i4) / ((f * this.f6952t.getPageWidth(this.u)) + this.D)) + 1.0f) * 100.0f);
                    }
                    int iMin = Math.min(iAbs, this.a);
                    C274760Aj1.LIZ += iMin;
                    this.A = false;
                    int i6 = this.p4;
                    if (i6 <= 0) {
                        float f3 = iMin;
                        LiveScrollSwitchConfigHelper.INSTANCE.getClass();
                        if (LiveScrollSwitchConfigHelper.LIZ().LIZJ()) {
                            fLIZIZ = LiveScrollSwitchConfigHelper.LIZ().LIZIZ();
                        }
                        i6 = (int) (f3 * fLIZIZ);
                    }
                    ALogger.d("SlideTaskDelay", "smoothScrollTo real duration=" + i6);
                    this.z.startScroll(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i4, i5, i6);
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            }
            if (z2 && (onPageChangeListener2 = this.o3) != null) {
                onPageChangeListener2.onPageSelected(i);
                return;
            }
            return;
        }
        if (z2 && (onPageChangeListener = this.o3) != null) {
            onPageChangeListener.onPageSelected(i);
        }
        LJFF(false);
        scrollTo(0, clientHeight);
        LJIJ(clientHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJ(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if ((view instanceof InterfaceC834780Wi9) && ((InterfaceC834780Wi9) view).LJIJJLI()) {
            return false;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                if (i5 >= childAt.getTop() && i5 < childAt.getBottom() && (i4 = i2 + scrollX) >= childAt.getLeft() && i4 < childAt.getRight() && LJ(childAt, true, i, i4 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (!z || !ViewCompat.canScrollVertically(view, -i)) {
            return false;
        }
        return true;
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
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveVerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }
}
