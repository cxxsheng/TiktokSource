package com.bytedance.bdp.appbase.cpapi.contextservice.helper;

import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NetResultHelper {
    public static final NetResultHelper INSTANCE = new NetResultHelper();

    @JvmStatic
    public static final <T, E extends Enum<E>> ExtendDataFetchResult<T, E> convertExtendDataServerError(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return convertExtendDataServerError(errorInfo, null);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> convertExtendServerError(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return ExtendOperateResult.Companion.createErrorFrom(convertBaseServerError(errorInfo));
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> convertDataServerError(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return DataFetchResult.Companion.createErrorFrom(convertBaseServerError(errorInfo), null);
    }

    @JvmStatic
    public static final BaseOperateResult convertBaseServerError(ErrorInfo errorInfo) {
        String message;
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        int i = errorInfo.errCode;
        if (i == DefLocalErrorCode.netNotAvailableError.code) {
            return BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_NETWORK_DISABLED, null);
        }
        if (i == DefLocalErrorCode.netError.code) {
            return BaseOperateResult.Companion.createRequestFailError(errorInfo.netCode, errorInfo.netMsg);
        }
        if (i == DefLocalErrorCode.resultParseError.code) {
            return BaseOperateResult.Companion.createPlatformServerError(null, errorInfo.msg);
        }
        if (i != DefLocalErrorCode.fatalError.code && i != DefLocalErrorCode.interruptError.code && i != DefLocalErrorCode.reqParamError.code) {
            return BaseOperateResult.Companion.createPlatformServerError(Integer.valueOf(i), errorInfo.msg);
        }
        BaseOperateResult.Companion companion = BaseOperateResult.Companion;
        Throwable th = errorInfo.tr;
        if (th == null || (message = th.getMessage()) == null) {
            message = errorInfo.msg;
        }
        return companion.createInternalError(message);
    }

    @JvmStatic
    public static final <T, E extends Enum<E>> ExtendDataFetchResult<T, E> convertExtendDataServerError(ErrorInfo errorInfo, T t2) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return ExtendDataFetchResult.Companion.createErrorFrom(convertBaseServerError(errorInfo), t2);
    }
}
