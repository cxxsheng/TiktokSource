package com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiPermissionPreHandler extends AbsApiPreHandler {
    public final String TAG;
    public final Lazy mPermissionService$delegate;

    public final String getTAG() {
        return this.TAG;
    }

    private final PermissionService getMPermissionService() {
        return (PermissionService) this.mPermissionService$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiPermissionPreHandler(IApiRuntime apiRuntime, AbsApiPreHandler absApiPreHandler) {
        super(apiRuntime, absApiPreHandler);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.TAG = "ApiPermissionPreHandler";
        this.mPermissionService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 332));
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
    public ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        ApiInfoEntity apiInfoEntity = apiHandler.getApiInfoEntity();
        if (getMPermissionService().isApiInBlockList(apiInfoEntity.getApi())) {
            if (apiHandler instanceof AbsAsyncApiHandler) {
                ((AbsAsyncApiHandler) apiHandler).callbackPlatformAuthDeny();
                return ApiInvokeResult.ASYNC_HANDLE;
            }
            return new ApiInvokeResult(true, apiHandler.buildPlatformAuthDeny());
        }
        if (getMPermissionService().controlBridgeInvoke(apiInfoEntity.getApi())) {
            if (apiHandler instanceof AbsAsyncApiHandler) {
                ((AbsAsyncApiHandler) apiHandler).callbackHostSecurityControl();
                return ApiInvokeResult.ASYNC_HANDLE;
            }
            return new ApiInvokeResult(true, CallbackDataHelper.buildSecurityControl(apiInfoEntity.getApi()));
        }
        return null;
    }
}
