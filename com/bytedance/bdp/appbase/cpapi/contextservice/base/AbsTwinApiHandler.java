package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsTwinApiHandler extends AbsSyncApiHandler {
    public static final Companion Companion = new Companion();
    public ApiInvokeInfo mApiInvokeInfo;

    public static final class Companion {
    }

    private final ApiInvokeResult handleApiSync(ApiInvokeInfo apiInvokeInfo) {
        return super.handleApiInvoke(apiInvokeInfo);
    }

    private final ApiInvokeResult handleApiAsync(ApiInvokeInfo apiInvokeInfo) {
        this.mApiInvokeInfo = apiInvokeInfo;
        ApiCallbackData syncApiCallbackData = handleApiSync(apiInvokeInfo).getSyncApiCallbackData();
        Intrinsics.checkNotNull(syncApiCallbackData);
        callbackData(syncApiCallbackData);
        return ApiInvokeResult.ASYNC_HANDLE;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler, com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (getApiInfoEntity().syncCall) {
            return handleApiSync(apiInvokeInfo);
        }
        return handleApiAsync(apiInvokeInfo);
    }

    public final void callbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        ApiInvokeInfo apiInvokeInfo = this.mApiInvokeInfo;
        Intrinsics.checkNotNull(apiInvokeInfo);
        if (!apiInvokeInfo.triggerAsyncApiCallback(apiCallbackData)) {
            BdpLogger.logOrThrow("AbsTwinApiHandler", "invoke async Api callback failed，apiInvokeInfo:", this.mApiInvokeInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsTwinApiHandler(IApiRuntimeBase apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
