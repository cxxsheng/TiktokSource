package com.bytedance.bdp.appbase.cpapi.contextservice.helper;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class CallbackDataHelper {
    public static final CallbackDataHelper INSTANCE = new CallbackDataHelper();

    @JvmStatic
    public static final ApiCallbackData buildAppInBackground(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "app in background", 10501, 94, "U").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildAuthDeny(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "auth deny", 10200, 90, "U").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildFailCancel(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "cancel", 10502, 95, "U").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildFeatureNotSupport(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "feature is not supported in app", 10301, 87, "D").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildHostNotLogin(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, ResultType.ERROR_HOST_NOT_LOGIN.getDesc(), 10601, 96, "D").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildInvokeTooFrequently(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, ResultType.INVOKE_TOO_FREQUENTLY.getDesc(), 10104, 86, "D").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildLoginCanceled(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, ResultType.ERROR_LOGIN_CANCEL.getDesc(), 10602, 97, "U").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildMethodDeprecated(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, ResultType.ERROR_METHOD_DEPRECATED.getDesc(), 10106, 81, "D").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildNetworkDisable(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "network unavailable", 10103, 85, "U").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildPlatformNotLogin(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "invalid session", 10603, 98, "D").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildPrivacyAuthDeny(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, ResultType.ERROR_PRIVACY_AUTH_DENY.getDesc(), 10201, 80, "U").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildPrivacyScopeBeyond(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, ResultType.ERROR_PRIVACY_SCOPE_BEYOND.getDesc(), 10202, 79, "D").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildSecurityControl(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "blocked by host", 10104).build();
    }

    @JvmStatic
    public static final ApiCallbackData buildSystemAuthDeny(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, "system auth deny", 10200, 89, "U").build();
    }

    @JvmStatic
    public static final String internalErrorExtraInfo(String errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Internal error: ");
        sb.append(errorInfo);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String nativeExceptionExtraInfo(Throwable th) {
        if (th == null) {
            return "null throwable";
        }
        BdpLogger.e("CallbackDataHelper", "nativeException throwable", th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native exception ");
        sb.append(th);
        sb.append(" stack:");
        sb.append(StackUtil.getStackInfoFromThrowable(th, 0, 1));
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final ApiCallbackData buildCommonErrorResult(String apiName, BaseOperateResult operateResult) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        return buildCommonErrorResult(apiName, operateResult, "buildCommonErrorResult");
    }

    @JvmStatic
    public static final ApiCallbackData buildInternalError(String apiName, String errorInfo) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return ApiCallbackData.Builder.Companion.createFail(apiName, internalErrorExtraInfo(errorInfo), 10401, 91, "F").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildNativeException(String apiName, Throwable th) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return ApiCallbackData.Builder.Companion.createFail(apiName, nativeExceptionExtraInfo(th), 10402, 92, "F").build();
    }

    @JvmStatic
    public static final String platformServerErrorMsg(String errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("platform server ");
        sb.append(errorCode);
        sb.append(' ');
        sb.append(errMsg);
        return StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
    }

    @JvmStatic
    public static final String requestErrorMsg(String errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request fail ");
        sb.append(errorCode);
        sb.append(' ');
        sb.append(errMsg);
        return StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
    }

    @JvmStatic
    public static final String serverErrorMsg(String errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Internal error server error ");
        sb.append(errorCode);
        sb.append(' ');
        sb.append(errMsg);
        return StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
    }

    @JvmStatic
    public static final String unknownErrorExtraInfo(String method, Throwable throwable) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        BdpLogger.e("CallbackDataHelper", "unknownError method", method, "throwable", throwable);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown error on method ");
        sb.append(method);
        sb.append(" stack:");
        sb.append(StackUtil.getStackInfoFromThrowable(throwable, 1, 5));
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final ApiCallbackData buildRequestFail(String apiName, String statusCode, String errMsg) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return ApiCallbackData.Builder.Companion.createFail(apiName, serverErrorMsg(statusCode, errMsg), 10401, 91, "F").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildRequestFailNew(String apiName, String statusCode, String errMsg) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return ApiCallbackData.Builder.Companion.createFail(apiName, requestErrorMsg(statusCode, errMsg), 10401, 74, "F").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildServerError(String apiName, String errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return ApiCallbackData.Builder.Companion.createFail(apiName, serverErrorMsg(errorCode, errMsg), 10401, 91, "F").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildServerErrorNew(String apiName, String errorCode, String errMsg) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return ApiCallbackData.Builder.Companion.createFail(apiName, platformServerErrorMsg(errorCode, errMsg), 10401, 75, "F").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildUnknownError(String apiName, String method, Throwable throwable) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return ApiCallbackData.Builder.Companion.createFail(apiName, unknownErrorExtraInfo(method, throwable), 10403, 93, "F").build();
    }

    @JvmStatic
    public static final ApiCallbackData buildErrorResult(String apiName, BaseOperateResult operateResult, String method) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        Intrinsics.checkNotNullParameter(method, "method");
        if (operateResult.isNetworkDisabledError()) {
            return buildNetworkDisable(apiName);
        }
        String str = "";
        if (operateResult.isRequestFailError()) {
            Integer netErrorCode = operateResult.getNetErrorCode();
            if (netErrorCode == null || (string2 = netErrorCode.toString()) == null) {
                string2 = "";
            }
            String errMsg = operateResult.getErrMsg();
            if (errMsg != null) {
                str = errMsg;
            }
            return buildRequestFailNew(apiName, string2, str);
        }
        if (operateResult.isPlatformServerError()) {
            Integer netErrorCode2 = operateResult.getNetErrorCode();
            if (netErrorCode2 == null || (string = netErrorCode2.toString()) == null) {
                string = "";
            }
            String errMsg2 = operateResult.getErrMsg();
            if (errMsg2 != null) {
                str = errMsg2;
            }
            return buildServerErrorNew(apiName, string, str);
        }
        if (operateResult.isAuthDenyError()) {
            return buildAuthDeny(apiName);
        }
        if (operateResult.isNativeException()) {
            return buildNativeException(apiName, operateResult.getThrowable());
        }
        if (operateResult.isInternalError()) {
            String errMsg3 = operateResult.getErrMsg();
            if (errMsg3 != null) {
                str = errMsg3;
            }
            return buildInternalError(apiName, str);
        }
        BdpLogger.logOrThrow("CallbackDataHelper", "unknown common error plz check business logic");
        return buildUnknownError(apiName, method, new Throwable());
    }

    @JvmStatic
    public static final ApiCallbackData buildCommonErrorResult(String apiName, BaseOperateResult operateResult, String method) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        Intrinsics.checkNotNullParameter(method, "method");
        if (operateResult.isSuccess()) {
            BdpLogger.logOrThrow("CallbackDataHelper", "operate success but business side not handled");
            return buildInternalError(apiName, "operate success but business side not handled");
        }
        if (operateResult.isNativeException()) {
            return buildNativeException(apiName, operateResult.getThrowable());
        }
        String str = "";
        if (operateResult.isInternalError()) {
            String errMsg = operateResult.getErrMsg();
            if (errMsg != null) {
                str = errMsg;
            }
            return buildInternalError(apiName, str);
        }
        if (operateResult.isBackgroundError()) {
            return buildAppInBackground(apiName);
        }
        if (operateResult.isFeatureNotSupportedError()) {
            return buildFeatureNotSupport(apiName);
        }
        if (operateResult.isAuthDenyError()) {
            return buildAuthDeny(apiName);
        }
        if (operateResult.isSystemAuthDenyError()) {
            return buildSystemAuthDeny(apiName);
        }
        if (operateResult.isUserCancelError()) {
            return buildFailCancel(apiName);
        }
        if (operateResult.isNetworkDisabledError()) {
            return buildNetworkDisable(apiName);
        }
        if (operateResult.isRequestFailError()) {
            Integer netErrorCode = operateResult.getNetErrorCode();
            if (netErrorCode == null || (string2 = netErrorCode.toString()) == null) {
                string2 = "";
            }
            String errMsg2 = operateResult.getErrMsg();
            if (errMsg2 != null) {
                str = errMsg2;
            }
            return buildRequestFail(apiName, string2, str);
        }
        if (operateResult.isPlatformServerError()) {
            Integer netErrorCode2 = operateResult.getNetErrorCode();
            if (netErrorCode2 == null || (string = netErrorCode2.toString()) == null) {
                string = "";
            }
            String errMsg3 = operateResult.getErrMsg();
            if (errMsg3 != null) {
                str = errMsg3;
            }
            return buildServerError(apiName, string, str);
        }
        if (operateResult.isHostNotLoginError()) {
            return buildHostNotLogin(apiName);
        }
        if (operateResult.isLoginCancelError()) {
            return buildLoginCanceled(apiName);
        }
        if (operateResult.isPlatformNotLoginError()) {
            return buildPlatformNotLogin(apiName);
        }
        if (operateResult.isUnknownError()) {
            String errMsg4 = operateResult.getErrMsg();
            if (errMsg4 != null) {
                str = errMsg4;
            }
            return buildUnknownError(apiName, str, new Throwable());
        }
        if (operateResult.isMethodDeprecated()) {
            return buildMethodDeprecated(apiName);
        }
        if (operateResult.isPrivacyScopeBeyondError()) {
            return buildPrivacyScopeBeyond(apiName);
        }
        if (operateResult.isPrivacyAuthDeny()) {
            return buildPrivacyAuthDeny(apiName);
        }
        BdpLogger.logOrThrow("CallbackDataHelper", "unknown common error plz check business logic");
        return buildUnknownError(apiName, method, new Throwable());
    }
}
