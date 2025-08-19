package com.tt.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ComponentApiCallbackDataHelper {
    public static final ComponentApiCallbackDataHelper INSTANCE = new ComponentApiCallbackDataHelper();

    public final ApiCallbackData buildComponentApiOkOrFail(ApiInvokeInfo apiInvokeInfo, ExtendOperateResult<NativeComponentService.ComponentServiceError> result) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            return ApiCallbackData.Builder.Companion.createOk(apiInvokeInfo.getApiName()).build();
        }
        String apiName = apiInvokeInfo.getApiName();
        String errMsg = result.getErrMsg();
        if (errMsg == null) {
            errMsg = "";
        }
        return CallbackDataHelper.buildInternalError(apiName, errMsg);
    }

    public final ApiCallbackData buildComponentApiFail(ApiInvokeInfo apiInvokeInfo, ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> result) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isCustomerBizError()) {
            String str = "";
            if (result.getFailType() == NativeComponentService.ComponentServiceError.COMPONENT_NOT_FOUND) {
                ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                String apiName = apiInvokeInfo.getApiName();
                String errMsg = result.getErrMsg();
                if (errMsg != null) {
                    str = errMsg;
                }
                return companion.createFail(apiName, str, 21101, 1, "F").build();
            }
            String apiName2 = apiInvokeInfo.getApiName();
            String errMsg2 = result.getErrMsg();
            if (errMsg2 != null) {
                str = errMsg2;
            }
            return CallbackDataHelper.buildInternalError(apiName2, str);
        }
        return CallbackDataHelper.buildCommonErrorResult(apiInvokeInfo.getApiName(), result);
    }
}
