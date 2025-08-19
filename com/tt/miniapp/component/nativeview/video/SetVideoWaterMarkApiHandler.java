package com.tt.miniapp.component.nativeview.video;

import O.O;
import X.AbstractC1795040whf;
import X.C1795030whe;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.video.patchad.PatchAdVideoView;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SetVideoWaterMarkApiHandler extends AbstractC1795040whf {
    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetVideoWaterMarkApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.tag = "video_SetVideoWaterMark";
    }

    @Override // X.AbstractC1795040whf
    public void handleApi(final C1795030whe paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final AwemeService awemeService = (AwemeService) getContext().getService(AwemeService.class);
        if (!awemeService.hasAwemeDepend()) {
            callbackFeatureNotSupport();
            return;
        }
        AuthorizationService authorizationService = (AuthorizationService) getContext().getService(AuthorizationService.class);
        final String appId = getContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        authorizationService.getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.HOST_ID), null), new AppAuthorizeCallback() { // from class: com.tt.miniapp.component.nativeview.video.SetVideoWaterMarkApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                SetVideoWaterMarkApiHandler.this.callbackAuthDeny();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                SetVideoWaterMarkApiHandler setVideoWaterMarkApiHandler = SetVideoWaterMarkApiHandler.this;
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "auth fail";
                }
                setVideoWaterMarkApiHandler.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                int iIntValue;
                View componentView;
                Intrinsics.checkNotNullParameter(result, "result");
                NativeComponentService nativeComponentService = (NativeComponentService) SetVideoWaterMarkApiHandler.this.getContext().getService(NativeComponentService.class);
                if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.VIDEO)) {
                    ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = ((NativeComponentService) SetVideoWaterMarkApiHandler.this.getContext().getService(NativeComponentService.class)).getComponentViewV1(TTVideoPrerender.INSTANCE.getNewVideoId(paramParser.LIZIZ));
                    SetVideoWaterMarkApiHandler setVideoWaterMarkApiHandler = SetVideoWaterMarkApiHandler.this;
                    if (componentViewV1.isSuccess() && componentViewV1.getData() != null) {
                        componentView = componentViewV1.getData();
                    } else {
                        String errMsg = componentViewV1.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        setVideoWaterMarkApiHandler.callbackInternalError(errMsg);
                        return;
                    }
                } else {
                    String str = paramParser.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.videoId");
                    Integer numMapToViewId = nativeComponentService.mapToViewId(str);
                    if (numMapToViewId != null) {
                        iIntValue = numMapToViewId.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    componentView = ((NativeComponentService) SetVideoWaterMarkApiHandler.this.getContext().getService(NativeComponentService.class)).getComponentView(iIntValue);
                }
                if (componentView instanceof NativeVideoView) {
                    PatchAdVideoView patchAdVideoView = (PatchAdVideoView) componentView;
                    if (!awemeService.hasLogin()) {
                        SetVideoWaterMarkApiHandler.this.callbackHostNotLoginError();
                        return;
                    }
                    String userUniqueId = AccountHelper.INSTANCE.getUserUniqueId(appId);
                    if (TextUtils.isEmpty(userUniqueId)) {
                        SetVideoWaterMarkApiHandler.this.callbackInternalError("can't get host id");
                        return;
                    }
                    Bundle bundle = new Bundle();
                    C1795030whe c1795030whe = paramParser;
                    Boolean bool = c1795030whe.LIZLLL;
                    if (bool == null) {
                        bool = Boolean.FALSE;
                    }
                    Intrinsics.checkNotNullExpressionValue(bool, "paramParser.enable?:false");
                    bundle.putBoolean("enable", bool.booleanValue());
                    bundle.putString(MiPushMessage.KEY_CONTENT, userUniqueId);
                    bundle.putString("color", c1795030whe.LIZJ);
                    patchAdVideoView.getVideoController().notifyPatchAdEvent(501, bundle);
                    SetVideoWaterMarkApiHandler.this.callbackOk();
                    return;
                }
                SetVideoWaterMarkApiHandler.this.callbackInternalError(O.C("VideoView not found: ", paramParser.LIZIZ));
            }
        }, null);
    }
}
