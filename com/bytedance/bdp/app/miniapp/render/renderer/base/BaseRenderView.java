package com.bytedance.bdp.app.miniapp.render.renderer.base;

import X.C0XNL;
import X.C475170IdU;
import X.InterfaceC472760IZb;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.container.IMiniAppContainer;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import defpackage.v2;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseRenderView extends FrameLayout {
    public final InterfaceC472760IZb debugger;
    public boolean isDestroyed;
    public boolean isResumed;
    public final BdpAppContext mApp;
    public boolean mDisableScroll;
    public IMiniAppContainer miniAppContainer;
    public AppbrandViewWindowBase.LoadingViewDelegate pageLoadingDelegate;
    public boolean routeAnimationFinish;
    public boolean routeWithAnimation;
    public static final C475170IdU Companion = new Object() { // from class: X.0IdU
    };
    public static final AtomicInteger CREATE_ORDER = new AtomicInteger(0);

    public boolean com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void dispatchKeyDown(int i, KeyEvent keyEvent) {
    }

    public boolean enableFullScreenSlide() {
        return false;
    }

    public abstract AppbrandSinglePage getPage();

    public abstract int getRenderHeight();

    public abstract RenderType getRenderType();

    public abstract int getRenderViewId();

    public abstract int getRenderWidth();

    public abstract String getRouteId();

    public abstract PageRouteParams getRouteParams();

    public abstract List<View> getShotViews();

    public boolean interceptHideKeyBoard(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    public abstract boolean isPageDomReady();

    public abstract boolean onBackPressed();

    public void onDestroy() {
        this.isDestroyed = true;
    }

    public void onKeyBoardHide() {
    }

    public void onKeyBoardShow(int i) {
    }

    public void onRouteAnimationFinish() {
        this.routeAnimationFinish = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void onViewPause() {
        this.isResumed = false;
    }

    public void onViewResume() {
        this.isResumed = true;
    }

    public abstract void sendOnAppRoute(String str);

    public abstract void setPageRender(AppbrandSinglePage appbrandSinglePage);

    public void setRenderOverScrollMode(int i) {
    }

    public abstract void setupRouter();

    public abstract View targetRenderView();

    public final InterfaceC472760IZb getDebugger() {
        return this.debugger;
    }

    public final boolean getDisableScroll() {
        return this.mDisableScroll;
    }

    public final boolean getMDisableScroll() {
        return this.mDisableScroll;
    }

    public final IMiniAppContainer getMiniAppContainer() {
        return this.miniAppContainer;
    }

    public final AppbrandViewWindowBase.LoadingViewDelegate getPageLoadingDelegate() {
        return this.pageLoadingDelegate;
    }

    public final boolean getRouteAnimationFinish() {
        return this.routeAnimationFinish;
    }

    public final boolean getRouteWithAnimation() {
        return this.routeWithAnimation;
    }

    public void bindPageLoadingDelegate(AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        this.pageLoadingDelegate = loadingViewDelegate;
    }

    public void setDisableScroll(boolean z) {
        this.mDisableScroll = z;
    }

    public final void setMDisableScroll(boolean z) {
        this.mDisableScroll = z;
    }

    public final void setMiniAppContainer(IMiniAppContainer iMiniAppContainer) {
        this.miniAppContainer = iMiniAppContainer;
    }

    public final void setPageLoadingDelegate(AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        this.pageLoadingDelegate = loadingViewDelegate;
    }

    public final void setRouteAnimationFinish(boolean z) {
        this.routeAnimationFinish = z;
    }

    public final void setRouteWithAnimation(boolean z) {
        this.routeWithAnimation = z;
    }

    public void bindMiniAppContainer(IMiniAppContainer miniAppContainer) {
        Intrinsics.checkNotNullParameter(miniAppContainer, "miniAppContainer");
        this.miniAppContainer = miniAppContainer;
    }

    public static boolean com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseRenderView baseRenderView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseRenderView.com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseRenderView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ren.ren1.ba.BaseRenderView", "com_bytedance_bdp_app_miniapp_render_renderer_base_BaseRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRenderView(BdpAppContext mApp, InterfaceC472760IZb debugger, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        super(mApp.getApplicationContext());
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        Intrinsics.checkNotNullParameter(debugger, "debugger");
        this.mApp = mApp;
        this.debugger = debugger;
        this.pageLoadingDelegate = loadingViewDelegate;
    }
}
