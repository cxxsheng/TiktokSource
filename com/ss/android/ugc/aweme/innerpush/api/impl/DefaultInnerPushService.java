package com.ss.android.ugc.aweme.innerpush.api.impl;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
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
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DefaultInnerPushService implements IInnerPushService {
    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public long FirstFrameFinishTime() {
        return Long.MAX_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public String addInnerPushRequest(InnerPushRequest request, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return "";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void bindAvatarImage(View view, String imageUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public BaseNormativeBanner buildNotmativeBanner(Context context, String bannerStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerStyle, "bannerStyle");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public BaseBannerView getDefaultInnerPushWidget(IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public BaseBannerViewNormative getGeneralInnerPushWidgetNB(IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean hasFirstFrameFinish() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void hideShowingInnerPush() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void initInnerPushPitaya(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean isGlobalOpen() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean isInnerPushShowing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void logInnerPush(InnerPushMobParams innerPushParams, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(innerPushParams, "innerPushParams");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void logInnerPush(String customEvent, InnerPushMobParams innerPushParams, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(customEvent, "customEvent");
        Intrinsics.checkNotNullParameter(innerPushParams, "innerPushParams");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void mobAccessPopViewMonitor(boolean z, boolean z2, int i) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void onFirstFrameFinish() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void preload(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void registerInnerPushHandler(AbsBaseInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void registerOnInnerPushStateChangeListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void removeAllInnerPushByForce() {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void removeInnerPushByType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void reportBannerClickedToCenter(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void reportImChatPushPerformance(Message message, String stage, long j, CheckResult checkResult, InnerPushMessage innerPushMessage) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stage, "stage");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void setInnerPushMessageStateChangeCallback(InnerPushMessageStateCallback innerPushMessageStateCallback) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void setNeedHandlerListener(Function0<Unit> function0) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void showLocalInnerPush(InnerPushConfig pushConfig, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(pushConfig, "pushConfig");
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void unregisterInnerPushHandler(AbsBaseInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public void unregisterOnInnerPushStateChangeListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public boolean useNormativeBanner() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public InnerPushMessageStateCallback getMessageStateCallback() {
        return new InnerPushMessageStateCallback() { // from class: com.ss.android.ugc.aweme.innerpush.api.impl.DefaultInnerPushService.getMessageStateCallback.1
            @Override // com.ss.android.ugc.aweme.innerpush.api.callback.InnerPushMessageStateCallback
            public void onChange(InnerPushMessage innerPushMessage, InnerPushMessageStateCallback.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public List<String> getRegisteredInnerPushHandlers() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowAssembleNotification() {
        return new CheckResult(false, "service_default");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowNotification() {
        return new CheckResult(false, "service_default");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult shouldAddToAssembleList() {
        return new CheckResult(false, "service_default");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowAssembleNotification(InnerPushIgnoreCheckSituations... ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        return new CheckResult(false, "service_default");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult checkShowNotification(InnerPushIgnoreCheckSituations... ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        return new CheckResult(false, "service_default");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public CheckResult shouldAddToAssembleList(InnerPushIgnoreCheckSituations... ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        return new CheckResult(false, "service_default");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.IInnerPushService
    public IBannerWindow getCallingPushBannerWindow(BannerWindowConfig config, BannerInfo bannerInfo) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        throw new NotImplementedError(null, 1, null);
    }
}
