package com.tt.miniapp.component.nativeview.liveplayer.apihandler;

import X.AbstractC1795050whg;
import X.C1795060whh;
import android.view.View;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS162S1200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetLivePlayerWaterMarkApiHandler extends AbstractC1795050whg {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetLivePlayerWaterMarkApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1795050whg
    public void handleApi(final C1795060whh paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        AuthorizationService authorizationService = (AuthorizationService) getContext().getService(AuthorizationService.class);
        final String appId = getContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        authorizationService.getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.HOST_ID), null), new AppAuthorizeCallback() { // from class: com.tt.miniapp.component.nativeview.liveplayer.apihandler.SetLivePlayerWaterMarkApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("AppAuthorizeCallback", "auth deny");
                }
                SetLivePlayerWaterMarkApiHandler.this.callbackAuthDeny();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                SetLivePlayerWaterMarkApiHandler setLivePlayerWaterMarkApiHandler = SetLivePlayerWaterMarkApiHandler.this;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "auth fail";
                }
                setLivePlayerWaterMarkApiHandler.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                int iIntValue;
                View componentView;
                Intrinsics.checkNotNullParameter(result, "result");
                NativeComponentService nativeComponentService = (NativeComponentService) SetLivePlayerWaterMarkApiHandler.this.getContext().getService(NativeComponentService.class);
                if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.LIVE_PLAYER)) {
                    NativeComponentService nativeComponentService2 = (NativeComponentService) SetLivePlayerWaterMarkApiHandler.this.getContext().getService(NativeComponentService.class);
                    String str = paramParser.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.livePlayerId");
                    ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService2.getComponentViewV1(str);
                    SetLivePlayerWaterMarkApiHandler setLivePlayerWaterMarkApiHandler = SetLivePlayerWaterMarkApiHandler.this;
                    componentView = componentViewV1.getData();
                    if (componentView == null) {
                        String errMsg = componentViewV1.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        setLivePlayerWaterMarkApiHandler.callbackInternalError(errMsg);
                        return;
                    }
                } else {
                    String str2 = paramParser.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str2, "paramParser.livePlayerId");
                    Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
                    if (numMapToViewId != null) {
                        iIntValue = numMapToViewId.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    componentView = ((NativeComponentService) SetLivePlayerWaterMarkApiHandler.this.getContext().getService(NativeComponentService.class)).getComponentView(iIntValue);
                    if (componentView != null) {
                    }
                    SetLivePlayerWaterMarkApiHandler.this.callbackLivePlayerIdInvalid();
                }
                if (componentView instanceof BaseLivePlayer) {
                    AwemeService awemeService = (AwemeService) SetLivePlayerWaterMarkApiHandler.this.getContext().getService(AwemeService.class);
                    if (!awemeService.hasAwemeDepend()) {
                        SetLivePlayerWaterMarkApiHandler.this.callbackFeatureNotSupport();
                        return;
                    } else {
                        if (!awemeService.hasLogin()) {
                            SetLivePlayerWaterMarkApiHandler.this.callbackHostNotLoginError();
                            return;
                        }
                        BdpPool.postMain(new ALambdaS162S1200000_35(componentView, paramParser, AccountHelper.INSTANCE.getUserUniqueId(appId), 4));
                        SetLivePlayerWaterMarkApiHandler.this.callbackOk();
                        return;
                    }
                }
                SetLivePlayerWaterMarkApiHandler.this.callbackLivePlayerIdInvalid();
            }
        }, null);
    }
}
