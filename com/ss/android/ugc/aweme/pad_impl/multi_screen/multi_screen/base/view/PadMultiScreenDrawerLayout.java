package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view;

import X.C0XNL;
import X.C0XZ2;
import X.C109X;
import X.C1IK1;
import X.C20317114Va;
import X.C21649319hI;
import X.C2249351CuA;
import X.C2265891Dfk;
import X.C2265941Dfp;
import X.C2266011Dfw;
import X.C2385581IKb;
import X.InterfaceC2266021Dfx;
import X.InterfaceC2266241DgJ;
import X.InterfaceC2385491IJs;
import X.InterfaceC2385641IKh;
import X.InterpolatorC2369301Hi9;
import X.RunnableC2385521IJv;
import Y.ACListenerS54S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.DrawerViewMakeGoneExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class PadMultiScreenDrawerLayout extends FrameLayout implements InterfaceC2385641IKh, InterfaceC2266021Dfx {
    public int A;
    public C2265891Dfk B;
    public C20317114Va C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public boolean G;
    public boolean H;
    public InterfaceC2266241DgJ I;

    /* renamed from: J, reason: collision with root package name */
    public final C2385581IKb f11511J;
    public boolean K;
    public boolean L;
    public boolean M;
    public Boolean a;
    public int b;
    public final float c;
    public boolean d;
    public InterfaceC2385491IJs e;
    public float f;
    public final float g;
    public final float h;
    public VelocityTracker i;
    public final OverScroller j;
    public int k;
    public final RunnableC2385521IJv l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11512m;
    public boolean n;
    public boolean o;
    public float p;
    public float q;
    public int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public float f11513t;
    public MutableLiveData<Integer> u;
    public MutableLiveData<Integer> v;
    public MutableLiveData<Integer> w;
    public MutableLiveData<Integer> x;
    public MutableLiveData<Boolean> y;
    public final MutableLiveData<C0XZ2> z;

    public static /* synthetic */ void getOpenState$annotations() {
    }

    @Override // X.InterfaceC2385641IKh
    public final void LJII() {
    }

    @Override // X.InterfaceC2385641IKh
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC2266021Dfx
    public View getRealView() {
        return this;
    }

    public void setTouchDraggingToFull(boolean z) {
    }

    @Override // X.InterfaceC2266021Dfx
    public final boolean LLLLJ() {
        return this.M;
    }

    @Override // X.InterfaceC2266021Dfx
    public final boolean LLLLLL() {
        return this.G;
    }

    @Override // X.InterfaceC2266021Dfx
    public boolean getCloseByInner() {
        return this.H;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getContentWidthLiveData() {
        return this.u;
    }

    public C20317114Va getDataVM() {
        return this.C;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getDrawerHeightLiveData() {
        return this.w;
    }

    @Override // X.InterfaceC2385641IKh
    public boolean getDrawerIsFullOpened() {
        return this.M;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getDrawerOrientationLiveData() {
        return this.x;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getDrawerWidthLiveData() {
        return this.v;
    }

    public C2265891Dfk getMobVM() {
        return this.B;
    }

    @Override // X.InterfaceC2385641IKh
    public InterfaceC2385491IJs getMultiScreenListener() {
        return this.e;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<C0XZ2> getMultiScreenSizeLiveData() {
        return this.z;
    }

    @Override // X.InterfaceC2266021Dfx
    public float getOnScreenOffset() {
        return this.f11513t;
    }

    @Override // X.InterfaceC2266021Dfx
    public int getOpenState() {
        return this.A;
    }

    public boolean getSupportHorizontalHalfToFull() {
        return this.K;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Boolean> getVideoCancelScalingLiveData() {
        return this.y;
    }

    @Override // X.InterfaceC2266021Dfx
    public int getViewDragState() {
        return this.r;
    }

    @Override // X.InterfaceC2385641IKh
    public final void LJI() {
        setTouchDraggingToFull(true);
    }

    @Override // X.InterfaceC2385641IKh
    public float getCurrentOffset() {
        return getOnScreenOffset();
    }

    @Override // X.InterfaceC2385641IKh
    public int getDrawerLayoutOpenStatus() {
        return getOpenState();
    }

    @Override // X.InterfaceC2385641IKh
    public int getDrawerLayoutWidth() {
        return getWidth();
    }

    @Override // X.InterfaceC2385641IKh
    public boolean getDrawerSupportHorizontalHalfToFull() {
        return getSupportHorizontalHalfToFull();
    }

    @Override // X.InterfaceC2385641IKh
    public int getDrawerViewDragState() {
        return getViewDragState();
    }

    @Override // X.InterfaceC2385641IKh
    public int getVideoAreaBottom() {
        return getHeight();
    }

    @Override // X.InterfaceC2385641IKh
    public Context getViewContext() {
        return getContext();
    }

    private final View getMaskView() {
        return (View) this.D.getValue();
    }

    private final View getSplitStatusBarMask() {
        return (View) this.F.getValue();
    }

    @Override // X.InterfaceC2385641IKh
    public final boolean LIZLLL() {
        if (!this.G && getOpenState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLJIL() {
        View splitStatusBarMask = getSplitStatusBarMask();
        if (splitStatusBarMask != null) {
            ViewExtensionsKt.LJIIIIZZ(splitStatusBarMask);
        }
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLJLJLL() {
        View splitStatusBarMask = getSplitStatusBarMask();
        if (splitStatusBarMask != null) {
            ViewExtensionsKt.makeGone(splitStatusBarMask);
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final void cancel() {
        this.b = -1;
        VelocityTracker velocityTracker = this.i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.i = null;
    }

    @Override // X.InterfaceC2385641IKh
    public Aweme getCurrentAweme() {
        C20317114Va dataVM = getDataVM();
        if (dataVM != null) {
            return dataVM.a;
        }
        return null;
    }

    @Override // X.InterfaceC2266021Dfx
    public View getDrawerView() {
        return (View) this.E.getValue();
    }

    @Override // X.InterfaceC2385641IKh
    public int getDrawerViewLeft() {
        View drawerView = getDrawerView();
        if (drawerView != null) {
            return drawerView.getLeft();
        }
        return 0;
    }

    @Override // X.InterfaceC2385641IKh
    public int getVideoAreaRight() {
        return getWidth() - getDrawerView().getWidth();
    }

    @Override // X.InterfaceC2385641IKh
    public int getVideoAreaTop() {
        return getDrawerView().getTop();
    }

    @Override // X.InterfaceC2266021Dfx
    public ViewParent getViewParent() {
        ViewParent parent = getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        return parent;
    }

    public final void LJIILLIIL() {
        boolean z;
        if (!this.G) {
            setFullOpened(LIZLLL());
            return;
        }
        if (getDrawerView().getWidth() > 0 && getDrawerView().getWidth() == getWidth() && getDrawerView().getLeft() == 0) {
            z = true;
        } else {
            z = false;
        }
        setFullOpened(z);
    }

    public final void LJIIZILJ() {
        if (getOpenState() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMaskView(), null);
            getMaskView().setClickable(false);
        } else {
            if (getOpenState() != 1) {
                return;
            }
            if (this.G) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMaskView(), null);
                getMaskView().setClickable(false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMaskView(), new ACListenerS54S0100000_17(this, 36));
            }
        }
    }

    @Override // X.InterfaceC2266021Dfx
    public final boolean LJJLIIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try open drawer from enterFullScreen the onScreenOffset is ");
        sb.append(getOnScreenOffset());
        sb.append(" the isHorizontal is ");
        sb.append(this.G);
        C109X.LIZLLL("NewDrawerLayout", StringBuilderCache.release(sb));
        if (getOnScreenOffset() != 1.0f || !this.G) {
            return false;
        }
        setOpenState(2);
        this.L = true;
        LJIILJJIL(true);
        return true;
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLLJ() {
        if (getOpenState() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try open drawer failed because openState:");
            sb.append(getOpenState());
            sb.append(" != FLAG_IS_CLOSED");
            C109X.LIZLLL("NewDrawerLayout", StringBuilderCache.release(sb));
            return;
        }
        if (!this.d && getDrawerView().getTop() == 0) {
            C109X.LIZLLL("NewDrawerLayout", "try open drawer from normal");
            LJIILJJIL(true);
        } else {
            forceLayout();
            requestLayout();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1IJu
                public final /* synthetic */ boolean b = true;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C109X.LIZLLL("NewDrawerLayout", "try open drawer from onGlobalLayout");
                    this.a.LJIILJJIL(this.b);
                    if (this.a.getViewTreeObserver().isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (getViewDragState() == 2) {
            boolean zComputeScrollOffset = this.j.computeScrollOffset();
            int currX = this.j.getCurrX();
            LLLLJI(currX - getDrawerView().getLeft(), true);
            int finalX = this.j.getFinalX();
            if (zComputeScrollOffset) {
                if (currX == finalX) {
                    this.j.abortAnimation();
                    this.f11512m = false;
                    TimonTransmit.android_view_View_post(this, this.l);
                }
            } else {
                this.f11512m = false;
                TimonTransmit.android_view_View_post(this, this.l);
            }
        }
        if (getViewDragState() == 2) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void setCloseByInner(boolean z) {
        this.H = z;
    }

    @Override // X.InterfaceC2266021Dfx
    public void setDataVM(C20317114Va c20317114Va) {
        this.C = c20317114Va;
    }

    public void setFullOpened(boolean z) {
        this.M = z;
    }

    @Override // X.InterfaceC2266021Dfx
    public void setMobVM(C2265891Dfk c2265891Dfk) {
        this.B = c2265891Dfk;
    }

    @Override // X.InterfaceC2266021Dfx
    public void setSupportHorizontalHalfToFull(boolean z) {
        this.K = z;
    }

    @Override // X.InterfaceC2385641IKh
    public final void LIZIZ(int i) {
        InterfaceC2385491IJs interfaceC2385491IJs = this.e;
        if (interfaceC2385491IJs != null) {
            interfaceC2385491IJs.LIZIZ(i);
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final void LJIIJ(boolean z) {
        LLLLLILLIL(1, false, z);
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLIL(C2266011Dfw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLLIL(InterfaceC2266241DgJ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.I = callback;
    }

    public void setContentWidthLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.u = mutableLiveData;
    }

    public void setDrawerHeightLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.w = mutableLiveData;
    }

    public void setDrawerOrientationLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.x = mutableLiveData;
    }

    public void setDrawerWidthLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.v = mutableLiveData;
    }

    public void setVideoCancelScalingLiveData(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.y = mutableLiveData;
    }

    private final void setMIsHorizontal(boolean z) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.l = z;
        }
        this.G = z;
    }

    private void setOnScreenOffset(float f) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.p = getOnScreenOffset();
        }
        this.f11513t = f;
    }

    private void setOpenState(int i) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.n = i;
        }
        this.A = i;
    }

    private void setViewDragState(int i) {
        if (!this.f11512m) {
            C2265891Dfk mobVM = getMobVM();
            if (mobVM != null) {
                mobVM.o = i;
            }
            this.r = i;
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final void LIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC2385491IJs interfaceC2385491IJs = this.e;
        if (interfaceC2385491IJs != null) {
            interfaceC2385491IJs.dispatchTouchEvent(ev);
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final boolean LJIIJJI(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return this.f11511J.LIZIZ(ev);
    }

    private final void setDrawerViewOffset(float f) {
        if (f == getOnScreenOffset()) {
            return;
        }
        setOnScreenOffset(f);
        InterfaceC2385491IJs interfaceC2385491IJs = this.e;
        if (interfaceC2385491IJs != null) {
            View drawerView = getDrawerView();
            Intrinsics.checkNotNullExpressionValue(drawerView, "<get-drawerView>(...)");
            interfaceC2385491IJs.onDrawerSlide(drawerView, f);
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final void LJFF(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.b = ev.getPointerId(0);
        this.f = ev.getX();
        ev.getY();
    }

    public final void LJIILL(boolean z) {
        float f;
        this.j.abortAnimation();
        TimonTransmit.android_view_View_removeCallbacks(this, this.l);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float width = getDrawerView().getWidth();
        LLLLJI(((int) (getOnScreenOffset() * width)) - ((int) (width * f)), true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Boolean boolValueOf = Boolean.valueOf(this.f11511J.LIZJ(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.PadMultiScreenDrawerLayout", "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_PadMultiScreenDrawerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILJJIL(boolean z) {
        int width;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("into openDrawerInternal the animate is ");
        sb.append(z);
        sb.append(" the mFirstLayout is ");
        sb.append(this.d);
        C109X.LIZLLL("NewDrawerLayout", StringBuilderCache.release(sb));
        if (this.d) {
            setDrawerViewOffset(1.0f);
            setOpenState(1);
            LLLLLILLIL(0, true, false);
        } else {
            if (z) {
                setOpenState(getOpenState() | 2);
                if (getOnScreenOffset() == 1.0f && this.G) {
                    width = 0;
                } else {
                    width = getWidth() - getDrawerView().getWidth();
                }
                LJIILIIL(0.0f, width, false);
                return;
            }
            LJIILL(true);
            LLLLLILLIL(0, true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    @Override // X.InterfaceC2385641IKh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.view.VelocityTracker r3 = r8.i
            if (r3 == 0) goto L64
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r8.g
            r3.computeCurrentVelocity(r1, r0)
            float r2 = r9.getX()
            float r0 = r8.f
            float r2 = r2 - r0
            android.view.View r0 = r8.getDrawerView()
            int r7 = r0.getWidth()
            int r4 = r8.getWidth()
            int r0 = r8.b
            float r3 = r3.getXVelocity(r0)
            int r1 = r9.getAction()
            r0 = 3
            r5 = 0
            if (r1 == r0) goto L85
            float r1 = java.lang.Math.abs(r2)
            int r0 = r8.s
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r6 = 0
            if (r0 <= 0) goto L65
            float r1 = java.lang.Math.abs(r3)
            float r0 = r8.h
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L65
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L78
            boolean r0 = r8.L
            if (r0 == 0) goto L85
            int r0 = X.C2249351CuA.LIZIZ(r6)
        L54:
            int r1 = r4 - r0
        L56:
            if (r1 != r4) goto L61
            r0 = 1
            r8.setCloseByInner(r0)
            java.lang.String r0 = "slide_right"
            X.C2265941Dfp.LIZJ(r0)
        L61:
            r8.LJIILIIL(r3, r1, r5)
        L64:
            return
        L65:
            float r2 = r8.getOnScreenOffset()
            boolean r1 = r8.L
            r0 = 1056964608(0x3f000000, float:0.5)
            if (r1 == 0) goto L7e
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L7c
            int r0 = X.C2249351CuA.LIZIZ(r6)
            goto L54
        L78:
            boolean r0 = r8.L
            if (r0 == 0) goto L82
        L7c:
            r1 = 0
            goto L56
        L7e:
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L85
        L82:
            int r1 = r4 - r7
            goto L56
        L85:
            r1 = r4
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenDrawerLayout.LJIIIIZZ(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getActionMasked()
            int r0 = r6.getOpenState()
            if (r0 == 0) goto L1a
            r4 = 1
            if (r1 == 0) goto L8f
            if (r1 == r4) goto L70
            r0 = 2
            if (r1 == r0) goto L3c
            r0 = 3
            if (r1 == r0) goto L70
        L1a:
            android.view.VelocityTracker r0 = r6.i
            if (r0 != 0) goto L24
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.i = r0
        L24:
            android.view.VelocityTracker r0 = r6.i
            if (r0 == 0) goto L2b
            r0.addMovement(r7)
        L2b:
            X.1IKb r0 = r6.f11511J
            boolean r0 = r0.LIZLLL(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lbe
            boolean r5 = r0.booleanValue()
            goto L9f
        L3c:
            boolean r0 = r6.n
            if (r0 != r4) goto L1a
            boolean r0 = r6.o
            if (r0 != 0) goto L1a
            float r1 = r7.getX()
            float r0 = r6.p
            float r1 = r1 - r0
            float r3 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = r6.q
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r6.c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L64
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1a
        L64:
            r6.o = r4
            X.1Dfk r0 = r6.getMobVM()
            if (r0 == 0) goto L1a
            r0.cl1()
            goto L1a
        L70:
            boolean r0 = r6.n
            if (r0 != r4) goto L1a
            boolean r0 = r6.o
            if (r0 != r4) goto L1a
            r0 = 0
            r6.o = r0
            r6.n = r0
            X.1Dfk r0 = r6.getMobVM()
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.utils.FpsMonitorFactory$Companion r1 = com.ss.android.ugc.aweme.utils.FpsMonitorFactory.Companion
            java.lang.String r0 = "multi_screen"
            com.ss.android.ugc.aweme.utils.FpsMonitor r0 = r1.create(r0)
            r0.stop()
            goto L1a
        L8f:
            float r0 = r7.getX()
            r6.p = r0
            float r0 = r7.getY()
            r6.q = r0
            r6.n = r4
            goto L1a
        L9f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb1
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto Lbd
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb1
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto Lbd
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lb1
            return r5
        Lb1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pad.mul2.mul2.ba.v.PadMultiScreenDrawerLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_PadMultiScreenDrawerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lbd:
            return r5
        Lbe:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenDrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC2385641IKh
    public final void LIZJ(MotionEvent ev, boolean z) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        MotionEvent motionEventObtain = MotionEvent.obtain(ev);
        motionEventObtain.setAction(3);
        LIZ(motionEventObtain);
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLL(boolean z, boolean z2) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.i = true;
        }
        C2265891Dfk mobVM2 = getMobVM();
        if (mobVM2 != null) {
            mobVM2.dl1();
        }
        if (getOpenState() == 0) {
            C109X.LIZLLL("NewDrawerLayout", "try close drawer failed because openState == FLAG_IS_CLOSED");
            return;
        }
        setCloseByInner(z2);
        if (this.d) {
            setDrawerViewOffset(0.0f);
            setOpenState(0);
        } else if (z) {
            setOpenState(3);
            LJIILIIL(0.0f, getWidth(), true);
        } else {
            LJIILL(false);
            LLLLLILLIL(0, true, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1IJv] */
    public PadMultiScreenDrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        InterpolatorC2369301Hi9 interpolatorC2369301Hi9 = new Interpolator() { // from class: X.1Hi9
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        this.b = -1;
        this.d = true;
        this.k = -1;
        this.l = new Runnable() { // from class: X.1IJv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLLLILLIL(0, false, false);
            }
        };
        this.u = new MutableLiveData<>(null);
        this.v = new MutableLiveData<>(null);
        this.w = new MutableLiveData<>(null);
        this.x = new MutableLiveData<>(null);
        this.y = new MutableLiveData<>(Boolean.FALSE);
        this.z = new MutableLiveData<>(new C0XZ2(0));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 176));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 175));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 177));
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        int i = C2249351CuA.LIZ;
        this.G = C2249351CuA.LIZ(availableWindowSizeLJI.LIZJ, availableWindowSizeLJI.LIZLLL);
        this.H = true;
        this.f11511J = new C2385581IKb(this);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.g = viewConfiguration.getScaledMaximumFlingVelocity();
        this.h = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledTouchSlop();
        setFocusableInTouchMode(true);
        ViewCompat.setImportantForAccessibility(this, 1);
        setMotionEventSplittingEnabled(false);
        this.j = new OverScroller(context, interpolatorC2369301Hi9);
        this.s = (int) (25 * f);
    }

    @Override // X.InterfaceC2385641IKh, X.InterfaceC2266021Dfx
    public final void LLLLJI(int i, boolean z) {
        int height;
        int height2;
        int top;
        int i2 = 0;
        if (i != 0) {
            if (z) {
                if (this.L && getDrawerView().getWidth() < getWidth()) {
                    height = getWidth();
                } else {
                    height = getDrawerView().getWidth();
                }
                height2 = getWidth();
            } else {
                height = getDrawerView().getHeight();
                height2 = getHeight();
            }
            View drawerView = getDrawerView();
            if (z) {
                top = drawerView.getLeft();
            } else {
                top = drawerView.getTop();
            }
            int i3 = i + top;
            if (i3 > height2) {
                i3 = height2;
            } else {
                int i4 = height2 - height;
                if (i3 < i4) {
                    i3 = i4;
                }
            }
            if (z) {
                ViewCompat.offsetLeftAndRight(getDrawerView(), i3 - top);
            } else {
                ViewCompat.offsetTopAndBottom(getDrawerView(), i3 - top);
            }
            setDrawerViewOffset((height2 - i3) / height);
        } else if (z) {
            if (getDrawerView().getLeft() == getWidth() && getOnScreenOffset() != 0.0f) {
                setDrawerViewOffset(0.0f);
            } else if ((getDrawerView().getLeft() == 0 || getDrawerView().getLeft() == getWidth() - C2249351CuA.LIZIZ(null)) && getOnScreenOffset() != 1.0f) {
                setDrawerViewOffset(1.0f);
            }
        } else if (Math.abs(getOnScreenOffset() - 0.0f) < 0.001f) {
            setDrawerViewOffset(0.0f);
        } else if (Math.abs(getOnScreenOffset() - 1.0f) < 0.001f) {
            setDrawerViewOffset(1.0f);
        }
        View drawerView2 = getDrawerView();
        if (getOnScreenOffset() == 0.0f) {
            i2 = 4;
        }
        drawerView2.setVisibility(i2);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0127  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenDrawerLayout.onMeasure(int, int):void");
    }

    public final void LJIILIIL(float f, int i, boolean z) {
        int iAbs;
        int iRoundToInt;
        boolean z2;
        int left = getDrawerView().getLeft();
        int i2 = i - left;
        if (i2 == 0) {
            this.j.abortAnimation();
            LLLLLILLIL(0, false, false);
            return;
        }
        float fAbs = Math.abs(f);
        if (fAbs > 0.0f) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(1000 * Math.abs(i2 / fAbs)) * 4;
        } else {
            int width = getDrawerView().getWidth();
            if (width == 0) {
                iAbs = 2;
            } else {
                iAbs = Math.abs(i2) / width;
            }
            iRoundToInt = (iAbs + 1) * 100;
        }
        RangesKt___RangesKt.coerceAtLeast(256, RangesKt___RangesKt.coerceAtMost(iRoundToInt, 600));
        this.j.startScroll(left, 0, i2, 0, 256);
        if (i == 0 && this.G) {
            z2 = true;
        } else {
            z2 = false;
        }
        LLLLLILLIL(2, false, z2);
        if (z) {
            this.f11512m = true;
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLILLIL(int i, boolean z, boolean z2) {
        int i2;
        InterfaceC2385491IJs interfaceC2385491IJs;
        if (i != getViewDragState() || z) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.l);
            setViewDragState(i);
            if (i == 0) {
                if (getOnScreenOffset() > 0.75f) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                setOpenState(i2);
                this.L = false;
                if (getOpenState() == 1) {
                    LJIILLIIL();
                    InterfaceC2385491IJs interfaceC2385491IJs2 = this.e;
                    if (interfaceC2385491IJs2 != null) {
                        View drawerView = getDrawerView();
                        Intrinsics.checkNotNullExpressionValue(drawerView, "<get-drawerView>(...)");
                        interfaceC2385491IJs2.onDrawerOpened(drawerView);
                    }
                    if (this.M && (interfaceC2385491IJs = this.e) != null) {
                        View drawerView2 = getDrawerView();
                        Intrinsics.checkNotNullExpressionValue(drawerView2, "<get-drawerView>(...)");
                        interfaceC2385491IJs.LJFF(drawerView2);
                    }
                } else {
                    boolean z3 = this.M;
                    setFullOpened(false);
                    InterfaceC2385491IJs interfaceC2385491IJs3 = this.e;
                    if (interfaceC2385491IJs3 != null) {
                        View drawerView3 = getDrawerView();
                        Intrinsics.checkNotNullExpressionValue(drawerView3, "<get-drawerView>(...)");
                        interfaceC2385491IJs3.LIZJ(drawerView3, z3);
                    }
                }
                LJIIZILJ();
                setTouchDraggingToFull(false);
            } else if (getOpenState() == 0) {
                setOpenState(2);
            } else if (getOpenState() == 1) {
                if (z2) {
                    setOpenState(2);
                    this.L = true;
                } else {
                    setOpenState(3);
                }
            }
            InterfaceC2385491IJs interfaceC2385491IJs4 = this.e;
            if (interfaceC2385491IJs4 != null) {
                interfaceC2385491IJs4.onDrawerStateChanged(i);
            }
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final boolean LJ(int i, int i2, int i3, int i4) {
        View drawerView = getDrawerView();
        Intrinsics.checkNotNullExpressionValue(drawerView, "<get-drawerView>(...)");
        return LJIIL(drawerView, false, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        InterfaceC2385491IJs interfaceC2385491IJs;
        Activity topActivity;
        C2265891Dfk mobVM;
        boolean z2;
        boolean z3;
        View drawerView;
        int i6;
        int i7 = i3 - i;
        int childCount = getChildCount();
        int iIntValue = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 || (DrawerViewMakeGoneExperiment.LIZ() && this.G && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() != viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth())) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (i8 == 0) {
                    int i9 = layoutParams2.leftMargin;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i9, layoutParams2.topMargin, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i9, layoutParams2.topMargin + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                } else {
                    int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    int onScreenOffset = i7 - ((int) (measuredWidth * getOnScreenOffset()));
                    int i10 = layoutParams2.topMargin;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(onScreenOffset, i10, measuredWidth + onScreenOffset, measuredHeight + i10);
                    if (getOnScreenOffset() > 0.0f) {
                        i6 = 0;
                    } else {
                        i6 = 4;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != i6 && (!DrawerViewMakeGoneExperiment.LIZ() || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8)) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i6);
                    }
                }
            }
        }
        if (DrawerViewMakeGoneExperiment.LIZ() && this.d && getOnScreenOffset() == 0.0f && (drawerView = getDrawerView()) != null) {
            ViewExtensionsKt.makeGone(drawerView);
        }
        this.d = false;
        int measuredWidth2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getMeasuredWidth();
        int measuredWidth3 = getDrawerView().getMeasuredWidth();
        int measuredHeight2 = getDrawerView().getMeasuredHeight();
        if (DrawerViewMakeGoneExperiment.LIZ()) {
            measuredWidth3 = getDrawerView().getWidth();
            measuredHeight2 = getDrawerView().getHeight();
        }
        Integer value = getContentWidthLiveData().getValue();
        if (value == null || value.intValue() != measuredWidth2) {
            getContentWidthLiveData().setValue(Integer.valueOf(measuredWidth2));
        }
        Integer value2 = getDrawerWidthLiveData().getValue();
        if (value2 == null || value2.intValue() != measuredWidth3) {
            getDrawerWidthLiveData().setValue(Integer.valueOf(measuredWidth3));
        }
        Integer value3 = getDrawerHeightLiveData().getValue();
        if (value3 == null || value3.intValue() != measuredHeight2) {
            getDrawerHeightLiveData().setValue(Integer.valueOf(measuredHeight2));
        }
        C0XZ2 value4 = getMultiScreenSizeLiveData().getValue();
        if (value4 != null) {
            if (!DrawerViewMakeGoneExperiment.LIZ()) {
                if (value4.LIZIZ != i7) {
                    value4.LIZIZ = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (value4.LIZ != measuredWidth3) {
                    value4.LIZ = measuredWidth3;
                } else if (z3) {
                }
                getMultiScreenSizeLiveData().setValue(value4);
            } else if (value4.LIZ != measuredWidth3 && (!DrawerViewMakeGoneExperiment.LIZ() || getDrawerView().getVisibility() != 8)) {
                value4.LIZ = measuredWidth3;
                value4.LIZIZ = i7;
                getMultiScreenSizeLiveData().setValue(value4);
            }
        }
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(getDrawerView().getLeft() - measuredWidth2, 0.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayout: isHorizontal is ");
        sb.append(this.G);
        sb.append(", drawerWidth is ");
        sb.append(measuredWidth3);
        sb.append(", drawerHeight is ");
        sb.append(measuredHeight2);
        sb.append(", contentWidth is ");
        sb.append(measuredWidth2);
        sb.append(", transX is ");
        sb.append(fCoerceAtMost);
        sb.append(", widthSize is ");
        sb.append(i7);
        sb.append(", drawerView.left is ");
        sb.append(getDrawerView().getLeft());
        C109X.LIZLLL("NewDrawerLayout", StringBuilderCache.release(sb));
        InterfaceC2385491IJs interfaceC2385491IJs2 = this.e;
        if (interfaceC2385491IJs2 != null) {
            boolean z4 = this.G;
            if (measuredWidth3 == i7 && getDrawerView().getLeft() != measuredWidth2) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC2385491IJs2.LIZLLL(fCoerceAtMost, measuredWidth2, z4, z2);
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJIIJJI = DuxWindowAdaptManager.LJIIJJI();
        int i11 = this.k;
        if (iLJIIJJI != i11) {
            if (i11 == -1) {
                this.k = iLJIIJJI;
            } else if (iLJIIJJI == 2 && !this.G) {
                getVideoCancelScalingLiveData().setValue(Boolean.TRUE);
            }
        }
        boolean z5 = this.G;
        if (this.a == null) {
            this.a = Boolean.valueOf(z5);
        } else if (!Intrinsics.areEqual(Boolean.valueOf(z5), this.a)) {
            this.a = Boolean.valueOf(z5);
            if (z5) {
                getVideoCancelScalingLiveData().setValue(Boolean.TRUE);
            }
            MutableLiveData<Integer> drawerOrientationLiveData = getDrawerOrientationLiveData();
            if (this.G) {
                i5 = 2;
            } else {
                i5 = 1;
            }
            drawerOrientationLiveData.setValue(i5);
            if (this.M || ((interfaceC2385491IJs = this.e) != null && !interfaceC2385491IJs.LJ())) {
                LJIILLIIL();
            } else {
                if (getOpenState() != 0) {
                    C2265941Dfp.LIZJ("landscape_change");
                }
                if (Build.VERSION.SDK_INT >= 30 && (topActivity = ActivityStack.getTopActivity()) != null && topActivity.isInMultiWindowMode()) {
                    C21649319hI.LIZIZ = "change_split_screen";
                }
                C109X.LIZLLL("NewDrawerLayout", "try close drawer because orientationChange");
                LLLLL(true, true);
            }
            if (this.G && this.M) {
                setDrawerViewOffset(1.0f);
            }
            InterfaceC2385491IJs interfaceC2385491IJs3 = this.e;
            if (interfaceC2385491IJs3 != null) {
                Integer value5 = getDrawerOrientationLiveData().getValue();
                if (value5 != null) {
                    iIntValue = value5.intValue();
                }
                interfaceC2385491IJs3.onOrientationChange(iIntValue);
            }
            LJIIZILJ();
        }
        if (getOpenState() != 0 && !this.G && (mobVM = getMobVM()) != null) {
            mobVM.gl1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIIL(View view, boolean z, int i, int i2, int i3, int i4) {
        boolean zLIZ;
        int i5;
        C1IK1 c1ik1;
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1IK1) && (c1ik1 = (C1IK1) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    zLIZ = c1ik1.LIZ();
                } else {
                    zLIZ = true;
                }
                int i6 = i3 + scrollX;
                if (i6 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i6 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i5 = i4 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                    if (zLIZ) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i2, i6 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        }
                    }
                    return true;
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }
}
