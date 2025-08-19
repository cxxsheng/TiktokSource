package com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LoginStatusPreHandler extends AbsApiPreHandler {
    public final String TAG;
    public final List<String> mDependentOnHostLoginApis;
    public final List<String> mDependentOnPlatformLoginApis;
    public final Lazy mHostInfoService$delegate;
    public final Lazy mSandboxAppService$delegate;

    public final String getTAG() {
        return this.TAG;
    }

    private final HostInfoService getMHostInfoService() {
        return (HostInfoService) this.mHostInfoService$delegate.getValue();
    }

    private final SandboxAppService getMSandboxAppService() {
        return (SandboxAppService) this.mSandboxAppService$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginStatusPreHandler(IApiRuntime apiRuntime, AbsApiPreHandler absApiPreHandler) {
        super(apiRuntime, absApiPreHandler);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.TAG = "LoginStatusPreHandler";
        this.mDependentOnHostLoginApis = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"getUserInfo", "getFavoritesList", "addToFavorites"});
        this.mDependentOnPlatformLoginApis = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"getCloudStorageByRelation", "getUserCloudStorage", "removeUserCloudStorage", "setUserCloudStorage"});
        this.mHostInfoService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 333));
        this.mSandboxAppService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 334));
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
    public ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        if (this.mDependentOnHostLoginApis.contains(apiInvokeInfo.getApiName()) && !getMHostInfoService().getHostAppUserInfo().isLogin()) {
            if (apiHandler instanceof AbsAsyncApiHandler) {
                ((AbsAsyncApiHandler) apiHandler).callbackHostNotLoginError();
                return ApiInvokeResult.ASYNC_HANDLE;
            }
            return new ApiInvokeResult(true, CallbackDataHelper.buildHostNotLogin(apiInvokeInfo.getApiName()));
        }
        if (this.mDependentOnPlatformLoginApis.contains(apiInvokeInfo.getApiName())) {
            String platformSession = getMSandboxAppService().getPlatformSession();
            if (platformSession == null || platformSession.length() == 0) {
                if (apiHandler instanceof AbsAsyncApiHandler) {
                    ((AbsAsyncApiHandler) apiHandler).callbackPlatformNotLoginError();
                    return ApiInvokeResult.ASYNC_HANDLE;
                }
                return new ApiInvokeResult(true, CallbackDataHelper.buildPlatformNotLogin(apiInvokeInfo.getApiName()));
            }
            return null;
        }
        return null;
    }
}
