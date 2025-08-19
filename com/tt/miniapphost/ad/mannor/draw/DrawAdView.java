package com.tt.miniapphost.ad.mannor.draw;

import X.C0XNL;
import X.C496920JTz;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.model.DrawAdViewModel;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.ScreenVisibilityDetector;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DrawAdView extends FrameLayout implements DrawAdManager.Callback, ScreenVisibilityDetector.OnScreenVisibilityChangedListener {
    public final int enableBackgroundPlayDetect;
    public final boolean enableSlideDetect2;
    public final boolean enableSlideDetect3;
    public boolean isVisibleInScreenOld;
    public ViewTreeObserver.OnGlobalLayoutListener listener;
    public final DrawAdComponent mComponent;
    public final DrawAdManager mDrawAdViewManager;
    public DrawAdViewModel mDrawAdViewModel;
    public final AbsoluteLayout mParentView;
    public final int mTouchSlop;
    public final AtomicBoolean onEnterOrOnLeaveScreen;

    public boolean com_tt_miniapphost_ad_mannor_draw_DrawAdView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void onPageStop() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapphost_ad_mannor_draw_DrawAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.ad.context.AdContext
    public BdpAppContext getAppContext() {
        return this.mComponent.getMiniAppContext();
    }

    private void onEnterScreen() {
        DrawAdManager drawAdManager;
        if ((this.enableSlideDetect2 || this.onEnterOrOnLeaveScreen.compareAndSet(false, true)) && (drawAdManager = this.mDrawAdViewManager) != null) {
            drawAdManager.onEnterScreen();
        }
    }

    private void onLeaveScreen() {
        DrawAdManager drawAdManager;
        if ((this.enableSlideDetect2 || this.onEnterOrOnLeaveScreen.compareAndSet(true, false)) && (drawAdManager = this.mDrawAdViewManager) != null) {
            drawAdManager.onLeaveScreen();
        }
    }

    public void onDestroy() {
        if (this.listener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(getViewTreeObserver(), this.listener);
        }
        DrawAdManager drawAdManager = this.mDrawAdViewManager;
        if (drawAdManager != null) {
            drawAdManager.onDestroy();
        }
    }

    public void onPagePause() {
        int i;
        if (this.listener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(getViewTreeObserver(), this.listener);
        }
        DrawAdManager drawAdManager = this.mDrawAdViewManager;
        if (drawAdManager != null && (i = this.enableBackgroundPlayDetect) > 0) {
            drawAdManager.onPagePause(i);
        }
    }

    public void onPageResume() {
        if (this.listener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this.listener);
        }
        DrawAdManager drawAdManager = this.mDrawAdViewManager;
        if (drawAdManager != null && this.enableBackgroundPlayDetect > 0) {
            drawAdManager.onPageResume();
        }
    }

    public void updateDrawAdViewVisible() {
        if (!this.mDrawAdViewModel.isHide) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        boolean z;
        boolean z2 = true;
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.isVisibleInScreenOld != z) {
            this.isVisibleInScreenOld = z;
        } else {
            z2 = false;
        }
        boolean zIsShowFullInScreen = isShowFullInScreen();
        if (z2) {
            if (z) {
                if (zIsShowFullInScreen) {
                    onEnterScreen();
                    return;
                }
                return;
            }
            onLeaveScreen();
            return;
        }
        if (this.enableSlideDetect3 && !isShowInScreen()) {
            onLeaveScreen();
        } else {
            if (!zIsShowFullInScreen) {
                return;
            }
            onEnterScreen();
        }
    }

    public boolean isShowInScreen() {
        Rect rect = new Rect();
        getLocalVisibleRect(rect);
        if (isWithin(rect.right - rect.left, 0) || isWithin(rect.bottom - rect.top, 0) || !ScreenVisibilityDetector.isShowInScreen(this)) {
            return false;
        }
        return true;
    }

    public boolean isShowFullInScreen() {
        if (getVisibility() != 0 || getHeight() == 0 || getWidth() == 0) {
            return false;
        }
        Rect rect = new Rect();
        getLocalVisibleRect(rect);
        if (!isWithin(rect.left, 0) || !isWithin(rect.right, getMeasuredWidth())) {
            return false;
        }
        if (isWithin(rect.top, 0) && isWithin(rect.bottom, getMeasuredHeight())) {
            return true;
        }
        if (rect.top > 0 && rect.bottom < getMeasuredHeight()) {
            return true;
        }
        if (!isWithin(rect.top, 0) || !isWithin(rect.bottom, getCanDrawWindowHeightPx(getAppContext(), this.mDrawAdViewModel))) {
            return false;
        }
        return true;
    }

    private void callbackNotSupport(WebEventCallback webEventCallback) {
        callbackFailure(webEventCallback, "feature is not supported in app", 87, "D");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void callbackSuccess(WebEventCallback webEventCallback) {
        if (webEventCallback == null) {
            return;
        }
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JsonBuilder(webEventCallback.buildErrorMsg("ok")).build()));
    }

    public void doAddView(final DrawAdViewModel drawAdViewModel, final String str) {
        BdpPool.postMain(new Runnable() { // from class: X.0JTx
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$doAddView$1(drawAdViewModel, str);
            }
        });
    }

    public boolean isWithin(int i, int i2) {
        int i3 = this.mTouchSlop;
        if (i2 - i3 <= i && i <= i2 + i3) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.view.ScreenVisibilityDetector.OnScreenVisibilityChangedListener
    public void onScreenVisibilityChanged(View view, boolean z) {
        if (this.mDrawAdViewManager != null && !z) {
            onLeaveScreen();
        }
    }

    public static boolean com_tt_miniapphost_ad_mannor_draw_DrawAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DrawAdView drawAdView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(drawAdView.com_tt_miniapphost_ad_mannor_draw_DrawAdView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, drawAdView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.dra52", "com_tt_miniapphost_ad_mannor_draw_DrawAdView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private int getCanDrawWindowHeightPx(BdpAppContext bdpAppContext, DrawAdViewModel drawAdViewModel) {
        AppbrandSinglePage page;
        int renderHeight;
        int screenHeight = UIUtils.getScreenHeight(bdpAppContext.getApplicationContext());
        WebViewManager.IRender render = ((WebViewManager) bdpAppContext.getService(WebViewManager.class)).getRender(drawAdViewModel.webviewId);
        if (render != null && (page = render.getPage()) != null && (renderHeight = page.getRenderHeight()) != 0) {
            return renderHeight;
        }
        return screenHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doAddView$1(DrawAdViewModel drawAdViewModel, String str) {
        updateDrawAdViewVisible();
        this.isVisibleInScreenOld = !this.mDrawAdViewModel.isHide;
        this.mParentView.addView(this);
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams).width = drawAdViewModel.width;
        ((ViewGroup.LayoutParams) layoutParams).height = drawAdViewModel.height;
        int webScrollX = drawAdViewModel.left;
        int webScrollY = drawAdViewModel.top;
        if (!drawAdViewModel.isInScrollView) {
            webScrollX -= this.mParentView.getWebScrollX();
            webScrollY -= this.mParentView.getWebScrollY();
        }
        layoutParams.x = webScrollX;
        layoutParams.y = webScrollY;
        requestLayout();
        if (this.mDrawAdViewManager != null) {
            BdpAppContext appContext = getAppContext();
            String str2 = drawAdViewModel.unitId;
            int componentId = this.mComponent.getComponentId();
            DrawAdManager drawAdManager = this.mDrawAdViewManager;
            AdEventServiceImpl.drawAdShowEndSuccess(appContext, str2, componentId, str, drawAdManager.hasRequestCache, drawAdManager.hasPreloadCache);
        }
    }

    public void updateView(ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        BdpLogger.d("DrawAdView", "updateView ", paramsProvider);
        DrawAdViewModel drawAdViewModel = this.mDrawAdViewModel;
        if (drawAdViewModel == null) {
            callbackFailure(webEventCallback, "internal error", 91, "F");
            return;
        }
        drawAdViewModel.update(getAppContext(), paramsProvider);
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) getLayoutParams();
        DrawAdViewModel drawAdViewModel2 = this.mDrawAdViewModel;
        int webScrollX = drawAdViewModel2.left;
        int webScrollY = drawAdViewModel2.top;
        if (!drawAdViewModel2.isInScrollView) {
            webScrollX -= this.mParentView.getWebScrollX();
            webScrollY -= this.mParentView.getWebScrollY();
        }
        layoutParams.x = webScrollX;
        layoutParams.y = webScrollY;
        updateDrawAdViewVisible();
        requestLayout();
        callbackSuccess(webEventCallback);
    }

    public DrawAdView(AbsoluteLayout absoluteLayout, DrawAdComponent drawAdComponent) {
        boolean z;
        boolean z2;
        super(drawAdComponent.getMiniAppContext().getCurrentActivity());
        this.isVisibleInScreenOld = false;
        this.onEnterOrOnLeaveScreen = new AtomicBoolean(false);
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledPagingTouchSlop();
        Context context = getContext();
        Settings settings = Settings.BDP_BIZ_CUSTOM_XCONFIG_RECORD;
        if (SettingsDAO.getInt(context, 0, settings, Settings.BdpBizCustomXconfigRecord.SLIDE_DETECT_2) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.enableSlideDetect2 = z;
        if (SettingsDAO.getInt(getContext(), 1, settings, Settings.BdpBizCustomXconfigRecord.SLIDE_DETECT_3) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableSlideDetect3 = z2;
        this.enableBackgroundPlayDetect = SettingsDAO.getInt(getContext(), 0, settings, Settings.BdpBizCustomXconfigRecord.BACKGROUND_PLAY_DETECT);
        this.mParentView = absoluteLayout;
        this.mComponent = drawAdComponent;
        DrawAdManager drawAdManagerCreateDrawAdManager = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).createDrawAdManager(this, drawAdComponent.getComponentId());
        this.mDrawAdViewManager = drawAdManagerCreateDrawAdManager;
        if (drawAdManagerCreateDrawAdManager != null) {
            this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0JTy
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.a.lambda$new$0();
                }
            };
        }
    }

    public void addView(ParamsProvider paramsProvider, final WebEventCallback webEventCallback) {
        BdpLogger.d("DrawAdView", "addView ", paramsProvider);
        final DrawAdViewModel drawAdViewModel = new DrawAdViewModel(getAppContext(), paramsProvider);
        final AdEventService adEventService = (AdEventService) BdpManager.getInst().getService(AdEventService.class);
        adEventService.drawAdShowStart(getAppContext(), drawAdViewModel.unitId, this.mComponent.getComponentId());
        if (ProcessUtil.isMainProcess(getContext())) {
            adEventService.drawAdShowEndFail(getAppContext(), drawAdViewModel.unitId, this.mComponent.getComponentId(), "none", 1006, "The process does not support advertising", -1, -1);
            callbackFailure(webEventCallback, "The process does not support advertising", 1, "F");
            return;
        }
        this.mDrawAdViewModel = drawAdViewModel;
        BdpAdDependService bdpAdDependService = (BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class);
        BdpAppContext appContext = getAppContext();
        AdType adType = AdType.APP_DRAW_AD;
        if (!bdpAdDependService.isSupportAd(appContext, adType)) {
            BdpLogger.e("DrawAdView", "callbackNotSupport, isSupportAd is false");
            callbackNotSupport(webEventCallback);
            adEventService.drawAdShowEndFail(getAppContext(), drawAdViewModel.unitId, this.mComponent.getComponentId(), "none", 1003, "feature is not supported in app", -1, -1);
            return;
        }
        DrawAdManager drawAdManager = this.mDrawAdViewManager;
        if (drawAdManager == null) {
            BdpLogger.e("DrawAdView", "callbackNotSupport, mDrawAdViewManager is null");
            callbackNotSupport(webEventCallback);
            adEventService.drawAdShowEndFail(getAppContext(), drawAdViewModel.unitId, this.mComponent.getComponentId(), "none", 1003, "mAdViewManager == null", -1, -1);
            return;
        }
        final int i = drawAdManager.hasRequestCache;
        final int i2 = drawAdManager.hasPreloadCache;
        AdResultModel adResultModelCheckAdUnitId = ((AdContextService) getAppContext().getService(AdContextService.class)).checkAdUnitId(drawAdViewModel.unitId, adType);
        if (!adResultModelCheckAdUnitId.isValid) {
            callbackFailure(webEventCallback, adResultModelCheckAdUnitId.message, adResultModelCheckAdUnitId.errorCode, adResultModelCheckAdUnitId.errType);
            adEventService.drawAdShowEndFail(getAppContext(), drawAdViewModel.unitId, this.mComponent.getComponentId(), "none", adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message, i, i2);
        } else {
            this.mDrawAdViewManager.addDrawAdViewAsync(this, drawAdViewModel, new DrawAdManager.CreateDrawAdCallback() { // from class: com.tt.miniapphost.ad.mannor.draw.DrawAdView.1
                @Override // com.tt.miniapp.ad.manager.DrawAdManager.CreateDrawAdCallback
                public void onViewCreated(View view, String str) {
                    DrawAdView.this.doAddView(drawAdViewModel, str);
                    DrawAdView.this.callbackSuccess(webEventCallback);
                }

                @Override // com.tt.miniapp.ad.manager.DrawAdManager.CreateDrawAdCallback
                public void onError(int i3, String str) {
                    BdpLogger.e("DrawAdView", "addDrawAdViewAsync error");
                    adEventService.drawAdShowEndFail(DrawAdView.this.getAppContext(), drawAdViewModel.unitId, DrawAdView.this.mComponent.getComponentId(), "none", i3, str, i, i2);
                    DrawAdView.this.callbackFailure(webEventCallback, str, i3, "F");
                }
            });
        }
    }

    @Override // com.tt.miniapp.ad.manager.DrawAdManager.Callback
    public void onDrawAdStateChange(String str, int i, String str2, String str3) {
        if (this.mDrawAdViewModel != null && this.mComponent != null) {
            C496920JTz c496920JTz = new C496920JTz();
            c496920JTz.LIZ.put("componentId", this.mDrawAdViewModel.embedId);
            c496920JTz.LIZ.put("state", str);
            if ("error".equals(str)) {
                c496920JTz.LIZ.put("errorCode", Integer.valueOf(i));
                c496920JTz.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
                c496920JTz.LIZ.put("errorType", str3);
            }
            this.mComponent.publishEventToWebView("onDrawAdStateChange", new BdpCpApiInvokeParam(c496920JTz.LIZ).toJson().toString());
        }
    }

    public void callbackFailure(WebEventCallback webEventCallback, String str, int i, String str2) {
        BdpLogger.e("DrawAdView", BgAudioManagerClient.API_CALLBACK_ERRMSG, str, "errCode", Integer.valueOf(i));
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
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.man1.dra3.dra52", "cal1fai1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DrawAdView", e.getMessage());
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(" ");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strRelease);
        jsonBuilder.put("errorCode", Integer.valueOf(i));
        jsonBuilder.put("errorType", str2);
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }
}
