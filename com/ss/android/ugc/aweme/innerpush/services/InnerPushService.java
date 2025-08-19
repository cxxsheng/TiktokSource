package com.ss.android.ugc.aweme.innerpush.services;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.InAppInnerPushChecker;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushGlobalSettings;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushIgnoreCheckSituations;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.banner.normativeness.MarketingBanner;
import com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner;
import com.ss.android.ugc.aweme.innerpush.banner.widget.GeneralInnerPushWidget;
import com.ss.android.ugc.aweme.innerpush.banner.widget.GeneralInnerPushWidgetNB;
import com.ss.android.ugc.aweme.innerpush.manager.BannerWindowFactory;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushHandleCenter;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushRequestManager;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.InnerPushBackOffInterceptor;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushAccessPopViewMonitor;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushTechMobUtils;
import com.ss.android.ugc.aweme.innerpush.pull.InnerPushPullManager;
import com.ss.android.ugc.aweme.innerpush.tools.ColdBootHelper;
import com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper;
import com.ss.android.ugc.aweme.innerpush.tools.StateCallbackManager;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class InnerPushService implements IInnerPushService {
    public static volatile InnerPushService singletonServiceImplInstanceOfSPI;

    public static InnerPushService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (InnerPushService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new InnerPushService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean useNormativeBanner() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public long FirstFrameFinishTime() {
        return ColdBootHelper.getFirstFrameFinishedTime();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowAssembleNotification() {
        return InAppInnerPushChecker.INSTANCE.checkShowAssembleNotification();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowNotification() {
        return InAppInnerPushChecker.INSTANCE.checkShowNotification();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public InnerPushMessageStateCallback getMessageStateCallback() {
        return StateCallbackManager.INSTANCE.getCallback();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public List<String> getRegisteredInnerPushHandlers() {
        return InnerPushManager.INSTANCE.getRegisteredInnerPushHandlers();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean hasFirstFrameFinish() {
        return ColdBootHelper.getFirstFrameFinished();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void hideShowingInnerPush() {
        InnerPushRequestManager.INSTANCE.hideShowingInnerPush();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean isGlobalOpen() {
        return InnerPushGlobalSettings.INSTANCE.isGlobalOpen();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean isInnerPushShowing() {
        return InnerPushRequestManager.INSTANCE.isInnerPushShowing();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void removeAllInnerPushByForce() {
        InnerPushRequestManager.INSTANCE.removeAllInnerPushByForce();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult shouldAddToAssembleList() {
        return InAppInnerPushChecker.INSTANCE.shouldAddToAssembleList();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void onFirstFrameFinish() {
        ColdBootHelper.onFirstFrameFinished();
        preload(AFLambdaS309S0000000_12.get$arr$(284));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void initInnerPushPitaya(boolean z) {
        InnerPushPullManager.INSTANCE.initInnerPushPitaya(z);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void setInnerPushMessageStateChangeCallback(InnerPushMessageStateCallback innerPushMessageStateCallback) {
        StateCallbackManager.INSTANCE.setCallback(innerPushMessageStateCallback);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void setNeedHandlerListener(Function0<Unit> function0) {
        InnerPushManager.INSTANCE.setNeedHandlerListener(function0);
    }

    public static IInnerPushService createIInnerPushServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInnerPushService.class, z);
        if (serviceFromMap != null) {
            return (IInnerPushService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowAssembleNotification(InnerPushIgnoreCheckSituations... ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        return InAppInnerPushChecker.INSTANCE.checkShowAssembleNotification(ignoreCheckSituations);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowNotification(InnerPushIgnoreCheckSituations... ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        return InAppInnerPushChecker.INSTANCE.checkShowNotification(ignoreCheckSituations);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public BaseBannerViewNormative getGeneralInnerPushWidgetNB(IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new GeneralInnerPushWidgetNB(handler);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void registerInnerPushHandler(AbsBaseInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InnerPushManager.INSTANCE.registerPushHandler(handler);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void registerOnInnerPushStateChangeListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InnerPushRequestManager.INSTANCE.registerOnInnerPushShowListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void removeInnerPushByType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InnerPushRequestManager.INSTANCE.removeInnerPushByType(type);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult shouldAddToAssembleList(InnerPushIgnoreCheckSituations... ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        return InAppInnerPushChecker.INSTANCE.shouldAddToAssembleList(ignoreCheckSituations);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void unregisterInnerPushHandler(AbsBaseInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InnerPushManager.INSTANCE.unregisterPushHandler(handler);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void unregisterOnInnerPushStateChangeListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InnerPushRequestManager.INSTANCE.unregisterOnInnerPushShowListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void preload(final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!hasFirstFrameFinish()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "preload before first frame, skip", null);
        } else {
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.services.InnerPushService.preload.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    callback.invoke();
                    InnerPushHandleCenter.INSTANCE.init();
                    InnerPushRequestManager.INSTANCE.init();
                    InnerPushManager.INSTANCE.init();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void reportBannerClickedToCenter(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (TextUtils.isEmpty(id)) {
            return;
        }
        InnerPushBackOffInterceptor.INSTANCE.updateBannerStatus(id, "click");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public BaseBannerView getDefaultInnerPushWidget(IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if ((handler instanceof AbsBaseInnerPushHandler) && BannerPlatformExp.INSTANCE.accessedPlatform(((AbsBaseInnerPushHandler) handler).getLastShowMsg())) {
            return new GeneralInnerPushWidgetNB(handler);
        }
        return new GeneralInnerPushWidget();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public String addInnerPushRequest(InnerPushRequest request, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return InnerPushRequestManager.INSTANCE.addInnerPushRequest(request, handler);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void bindAvatarImage(View view, String imageUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        if (!(view instanceof SimpleDraweeView)) {
            return;
        }
        ImFrescoHelper.bindAvatar((SimpleDraweeView) view, imageUrl, false, "innerpush");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public IBannerWindow getCallingPushBannerWindow(BannerWindowConfig config, BannerInfo bannerInfo) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        return BannerWindowFactory.Companion.showCallingPushBannerWindow(config, bannerInfo);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public BaseNormativeBanner buildNotmativeBanner(Context context, String bannerStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerStyle, "bannerStyle");
        if (!Intrinsics.areEqual(bannerStyle, "coupon") && !Intrinsics.areEqual(bannerStyle, "activity")) {
            if (InnerPushOptExp.INSTANCE.optContentView()) {
                return NormativeBanner.Companion.obtain();
            }
            return new NormativeBanner();
        }
        return new MarketingBanner();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void logInnerPush(InnerPushMobParams innerPushParams, InnerPushMessage innerPushMessage) {
        String actionType;
        Intrinsics.checkNotNullParameter(innerPushParams, "innerPushParams");
        logInnerPush("inner_push", innerPushParams, innerPushMessage);
        if (!TextUtils.isEmpty(innerPushParams.getBannerRequestId()) && !TextUtils.isEmpty(innerPushParams.getActionType()) && (actionType = innerPushParams.getActionType()) != null && StringsKt__StringsKt.contains$default((CharSequence) actionType, (CharSequence) "click", false, 2, (Object) null)) {
            InnerPushBackOffInterceptor innerPushBackOffInterceptor = InnerPushBackOffInterceptor.INSTANCE;
            String bannerRequestId = innerPushParams.getBannerRequestId();
            Intrinsics.checkNotNull(bannerRequestId);
            innerPushBackOffInterceptor.updateBannerStatus(bannerRequestId, "click");
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void showLocalInnerPush(InnerPushConfig pushConfig, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(pushConfig, "pushConfig");
        Intrinsics.checkNotNullParameter(handler, "handler");
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(pushConfig.getBannerView(), pushConfig.getBannerInfo(), pushConfig.getBusinessType());
        bannerWindowConfig.setShowDuration(pushConfig.getDuration());
        bannerWindowConfig.setCanSlideUp(pushConfig.getCanSlideUp());
        InnerPushRequest innerPushRequest = new InnerPushRequest(pushConfig.getBusinessType(), pushConfig.getPriority(), bannerWindowConfig, pushConfig.getKickPolicy(), null, pushConfig.isEnableToDisplay());
        innerPushRequest.setForceUseDialogWindow(pushConfig.isForceUseDialogWindow());
        innerPushRequest.setEvadeGlobalDialog(pushConfig.isEvadeGlobalDialog());
        innerPushRequest.setIgnoreCheckNotLogin(pushConfig.isIgnoreCheckNotLogin());
        addInnerPushRequest(innerPushRequest, handler);
        InnerPushTechMobUtils innerPushTechMobUtils = InnerPushTechMobUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inapp_push/");
        sb.append(pushConfig.getBusinessType());
        innerPushTechMobUtils.reportInAppPushArrive(StringBuilderCache.release(sb), "client", pushConfig.getBusinessType());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void mobAccessPopViewMonitor(boolean z, boolean z2, int i) {
        InnerPushAccessPopViewMonitor.INSTANCE.report(z, z2, i);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void logInnerPush(final String customEvent, final InnerPushMobParams innerPushParams, final InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(customEvent, "customEvent");
        Intrinsics.checkNotNullParameter(innerPushParams, "innerPushParams");
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.services.InnerPushService.logInnerPush.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                InnerPushBizMobUtils.INSTANCE.logInnerPush(customEvent, innerPushParams, innerPushMessage);
                String actionType = innerPushParams.getActionType();
                if (actionType != null) {
                    InnerPushTechMobUtils.INSTANCE.reportInAppPushAction(innerPushMessage, actionType, innerPushParams.getExtra());
                    InnerPushPerformanceMonitor.INSTANCE.reportPushUserAction(actionType, null);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void reportImChatPushPerformance(Message message, String stage, long j, CheckResult checkResult, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stage, "stage");
        InnerPushPerformanceMonitor.INSTANCE.reportImChatPushPerformance(message, stage, j, checkResult, innerPushMessage);
    }
}
