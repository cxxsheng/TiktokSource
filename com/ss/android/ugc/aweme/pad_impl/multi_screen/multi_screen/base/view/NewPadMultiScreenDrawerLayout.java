package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view;

import X.C0XNL;
import X.C0XZ2;
import X.C109X;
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
import android.widget.FrameLayout;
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
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIAnimatorPresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIGesturePresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUILayoutPresenter;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIStatePresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class NewPadMultiScreenDrawerLayout extends FrameLayout implements InterfaceC2385641IKh, InterfaceC2266021Dfx {
    public boolean A;
    public boolean B;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;
    public InterfaceC2385491IJs f;
    public boolean g;
    public int h;
    public float i;
    public MutableLiveData<Integer> j;
    public MutableLiveData<Integer> k;
    public MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public MutableLiveData<Integer> f11507m;
    public MutableLiveData<Boolean> n;
    public final MutableLiveData<C0XZ2> o;
    public int p;
    public C2265891Dfk q;
    public C20317114Va r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11508t;
    public final Lazy u;
    public boolean v;
    public boolean w;
    public InterfaceC2266241DgJ x;
    public final C2385581IKb y;
    public boolean z;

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
        return this.B;
    }

    @Override // X.InterfaceC2266021Dfx
    public final boolean LLLLLL() {
        return this.v;
    }

    @Override // X.InterfaceC2266021Dfx
    public boolean getCloseByInner() {
        return this.w;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getContentWidthLiveData() {
        return this.j;
    }

    public C20317114Va getDataVM() {
        return this.r;
    }

    public final boolean getDragStateLock() {
        return this.g;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getDrawerHeightLiveData() {
        return this.l;
    }

    @Override // X.InterfaceC2385641IKh
    public boolean getDrawerIsFullOpened() {
        return this.B;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getDrawerOrientationLiveData() {
        return this.f11507m;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Integer> getDrawerWidthLiveData() {
        return this.k;
    }

    public final boolean getMFirstLayout() {
        return this.e;
    }

    public final boolean getMIsHorizontal() {
        return this.v;
    }

    public C2265891Dfk getMobVM() {
        return this.q;
    }

    @Override // X.InterfaceC2385641IKh
    public InterfaceC2385491IJs getMultiScreenListener() {
        return this.f;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<C0XZ2> getMultiScreenSizeLiveData() {
        return this.o;
    }

    @Override // X.InterfaceC2266021Dfx
    public float getOnScreenOffset() {
        return this.i;
    }

    @Override // X.InterfaceC2266021Dfx
    public int getOpenState() {
        return this.p;
    }

    public boolean getSupportHorizontalHalfToFull() {
        return this.z;
    }

    @Override // X.InterfaceC2266021Dfx
    public MutableLiveData<Boolean> getVideoCancelScalingLiveData() {
        return this.n;
    }

    @Override // X.InterfaceC2266021Dfx
    public int getViewDragState() {
        return this.h;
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
        return (View) this.s.getValue();
    }

    private final View getSplitStatusBarMask() {
        return (View) this.u.getValue();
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

    public final MultiScreenUIAnimatorPresenter getAnimationPresenter() {
        return (MultiScreenUIAnimatorPresenter) this.c.getValue();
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
        return (View) this.f11508t.getValue();
    }

    @Override // X.InterfaceC2385641IKh
    public int getDrawerViewLeft() {
        View drawerView = getDrawerView();
        if (drawerView != null) {
            return drawerView.getLeft();
        }
        return 0;
    }

    public final MultiScreenUIGesturePresenter getGesturePresenter() {
        return (MultiScreenUIGesturePresenter) this.b.getValue();
    }

    public final MultiScreenUILayoutPresenter getLayoutPresenter() {
        return (MultiScreenUILayoutPresenter) this.a.getValue();
    }

    public final MultiScreenUIStatePresenter getStatePresenter() {
        return (MultiScreenUIStatePresenter) this.d.getValue();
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

    @Override // X.InterfaceC2385641IKh
    public final boolean LIZLLL() {
        NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = getStatePresenter().LIZ;
        if (!newPadMultiScreenDrawerLayout.v && newPadMultiScreenDrawerLayout.getOpenState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2385641IKh
    public final void cancel() {
        MultiScreenUIGesturePresenter gesturePresenter = getGesturePresenter();
        gesturePresenter.LIZIZ = -1;
        VelocityTracker velocityTracker = gesturePresenter.LJI;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        gesturePresenter.LJI = null;
    }

    public final void LJIILIIL() {
        if (getOpenState() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMaskView(), null);
            getMaskView().setClickable(false);
        } else {
            if (getOpenState() != 1) {
                return;
            }
            if (this.v) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMaskView(), null);
                getMaskView().setClickable(false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMaskView(), new ACListenerS54S0100000_17(this, 35));
            }
        }
    }

    @Override // X.InterfaceC2266021Dfx
    public final boolean LJJLIIIJ() {
        MultiScreenUIStatePresenter statePresenter = getStatePresenter();
        statePresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try open drawer from enterFullScreen the onScreenOffset is ");
        sb.append(statePresenter.LIZ.getOnScreenOffset());
        sb.append(" the isHorizontal is ");
        sb.append(statePresenter.LIZ.v);
        C109X.LIZLLL("MultiScreenUIStatePresenter", StringBuilderCache.release(sb));
        if (statePresenter.LIZ.getOnScreenOffset() != 1.0f) {
            return false;
        }
        NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = statePresenter.LIZ;
        if (!newPadMultiScreenDrawerLayout.v) {
            return false;
        }
        newPadMultiScreenDrawerLayout.setOpenState(2);
        statePresenter.LIZ.setDraggingToFull(true);
        statePresenter.LIZIZ(true);
        return true;
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLLJ() {
        final MultiScreenUIStatePresenter statePresenter = getStatePresenter();
        if (statePresenter.LIZ.getOpenState() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try open drawer failed because openState:");
            sb.append(statePresenter.LIZ.getOpenState());
            sb.append(" != FLAG_IS_CLOSED");
            C109X.LIZLLL("MultiScreenUIStatePresenter", StringBuilderCache.release(sb));
            return;
        }
        if (!statePresenter.LIZ.getMFirstLayout() && statePresenter.LIZ().getTop() == 0) {
            C109X.LIZLLL("MultiScreenUIStatePresenter", "try open drawer from normal");
            statePresenter.LIZIZ(true);
        } else {
            statePresenter.LIZ.forceLayout();
            statePresenter.LIZ.requestLayout();
            final NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = statePresenter.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(newPadMultiScreenDrawerLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1IJt
                public final /* synthetic */ boolean b = true;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C109X.LIZLLL("MultiScreenUIStatePresenter", "try open drawer from onGlobalLayout");
                    statePresenter.LIZIZ(this.b);
                    if (newPadMultiScreenDrawerLayout.getViewTreeObserver().isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(newPadMultiScreenDrawerLayout.getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        MultiScreenUIAnimatorPresenter animationPresenter = getAnimationPresenter();
        if (animationPresenter.LIZ.getViewDragState() == 2) {
            boolean zComputeScrollOffset = animationPresenter.LIZJ.computeScrollOffset();
            int currX = animationPresenter.LIZJ.getCurrX();
            Object value = animationPresenter.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            animationPresenter.LIZ.LLLLJI(currX - ((View) value).getLeft(), true);
            int finalX = animationPresenter.LIZJ.getFinalX();
            if (zComputeScrollOffset) {
                if (currX == finalX) {
                    animationPresenter.LIZJ.abortAnimation();
                    animationPresenter.LIZ.setDragStateLock(false);
                    MultiScreenUIStatePresenter statePresenter = animationPresenter.LIZ.getStatePresenter();
                    TimonTransmit.android_view_View_post(statePresenter.LIZ, statePresenter.LJ);
                }
            } else {
                animationPresenter.LIZ.setDragStateLock(false);
                MultiScreenUIStatePresenter statePresenter2 = animationPresenter.LIZ.getStatePresenter();
                TimonTransmit.android_view_View_post(statePresenter2.LIZ, statePresenter2.LJ);
            }
        }
        if (animationPresenter.LIZ.getViewDragState() == 2) {
            ViewCompat.postInvalidateOnAnimation(animationPresenter.LIZ);
        }
    }

    public void setCloseByInner(boolean z) {
        this.w = z;
    }

    @Override // X.InterfaceC2266021Dfx
    public void setDataVM(C20317114Va c20317114Va) {
        this.r = c20317114Va;
    }

    public final void setDragStateLock(boolean z) {
        this.g = z;
    }

    public final void setDraggingToFull(boolean z) {
        this.A = z;
    }

    public void setFullOpened(boolean z) {
        this.B = z;
    }

    public final void setMFirstLayout(boolean z) {
        this.e = z;
    }

    @Override // X.InterfaceC2266021Dfx
    public void setMobVM(C2265891Dfk c2265891Dfk) {
        this.q = c2265891Dfk;
    }

    @Override // X.InterfaceC2266021Dfx
    public void setSupportHorizontalHalfToFull(boolean z) {
        this.z = z;
    }

    @Override // X.InterfaceC2385641IKh
    public final void LIZIZ(int i) {
        InterfaceC2385491IJs interfaceC2385491IJs = this.f;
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
        this.f = listener;
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLLIL(InterfaceC2266241DgJ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.x = callback;
    }

    public void setContentWidthLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.j = mutableLiveData;
    }

    public void setDrawerHeightLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.l = mutableLiveData;
    }

    public void setDrawerOrientationLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f11507m = mutableLiveData;
    }

    public final void setDrawerViewOffset(float f) {
        getStatePresenter().LIZLLL(f);
    }

    public void setDrawerWidthLiveData(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.k = mutableLiveData;
    }

    public void setVideoCancelScalingLiveData(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.n = mutableLiveData;
    }

    @Override // X.InterfaceC2385641IKh
    public final void LIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC2385491IJs interfaceC2385491IJs = this.f;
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
        return this.y.LIZIZ(ev);
    }

    public final void setMIsHorizontal(boolean z) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.l = z;
        }
        this.v = z;
    }

    public void setOnScreenOffset(float f) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.p = getOnScreenOffset();
        }
        this.i = f;
    }

    public void setOpenState(int i) {
        C2265891Dfk mobVM = getMobVM();
        if (mobVM != null) {
            mobVM.n = i;
        }
        this.p = i;
    }

    public void setViewDragState(int i) {
        if (!this.g) {
            C2265891Dfk mobVM = getMobVM();
            if (mobVM != null) {
                mobVM.o = i;
            }
            this.h = i;
        }
    }

    @Override // X.InterfaceC2385641IKh
    public final void LJFF(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        MultiScreenUIGesturePresenter gesturePresenter = getGesturePresenter();
        gesturePresenter.getClass();
        gesturePresenter.LIZIZ = ev.getPointerId(0);
        gesturePresenter.LIZLLL = ev.getX();
        ev.getY();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Boolean boolValueOf = Boolean.valueOf(this.y.LIZJ(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.NewPadMultiScreenDrawerLayout", "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_NewPadMultiScreenDrawerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        getGesturePresenter().onTouchEvent(ev);
        Boolean boolValueOf = Boolean.valueOf(this.y.LIZLLL(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.NewPadMultiScreenDrawerLayout", "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_NewPadMultiScreenDrawerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    @Override // X.InterfaceC2385641IKh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.MotionEvent r11) {
        /*
            r10 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter.MultiScreenUIGesturePresenter r6 = r10.getGesturePresenter()
            r6.getClass()
            android.view.VelocityTracker r3 = r6.LJI
            if (r3 == 0) goto L73
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r6.LJ
            r3.computeCurrentVelocity(r1, r0)
            float r2 = r11.getX()
            float r0 = r6.LIZLLL
            float r2 = r2 - r0
            android.view.View r0 = r6.LIZIZ()
            int r9 = r0.getWidth()
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            int r5 = r0.getWidth()
            int r0 = r6.LIZIZ
            float r4 = r3.getXVelocity(r0)
            int r1 = r11.getAction()
            r7 = 0
            r0 = 3
            r3 = 1
            if (r1 == r0) goto L9a
            float r1 = java.lang.Math.abs(r2)
            int r0 = r6.LJIILIIL
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r8 = 0
            if (r0 <= 0) goto L74
            float r1 = java.lang.Math.abs(r4)
            float r0 = r6.LJFF
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L74
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8b
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            boolean r0 = r0.A
            if (r0 != r3) goto L9a
            int r0 = X.C2249351CuA.LIZIZ(r8)
        L60:
            int r1 = r5 - r0
        L62:
            if (r1 != r5) goto L6e
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            r0.setCloseByInner(r3)
            java.lang.String r0 = "slide_right"
            X.C2265941Dfp.LIZJ(r0)
        L6e:
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            r0.LJIIL(r4, r1, r7)
        L73:
            return
        L74:
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            float r2 = r0.getOnScreenOffset()
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            boolean r1 = r0.A
            r0 = 1056964608(0x3f000000, float:0.5)
            if (r1 != r3) goto L93
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L91
            int r0 = X.C2249351CuA.LIZIZ(r8)
            goto L60
        L8b:
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout r0 = r6.LIZ
            boolean r0 = r0.A
            if (r0 != r3) goto L97
        L91:
            r1 = 0
            goto L62
        L93:
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9a
        L97:
            int r1 = r5 - r9
            goto L62
        L9a:
            r1 = r5
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout.LJIIIIZZ(android.view.MotionEvent):void");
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
        MultiScreenUIStatePresenter statePresenter = getStatePresenter();
        C2265891Dfk c2265891Dfk = (C2265891Dfk) statePresenter.LIZJ.getValue();
        if (c2265891Dfk != null) {
            c2265891Dfk.i = true;
        }
        C2265891Dfk c2265891Dfk2 = (C2265891Dfk) statePresenter.LIZJ.getValue();
        if (c2265891Dfk2 != null) {
            c2265891Dfk2.dl1();
        }
        if (statePresenter.LIZ.getOpenState() == 0) {
            C109X.LIZLLL("MultiScreenUIStatePresenter", "try close drawer failed because openState == FLAG_IS_CLOSED");
            return;
        }
        statePresenter.LIZ.setCloseByInner(z2);
        if (statePresenter.LIZ.getMFirstLayout()) {
            statePresenter.LIZLLL(0.0f);
            statePresenter.LIZ.setOpenState(0);
        } else if (z) {
            statePresenter.LIZ.setOpenState(3);
            statePresenter.LIZ.LJIIL(0.0f, statePresenter.LIZ.getWidth(), true);
        } else {
            statePresenter.LIZJ(false);
            statePresenter.LJ(0, true, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPadMultiScreenDrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS577S0200000_52(context, this, 11));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS577S0200000_52(context, this, 10));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS577S0200000_52(context, this, 9));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS577S0200000_52(context, this, 12));
        this.e = true;
        this.j = new MutableLiveData<>(null);
        this.k = new MutableLiveData<>(null);
        this.l = new MutableLiveData<>(null);
        this.f11507m = new MutableLiveData<>(null);
        this.n = new MutableLiveData<>(Boolean.FALSE);
        this.o = new MutableLiveData<>(new C0XZ2(0));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 173));
        this.f11508t = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 172));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 174));
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        int i = C2249351CuA.LIZ;
        this.v = C2249351CuA.LIZ(availableWindowSizeLJI.LIZJ, availableWindowSizeLJI.LIZLLL);
        this.w = true;
        this.y = new C2385581IKb(this);
        setDescendantFocusability(262144);
        getResources().getDisplayMetrics();
        ViewConfiguration.get(context);
        setFocusableInTouchMode(true);
        ViewCompat.setImportantForAccessibility(this, 1);
        setMotionEventSplittingEnabled(false);
    }

    @Override // X.InterfaceC2385641IKh, X.InterfaceC2266021Dfx
    public final void LLLLJI(int i, boolean z) {
        int height;
        int height2;
        int top;
        MultiScreenUIGesturePresenter gesturePresenter = getGesturePresenter();
        int i2 = 0;
        if (i != 0) {
            if (z) {
                if (gesturePresenter.LIZ.A && gesturePresenter.LIZIZ().getWidth() < gesturePresenter.LIZ.getWidth()) {
                    height = gesturePresenter.LIZ.getWidth();
                } else {
                    height = gesturePresenter.LIZIZ().getWidth();
                }
            } else {
                height = gesturePresenter.LIZIZ().getHeight();
            }
            NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = gesturePresenter.LIZ;
            if (z) {
                height2 = newPadMultiScreenDrawerLayout.getWidth();
            } else {
                height2 = newPadMultiScreenDrawerLayout.getHeight();
            }
            View viewLIZIZ = gesturePresenter.LIZIZ();
            if (z) {
                top = viewLIZIZ.getLeft();
            } else {
                top = viewLIZIZ.getTop();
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
                ViewCompat.offsetLeftAndRight(gesturePresenter.LIZIZ(), i3 - top);
            } else {
                ViewCompat.offsetTopAndBottom(gesturePresenter.LIZIZ(), i3 - top);
            }
            gesturePresenter.LIZ.setDrawerViewOffset((height2 - i3) / height);
        } else if (z) {
            if (gesturePresenter.LIZIZ().getLeft() == gesturePresenter.LIZ.getWidth() && gesturePresenter.LIZ.getOnScreenOffset() != 0.0f) {
                gesturePresenter.LIZ.setDrawerViewOffset(0.0f);
            } else if ((gesturePresenter.LIZIZ().getLeft() == 0 || gesturePresenter.LIZIZ().getLeft() == gesturePresenter.LIZ.getWidth() - C2249351CuA.LIZIZ(null)) && gesturePresenter.LIZ.getOnScreenOffset() != 1.0f) {
                gesturePresenter.LIZ.setDrawerViewOffset(1.0f);
            }
        } else if (Math.abs(gesturePresenter.LIZ.getOnScreenOffset() - 0.0f) < 0.001f) {
            gesturePresenter.LIZ.setDrawerViewOffset(0.0f);
        } else if (Math.abs(gesturePresenter.LIZ.getOnScreenOffset() - 1.0f) < 0.001f) {
            gesturePresenter.LIZ.setDrawerViewOffset(1.0f);
        }
        View viewLIZIZ2 = gesturePresenter.LIZIZ();
        if (gesturePresenter.LIZ.getOnScreenOffset() == 0.0f) {
            i2 = 4;
        }
        viewLIZIZ2.setVisibility(i2);
        gesturePresenter.LIZ.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x015c  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout.onMeasure(int, int):void");
    }

    @Override // X.InterfaceC2266021Dfx
    public final void LLLLLILLIL(int i, boolean z, boolean z2) {
        getStatePresenter().LJ(i, z, z2);
    }

    public final void LJIIL(float f, int i, boolean z) {
        int iAbs;
        int iRoundToInt;
        boolean z2;
        MultiScreenUIAnimatorPresenter animationPresenter = getAnimationPresenter();
        Object value = animationPresenter.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int left = ((View) value).getLeft();
        int i2 = i - left;
        if (i2 == 0) {
            animationPresenter.LIZJ.abortAnimation();
            animationPresenter.LIZ.LLLLLILLIL(0, false, false);
            return;
        }
        float fAbs = Math.abs(f);
        if (fAbs > 0.0f) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(1000 * Math.abs(i2 / fAbs)) * 4;
        } else {
            Object value2 = animationPresenter.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            int width = ((View) value2).getWidth();
            if (width == 0) {
                iAbs = 2;
            } else {
                iAbs = Math.abs(i2) / width;
            }
            iRoundToInt = (iAbs + 1) * 100;
        }
        RangesKt___RangesKt.coerceAtLeast(256, RangesKt___RangesKt.coerceAtMost(iRoundToInt, 600));
        animationPresenter.LIZJ.startScroll(left, 0, i2, 0, 256);
        NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = animationPresenter.LIZ;
        if (i == 0 && newPadMultiScreenDrawerLayout.v) {
            z2 = true;
        } else {
            z2 = false;
        }
        newPadMultiScreenDrawerLayout.LLLLLILLIL(2, false, z2);
        if (z) {
            animationPresenter.LIZ.setDragStateLock(true);
        }
        ViewCompat.postInvalidateOnAnimation(animationPresenter.LIZ);
    }

    @Override // X.InterfaceC2385641IKh
    public final boolean LJ(int i, int i2, int i3, int i4) {
        MultiScreenUIGesturePresenter gesturePresenter = getGesturePresenter();
        View drawerView = getDrawerView();
        Intrinsics.checkNotNullExpressionValue(drawerView, "<get-drawerView>(...)");
        gesturePresenter.getClass();
        return MultiScreenUIGesturePresenter.LIZ(drawerView, false, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MutableLiveData<Integer> contentWidthLiveData;
        MutableLiveData<Integer> drawerWidthLiveData;
        MutableLiveData<Integer> drawerHeightLiveData;
        Integer value;
        InterfaceC2385491IJs interfaceC2385491IJs;
        Activity topActivity;
        int i5;
        MutableLiveData<Boolean> videoCancelScalingLiveData;
        C2265891Dfk c2265891Dfk;
        MutableLiveData<Boolean> videoCancelScalingLiveData2;
        boolean z2;
        C0XZ2 value2;
        Integer value3;
        Integer value4;
        Integer value5;
        View viewLIZ;
        int i6;
        MultiScreenUILayoutPresenter layoutPresenter = getLayoutPresenter();
        int i7 = i3 - i;
        int childCount = layoutPresenter.LIZ.getChildCount();
        int iIntValue = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(layoutPresenter.LIZ, i8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8 || (layoutPresenter.LIZ.v && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() != viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth())) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (i8 == 0) {
                    int i9 = layoutParams2.leftMargin;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i9, layoutParams2.topMargin, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i9, layoutParams2.topMargin + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                } else {
                    int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    int onScreenOffset = i7 - ((int) (measuredWidth * layoutPresenter.LIZ.getOnScreenOffset()));
                    int i10 = layoutParams2.topMargin;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(onScreenOffset, i10, measuredWidth + onScreenOffset, measuredHeight + i10);
                    if (layoutPresenter.LIZ.getOnScreenOffset() > 0.0f) {
                        i6 = 0;
                    } else {
                        i6 = 4;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != i6 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i6);
                    }
                }
            }
        }
        if (layoutPresenter.LIZ.getMFirstLayout() && layoutPresenter.LIZ.getOnScreenOffset() == 0.0f && (viewLIZ = layoutPresenter.LIZ()) != null) {
            ViewExtensionsKt.makeGone(viewLIZ);
        }
        layoutPresenter.LIZ.setMFirstLayout(false);
        int measuredWidth2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(layoutPresenter.LIZ, 0).getMeasuredWidth();
        layoutPresenter.LIZ().getMeasuredWidth();
        layoutPresenter.LIZ().getMeasuredHeight();
        int width = layoutPresenter.LIZ().getWidth();
        int height = layoutPresenter.LIZ().getHeight();
        MutableLiveData<Integer> contentWidthLiveData2 = layoutPresenter.LIZ.getContentWidthLiveData();
        if ((contentWidthLiveData2 == null || (value5 = contentWidthLiveData2.getValue()) == null || value5.intValue() != measuredWidth2) && (contentWidthLiveData = layoutPresenter.LIZ.getContentWidthLiveData()) != null) {
            contentWidthLiveData.setValue(Integer.valueOf(measuredWidth2));
        }
        MutableLiveData<Integer> drawerWidthLiveData2 = layoutPresenter.LIZ.getDrawerWidthLiveData();
        if ((drawerWidthLiveData2 == null || (value4 = drawerWidthLiveData2.getValue()) == null || value4.intValue() != width) && (drawerWidthLiveData = layoutPresenter.LIZ.getDrawerWidthLiveData()) != null) {
            drawerWidthLiveData.setValue(Integer.valueOf(width));
        }
        MutableLiveData<Integer> drawerHeightLiveData2 = layoutPresenter.LIZ.getDrawerHeightLiveData();
        if ((drawerHeightLiveData2 == null || (value3 = drawerHeightLiveData2.getValue()) == null || value3.intValue() != height) && (drawerHeightLiveData = layoutPresenter.LIZ.getDrawerHeightLiveData()) != null) {
            drawerHeightLiveData.setValue(Integer.valueOf(height));
        }
        MutableLiveData<C0XZ2> multiScreenSizeLiveData = layoutPresenter.LIZ.getMultiScreenSizeLiveData();
        if (multiScreenSizeLiveData != null && (value2 = multiScreenSizeLiveData.getValue()) != null && value2.LIZ != width && layoutPresenter.LIZ().getVisibility() != 8) {
            value2.LIZ = width;
            value2.LIZIZ = i7;
            MutableLiveData<C0XZ2> multiScreenSizeLiveData2 = layoutPresenter.LIZ.getMultiScreenSizeLiveData();
            if (multiScreenSizeLiveData2 != null) {
                multiScreenSizeLiveData2.setValue(value2);
            }
        }
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(layoutPresenter.LIZ().getLeft() - measuredWidth2, 0.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayout: isHorizontal is ");
        sb.append(layoutPresenter.LIZ.v);
        sb.append(", drawerWidth is ");
        sb.append(width);
        sb.append(", drawerHeight is ");
        sb.append(height);
        sb.append(", contentWidth is ");
        sb.append(measuredWidth2);
        sb.append(", transX is ");
        sb.append(fCoerceAtMost);
        sb.append(", widthSize is ");
        sb.append(i7);
        sb.append(", drawerView.left is ");
        sb.append(layoutPresenter.LIZ().getLeft());
        C109X.LIZLLL("MultiScreenUILayoutPresenter", StringBuilderCache.release(sb));
        InterfaceC2385491IJs interfaceC2385491IJs2 = (InterfaceC2385491IJs) layoutPresenter.LJFF.getValue();
        if (interfaceC2385491IJs2 != null) {
            boolean z3 = layoutPresenter.LIZ.v;
            if (width == i7 && layoutPresenter.LIZ().getLeft() != measuredWidth2) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC2385491IJs2.LIZLLL(fCoerceAtMost, measuredWidth2, z3, z2);
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJIIJJI = DuxWindowAdaptManager.LJIIJJI();
        int i11 = layoutPresenter.LJI;
        if (iLJIIJJI != i11) {
            if (i11 == -1) {
                layoutPresenter.LJI = iLJIIJJI;
            } else if (iLJIIJJI == 2) {
                NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout = layoutPresenter.LIZ;
                if (!newPadMultiScreenDrawerLayout.v && (videoCancelScalingLiveData2 = newPadMultiScreenDrawerLayout.getVideoCancelScalingLiveData()) != null) {
                    videoCancelScalingLiveData2.setValue(Boolean.TRUE);
                }
            }
        }
        boolean z4 = layoutPresenter.LIZ.v;
        if (layoutPresenter.LIZIZ == null) {
            layoutPresenter.LIZIZ = Boolean.valueOf(z4);
        } else if (!Intrinsics.areEqual(Boolean.valueOf(z4), layoutPresenter.LIZIZ)) {
            layoutPresenter.LIZIZ = Boolean.valueOf(z4);
            if (z4 && (videoCancelScalingLiveData = layoutPresenter.LIZ.getVideoCancelScalingLiveData()) != null) {
                videoCancelScalingLiveData.setValue(Boolean.TRUE);
            }
            MutableLiveData<Integer> drawerOrientationLiveData = layoutPresenter.LIZ.getDrawerOrientationLiveData();
            if (drawerOrientationLiveData != null) {
                if (layoutPresenter.LIZ.v) {
                    i5 = 2;
                } else {
                    i5 = 1;
                }
                drawerOrientationLiveData.setValue(i5);
            }
            if (layoutPresenter.LIZ.B || ((interfaceC2385491IJs = (InterfaceC2385491IJs) layoutPresenter.LJFF.getValue()) != null && !interfaceC2385491IJs.LJ())) {
                layoutPresenter.LIZ.getStatePresenter().LJI();
            } else {
                if (layoutPresenter.LIZ.getOpenState() != 0) {
                    C2265941Dfp.LIZJ("landscape_change");
                }
                if (Build.VERSION.SDK_INT >= 30 && (topActivity = ActivityStack.getTopActivity()) != null && topActivity.isInMultiWindowMode()) {
                    C21649319hI.LIZIZ = "change_split_screen";
                }
                C109X.LIZLLL("MultiScreenUILayoutPresenter", "try close drawer because orientationChange");
                layoutPresenter.LIZ.LLLLL(true, true);
            }
            NewPadMultiScreenDrawerLayout newPadMultiScreenDrawerLayout2 = layoutPresenter.LIZ;
            if (newPadMultiScreenDrawerLayout2.v && newPadMultiScreenDrawerLayout2.B) {
                newPadMultiScreenDrawerLayout2.setDrawerViewOffset(1.0f);
            }
            InterfaceC2385491IJs interfaceC2385491IJs3 = (InterfaceC2385491IJs) layoutPresenter.LJFF.getValue();
            if (interfaceC2385491IJs3 != null) {
                MutableLiveData<Integer> drawerOrientationLiveData2 = layoutPresenter.LIZ.getDrawerOrientationLiveData();
                if (drawerOrientationLiveData2 != null && (value = drawerOrientationLiveData2.getValue()) != null) {
                    iIntValue = value.intValue();
                }
                interfaceC2385491IJs3.onOrientationChange(iIntValue);
            }
            layoutPresenter.LIZ.LJIILIIL();
        }
        if (layoutPresenter.LIZ.getOpenState() != 0 && !layoutPresenter.LIZ.v && (c2265891Dfk = (C2265891Dfk) layoutPresenter.LJ.getValue()) != null) {
            c2265891Dfk.gl1();
        }
    }
}
