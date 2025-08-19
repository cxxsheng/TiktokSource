package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext;
import com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseBridgeShareRuntime<DATA, T extends BaseBridgeShareContext<DATA>> implements IApiRuntime {
    public final BdpAppContext appContext;
    public final IBridgeShareRuntimeProvider<DATA, T> provider;

    public abstract void handle(ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime
    public BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public int getRuntimeId() {
        return IApiRuntime.DefaultImpls.getRuntimeId(this);
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
    public ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        handle(apiInvokeInfo);
        return ApiInvokeResult.ASYNC_HANDLE;
    }

    public final boolean shouldIntercept(T context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"startDeviceMotionListening", "stopDeviceMotionListening", "showRevisitGuide", "checkScene", "navigateToScene", "reflectMethodSync", "reportPageTimeline", "sentryReport", "reportGameTimeline", "reportPoints", "showShareMenu", "hideShareMenu", "showDouyinOpenAuth", "startPayFacialRecognitionVerify", "startGyroscope", "stopGyroscope", "operateUDPSocketSync", "requestSubscribeFeedCard", "systemLog", "requestFeedSubscribe", "checkFeedSubscribeStatus", "getNetworkType", "operateFeedbackLog", "sendRealtimeLog", "getGameClubData"}).contains(IBridgeShareRuntimeProvider.DefaultImpls.createBridgeInvokeInfo$default(this.provider, context, null, 2, null).getApiName())) {
            return true;
        }
        return false;
    }

    public BaseBridgeShareRuntime(BdpAppContext appContext, IBridgeShareRuntimeProvider<DATA, T> provider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.appContext = appContext;
        this.provider = provider;
    }
}
