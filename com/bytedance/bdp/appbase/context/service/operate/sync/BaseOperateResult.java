package com.bytedance.bdp.appbase.context.service.operate.sync;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class BaseOperateResult {
    public static final Companion Companion = new Companion();
    public final String errMsg;
    public Integer netErrorCode;
    public final ResultType resultType;
    public final Throwable throwable;

    @JvmStatic
    public static final BaseOperateResult createInternalError(String str) {
        return Companion.createInternalError(str);
    }

    @JvmStatic
    public static final BaseOperateResult createNativeException(Throwable th) {
        return Companion.createNativeException(th);
    }

    @JvmStatic
    public static final BaseOperateResult createOK() {
        return Companion.createOK();
    }

    @JvmStatic
    public static final BaseOperateResult createRequestFailError(Integer num, String str) {
        return Companion.createRequestFailError(num, str);
    }

    @JvmStatic
    public static final BaseOperateResult createSpecifyCommonError(ResultType resultType, String str) {
        return Companion.createSpecifyCommonError(resultType, str);
    }

    @JvmStatic
    public static final BaseOperateResult createUnknownError(String str) {
        return Companion.createUnknownError(str);
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final Integer getNetErrorCode() {
        return this.netErrorCode;
    }

    public final ResultType getResultType() {
        return this.resultType;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public static final class Companion {
        @JvmStatic
        public final BaseOperateResult createOK() {
            return new Builder(ResultType.OK).build();
        }

        @JvmStatic
        public final BaseOperateResult createInternalError(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            Builder builder = new Builder(ResultType.ERROR_INTERNAL_ERROR);
            builder.setErrMsg(errMsg);
            return builder.build();
        }

        @JvmStatic
        public final BaseOperateResult createNativeException(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Builder builder = new Builder(ResultType.ERROR_NATIVE_EXCEPTION);
            builder.setThrowable(throwable);
            return builder.build();
        }

        @JvmStatic
        public final BaseOperateResult createUnknownError(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            Builder builder = new Builder(ResultType.ERROR_UNKNOWN);
            builder.setErrMsg(method);
            return builder.build();
        }

        public final BaseOperateResult createPlatformServerError(Integer num, String str) {
            Builder builder = new Builder(ResultType.ERROR_PLATFORM_SERVER);
            if (num != null) {
                builder.setErrorCode(num.intValue());
            }
            if (str != null) {
                builder.setErrMsg(str);
            }
            return builder.build();
        }

        @JvmStatic
        public final BaseOperateResult createRequestFailError(Integer num, String str) {
            Builder builder = new Builder(ResultType.ERROR_REQUEST_FAIL);
            if (num != null) {
                builder.setErrorCode(num.intValue());
            }
            if (str != null) {
                builder.setErrMsg(str);
            }
            return builder.build();
        }

        @JvmStatic
        public final BaseOperateResult createSpecifyCommonError(ResultType resultType, String str) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            Builder builder = new Builder(resultType);
            if (str != null) {
                builder.setErrMsg(str);
            }
            return builder.build();
        }
    }

    public final boolean isAuthDenyError() {
        if (this.resultType == ResultType.ERROR_USER_AUTH_DENY) {
            return true;
        }
        return false;
    }

    public final boolean isBackgroundError() {
        if (this.resultType == ResultType.ERROR_APP_BACKGROUND) {
            return true;
        }
        return false;
    }

    public final boolean isCustomerBizError() {
        if (this.resultType == ResultType.ERROR_CUSTOM) {
            return true;
        }
        return false;
    }

    public final boolean isFeatureNotSupportedError() {
        if (this.resultType == ResultType.ERROR_FEATURE_NOT_SUPPORTED) {
            return true;
        }
        return false;
    }

    public final boolean isHostNotLoginError() {
        if (this.resultType == ResultType.ERROR_HOST_NOT_LOGIN) {
            return true;
        }
        return false;
    }

    public final boolean isInternalError() {
        if (this.resultType == ResultType.ERROR_INTERNAL_ERROR) {
            return true;
        }
        return false;
    }

    public final boolean isLoginCancelError() {
        if (this.resultType == ResultType.ERROR_LOGIN_CANCEL) {
            return true;
        }
        return false;
    }

    public final boolean isMethodDeprecated() {
        if (this.resultType == ResultType.ERROR_METHOD_DEPRECATED) {
            return true;
        }
        return false;
    }

    public final boolean isNativeException() {
        if (this.resultType == ResultType.ERROR_NATIVE_EXCEPTION) {
            return true;
        }
        return false;
    }

    public final boolean isNetworkDisabledError() {
        if (this.resultType == ResultType.ERROR_NETWORK_DISABLED) {
            return true;
        }
        return false;
    }

    public final boolean isPlatformNotLoginError() {
        if (this.resultType == ResultType.ERROR_PLATFORM_NOT_LOGIN) {
            return true;
        }
        return false;
    }

    public final boolean isPlatformServerError() {
        if (this.resultType == ResultType.ERROR_PLATFORM_SERVER) {
            return true;
        }
        return false;
    }

    public final boolean isPrivacyAuthDeny() {
        if (this.resultType == ResultType.ERROR_PRIVACY_AUTH_DENY) {
            return true;
        }
        return false;
    }

    public final boolean isPrivacyScopeBeyondError() {
        if (this.resultType == ResultType.ERROR_PRIVACY_SCOPE_BEYOND) {
            return true;
        }
        return false;
    }

    public final boolean isRequestFailError() {
        if (this.resultType == ResultType.ERROR_REQUEST_FAIL) {
            return true;
        }
        return false;
    }

    public final boolean isSuccess() {
        if (this.resultType == ResultType.OK) {
            return true;
        }
        return false;
    }

    public final boolean isSystemAuthDenyError() {
        if (this.resultType == ResultType.ERROR_SYSTEM_AUTH_DENY) {
            return true;
        }
        return false;
    }

    public final boolean isUnknownError() {
        if (this.resultType == ResultType.ERROR_UNKNOWN) {
            return true;
        }
        return false;
    }

    public final boolean isUserCancelError() {
        if (this.resultType == ResultType.ERROR_USER_CANCEL) {
            return true;
        }
        return false;
    }

    public static final class Builder {
        public String errMsg;
        public Integer errorCode;
        public final ResultType resultType;
        public Throwable throwable;

        public final BaseOperateResult build() {
            BaseOperateResult baseOperateResult = new BaseOperateResult(this.resultType, this.errMsg, this.throwable);
            Integer num = this.errorCode;
            if (num != null) {
                baseOperateResult.setNetErrorCode(num);
            }
            baseOperateResult.logIfFailure();
            return baseOperateResult;
        }

        public final Builder setErrMsg(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
            return this;
        }

        public final Builder setErrorCode(int i) {
            this.errorCode = Integer.valueOf(i);
            return this;
        }

        public final Builder setThrowable(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
            return this;
        }

        public Builder(ResultType resultType) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            this.resultType = resultType;
        }
    }

    public final void logIfFailure() {
        if (!isSuccess()) {
            BdpLogger.e("BaseOperateResult", getFailureDescription());
        }
    }

    public String getFailureDescription() {
        if (isSuccess()) {
            return this.resultType.getDesc();
        }
        if (isNativeException()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.resultType.getDesc());
            sb.append(" stacktrace: ");
            Throwable th = this.throwable;
            Intrinsics.checkNotNull(th);
            sb.append(StackUtil.getStackInfoFromThrowable(th, 0, 5));
            return StringBuilderCache.release(sb);
        }
        String str = "";
        if (isCustomerBizError()) {
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.resultType.getDesc());
        sb2.append(" errMsg: ");
        String str2 = this.errMsg;
        if (str2 != null) {
            str = str2;
        }
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public final void setNetErrorCode(Integer num) {
        this.netErrorCode = num;
    }

    public BaseOperateResult(ResultType resultType, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.resultType = resultType;
        this.errMsg = str;
        this.throwable = th;
    }
}
