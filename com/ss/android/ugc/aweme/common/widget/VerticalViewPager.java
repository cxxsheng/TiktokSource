package com.ss.android.ugc.aweme.common.widget;

import X.AbstractC1674020tYT;
import X.AbstractC2139508Jq;
import X.C01A3;
import X.C08HD;
import X.C0XNK;
import X.C1261570ipE;
import X.C1263390isA;
import X.C1673990tYQ;
import X.C1678710tg2;
import X.C1679680thb;
import X.C1700910uFq;
import X.C1700920uFr;
import X.C1CS6;
import X.C1CS8;
import X.C1CSB;
import X.C1CSD;
import X.C1CSO;
import X.C1CSS;
import X.C1EWW;
import X.C1EXV;
import X.C1EXW;
import X.C1EXY;
import X.C1EY0;
import X.C1EY6;
import X.C1EY7;
import X.C1EY8;
import X.C1EYH;
import X.C1EYI;
import X.C21314118Mm;
import X.C2232971CLc;
import X.C2236171CXk;
import X.C2287051EXc;
import X.C2287061EXd;
import X.C2287081EXf;
import X.C2287141EXl;
import X.C2287171EXo;
import X.InterfaceC1232190i3q;
import X.InterfaceC1240890iHs;
import X.InterfaceC1671040tTf;
import X.InterfaceC1680870tjW;
import X.InterfaceC1698150uBO;
import X.InterfaceC19909012oH;
import X.InterfaceC19919012pt;
import X.InterfaceC21587719Ts;
import X.InterfaceC21624819dL;
import X.InterfaceC2287261EXx;
import X.InterfaceC292040BPz;
import X.InterfaceC772920UDn;
import X.InterfaceC821940W6b;
import X.RunnableC1268940j17;
import X.RunnableC2287031EXa;
import Y.AObjectS508S0100000_29;
import Y.AObjectS525S0100000_48;
import Y.ARunnableS180S0200000_49;
import Y.ARunnableS48S0101000_49;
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
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.jato.views.LayoutHookHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.FeedAdSlideExpOpt;
import com.ss.android.ugc.aweme.ab.SlideExpOpt;
import com.ss.android.ugc.aweme.ab.SlideSettleInterpolator;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.FeedCanScrollAB;
import com.ss.android.ugc.aweme.experiment.FeedCanScrollAllFeedAB;
import com.ss.android.ugc.aweme.experiment.FeedCanScrollBlocklistSettings;
import com.ss.android.ugc.aweme.experiment.FeedCheckChildViewVisibilityEnable;
import com.ss.android.ugc.aweme.experiment.FeedSlideErrorExp;
import com.ss.android.ugc.aweme.experiment.FeedSlowScrollErrorExp;
import com.ss.android.ugc.aweme.experiment.FeedTryPlayTimingOpt;
import com.ss.android.ugc.aweme.experiment.FixSizeMeasureOpt;
import com.ss.android.ugc.aweme.experiment.ViewPagerDataSetChangeOpt;
import com.ss.android.ugc.aweme.experiment.ViewPagerListenerCrashAB;
import com.ss.android.ugc.aweme.experiment.ViewPagerPrePopulateAB;
import com.ss.android.ugc.aweme.experiment.ViewPagerWorkFlowOpt;
import com.ss.android.ugc.aweme.feed.utils.VVPLog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.lancet.refact.CustomViewPagerInvoker;
import com.ss.android.ugc.aweme.service.PlayMessageScheduler;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class VerticalViewPager extends AbstractC2139508Jq implements LayoutHookHelper.ViewInterface, C1CS6, InterfaceC821940W6b {
    public static final int K4;
    public static final int[] L4;
    public static final C1CSS M4;
    public static final C1EY6 N4;
    public static final C1EY7 O4;
    public static final C1EY8 P4;
    public static final Interpolator Q4;
    public static final C2287061EXd R4;
    public static final Field S4;
    public boolean A;
    public final List<InterfaceC1680870tjW> A4;
    public boolean B;
    public boolean B4;
    public int C;
    public EdgeEffectCompat C1;
    public String C2;
    public boolean C3;
    public final ConcurrentHashSet C4;
    public float D;
    public LayoutHookHelper D4;
    public boolean E;
    public boolean E4;
    public boolean F;
    public float F4;
    public int G;
    public boolean G2;
    public boolean G3;
    public float G4;
    public int H;
    public float H0;
    public boolean H1;
    public boolean H2;
    public boolean H3;
    public int H4;
    public int I;
    public int I4;

    /* renamed from: J, reason: collision with root package name */
    public float f9220J;
    public int J4;
    public float K;
    public double L;
    public float L0;
    public boolean L1;
    public double M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public long f9221O;
    public float P;
    public int P0;
    public boolean P1;
    public int P2;
    public boolean P3;
    public float Q;
    public int R;
    public int S;
    public int T;
    public int T1;
    public ArrayList<View> T2;
    public boolean U;
    public float V;
    public VelocityTracker V0;
    public int V1;
    public List<InterfaceC21587719Ts> V2;
    public boolean V3;
    public float W;
    public boolean a;
    public int b;
    public int b1;
    public final List<InterfaceC2287261EXx> b2;
    public boolean b4;
    public final ArrayList<C1CSO> c;
    public final C1CSO d;
    public final Rect e;
    public PagerAdapter f;
    public int g;
    public int g1;
    public final List<C1EY0> g2;
    public Object h;
    public int i;
    public Parcelable j;
    public ClassLoader k;
    public final C1EXV k4;
    public C1678710tg2 l;
    public boolean l4;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9222m;
    public final C2236171CXk m4;
    public C2287171EXo n;
    public final RunnableC2287031EXa n4;
    public int o;
    public final C1EXY o3;
    public int o4;
    public Drawable p;
    public int p1;
    public C1EYH p2;
    public InterfaceC1698150uBO p4;
    public int q;
    public final C2287051EXc q4;
    public int r;
    public boolean r4;
    public float s;
    public final C2232971CLc s4;

    /* renamed from: t, reason: collision with root package name */
    public float f9223t;
    public boolean t4;
    public int u;
    public int u1;
    public final List<InterfaceC21624819dL> u2;
    public C1673990tYQ u4;
    public boolean v;
    public boolean v1;
    public ViewPager.PageTransformer v2;
    public boolean v4;
    public boolean w;
    public int w4;
    public final C1CSD x;
    public long x1;
    public Method x2;
    public int x4;
    public boolean y;
    public EdgeEffectCompat y1;
    public float y2;
    public final AObjectS525S0100000_48 y4;
    public boolean z;
    public boolean z4;

    public void LJJIII(int i) {
    }

    public boolean dispatchStatusBarTap() {
        return false;
    }

    public void setEnablePrefetchView(boolean z) {
    }

    public void setPageFooterTransformer(InterfaceC19909012oH interfaceC19909012oH) {
    }

    public RenderNode updateDisplayListIfDirty() {
        return com_ss_android_ugc_aweme_common_widget_VerticalViewPager_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirty(this);
    }

    @Override // X.InterfaceC1965107g6
    public final boolean LIZJ() {
        return this.v1;
    }

    @Override // X.AbstractC2139508Jq
    public final boolean LJI() {
        return this.B4;
    }

    @Override // X.AbstractC2139608Jr
    public PagerAdapter getAdapter() {
        return this.f;
    }

    public C1678710tg2 getCompanionScroller() {
        return this.l;
    }

    public int getCurrentAnimDuration() {
        return this.V1;
    }

    @Override // X.AbstractC2139608Jr
    public int getCurrentItem() {
        return this.g;
    }

    public int getExpectedAdapterCount() {
        return this.b;
    }

    public boolean getFirstLayout() {
        return this.H1;
    }

    public int getOffscreenPageLimit() {
        return this.C;
    }

    public int getPageMargin() {
        return this.o;
    }

    public int getScrollState() {
        return this.o4;
    }

    @Override // X.C1CS6
    public C1CSD getViewPagerSyncStrategy() {
        return this.x;
    }

    @Override // com.bytedance.common.jato.views.LayoutHookHelper.ViewInterface
    public final void requestLayoutDelegate() {
        super.requestLayout();
    }

    public final void LJJIIZI() throws Resources.NotFoundException {
        LJJIJ(this.g);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1EXW();
    }

    public int getFakeScrollY() {
        return super.getScrollY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H1 = true;
    }

    public int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public Object getCurrentPositionItem() {
        C1CSO c1csoLJIL = LJIL();
        if (c1csoLJIL != null) {
            return c1csoLJIL.LIZ;
        }
        return null;
    }

    public double getPagerDegreeForDown() {
        if (this.N) {
            return this.M;
        }
        return this.K;
    }

    public double getPagerDegreeForUp() {
        if (this.N) {
            return this.M;
        }
        return this.f9220J;
    }

    public final C1CSO LJIL() {
        float fakeScrollY;
        int clientHeight = getClientHeight();
        if (clientHeight > 0) {
            fakeScrollY = getFakeScrollY() / clientHeight;
        } else {
            fakeScrollY = 0.0f;
        }
        return LJJ(fakeScrollY);
    }

    public final boolean LJJIJL() {
        this.P0 = -1;
        this.E = false;
        this.F = false;
        VelocityTracker velocityTracker = this.V0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.V0 = null;
        }
        return this.y1.onRelease() | this.C1.onRelease();
    }

    public final int LJJJJI() {
        if (this.N && System.currentTimeMillis() - this.f9221O > this.T) {
            return this.S;
        }
        if (this.E4) {
            return this.J4;
        }
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.p;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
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

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        LayoutHookHelper layoutHookHelper;
        if (FixSizeMeasureOpt.LIZ() && (layoutHookHelper = this.D4) != null) {
            layoutHookHelper.proxyRequestLayout(true);
        } else {
            super.requestLayout();
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: X.1EKi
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

    @Override // X.InterfaceC1965107g6
    public final boolean LIZLLL() {
        if (this.E) {
            return false;
        }
        this.v1 = true;
        setScrollState(1);
        this.L0 = 0.0f;
        this.W = 0.0f;
        VelocityTracker velocityTracker = this.V0;
        if (velocityTracker == null) {
            this.V0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.V0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.x1 = jUptimeMillis;
        return true;
    }

    public final void LJJJIL() {
        if (this.P2 != 0) {
            ArrayList<View> arrayList = this.T2;
            if (arrayList == null) {
                this.T2 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.T2.add(getChildAt(i));
            }
            Collections.sort(this.T2, R4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (((Boolean) ViewPagerPrePopulateAB.LIZ.getValue()).booleanValue() || this.C3) {
            QmiHandler.removeMessages2(this.o3, 1);
            TimonTransmit.android_view_View_removeCallbacks(this, this.n4);
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.k4);
        C1678710tg2 c1678710tg2 = this.l;
        if (c1678710tg2 != null && !c1678710tg2.isFinished()) {
            this.l.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1EXd] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CSS] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EY6] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EY7] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EY8] */
    static {
        C01A3.LIZ.getClass();
        K4 = 400 - C01A3.LIZIZ;
        L4 = new int[]{R.attr.layout_gravity};
        M4 = new Comparator<C1CSO>() { // from class: X.1CSS
            @Override // java.util.Comparator
            public final int compare(C1CSO c1cso, C1CSO c1cso2) {
                return c1cso.LIZIZ - c1cso2.LIZIZ;
            }
        };
        N4 = new Interpolator() { // from class: X.1EY6
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2) + 1.0f;
            }
        };
        O4 = new Interpolator() { // from class: X.1EY7
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return ((-f2) * f2 * f2 * f2) + 1.0f;
            }
        };
        P4 = new Interpolator() { // from class: X.1EY8
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        Q4 = PathInterpolatorCompat.create(0.33f, 0.86f, 0.2f, 1.0f);
        R4 = new Comparator<View>() { // from class: X.1EXd
            @Override // java.util.Comparator
            public final int compare(View view, View view2) {
                C1EXW c1exw = (C1EXW) view.getLayoutParams();
                C1EXW c1exw2 = (C1EXW) view2.getLayoutParams();
                boolean z = c1exw.LIZ;
                if (z != c1exw2.LIZ) {
                    if (z) {
                        return 1;
                    }
                    return -1;
                }
                return c1exw.LJ - c1exw2.LJ;
            }
        };
        try {
            Field declaredField = PagerAdapter.class.getDeclaredField("mViewPagerObserver");
            S4 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1965107g6
    public final void LJ() throws Resources.NotFoundException {
        if (this.v1) {
            this.v1 = false;
            this.H1 = false;
            if (this.f != null) {
                VelocityTracker velocityTracker = this.V0;
                velocityTracker.computeCurrentVelocity(1000, this.g1);
                int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.P0);
                this.B = true;
                int clientHeight = getClientHeight();
                int fakeScrollY = getFakeScrollY();
                C1CSO c1csoLJIL = LJIL();
                if (c1csoLJIL != null) {
                    LJJIZ(LJIJI(c1csoLJIL.LIZIZ, ((fakeScrollY / clientHeight) - c1csoLJIL.LJ) / c1csoLJIL.LIZLLL, yVelocity, (int) (this.W - this.L0)), true, true, yVelocity);
                }
            }
            this.E = false;
            this.F = false;
            VelocityTracker velocityTracker2 = this.V0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.V0 = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final void LJIILJJIL() {
        try {
            Field declaredField = EdgeEffectCompat.class.getDeclaredField("mEdgeEffect");
            declaredField.setAccessible(true);
            Field declaredField2 = EdgeEffect.class.getDeclaredField("mEdgeEffectType");
            declaredField2.setAccessible(true);
            EdgeEffect edgeEffect = (EdgeEffect) declaredField.get(this.y1);
            EdgeEffect edgeEffect2 = (EdgeEffect) declaredField.get(this.C1);
            declaredField2.setInt(edgeEffect, 0);
            declaredField2.setInt(edgeEffect2, 0);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "chaefty", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com.w.ver1", "chaefty", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (RuntimeException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com.w.ver1", "chaefty", "java/lang/RuntimeException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    public final void LJJJJIZL() {
        C1CSO c1csoLJJI;
        int intValue = SettingsManager.getInstance().getIntValue("reset_viewpager_item_info_offset", 10);
        if (intValue > 0 && (c1csoLJJI = LJJI(this.g)) != null && Math.abs(c1csoLJJI.LJ) >= intValue) {
            CrashlyticsWrapper.log(4, "VerticalViewPager_YCH", "start reset viewPagerOffset");
            int i = 0;
            c1csoLJJI.LJ = 0;
            int i2 = 0;
            while (true) {
                if (i2 < this.c.size()) {
                    if (this.c.get(i2) == c1csoLJJI) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 != -1) {
                int i3 = 0;
                for (int i4 = i2 - 1; i4 >= 0; i4--) {
                    i3--;
                    this.c.get(i4).LJ = i3;
                }
                for (int i5 = i2 + 1; i5 < this.c.size(); i5++) {
                    i++;
                    this.c.get(i5).LJ = i;
                }
            }
            this.H1 = true;
            this.L1 = true;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f9222m = true;
        C1678710tg2 c1678710tg2 = this.l;
        if ((c1678710tg2.LIZ || !c1678710tg2.isFinished()) && this.l.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.l.getCurrX();
            int currY = this.l.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!LJJIIJZLJL(currY)) {
                    this.l.abortAnimation();
                    scrollTo(currX, 0);
                }
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        LJIILL(true);
    }

    public final void LJIILLIIL() throws Resources.NotFoundException {
        boolean z;
        int count = this.f.getCount();
        this.b = count;
        if (this.c.size() < (this.C * 2) + 1 && this.c.size() < count) {
            z = true;
        } else {
            z = false;
        }
        if (this.C2.equals("homepage_square") && this.c.size() < (this.C * 2) + 1 && getCurrentItem() == 0) {
            z = false;
        }
        int iMax = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newCount = ");
        sb.append(count);
        VVPLog.LIZ(StringBuilderCache.release(sb));
        int i = 0;
        boolean z2 = false;
        while (i < this.c.size()) {
            C1CSO c1cso = this.c.get(i);
            int itemPosition = this.f.getItemPosition(c1cso.LIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataSetChanged newPos = ");
            sb2.append(itemPosition);
            sb2.append(" mItems.size() = ");
            sb2.append(this.c.size());
            C1700920uFr.LIZ(StringBuilderCache.release(sb2));
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.c.remove(i);
                    i--;
                    if (!z2) {
                        this.f.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("destroyItem ");
                    sb3.append(c1cso.LIZIZ);
                    Trace.beginSection(StringBuilderCache.release(sb3));
                    this.f.destroyItem((ViewGroup) this, c1cso.LIZIZ, c1cso.LIZ);
                    Trace.endSection();
                    int i2 = this.g;
                    if (i2 == c1cso.LIZIZ) {
                        iMax = Math.max(0, Math.min(i2, (-1) + count));
                    }
                } else {
                    int i3 = c1cso.LIZIZ;
                    if (i3 != itemPosition) {
                        if (i3 == this.g) {
                            iMax = itemPosition;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("newPos = ");
                        sb4.append(itemPosition);
                        VVPLog.LIZ(StringBuilderCache.release(sb4));
                        c1cso.LIZIZ = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.c, M4);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C1EXW c1exw = (C1EXW) getChildAt(i4).getLayoutParams();
                if (!c1exw.LIZ) {
                    c1exw.LIZJ = 0.0f;
                }
            }
            if (this.l4) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("viewPager populate suspend, mCurItem:");
                sb5.append(this.g);
                sb5.append(" newCurrItem:");
                sb5.append(iMax);
                ALog.i("VerticalViewPager", StringBuilderCache.release(sb5));
            } else {
                LJJIZ(iMax, false, true, 0);
            }
            requestLayout();
        }
    }

    public void setEnablePrepopulate(boolean z) {
        this.C3 = z;
    }

    public void setEventType(String str) {
        this.C2 = str;
    }

    public void setHeightNeeded(float f) {
        this.D = f;
    }

    public void setOnAdapterChangeListener(C1EYH c1eyh) {
        this.p2 = c1eyh;
    }

    public void setOnUserSwipeUpListener(InterfaceC1698150uBO interfaceC1698150uBO) {
        this.p4 = interfaceC1698150uBO;
    }

    public void setScroller(C1678710tg2 c1678710tg2) {
        this.l = c1678710tg2;
    }

    public void setUsingAdParams(boolean z) {
        this.E4 = z;
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.w != z) {
            this.w = z;
        }
    }

    @Override // X.C1CS6
    public final View LIZ(int i) {
        return getChildAt(i);
    }

    public final void LJIIIIZZ(InterfaceC21624819dL interfaceC21624819dL) {
        ((ArrayList) this.u2).add(interfaceC21624819dL);
    }

    public final void LJJIJIIJIL(InterfaceC21624819dL interfaceC21624819dL) {
        ((ArrayList) this.u2).remove(interfaceC21624819dL);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setCurrentItemWithDefaultVelocity(int i) {
        this.B = false;
        LJJIZ(i, true, true, 1);
    }

    public void setScrollFactor(float f) {
        if (f > 0.0f) {
            this.y2 = f;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C1EXW) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        if (this.U) {
            return windowInsets;
        }
        return super.dispatchApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1EXW(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.x.LJIIL();
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.x.LJII();
    }

    @Override // android.view.View
    public void setClipBounds(Rect rect) {
        super.setClipBounds(rect);
        this.x.LJII();
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
        super.setClipChildren(z);
        this.x.LJII();
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.x.LJII();
    }

    public void setCurrentItem(int i) {
        this.B = false;
        LJJIZ(i, !this.H1, false, 0);
    }

    public void setEnableHideNextItem(boolean z) {
        if (this.z != z) {
            this.z = z;
            invalidate();
        }
    }

    public void setEnableHideOthers(boolean z) {
        if (this.y != z) {
            this.y = z;
            invalidate();
        }
    }

    public void setLivePreviewBegin(boolean z) {
        this.N = z;
        if (z) {
            this.f9221O = System.currentTimeMillis();
        } else {
            this.f9221O = -1L;
        }
    }

    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i < 1) {
            i = 1;
        }
        if (i != this.C) {
            this.C = i;
            LJJIIZI();
        }
    }

    public void setOptSkipRegisterInsetListener(boolean z) {
        this.U = z;
        if (z) {
            ViewCompat.setOnApplyWindowInsetsListener(this, null);
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(this, this.s4);
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.o;
        this.o = i;
        int height = getHeight();
        LJJIJIIJI(height, height, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.p) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(InterfaceC2287261EXx interfaceC2287261EXx) {
        if (interfaceC2287261EXx == null) {
            return;
        }
        if (this.G2 && ViewPagerListenerCrashAB.LIZ()) {
            TimonTransmit.android_view_View_post(this, new ARunnableS180S0200000_49(this, interfaceC2287261EXx, 5));
        } else {
            ((ArrayList) this.b2).add(interfaceC2287261EXx);
        }
    }

    public final void LJIIJJI(InterfaceC21587719Ts interfaceC21587719Ts) {
        if (this.V2 == null) {
            this.V2 = new ArrayList();
        }
        this.V2.add(interfaceC21587719Ts);
    }

    public final C1CSO LJJI(int i) {
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            C1CSO c1cso = this.c.get(i2);
            if (c1cso.LIZIZ == i) {
                return c1cso;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        C1263390isA.LIZ("page_remove_view");
        if (this.v) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this, view);
        } else {
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
        C1263390isA.LIZIZ("page_remove_view");
    }

    public void setHasFixSize(boolean z) {
        if (FixSizeMeasureOpt.LIZ() && FixSizeMeasureOpt.LIZIZ) {
            if (this.D4 == null) {
                this.D4 = new LayoutHookHelper("VerticalViewPager", this);
            }
            this.D4.setSkipMeasure(z);
        }
    }

    public static RenderNode com_ss_android_ugc_aweme_common_widget_VerticalViewPager_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirty(VerticalViewPager verticalViewPager) {
        if (!C21314118Mm.LJI) {
            return super.updateDisplayListIfDirty();
        }
        Intrinsics.checkNotNull(verticalViewPager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
        C1CSD viewPagerSyncStrategy = verticalViewPager.getViewPagerSyncStrategy();
        viewPagerSyncStrategy.LIZJ();
        try {
            return super.updateDisplayListIfDirty();
        } finally {
            viewPagerSyncStrategy.LIZ();
        }
    }

    @Override // X.AbstractC2139608Jr
    public final void LJFF(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener == null) {
            return;
        }
        if (this.G2 && ViewPagerListenerCrashAB.LIZ()) {
            TimonTransmit.android_view_View_post(this, new ARunnableS180S0200000_49(this, onPageChangeListener, 7));
            return;
        }
        ((ArrayList) this.b2).add(new C2287081EXf(onPageChangeListener));
    }

    public final void LJIIJ(C1EY0 c1ey0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add VPL2 ");
        sb.append(c1ey0);
        ALog.d("vp2", StringBuilderCache.release(sb));
        if (this.H2 && ViewPagerListenerCrashAB.LIZ()) {
            TimonTransmit.android_view_View_post(this, new ARunnableS180S0200000_49(this, c1ey0, 8));
        } else {
            ((ArrayList) this.g2).add(c1ey0);
        }
        ViewPagerOnPageSelectedOpt.LIZ.getClass();
        ViewPagerOnPageSelectedOpt.LJI.clear();
    }

    public final C1CSO LJIJJLI(View view) {
        for (int i = 0; i < this.c.size(); i++) {
            C1CSO c1cso = this.c.get(i);
            if (this.f.isViewFromObject(view, c1cso.LIZ)) {
                return c1cso;
            }
        }
        return null;
    }

    public final void LJJIIJ(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.P0) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.W = motionEvent.getY(i);
            this.P0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.V0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void LJJJ(int i) throws Resources.NotFoundException {
        this.B = false;
        int i2 = 0;
        while (true) {
            if (i2 < this.c.size()) {
                C1CSO c1cso = this.c.get(i2);
                if (c1cso != null && c1cso.LIZIZ == i && Math.abs(this.g - i) == 1) {
                    this.B = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        LJJIZ(i, true, false, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C1CSO c1csoLJIJJLI;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c1csoLJIJJLI = LJIJJLI(childAt)) != null && c1csoLJIJJLI.LIZIZ == this.g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.f == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int fakeScrollY = getFakeScrollY();
        if (i < 0) {
            if (fakeScrollY <= ((int) (clientHeight * this.s))) {
                return false;
            }
            return true;
        }
        if (i <= 0 || fakeScrollY >= ((int) (clientHeight * this.f9223t))) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1CSO c1csoLJIJJLI;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c1csoLJIJJLI = LJIJJLI(childAt)) != null && c1csoLJIJJLI.LIZIZ == this.g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if (Build.BRAND.equalsIgnoreCase("VIVO") && Build.MODEL.equalsIgnoreCase("V2178A")) {
            LJJIJLIJ(this.g, 0, false, false, false);
        }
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
            LJJIZ(savedState.a, false, true, 0);
        } else {
            this.i = savedState.a;
            this.j = savedState.b;
            this.k = savedState.c;
        }
    }

    public void setCanTouch(boolean z) {
        if (!z) {
            C0XNK.LJII.LJIILIIL("setCanTouch", ((Boolean) FeedSlideErrorExp.LIZ.getValue()).booleanValue(), "false");
            CrashlyticsWrapper.log(4, "VerticalViewPager", "mCanTouch=false");
        }
        this.a = z;
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.x2 == null) {
            try {
                this.x2 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "sechidra3ordena2com12", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.x2, this, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com.w.ver1", "sechidra3ordena2com12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setCurrentItemWithDefaultVelocityOpt(int i) throws Resources.NotFoundException {
        int i2 = 0;
        this.B = false;
        while (true) {
            if (i2 < this.c.size()) {
                C1CSO c1cso = this.c.get(i2);
                if (c1cso != null && c1cso.LIZIZ == i && Math.abs(this.g - i) == 1) {
                    this.B = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        LJJIZ(i, true, true, 1);
    }

    public void setDisableScroll(boolean z) {
        if (z) {
            C0XNK.LJII.LJIILIIL("setDisableScroll", ((Boolean) FeedSlideErrorExp.LIZ.getValue()).booleanValue(), "true");
            CrashlyticsWrapper.log(4, "VerticalViewPager", "mDisableScroll=true");
        }
        this.B4 = z;
    }

    public void setLivePreviewScrollableAngle(double d) {
        if (d > 0.0d && d < 180.0d) {
            this.L = d;
            this.M = Math.tan(Math.toRadians(90.0d - (d / 2.0d)));
        } else {
            this.L = -1.0d;
            this.M = 1.0d;
        }
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        C1700910uFq c1700910uFq = C1700910uFq.LIZ;
        AObjectS508S0100000_29 aObjectS508S0100000_29 = new AObjectS508S0100000_29(drawable, 9);
        c1700910uFq.getClass();
        C1700910uFq.LIZIZ(4, aObjectS508S0100000_29);
        this.p = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public final C1CSO LJJ(float f) {
        float f2;
        int i;
        int clientHeight = getClientHeight();
        float f3 = 0.0f;
        if (clientHeight > 0) {
            f2 = this.o / clientHeight;
        } else {
            f2 = 0.0f;
        }
        C1CSO c1cso = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f4 = 0.0f;
        while (i2 < this.c.size()) {
            C1CSO c1cso2 = this.c.get(i2);
            if (!z && c1cso2.LIZIZ != (i = i3 + 1)) {
                c1cso2 = this.d;
                c1cso2.LJ = f3 + f4 + f2;
                c1cso2.LIZIZ = i;
                c1cso2.LIZLLL = this.f.getPageWidth(i);
                i2--;
            }
            f3 = c1cso2.LJ;
            float f5 = c1cso2.LIZLLL + f3 + f2;
            if (!z && f < f3) {
                return c1cso;
            }
            if (f >= f5 && i2 != this.c.size() - 1) {
                i3 = c1cso2.LIZIZ;
                f4 = c1cso2.LIZLLL;
                i2++;
                z = false;
                c1cso = c1cso2;
            } else {
                return c1cso2;
            }
        }
        return c1cso;
    }

    public final void LJJIJIL(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener instanceof C1EY0) {
            if (isAttachedToWindow()) {
                TimonTransmit.android_view_View_post(this, new ARunnableS180S0200000_49(this, onPageChangeListener, 6));
                return;
            } else {
                ((ArrayList) this.g2).remove(onPageChangeListener);
                return;
            }
        }
        if (onPageChangeListener instanceof InterfaceC2287261EXx) {
            if (isAttachedToWindow()) {
                TimonTransmit.android_view_View_post(this, new ARunnableS180S0200000_49(this, onPageChangeListener, 4));
                return;
            } else {
                ((ArrayList) this.b2).remove(onPageChangeListener);
                return;
            }
        }
        for (int i = 0; i < ((ArrayList) this.b2).size(); i++) {
            InterfaceC2287261EXx interfaceC2287261EXx = (InterfaceC2287261EXx) ((ArrayList) this.b2).get(i);
            if ((interfaceC2287261EXx instanceof C2287081EXf) && ((C2287081EXf) interfaceC2287261EXx).a == onPageChangeListener) {
                if (isAttachedToWindow()) {
                    TimonTransmit.android_view_View_post(this, new ARunnableS48S0101000_49(this, i, 0));
                    return;
                } else {
                    ((ArrayList) this.b2).remove(i);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r5) {
        /*
            r4 = this;
            java.lang.String r1 = "dispatchKeyEvent"
            java.lang.String r0 = "view"
            boolean r3 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r4, r1, r0)
            boolean r0 = super.dispatchKeyEvent(r5)
            r2 = 1
            if (r0 != 0) goto L32
            int r0 = r5.getAction()
            if (r0 != 0) goto L4f
            int r1 = r5.getKeyCode()
            r0 = 21
            if (r1 == r0) goto L48
            r0 = 22
            if (r1 == r0) goto L41
            r0 = 61
            if (r1 != r0) goto L4f
            boolean r0 = r5.hasNoModifiers()
            if (r0 == 0) goto L36
            r0 = 2
            boolean r0 = r4.LJIIL(r0)
        L30:
            if (r0 == 0) goto L4f
        L32:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r3)
            return r2
        L36:
            boolean r0 = r5.hasModifiers(r2)
            if (r0 == 0) goto L4f
            boolean r0 = r4.LJIIL(r2)
            goto L30
        L41:
            r0 = 66
            boolean r0 = r4.LJIIL(r0)
            goto L30
        L48:
            r0 = 17
            boolean r0 = r4.LJIIL(r0)
            goto L30
        L4f:
            r2 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r1 = "dispatchTouchEvent"
            java.lang.String r0 = "view"
            boolean r6 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r7, r1, r0)
            r5 = 1
            java.util.List<X.19Ts> r0 = r7.V2     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L23
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        L13:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L23
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L30
            X.19Ts r0 = (X.InterfaceC21587719Ts) r0     // Catch: java.lang.Throwable -> L30
            r0.onTouch(r8)     // Catch: java.lang.Throwable -> L30
            goto L13
        L23:
            boolean r0 = r7.a     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2e
            boolean r0 = super.dispatchTouchEvent(r8)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2e
            goto L3f
        L2e:
            r5 = 0
            goto L3f
        L30:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com.w.ver1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_common_widget_VerticalViewPager_fork_by_sceneContext_dispatchTouchEvent"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
        L3f:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC1965107g6
    public final void LIZIZ(float f) {
        if (this.v1) {
            if (this.f == null) {
                return;
            }
            try {
                this.W += f;
                float fakeScrollY = getFakeScrollY() - f;
                float clientHeight = getClientHeight();
                float f2 = this.s * clientHeight;
                float f3 = this.f9223t * clientHeight;
                C1CSO c1cso = this.c.get(0);
                C1CSO c1cso2 = this.c.get(r1.size() - 1);
                if (c1cso.LIZIZ != 0) {
                    f2 = c1cso.LJ * clientHeight;
                }
                if (c1cso2.LIZIZ != this.f.getCount() - 1) {
                    f3 = c1cso2.LJ * clientHeight;
                }
                if (fakeScrollY < f2) {
                    fakeScrollY = f2;
                } else if (fakeScrollY > f3) {
                    fakeScrollY = f3;
                }
                int i = (int) fakeScrollY;
                this.W += fakeScrollY - i;
                scrollTo(getScrollX(), i);
                LJJIIJZLJL(i);
                MotionEvent motionEventObtain = MotionEvent.obtain(this.x1, SystemClock.uptimeMillis(), 2, 0.0f, this.W, 0);
                if (this.V0 == null) {
                    this.V0 = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.V0;
                if (velocityTracker == null) {
                    return;
                }
                velocityTracker.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "fakdra2b", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                ExceptionMonitor.ensureNotReachHere(e, "VerticalViewPager");
                return;
            }
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(int r7) {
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
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJIJJ(r0, r5)
            int r1 = r0.top
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJIJJ(r0, r4)
            int r0 = r0.top
            if (r4 == 0) goto L63
            if (r1 < r0) goto L63
            int r0 = r6.g
            if (r0 <= 0) goto Lbf
            int r0 = r0 - r3
            r6.LJJIL(r0, r3)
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
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJIJJ(r0, r5)
            int r1 = r0.bottom
            android.graphics.Rect r0 = r6.e
            android.graphics.Rect r0 = r6.LJIJJ(r0, r4)
            int r0 = r0.bottom
            if (r4 == 0) goto L93
            if (r1 > r0) goto L93
            androidx.viewpager.widget.PagerAdapter r0 = r6.f
            if (r0 == 0) goto Lbf
            int r1 = r6.g
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lbf
            int r0 = r6.g
            int r0 = r0 + 1
            r6.LJJIL(r0, r3)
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
            androidx.viewpager.widget.PagerAdapter r0 = r6.f
            if (r0 == 0) goto Lbf
            int r1 = r6.g
            int r0 = r0.getCount()
            int r0 = r0 - r3
            if (r1 >= r0) goto Lbf
            int r0 = r6.g
            int r0 = r0 + 1
            r6.LJJIL(r0, r3)
            goto L58
        Lb6:
            int r0 = r6.g
            if (r0 <= 0) goto Lbf
            int r0 = r0 - r3
            r6.LJJIL(r0, r3)
            goto L58
        Lbf:
            r3 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJIIL(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIJZLJL(int r14) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJJIIJZLJL(int):boolean");
    }

    public final boolean LJJIIZ(float f) {
        boolean z;
        float f2 = this.W - f;
        this.W = f;
        float fakeScrollY = getFakeScrollY() + (f2 * this.y2);
        float clientHeight = getClientHeight();
        float f3 = this.s * clientHeight;
        float f4 = this.f9223t * clientHeight;
        boolean zOnPull = false;
        if (this.c.size() <= 0) {
            return false;
        }
        C1CSO c1cso = this.c.get(0);
        ArrayList<C1CSO> arrayList = this.c;
        boolean z2 = true;
        C1CSO c1cso2 = arrayList.get(arrayList.size() - 1);
        if (c1cso.LIZIZ != 0) {
            f3 = c1cso.LJ * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (c1cso2.LIZIZ != this.f.getCount() - 1) {
            f4 = c1cso2.LJ * clientHeight;
            z2 = false;
        }
        if (fakeScrollY < f3) {
            if (z) {
                zOnPull = this.y1.onPull(Math.abs(f3 - fakeScrollY) / clientHeight);
            }
            fakeScrollY = f3;
        } else if (fakeScrollY > f4) {
            if (z2) {
                zOnPull = this.C1.onPull(Math.abs(fakeScrollY - f4) / clientHeight);
            }
            fakeScrollY = f4;
        }
        Lazy lazy = FeedSlowScrollErrorExp.LIZ;
        if (((Boolean) FeedSlowScrollErrorExp.LIZ.getValue()).booleanValue()) {
            this.W += fakeScrollY - ((int) fakeScrollY);
        } else {
            this.V += fakeScrollY - ((int) fakeScrollY);
        }
        int i = (int) fakeScrollY;
        scrollTo(getScrollX(), i);
        LJJIIJZLJL(i);
        return zOnPull;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        try {
            super.draw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "dra", "java/lang/Exception", ProfileManager.VERSION);
            C1700910uFq c1700910uFq = C1700910uFq.LIZ;
            AObjectS508S0100000_29 aObjectS508S0100000_29 = new AObjectS508S0100000_29(e, 12);
            c1700910uFq.getClass();
            C1700910uFq.LIZ(aObjectS508S0100000_29);
            CrashlyticsWrapper.logException(e);
            ExceptionMonitor.ensureNotReachHere(e, "VerticalViewPager");
        }
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f) != null && pagerAdapter.getCount() > 1)) {
            if (!this.y1.isFinished()) {
                int iSave = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.s * height);
                this.y1.setSize(width, height);
                zDraw = false | this.y1.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.C1.isFinished()) {
                int iSave2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.f9223t + 1.0f)) * height2);
                this.C1.setSize(width2, height2);
                zDraw |= this.C1.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            return;
        }
        this.y1.finish();
        this.C1.finish();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.o > 0 && this.p != null && this.c.size() > 0 && this.f != null) {
            int fakeScrollY = getFakeScrollY();
            float height = getHeight();
            float f2 = this.o / height;
            int i2 = 0;
            C1CSO c1cso = this.c.get(0);
            float f3 = c1cso.LJ;
            int size = this.c.size();
            int i3 = this.c.get(size - 1).LIZIZ;
            for (int i4 = c1cso.LIZIZ; i4 < i3; i4++) {
                while (true) {
                    i = c1cso.LIZIZ;
                    if (i4 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    c1cso = this.c.get(i2);
                }
                if (i4 == i) {
                    float f4 = c1cso.LJ;
                    float f5 = c1cso.LIZLLL;
                    f = (f4 + f5) * height;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.f.getPageWidth(i4);
                    f = (f3 + pageWidth) * height;
                    f3 += pageWidth + f2;
                }
                int i5 = this.o;
                if (i5 + f > fakeScrollY) {
                    this.p.setBounds(this.q, (int) f, this.r, (int) (i5 + f + 0.5f));
                    this.p.draw(canvas);
                }
                if (f > fakeScrollY + r8) {
                    return;
                }
            }
        }
    }

    public void setScrollState(int i) {
        boolean z;
        int i2;
        if (this.o4 == i) {
            return;
        }
        this.o4 = i;
        LJJIII(i);
        if (this.v2 != null) {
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
                ViewCompat.setLayerType(getChildAt(i3), i2, null);
            }
        }
        List<InterfaceC2287261EXx> list = this.b2;
        if (list != null && !((ArrayList) list).isEmpty()) {
            this.G2 = true;
            Iterator it = ((ArrayList) this.b2).iterator();
            while (it.hasNext()) {
                ((ViewPager.OnPageChangeListener) it.next()).onPageScrollStateChanged(i);
            }
            this.G2 = false;
        }
        List<C1EY0> list2 = this.g2;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            this.H2 = true;
            Iterator it2 = ((ArrayList) this.g2).iterator();
            while (it2.hasNext()) {
                ((ViewPager.OnPageChangeListener) it2.next()).onPageScrollStateChanged(i);
            }
            this.H2 = false;
        }
        if (i == 0) {
            this.x.LJI();
            this.A = true;
        } else {
            this.x.LIZLLL();
            this.A = false;
        }
    }

    public void LJIILL(boolean z) {
        boolean z2;
        Trace.beginSection("completeScroll " + z);
        if (this.o4 == 2) {
            z2 = true;
            setScrollingCacheEnabled(false);
            if (!this.l.isFinished()) {
                this.l.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.l.getCurrX();
                int currY = this.l.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currY != scrollY) {
                        LJJIIJZLJL(currY);
                    }
                }
            } else if (this.l.getCurrY() != getScrollY()) {
                try {
                    CrashlyticsWrapper.log(5, "VerticalViewPager", "try fix->" + ("realY:" + getScrollY() + ",expectY:" + this.l.getCurrY() + " fakeScrollY:" + getFakeScrollY()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "completeScroll", "java/lang/Exception", ProfileManager.VERSION);
                    C1700910uFq c1700910uFq = C1700910uFq.LIZ;
                    AObjectS508S0100000_29 aObjectS508S0100000_29 = new AObjectS508S0100000_29(e, 8);
                    c1700910uFq.getClass();
                    C1700910uFq.LIZ(aObjectS508S0100000_29);
                    ExceptionMonitor.ensureNotReachHere(e);
                    CrashlyticsWrapper.catchException(e);
                }
                scrollTo(this.l.getCurrX(), this.l.getCurrY());
            }
        } else {
            z2 = false;
        }
        this.B = false;
        for (int i = 0; i < this.c.size(); i++) {
            C1CSO c1cso = this.c.get(i);
            if (c1cso.LIZJ) {
                c1cso.LIZJ = false;
                z2 = true;
            }
        }
        if (z2) {
            if (!((ArrayList) this.A4).isEmpty()) {
                this.z4 = true;
                Iterator it = ((ArrayList) this.A4).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1680870tjW) it.next()).LIZ();
                }
                this.z4 = false;
            }
            if (z) {
                if (!((Boolean) ViewPagerPrePopulateAB.LIZ.getValue()).booleanValue() && !this.C3) {
                    ViewCompat.postOnAnimation(this, this.k4);
                } else {
                    QmiHandler.removeMessages2(this.o3, 1);
                    sendEmptyMessage(1);
                    ViewCompat.postOnAnimation(this, this.n4);
                }
            } else {
                this.k4.run();
            }
        }
        Trace.endSection();
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.1EXo] */
    public void setAdapter(PagerAdapter pagerAdapter) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        PagerAdapter pagerAdapter2 = this.f;
        if (pagerAdapter2 != null) {
            try {
                Field field = S4;
                if (field != null) {
                    field.set(pagerAdapter2, null);
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.ver1", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
            Object obj = this.f;
            if (obj instanceof C1EYI) {
                ((C1EYI) obj).LJIIL(null);
            }
            this.f.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.c.size(); i++) {
                C1CSO c1cso = this.c.get(i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("destroyItem ");
                sb.append(c1cso.LIZIZ);
                Trace.beginSection(StringBuilderCache.release(sb));
                this.f.destroyItem((ViewGroup) this, c1cso.LIZIZ, c1cso.LIZ);
                Trace.endSection();
            }
            this.f.finishUpdate((ViewGroup) this);
            this.c.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((C1EXW) getChildAt(i2).getLayoutParams()).LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, i2);
                    i2--;
                }
                i2++;
            }
            this.g = 0;
            this.h = null;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.f;
        this.f = pagerAdapter;
        this.b = 0;
        if (pagerAdapter != null) {
            if (this.n == null) {
                this.n = new DataSetObserver() { // from class: X.1EXo
                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() throws Resources.NotFoundException {
                        this.LIZ.LJIILLIIL();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onChanged() throws Resources.NotFoundException {
                        C1700920uFr.LIZ("PagerObserver onChanged");
                        this.LIZ.LJIILLIIL();
                    }
                };
            }
            PagerAdapter pagerAdapter4 = this.f;
            C2287171EXo c2287171EXo = this.n;
            try {
                Field field2 = S4;
                if (field2 != null) {
                    field2.set(pagerAdapter4, c2287171EXo);
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com.w.ver1", "inv1sepag1obs1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
            Object obj2 = this.f;
            if (obj2 instanceof C1EYI) {
                ((C1EYI) obj2).LJIIL(this.m4);
            }
            this.B = false;
            boolean z = this.H1;
            this.H1 = true;
            this.b = this.f.getCount();
            if (this.i >= 0) {
                this.f.restoreState(this.j, this.k);
                LJJIZ(this.i, false, true, 0);
                this.i = -1;
                this.j = null;
                this.k = null;
            } else if (!z) {
                LJJIIZI();
            } else {
                requestLayout();
            }
        }
        C1EYH c1eyh = this.p2;
        if (c1eyh != null && pagerAdapter3 != pagerAdapter) {
            c1eyh.LIZ();
        }
        CustomViewPagerInvoker.createICustomViewPagerInvokerbyMonsterPlugin(false).invoke(this);
        if (C1261570ipE.LIZIZ()) {
            LJIIIZ(new C1EWW(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0131 A[Catch: IllegalStateException -> 0x025f, IllegalArgumentException -> 0x028a, TryCatch #3 {IllegalArgumentException -> 0x028a, IllegalStateException -> 0x025f, blocks: (B:9:0x0024, B:11:0x0028, B:13:0x002e, B:16:0x0035, B:18:0x0039, B:20:0x003f, B:22:0x0043, B:23:0x0049, B:34:0x0065, B:35:0x0076, B:36:0x0088, B:38:0x008c, B:39:0x009f, B:107:0x022b, B:40:0x00a3, B:42:0x00a7, B:44:0x00b0, B:45:0x00b6, B:47:0x00d7, B:52:0x00e8, B:56:0x00f0, B:59:0x00fe, B:61:0x010a, B:62:0x010d, B:64:0x0115, B:66:0x011a, B:68:0x012a, B:65:0x0118, B:48:0x00db, B:50:0x00e3, B:51:0x00e6, B:69:0x012d, B:71:0x0131, B:73:0x0144, B:75:0x014c, B:76:0x0154, B:78:0x015a, B:79:0x0178, B:81:0x0182, B:83:0x018a, B:84:0x018c, B:85:0x0195, B:87:0x0199, B:89:0x01ba, B:91:0x01de, B:93:0x01e2, B:94:0x01e5, B:96:0x01e9, B:98:0x01f1, B:99:0x01f9, B:101:0x01ff, B:103:0x0220, B:104:0x0223, B:105:0x0227, B:108:0x022f, B:109:0x0258), top: B:131:0x0024 }] */
    @Override // X.AbstractC2139508Jq, X.AbstractC2139608Jr, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0104 A[PHI: r2 r8
      0x0104: PHI (r2v17 int) = (r2v16 int), (r2v19 int) binds: [B:62:0x00f9, B:55:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r8v18 int) = (r8v17 int), (r8v20 int) binds: [B:62:0x00f9, B:55:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0183 A[PHI: r8
      0x0183: PHI (r8v14 int) = (r8v13 int), (r8v12 int) binds: [B:88:0x0178, B:81:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJJIJ(int):void");
    }

    public final void LJJIL(int i, boolean z) {
        this.B = false;
        LJJIZ(i, z, false, 0);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        this.w4 = i2;
        this.x4 = i;
        C1700910uFq c1700910uFq = C1700910uFq.LIZ;
        AObjectS525S0100000_48 logger = this.y4;
        c1700910uFq.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        C1700910uFq.LIZIZ(3, logger);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        ArrayList<View> arrayList = this.T2;
        if (arrayList != null && i == arrayList.size() && i2 < i) {
            if (this.P2 == 2) {
                i2 = (i - 1) - i2;
            }
            return ((C1EXW) this.T2.get(i2).getLayoutParams()).LJFF;
        }
        return i2;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1CSO c1csoLJIJJLI;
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
            if (childAt.getVisibility() == 0 && (c1csoLJIJJLI = LJIJJLI(childAt)) != null && c1csoLJIJJLI.LIZIZ == this.g && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static boolean LJJIFFI(int i, C1EY0 c1ey0) {
        ?? IsEnabledFromBiz;
        boolean z = false;
        if (c1ey0 == null) {
            return false;
        }
        boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
        if (!zIsAppBackground) {
            IsEnabledFromBiz = c1ey0.isEnabledFromBiz(i);
        } else {
            IsEnabledFromBiz = 0;
        }
        if (zIsAppBackground) {
            ?? r1 = StringBuilderCache.get();
            r1.append("app background, updateOnPageChange2State = ");
            r1.append(IsEnabledFromBiz);
            r1.append(", listener = ");
            r1.append(c1ey0);
            ALog.d("vp2", StringBuilderCache.release(r1));
        } else {
            ?? r12 = StringBuilderCache.get();
            r12.append("updateOnPageChange2State = ");
            r12.append(IsEnabledFromBiz);
            r12.append(", listener = ");
            r12.append(c1ey0);
            ALog.d("vp2", StringBuilderCache.release(r12));
        }
        ViewPagerOnPageSelectedOpt.LIZ.getClass();
        if (ViewPagerOnPageSelectedOpt.LIZ() && IsEnabledFromBiz == 1) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOptOnPageChange2 = ");
        sb.append(z);
        sb.append(", listener = ");
        sb.append(c1ey0);
        ALog.d("vp2", StringBuilderCache.release(sb));
        return z;
    }

    public final C1CSO LJII(final int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addNewItem ");
        sb.append(i);
        Trace.beginSection(StringBuilderCache.release(sb));
        C1263390isA.LIZ("page_add_new_item");
        this.v4 = true;
        C1CSO c1cso = new C1CSO();
        c1cso.LIZIZ = i;
        final Object objInstantiateItem = this.f.instantiateItem((ViewGroup) this, i);
        c1cso.LIZ = objInstantiateItem;
        C1700910uFq c1700910uFq = C1700910uFq.LIZ;
        Function0 function0 = new Function0() { // from class: X.0lAg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj = objInstantiateItem;
                int i3 = i;
                int i4 = VerticalViewPager.K4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VerticalViewPager addNewItem:");
                sb2.append(obj);
                sb2.append(" in pos:");
                sb2.append(i3);
                return StringBuilderCache.release(sb2);
            }
        };
        c1700910uFq.getClass();
        C1700910uFq.LIZIZ(3, function0);
        float pageWidth = this.f.getPageWidth(i);
        c1cso.LIZLLL = pageWidth;
        if (pageWidth != 1.0f) {
            this.r4 = true;
        }
        if (i2 >= 0 && i2 < this.c.size()) {
            this.c.add(i2, c1cso);
        } else {
            this.c.add(c1cso);
        }
        this.v4 = false;
        C1263390isA.LIZIZ("page_add_new_item");
        Trace.endSection();
        return c1cso;
    }

    public final Rect LJIJJ(Rect rect, View view) {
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

    @Override // android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C1EXW c1exw;
        C1EXW c1exw2;
        boolean z;
        int i3;
        this.x.LIZIZ();
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.H = Math.min(measuredHeight / 10, this.G);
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
            if (childAt.getVisibility() != 8 && (c1exw2 = (C1EXW) childAt.getLayoutParams()) != null && c1exw2.LIZ) {
                int i6 = c1exw2.LIZIZ;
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
                int i10 = ((ViewGroup.LayoutParams) c1exw2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = measuredWidth;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = measuredWidth;
                }
                int i11 = ((ViewGroup.LayoutParams) c1exw2).height;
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
        this.u = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.v = true;
        LJJIIZI();
        this.v = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c1exw = (C1EXW) childAt2.getLayoutParams()) == null || !c1exw.LIZ)) {
                childAt2.measure(this.u, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * c1exw.LIZJ), 1073741824));
            }
        }
        this.x.LJIIJ();
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.1CXk] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.1EXa] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.1CLc, androidx.core.view.OnApplyWindowInsetsListener] */
    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        C1CSD c1cs8;
        super(context, attributeSet);
        this.c = new ArrayList<>();
        this.d = new C1CSO();
        this.e = new Rect();
        this.i = -1;
        this.j = null;
        this.k = null;
        this.s = -3.4028235E38f;
        this.f9223t = Float.MAX_VALUE;
        if (C08HD.LIZJ) {
            c1cs8 = new C1CSD() { // from class: X.1EYK
                @Override // X.C1CSD
                public final /* synthetic */ void LIZ() {
                }

                @Override // X.C1CSD
                public final /* synthetic */ void LIZIZ() {
                }

                @Override // X.C1CSD
                public final /* synthetic */ void LIZJ() {
                }

                @Override // X.C1CSD
                public final void LIZLLL() {
                }

                @Override // X.C1CSD
                public final boolean LJ(View view) {
                    return true;
                }

                @Override // X.C1CSD
                public final void LJFF(boolean z) {
                }

                @Override // X.C1CSD
                public final void LJI() {
                }

                @Override // X.C1CSD
                public final void LJII() {
                }

                @Override // X.C1CSD
                public final /* synthetic */ void LJIIJ() {
                }

                @Override // X.C1CSD
                public final /* synthetic */ boolean LJIIJJI(View view) {
                    return true;
                }

                @Override // X.C1CSD
                public final void LJIIL() {
                }

                @Override // X.C1CSD
                public final /* synthetic */ Object LJIILIIL() {
                    return null;
                }
            };
        } else if (C08HD.LIZ) {
            c1cs8 = new C1CSB(this, this, C08HD.LIZLLL);
        } else {
            c1cs8 = new C1CS8(this, this);
        }
        this.x = c1cs8;
        this.y = true;
        this.z = true;
        this.A = false;
        this.C = 1;
        this.D = 2.0f;
        this.f9220J = 1.0f;
        this.K = 1.0f;
        this.L = -1.0d;
        this.M = 1.0d;
        this.N = false;
        this.f9221O = -1L;
        this.P = 0.4f;
        this.Q = 0.4f;
        this.R = 400;
        this.S = 25;
        this.T = 30000;
        this.U = false;
        this.P0 = -1;
        this.H1 = true;
        this.L1 = false;
        this.V1 = 0;
        this.b2 = new ArrayList();
        this.g2 = new ArrayList();
        this.u2 = new ArrayList();
        this.y2 = 1.0f;
        this.C2 = "DEFAULT_EVENT";
        this.G2 = false;
        this.H2 = false;
        this.V2 = null;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1EXY
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            this.r.LJJIIZI();
                        }
                    } else {
                        this.r.k4.run();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "VerticalViewPager_<init>_mHandler");
        this.o3 = (C1EXY) transmitHandler;
        this.G3 = false;
        this.H3 = false;
        this.P3 = false;
        this.V3 = false;
        this.b4 = false;
        this.k4 = new C1EXV(this);
        this.l4 = false;
        this.m4 = new InterfaceC1232190i3q() { // from class: X.1CXk
            @Override // X.InterfaceC1232190i3q
            public final void LIZ() {
                VerticalViewPager verticalViewPager = this.LIZ;
                int i = VerticalViewPager.K4;
                verticalViewPager.getClass();
                if (((Boolean) ViewPagerDataSetChangeOpt.LIZ.getValue()).booleanValue()) {
                    verticalViewPager.l4 = true;
                }
            }
        };
        this.n4 = new Runnable() { // from class: X.1EXa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (QmiHandler.hasMessages2(this.a.o3, 1)) {
                    QmiHandler.removeMessages2(this.a.o3, 1);
                    this.a.k4.run();
                }
            }
        };
        this.o4 = 0;
        this.q4 = new C2287051EXc();
        this.r4 = false;
        ?? r11 = new OnApplyWindowInsetsListener() { // from class: X.1CLc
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
                    WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.b, i), windowInsetsCompatOnApplyWindowInsets);
                    rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                    rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                    rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                }
                return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
            }
        };
        this.s4 = r11;
        this.t4 = false;
        this.v4 = false;
        this.w4 = -1;
        this.x4 = -1;
        this.y4 = new AObjectS525S0100000_48(this, 14);
        this.z4 = false;
        this.A4 = new ArrayList();
        this.B4 = false;
        this.C4 = new ConcurrentHashSet();
        this.E4 = false;
        this.F4 = 0.4f;
        this.G4 = 0.4f;
        this.H4 = 25;
        this.I4 = 400;
        this.J4 = 16;
        this.a = true;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        int iIntValue = ((Number) SlideSettleInterpolator.LIZ.getValue()).intValue();
        Interpolator interpolator = P4;
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                if (iIntValue == 9) {
                    interpolator = Q4;
                }
            } else {
                interpolator = O4;
            }
        } else {
            interpolator = N4;
        }
        this.l = new C1678710tg2(context2, interpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.I = (int) (ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration) * SlideExpOpt.LIZ().LJ());
        double d = K4 * f;
        this.b1 = (int) (SlideExpOpt.LIZ().LIZIZ() * d);
        this.g1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.y1 = new EdgeEffectCompat(context2);
        this.C1 = new EdgeEffectCompat(context2);
        double d2 = 25.0f * f;
        this.p1 = (int) (SlideExpOpt.LIZ().LIZ() * d2);
        this.u1 = (int) (2.0f * f);
        this.G = (int) (f * 16.0f);
        this.R = this.b1;
        this.S = this.I;
        this.P = 1.0f - SlideExpOpt.LIZ().LIZJ();
        this.Q = SlideExpOpt.LIZ().LIZLLL();
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.1CWM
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
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r3.a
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
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r3.a
                    androidx.viewpager.widget.PagerAdapter r0 = r0.f
                    if (r0 == 0) goto L43
                    int r0 = r0.getCount()
                    r2.setItemCount(r0)
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r3.a
                    int r0 = r0.g
                    r2.setFromIndex(r0)
                    com.ss.android.ugc.aweme.common.widget.VerticalViewPager r0 = r3.a
                    int r0 = r0.g
                    r2.setToIndex(r0)
                L43:
                    return
                L44:
                    r0 = 0
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CWM.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
        if (this.U) {
            ViewCompat.setOnApplyWindowInsetsListener(this, null);
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(this, r11);
        }
        Lazy lazy = FeedAdSlideExpOpt.LIZIZ;
        this.F4 = 1.0f - ((C2287141EXl) lazy.getValue()).LIZJ();
        this.G4 = ((C2287141EXl) lazy.getValue()).LIZLLL();
        this.H4 = (int) (d2 * ((C2287141EXl) lazy.getValue()).LIZ());
        this.I4 = (int) (d * ((C2287141EXl) lazy.getValue()).LIZIZ());
        this.J4 = (int) (ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration) * ((C2287141EXl) lazy.getValue()).LJ());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1CSO c1csoLJIJJLI;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c1csoLJIJJLI = LJIJJLI(childAt)) != null && c1csoLJIJJLI.LIZIZ == this.g) {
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

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1EXW c1exw = (C1EXW) layoutParams;
        boolean z = c1exw.LIZ | (view instanceof InterfaceC19919012pt);
        c1exw.LIZ = z;
        if (this.v) {
            if (!z) {
                c1exw.LIZLLL = true;
                addViewInLayout(view, i, layoutParams);
            } else {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
        } else {
            super.addView(view, i, layoutParams);
        }
        if (!this.v4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(" child = ");
            sb.append(view.hashCode());
            String strRelease = StringBuilderCache.release(sb);
            Throwable th = new Throwable();
            Lazy lazy = VVPLog.LIZ;
            InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) VVPLog.LIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VVP_");
            sb2.append("addView() unexpected ");
            interfaceC1240890iHs.e(StringBuilderCache.release(sb2), strRelease, th);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!C08HD.LIZ) {
            return super.drawChild(canvas, view, j);
        }
        if (C08HD.LIZJ) {
            if (this.y) {
                if (this.A && (view.getLayoutParams() instanceof C1EXW)) {
                    int i = ((C1EXW) view.getLayoutParams()).LJ;
                    int i2 = this.g;
                    if (i == i2) {
                        return super.drawChild(canvas, view, j);
                    }
                    if (i <= i2) {
                        return false;
                    }
                    if (this.z && !C08HD.LIZIZ) {
                        return false;
                    }
                    return super.drawChild(canvas, view, j);
                }
                return super.drawChild(canvas, view, j);
            }
            return super.drawChild(canvas, view, j);
        }
        if (this.x.LJIIJJI(view)) {
            return super.drawChild(canvas, view, j);
        }
        if (!C08HD.LIZIZ || !(view.getLayoutParams() instanceof C1EXW) || ((C1EXW) view.getLayoutParams()).LJ <= this.g) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4 A[LOOP:1: B:48:0x00ce->B:50:0x00d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112 A[LOOP:2: B:59:0x010c->B:61:0x0112, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(int r11, float r12, int r13) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJJII(int, float, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.o;
            LJJIJIIJI(i2, i4, i5, i5);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ConcurrentHashSet concurrentHashSet = this.C4;
        if (concurrentHashSet != null && !concurrentHashSet.isEmpty()) {
            Iterator it = this.C4.iterator();
            while (it.hasNext()) {
                ((InterfaceC1671040tTf) it.next()).LIZ(i, i2, i4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[PHI: r3 r7 r10
      0x0072: PHI (r3v3 int) = (r3v2 int), (r3v5 int) binds: [B:26:0x0067, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r7v4 float) = (r7v3 float), (r7v1 float) binds: [B:26:0x0067, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r10v3 int) = (r10v1 int), (r10v5 int) binds: [B:26:0x0067, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJ(int r10, X.C1CSO r11, int r12, int r13) {
        /*
            r9 = this;
            int r3 = r10 + (-1)
            r8 = 0
            if (r3 < 0) goto L9d
            java.util.ArrayList<X.1CSO> r0 = r9.c
            java.lang.Object r4 = r0.get(r3)
            X.1CSO r4 = (X.C1CSO) r4
        Ld:
            r7 = 0
            if (r12 > 0) goto L8e
            r2 = 0
        L11:
            int r6 = r9.g
            r5 = 1
            int r6 = r6 - r5
        L15:
            if (r6 < 0) goto La0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 < 0) goto L5c
            if (r6 >= r13) goto L5c
            if (r4 == 0) goto La0
            int r0 = r4.LIZIZ
            if (r6 != r0) goto L59
            boolean r0 = r4.LIZJ
            if (r0 != 0) goto L59
            java.util.ArrayList<X.1CSO> r0 = r9.c
            r0.remove(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "destroyItem "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.os.Trace.beginSection(r0)
            androidx.viewpager.widget.PagerAdapter r1 = r9.f
            java.lang.Object r0 = r4.LIZ
            r1.destroyItem(r9, r6, r0)
            android.os.Trace.endSection()
            r9.b4 = r5
            int r3 = r3 + (-1)
            int r10 = r10 + (-1)
            if (r3 < 0) goto L72
            java.util.ArrayList<X.1CSO> r0 = r9.c
            java.lang.Object r4 = r0.get(r3)
            X.1CSO r4 = (X.C1CSO) r4
        L59:
            int r6 = r6 + (-1)
            goto L15
        L5c:
            if (r4 == 0) goto L74
            int r0 = r4.LIZIZ
            if (r6 != r0) goto L74
            float r0 = r4.LIZLLL
            float r7 = r7 + r0
            int r3 = r3 + (-1)
            if (r3 < 0) goto L72
            java.util.ArrayList<X.1CSO> r0 = r9.c
            java.lang.Object r4 = r0.get(r3)
            X.1CSO r4 = (X.C1CSO) r4
            goto L59
        L72:
            r4 = r8
            goto L59
        L74:
            int r0 = r3 + 1
            X.1CSO r0 = r9.LJII(r6, r0)
            float r0 = r0.LIZLLL
            float r7 = r7 + r0
            int r10 = r10 + 1
            if (r3 < 0) goto L8c
            java.util.ArrayList<X.1CSO> r0 = r9.c
            java.lang.Object r4 = r0.get(r3)
            X.1CSO r4 = (X.C1CSO) r4
        L89:
            r9.b4 = r5
            goto L59
        L8c:
            r4 = r8
            goto L89
        L8e:
            float r2 = r9.D
            float r0 = r11.LIZLLL
            float r2 = r2 - r0
            int r0 = r9.getPaddingLeft()
            float r1 = (float) r0
            float r0 = (float) r12
            float r1 = r1 / r0
            float r2 = r2 + r1
            goto L11
        L9d:
            r4 = r8
            goto Ld
        La0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJIJ(int, X.1CSO, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJI(int r9, float r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJIJI(int, float, int, int):int");
    }

    public void LJJIJIIJI(int i, int i2, int i3, int i4) {
        float fMin;
        C1CSO c1csoLJJI;
        C1CSO c1csoLJJI2;
        boolean z = false;
        if (i2 > 0 && !this.c.isEmpty()) {
            if (!this.l.isFinished()) {
                int clientHeight = getClientHeight();
                if (SettingsManager.getInstance().getDoubleValue("recommend_fix_splash_bug", 1.5d) > 0.0d) {
                    z = true;
                }
                if (z) {
                    int finalY = this.l.getFinalY() / i2;
                    int i5 = finalY * clientHeight;
                    if (SettingsManager.getInstance().getBooleanValue("fix_viewpager_bug_by_item_info_offset", true) && (c1csoLJJI2 = LJJI(this.g)) != null) {
                        int i6 = (int) (c1csoLJJI2.LJ * clientHeight);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("use itemInfo to calculate final y after = ");
                        sb.append(i6);
                        sb.append(" before= ");
                        sb.append(i5);
                        CrashlyticsWrapper.log(4, "VerticalViewPager_YCH", StringBuilderCache.release(sb));
                        i5 = i6;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getCurItem = ");
                    sb2.append(getCurrentItem());
                    sb2.append("current scroll y = ");
                    sb2.append(getScrollY());
                    sb2.append("current fake scroll y = ");
                    sb2.append(getFakeScrollY());
                    sb2.append("finalY = ");
                    sb2.append(getClientHeight() * getCurrentItem());
                    sb2.append("trueCount = ");
                    sb2.append(finalY);
                    sb2.append("newY = ");
                    sb2.append(i5);
                    CrashlyticsWrapper.log(4, "VerticalViewPager_YCH", StringBuilderCache.release(sb2));
                    this.l.setFinalY(i5);
                    return;
                }
                CrashlyticsWrapper.log(4, "VerticalViewPager", "use origin logic");
                this.l.setFinalY(getCurrentItem() * clientHeight);
                return;
            }
            int fakeScrollY = (int) ((getFakeScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3));
            if (this.o4 == 0 && (c1csoLJJI = LJJI(this.g)) != null) {
                fakeScrollY = (int) (c1csoLJJI.LJ * getClientHeight());
            }
            scrollTo(getScrollX(), fakeScrollY);
            return;
        }
        C1CSO c1csoLJJI3 = LJJI(this.g);
        if (c1csoLJJI3 != null) {
            fMin = Math.min(c1csoLJJI3.LJ, this.f9223t);
        } else {
            fMin = 0.0f;
        }
        int paddingTop = (int) (fMin * ((i - getPaddingTop()) - getPaddingBottom()));
        if (paddingTop == getFakeScrollY()) {
            return;
        }
        LJIILL(false);
        scrollTo(getScrollX(), paddingTop);
    }

    public final void LJJIZ(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        List<C1EY0> list;
        int count = i;
        C1CSD c1csd = this.x;
        if (!z && this.o4 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        c1csd.LJFF(z3);
        PagerAdapter pagerAdapter = this.f;
        if (pagerAdapter != null && pagerAdapter.getCount() == 0 && this.h != null) {
            this.h = null;
            List<InterfaceC2287261EXx> list2 = this.b2;
            if (list2 != null && !((ArrayList) list2).isEmpty()) {
                this.G2 = true;
                if (FeedTryPlayTimingOpt.LIZ()) {
                    Iterator it = ((ArrayList) this.b2).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2287261EXx) it.next()).RR();
                    }
                }
                Iterator it2 = ((ArrayList) this.b2).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC2287261EXx) it2.next()).onCurrentPageDataChanged();
                }
                this.G2 = false;
            }
        }
        PagerAdapter pagerAdapter2 = this.f;
        if (pagerAdapter2 != null && pagerAdapter2.getCount() > 0) {
            if (!z2 && !this.l4) {
                z4 = false;
            } else {
                z4 = true;
            }
            this.l4 = false;
            if (!z4 && this.g == count && this.c.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (count < 0) {
                count = 0;
            } else if (count >= this.f.getCount()) {
                count = this.f.getCount() - 1;
            }
            int i3 = this.C;
            int i4 = this.g;
            if (count > i4 + i3 || count < i4 - i3) {
                for (int i5 = 0; i5 < this.c.size(); i5++) {
                    if (!((Boolean) ViewPagerWorkFlowOpt.LIZ.getValue()).booleanValue()) {
                        this.c.get(i5).LIZJ = true;
                    } else if (this.c.get(i5).LIZIZ == this.g) {
                        this.c.get(i5).LIZJ = true;
                    } else if (z) {
                        this.c.get(i5).LIZJ = true;
                    }
                }
            }
            if (this.g != count && (!this.t4 || !this.H1 || !this.c.isEmpty())) {
                z5 = true;
            } else {
                z5 = false;
            }
            PagerAdapter pagerAdapter3 = this.f;
            if (pagerAdapter3 instanceof AbstractC1674020tYT) {
                Object objLJJ = ((AbstractC1674020tYT) pagerAdapter3).LJJ(count);
                z6 = !((AbstractC1674020tYT) this.f).LJJI(count, objLJJ, this.g, this.h);
                this.h = objLJJ;
            } else {
                z6 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mCurItem=");
            sb.append(this.g);
            sb.append(" item=");
            sb.append(count);
            sb.append(" dispatchSelected=");
            sb.append(z5);
            VVPLog.LIZIZ("setCurrentItemInternal()", StringBuilderCache.release(sb));
            if (this.H1) {
                this.g = count;
                PagerAdapter pagerAdapter4 = this.f;
                if ((pagerAdapter4 instanceof AbstractC1674020tYT) && pagerAdapter4.getCount() > count) {
                    this.h = ((AbstractC1674020tYT) this.f).LJJ(count);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mFirstLayout item:");
                sb2.append(count);
                VVPLog.LIZIZ("onPageSelected()", StringBuilderCache.release(sb2));
                List<InterfaceC2287261EXx> list3 = this.b2;
                if (list3 != null && !((ArrayList) list3).isEmpty()) {
                    this.G2 = true;
                    Iterator it3 = ((ArrayList) this.b2).iterator();
                    while (it3.hasNext()) {
                        InterfaceC2287261EXx interfaceC2287261EXx = (InterfaceC2287261EXx) it3.next();
                        if (z5) {
                            interfaceC2287261EXx.onPageSelected(count);
                        }
                    }
                    this.G2 = false;
                }
                if (z5 && (list = this.g2) != null && !((ArrayList) list).isEmpty()) {
                    this.H2 = true;
                    Iterator it4 = ((ArrayList) this.g2).iterator();
                    while (it4.hasNext()) {
                        C1EY0 c1ey0 = (C1EY0) it4.next();
                        if (LJJIFFI(this.g, c1ey0)) {
                            c1ey0.LJLILLLLZI(count);
                        }
                        c1ey0.onPageSelected(count);
                    }
                    this.H2 = false;
                }
                requestLayout();
                return;
            }
            this.P3 = z;
            LJJIJ(count);
            PlayMessageScheduler.LIZ.getClass();
            PlayMessageScheduler.Companion.LIZ().LJ(new RunnableC1268940j17(this, count, z, i2, z5, z6));
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public void LJJJJ(int i, int i2, int i3, int i4, int i5) {
        this.l.startScroll(i, i2, i3, i4, i5);
    }

    public final void LJJJI(float f, float f2, int i, int i2, int i3) {
        this.P = f;
        this.Q = f2;
        float f3 = getContext().getResources().getDisplayMetrics().density;
        this.R = (int) (i * f3);
        this.S = (int) (f3 * i2);
        this.T = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0088 A[PHI: r3 r4
      0x0088: PHI (r3v4 float) = (r3v3 float), (r3v1 float) binds: [B:27:0x007d, B:20:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r4v4 int) = (r4v3 int), (r4v1 int) binds: [B:27:0x007d, B:20:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r10, X.C1CSO r11, int r12, int r13, int r14) {
        /*
            r9 = this;
            float r3 = r11.LIZLLL
            r2 = 1
            int r4 = r10 + 1
            r0 = 1073741824(0x40000000, float:2.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lb7
            java.util.ArrayList<X.1CSO> r0 = r9.c
            int r0 = r0.size()
            r8 = 0
            if (r4 >= r0) goto Lb4
            java.util.ArrayList<X.1CSO> r0 = r9.c
            java.lang.Object r7 = r0.get(r4)
            X.1CSO r7 = (X.C1CSO) r7
        L1c:
            if (r12 > 0) goto La8
            r0 = 0
        L1f:
            int r1 = r9.g
            int r5 = r1 + 1
        L23:
            if (r5 >= r14) goto Lb7
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L6c
            if (r5 <= r13) goto L6c
            if (r7 == 0) goto Lb7
            int r1 = r7.LIZIZ
            if (r5 != r1) goto L69
            boolean r1 = r7.LIZJ
            if (r1 != 0) goto L69
            java.util.ArrayList<X.1CSO> r1 = r9.c
            r1.remove(r4)
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "destroyItem "
            r6.append(r1)
            r6.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            android.os.Trace.beginSection(r1)
            androidx.viewpager.widget.PagerAdapter r6 = r9.f
            java.lang.Object r1 = r7.LIZ
            r6.destroyItem(r9, r5, r1)
            android.os.Trace.endSection()
            r9.b4 = r2
            java.util.ArrayList<X.1CSO> r1 = r9.c
            int r1 = r1.size()
            if (r4 >= r1) goto L88
            java.util.ArrayList<X.1CSO> r1 = r9.c
            java.lang.Object r7 = r1.get(r4)
            X.1CSO r7 = (X.C1CSO) r7
        L69:
            int r5 = r5 + 1
            goto L23
        L6c:
            if (r7 == 0) goto L8a
            int r1 = r7.LIZIZ
            if (r5 != r1) goto L8a
            float r1 = r7.LIZLLL
            float r3 = r3 + r1
            int r4 = r4 + 1
            java.util.ArrayList<X.1CSO> r1 = r9.c
            int r1 = r1.size()
            if (r4 >= r1) goto L88
            java.util.ArrayList<X.1CSO> r1 = r9.c
            java.lang.Object r7 = r1.get(r4)
            X.1CSO r7 = (X.C1CSO) r7
            goto L69
        L88:
            r7 = r8
            goto L69
        L8a:
            X.1CSO r1 = r9.LJII(r5, r4)
            int r4 = r4 + 1
            float r1 = r1.LIZLLL
            float r3 = r3 + r1
            java.util.ArrayList<X.1CSO> r1 = r9.c
            int r1 = r1.size()
            if (r4 >= r1) goto La6
            java.util.ArrayList<X.1CSO> r1 = r9.c
            java.lang.Object r7 = r1.get(r4)
            X.1CSO r7 = (X.C1CSO) r7
        La3:
            r9.b4 = r2
            goto L69
        La6:
            r7 = r8
            goto La3
        La8:
            int r0 = r9.getPaddingRight()
            float r1 = (float) r0
            float r0 = (float) r12
            float r1 = r1 / r0
            float r0 = r9.D
            float r0 = r0 + r1
            goto L1f
        Lb4:
            r7 = r8
            goto L1c
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJIIZILJ(int, X.1CSO, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILIIL(View v, boolean z, int i, int i2, int i3) {
        int scrollY;
        int i4;
        int i5;
        if ((v instanceof InterfaceC292040BPz) && ((InterfaceC292040BPz) v).LJIIIIZZ()) {
            return false;
        }
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            int scrollX = v.getScrollX();
            if (v instanceof InterfaceC821940W6b) {
                scrollY = ((InterfaceC821940W6b) v).getFakeScrollY();
            } else {
                scrollY = v.getScrollY();
            }
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                FeedCheckChildViewVisibilityEnable.LIZ.getClass();
                if ((!((Boolean) FeedCheckChildViewVisibilityEnable.LIZIZ.getValue()).booleanValue() || childAt.getVisibility() == 0) && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && (i5 = i2 + scrollX) >= childAt.getLeft() && i5 < childAt.getRight() && LJIILIIL(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    C1679680thb c1679680thb = C1679680thb.LIZ;
                    String str = this.C2;
                    Context context = getContext();
                    c1679680thb.getClass();
                    C1679680thb.LIZJ(v, str, true, this, context);
                    return true;
                }
            }
        }
        if (!z || !ViewCompat.canScrollVertically(v, -i)) {
            return false;
        }
        C1679680thb c1679680thb2 = C1679680thb.LIZ;
        String eventType = this.C2;
        c1679680thb2.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.ver3", "isvinwhili", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (v instanceof InterfaceC772920UDn) {
            return false;
        }
        FeedCanScrollAB.LIZ.getClass();
        if (((Boolean) FeedCanScrollAB.LIZIZ.getValue()).booleanValue() && ((((Boolean) FeedCanScrollAllFeedAB.LIZ.getValue()).booleanValue() || Intrinsics.areEqual("homepage_hot", eventType)) && !C1679680thb.LIZLLL(v))) {
            String strLIZ = C1679680thb.LIZ(v);
            FeedCanScrollBlocklistSettings.LIZ.getClass();
            String[] strArr = (String[]) FeedCanScrollBlocklistSettings.LIZJ.getValue();
            if (strArr != null && ArraysKt___ArraysKt.contains(strArr, strLIZ)) {
                return false;
            }
            Object tag = v.getTag(com.ss.android.ugc.aweme.R.id.el_);
            if (Intrinsics.areEqual("can_not_scroll", tag)) {
                return false;
            }
            if (!Intrinsics.areEqual("nested_scroll", tag)) {
                return false;
            }
        }
        C1679680thb c1679680thb3 = C1679680thb.LIZ;
        String str2 = this.C2;
        c1679680thb3.getClass();
        C1679680thb.LIZJ(v, str2, !C1679680thb.LIZLLL(v), this, getContext());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r16, int r17, int r18, int r19, int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0223  */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.1CSQ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(final int r27, final int r28, final boolean r29, final boolean r30, final boolean r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.VerticalViewPager.LJJIJLIJ(int, int, boolean, boolean, boolean):void");
    }
}
