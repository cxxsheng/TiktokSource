package com.tt.miniapphost.ad.banner;

import X.C0XNL;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder.OnBannerAdStateChangeApiInvokeParamBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.model.AdViewModel;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.view.ScreenVisibilityDetector;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import defpackage.v2;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AdContainerView extends FrameLayout implements AdViewManager.Callback, ScreenVisibilityDetector.OnScreenVisibilityChangedListener {
    public boolean isRequestAdSuccess;
    public AdViewManager mAdViewManager;
    public AdViewModel mAdViewModel;
    public AdContainerComponent mComponent;
    public Handler mHandler;
    public volatile long mLastRequestTime;
    public AbsoluteLayout mParentView;
    public int mViewId;

    public boolean com_tt_miniapphost_ad_banner_AdContainerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapphost_ad_banner_AdContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager.Callback
    public AdViewModel getAdViewModel() {
        return this.mAdViewModel;
    }

    @Override // com.tt.miniapp.ad.context.AdContext
    public BdpAppContext getAppContext() {
        return this.mComponent.getMiniAppContext();
    }

    private boolean canRefreshAd() {
        AdViewManager adViewManager = this.mAdViewManager;
        if (adViewManager != null && adViewManager.canRefreshAd()) {
            return true;
        }
        return false;
    }

    public void onViewPause() {
        stopTimerIfNecessary();
        this.mAdViewManager.onPauseAdView();
    }

    private void stopTimerIfNecessary() {
        Handler handler;
        if (canRefreshAd() && (handler = this.mHandler) != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.mHandler = null;
        }
    }

    public void handleTimer() {
        AdViewModel adViewModel;
        if (!canRefreshAd()) {
            return;
        }
        if (this.isRequestAdSuccess && (adViewModel = this.mAdViewModel) != null && !adViewModel.isHide) {
            startTimerIfNecessary(adViewModel.adIntervals);
        } else {
            stopTimerIfNecessary();
        }
    }

    public void onViewResume() {
        if (this.mAdViewModel == null) {
            return;
        }
        if (canRefreshAd() && Math.abs(System.currentTimeMillis() - this.mLastRequestTime) > 30000) {
            requestAd(null);
        }
        handleTimer();
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager.Callback
    public void onCloseAdContainer() {
        setAdContainerVisible(false);
        if (this.mAdViewModel != null && this.mComponent != null) {
            OnBannerAdStateChangeApiInvokeParamBuilder onBannerAdStateChangeApiInvokeParamBuilderCreate = OnBannerAdStateChangeApiInvokeParamBuilder.create();
            onBannerAdStateChangeApiInvokeParamBuilderCreate.adUnitId(this.mAdViewModel.unitId);
            onBannerAdStateChangeApiInvokeParamBuilderCreate.state("close");
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put("viewId", Integer.valueOf(this.mViewId));
            onBannerAdStateChangeApiInvokeParamBuilderCreate.data(jsonBuilder.build());
            this.mComponent.publishEventToWebView("onBannerAdStateChange", onBannerAdStateChangeApiInvokeParamBuilderCreate.build().toJson().toString());
            ((NativeComponentService) this.mComponent.getMiniAppContext().getService(NativeComponentService.class)).destroyComponent(this.mViewId, null);
        }
    }

    public void removeView(WebEventCallback webEventCallback) {
        stopTimerIfNecessary();
    }

    private void setAdViewVisible(boolean z) {
        AdViewManager adViewManager = this.mAdViewManager;
        if (adViewManager != null) {
            adViewManager.setAdViewVisible(z);
        }
    }

    private void updateAdViewVisible(boolean z) {
        AdViewManager adViewManager = this.mAdViewManager;
        if (adViewManager != null) {
            adViewManager.updateAdViewVisible(z);
        }
    }

    private void setAdContainerVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void requestAd(final WebEventCallback webEventCallback) {
        AdRequestCallback adRequestCallback;
        this.mLastRequestTime = System.currentTimeMillis();
        AdViewManager adViewManager = this.mAdViewManager;
        if (adViewManager != null) {
            if (webEventCallback == null) {
                adRequestCallback = null;
            } else {
                adRequestCallback = new AdRequestCallback() { // from class: com.tt.miniapphost.ad.banner.AdContainerView.2
                    @Override // com.tt.miniapp.ad.callback.AdRequestCallback
                    public void onSuccess(int i, int i2) {
                        AdContainerView.this.callbackSuccess(webEventCallback, i, i2);
                        AdContainerView adContainerView = AdContainerView.this;
                        adContainerView.isRequestAdSuccess = true;
                        adContainerView.handleTimer();
                    }

                    @Override // com.tt.miniapp.ad.callback.AdRequestCallback
                    public void onFailure(int i, String str, int i2, String str2) {
                        AdContainerView.this.callbackFailure(webEventCallback, i, 21101, str, i2, str2);
                    }
                };
            }
            adViewManager.requestAd(adRequestCallback);
        }
    }

    private void startTimerIfNecessary(int i) {
        if (!canRefreshAd()) {
            return;
        }
        stopTimerIfNecessary();
        if (i <= 0) {
            return;
        }
        if (i < 30) {
            i = 30;
        }
        final long j = i * 1000;
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "AdContainerView_startTimerIfNecessary_mHandler");
        this.mHandler = bdpHandler;
        bdpHandler.postDelayed(new Runnable() { // from class: com.tt.miniapphost.ad.banner.AdContainerView.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdContainerView.this.requestAd(null);
                Handler handler = AdContainerView.this.mHandler;
                if (handler != null) {
                    handler.postDelayed(this, j);
                }
            }
        }, j);
    }

    public void doAddView(AdViewModel adViewModel) {
        this.mParentView.addView(this);
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) getLayoutParams();
        AdViewModel adViewModel2 = this.mAdViewModel;
        if (adViewModel2.hasPosition) {
            ((ViewGroup.LayoutParams) layoutParams).width = adViewModel2.width;
            ((ViewGroup.LayoutParams) layoutParams).height = adViewModel2.height;
            int webScrollX = adViewModel2.left;
            int webScrollY = adViewModel2.top;
            if (!adViewModel2.isInScrollView && !adViewModel2.isFixed) {
                webScrollX -= this.mParentView.getWebScrollX();
                webScrollY -= this.mParentView.getWebScrollY();
            }
            layoutParams.x = webScrollX;
            layoutParams.y = webScrollY;
        }
        if (adViewModel.hasZIndex) {
            layoutParams.zIndex = adViewModel.zIndex;
        }
        if (adViewModel.hasFixed) {
            layoutParams.isFixed = adViewModel.isFixed;
        }
        if (!adViewModel.isPangleBanner()) {
            setAdContainerVisible(false);
            setAdViewVisible(false);
        }
        requestLayout();
        BdpAppContext appContext = getAppContext();
        String type = this.mAdViewModel.getType();
        AdViewModel adViewModel3 = this.mAdViewModel;
        AdEventServiceImpl.appAdCreateSuccess(appContext, type, adViewModel3.unitId, Boolean.valueOf(adViewModel3.isPangleBanner()));
    }

    @Override // com.tt.miniapp.view.ScreenVisibilityDetector.OnScreenVisibilityChangedListener
    public void onScreenVisibilityChanged(View view, boolean z) {
        AdViewManager adViewManager = this.mAdViewManager;
        if (adViewManager != null) {
            if (z) {
                adViewManager.onEnterScreen();
            } else {
                adViewManager.onLeaveScreen();
            }
        }
    }

    @Override // com.tt.miniapp.ad.manager.AdViewManager.Callback
    public void onUpdateAdContainer(int i, int i2) {
        AdViewModel adViewModel = this.mAdViewModel;
        adViewModel.width = i;
        adViewModel.height = i2;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        AdViewModel adViewModel2 = this.mAdViewModel;
        layoutParams.width = adViewModel2.width;
        layoutParams.height = adViewModel2.height;
        setAdContainerVisible(!adViewModel2.isHide);
        requestLayout();
    }

    public static boolean com_tt_miniapphost_ad_banner_AdContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AdContainerView adContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(adContainerView.com_tt_miniapphost_ad_banner_AdContainerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, adContainerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ban.adc14", "com_tt_miniapphost_ad_banner_AdContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void addView(ParamsProvider paramsProvider, final WebEventCallback webEventCallback) {
        BdpLogger.d("AdView", "addView ", paramsProvider);
        final AdViewModel adViewModel = new AdViewModel(paramsProvider);
        AdEventServiceImpl.appAdCreate(getAppContext(), adViewModel.getType(), adViewModel.unitId, Boolean.valueOf(adViewModel.isPangleBanner()));
        if (!adViewModel.isValid()) {
            AdEventServiceImpl.appAdCreateFail(getAppContext(), adViewModel.getType(), adViewModel.unitId, 1001, "The adUnitId is empty", Boolean.valueOf(adViewModel.isPangleBanner()));
            callbackFailure(webEventCallback, 1001, 20000, "The adUnitId is empty", 2, "D");
            return;
        }
        this.mAdViewModel = adViewModel;
        if (adViewModel.isPangleBanner()) {
            BdpAdDependService bdpAdDependService = (BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class);
            BdpAppContext appContext = getAppContext();
            AdType adType = AdType.APP_PANGLE_BANNER;
            if (!bdpAdDependService.isSupportAd(appContext, adType)) {
                BdpLogger.e("AdView", "callbackNotSupport, isSupportAd is false");
                callbackNotSupport(Boolean.TRUE, adViewModel, webEventCallback);
                return;
            } else {
                if (this.mAdViewManager == null) {
                    BdpLogger.e("AdView", "callbackNotSupport, mAdViewManager is null");
                    callbackNotSupport(Boolean.TRUE, adViewModel, webEventCallback);
                    return;
                }
                AdResultModel adResultModelCheckAdUnitId = ((AdContextService) getAppContext().getService(AdContextService.class)).checkAdUnitId(adViewModel.unitId, adType);
                if (!adResultModelCheckAdUnitId.isValid) {
                    callbackFailure(webEventCallback, adResultModelCheckAdUnitId.code, 21101, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
                    AdEventServiceImpl.appAdCreateFail(getAppContext(), adViewModel.getType(), adViewModel.unitId, adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, Boolean.TRUE);
                    return;
                } else {
                    this.mAdViewManager.addAdViewAsync(this, new AdViewManager.CreateAdViewCallback() { // from class: com.tt.miniapphost.ad.banner.AdContainerView.1
                        @Override // com.tt.miniapp.ad.manager.AdViewManager.CreateAdViewCallback
                        public void onError(int i, String str) {
                            BdpLogger.e("AdView", "addAdViewAsync error");
                            AdEventServiceImpl.appAdCreateFail(AdContainerView.this.getAppContext(), adViewModel.getType(), adViewModel.unitId, i, str, Boolean.TRUE);
                            AdContainerView.this.callbackFailure(webEventCallback, i, str);
                        }

                        @Override // com.tt.miniapp.ad.manager.AdViewManager.CreateAdViewCallback
                        public void onViewCreated(View view, int i, int i2) {
                            AdContainerView adContainerView = AdContainerView.this;
                            AdViewModel adViewModel2 = adContainerView.mAdViewModel;
                            adViewModel2.width = i;
                            adViewModel2.height = i2;
                            adContainerView.doAddView(adViewModel);
                            AdContainerView.this.callbackSuccess(webEventCallback, i, i2);
                        }
                    });
                    return;
                }
            }
        }
        AdViewManager adViewManager = this.mAdViewManager;
        if (adViewManager != null && adViewManager.addAdView(this)) {
            doAddView(adViewModel);
            requestAd(webEventCallback);
        } else {
            callbackNotSupport(Boolean.FALSE, adViewModel, webEventCallback);
        }
    }

    public void updateView(ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        BdpLogger.d("AdView", "updateView ", paramsProvider);
        AdViewModel adViewModel = this.mAdViewModel;
        if (adViewModel == null) {
            callbackFailure(webEventCallback, 1003, 10402, "internal error", 91, "F");
            return;
        }
        boolean z = adViewModel.isHide;
        if (!adViewModel.update(paramsProvider)) {
            callbackFailure(webEventCallback, 1001, 20000, "adUnitId is empty", 1, "D");
            return;
        }
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) getLayoutParams();
        AdViewModel adViewModel2 = this.mAdViewModel;
        if (adViewModel2.hasPosition) {
            int webScrollX = adViewModel2.left;
            int webScrollY = adViewModel2.top;
            if (!adViewModel2.isInScrollView) {
                webScrollX -= this.mParentView.getWebScrollX();
                webScrollY -= this.mParentView.getWebScrollY();
            }
            layoutParams.x = webScrollX;
            layoutParams.y = webScrollY;
        }
        AdViewModel adViewModel3 = this.mAdViewModel;
        if (adViewModel3.hasZIndex) {
            layoutParams.zIndex = adViewModel3.zIndex;
        }
        if (adViewModel3.hasFixed) {
            layoutParams.isFixed = adViewModel3.isFixed;
        }
        setAdContainerVisible(!adViewModel3.isHide);
        updateAdViewVisible(!this.mAdViewModel.isHide);
        requestLayout();
        AdViewModel adViewModel4 = this.mAdViewModel;
        callbackSuccess(webEventCallback, adViewModel4.width, adViewModel4.height);
        if (!this.mAdViewModel.isHide) {
            if (z) {
                handleTimer();
                return;
            }
            return;
        }
        stopTimerIfNecessary();
    }

    private void callbackNotSupport(Boolean bool, AdViewModel adViewModel, WebEventCallback webEventCallback) {
        String str;
        int i;
        if (bool.booleanValue()) {
            str = "Host app does not support csj banner ad";
            i = 7;
        } else {
            str = "feature is not supported in app";
            i = 87;
        }
        AdEventServiceImpl.appAdCreateFail(getAppContext(), adViewModel.getType(), adViewModel.unitId, 1003, str, Boolean.valueOf(this.mAdViewModel.isPangleBanner()));
        callbackFailure(webEventCallback, 1003, 10301, str, i, "D");
    }

    public void callbackFailure(WebEventCallback webEventCallback, int i, String str) {
        if (str != null && str.startsWith("request ad failed:")) {
            callbackFailure(webEventCallback, i, 21100, str, 3, "F");
        } else if ("invalid template size".equals(str)) {
            callbackFailure(webEventCallback, i, 21104, str, 1, "F");
        } else {
            callbackFailure(webEventCallback, i, 21103, str, 5, "F");
        }
    }

    public void callbackSuccess(WebEventCallback webEventCallback, int i, int i2) {
        if (webEventCallback == null) {
            return;
        }
        JsonBuilder jsonBuilder = new JsonBuilder(webEventCallback.buildErrorMsg("ok"));
        JsonBuilder jsonBuilder2 = new JsonBuilder();
        jsonBuilder2.put("viewId", Integer.valueOf(this.mViewId));
        jsonBuilder2.put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(i)));
        jsonBuilder2.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(i2)));
        jsonBuilder.put("data", jsonBuilder2.build());
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }

    private void callbackInternalError(AdViewModel adViewModel, WebEventCallback webEventCallback, int i, String str) {
        callbackFailure(webEventCallback, i, 10401, str, 91, "F");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdContainerView(int i, AbsoluteLayout absoluteLayout, AdContainerComponent adContainerComponent, boolean z) {
        Context currentActivity;
        if (z) {
            currentActivity = adContainerComponent.getMiniAppContext().getApplicationContext();
        } else {
            currentActivity = adContainerComponent.getMiniAppContext().getCurrentActivity();
        }
        super(currentActivity);
        this.mLastRequestTime = 0L;
        this.isRequestAdSuccess = false;
        this.mViewId = i;
        this.mParentView = absoluteLayout;
        this.mComponent = adContainerComponent;
        this.mAdViewManager = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).createAdViewManager(this);
    }

    public void callbackFailure(WebEventCallback webEventCallback, int i, int i2, String str, int i3, String str2) {
        BdpLogger.e("AdView", BgAudioManagerClient.API_CALLBACK_ERRMSG, str, "errCode", Integer.valueOf(i), "errNo", Integer.valueOf(i2));
        if (webEventCallback == null) {
            return;
        }
        String strRelease = "";
        try {
            JSONObject jSONObjectBuildErrorMsg = webEventCallback.buildErrorMsg("fail");
            if (jSONObjectBuildErrorMsg != null && jSONObjectBuildErrorMsg.has(BgAudioManagerClient.API_CALLBACK_ERRMSG)) {
                strRelease = String.valueOf(jSONObjectBuildErrorMsg.get(BgAudioManagerClient.API_CALLBACK_ERRMSG));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ban.adc14", "cal1fai1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdView", e.getMessage());
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", Integer.valueOf(i));
        jsonBuilder.put("errNo", Integer.valueOf(i2));
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(" ");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strRelease);
        jsonBuilder.put("errorCode", Integer.valueOf(i3));
        jsonBuilder.put("errorType", str2);
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }
}
