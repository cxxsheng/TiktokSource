package com.bytedance.bdp.appbase.context.service.operate.sync;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Enum;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExtendDataFetchResult<DATA, ERROR extends Enum<ERROR>> extends BaseOperateResult {
    public static final Companion Companion = new Companion();
    public final DATA data;
    public final ERROR failType;

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR error) {
        return Companion.createCustomizeFail(error);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR error, DATA data) {
        return Companion.createCustomizeFail((Companion) error, (ERROR) data);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR error, String str) {
        return Companion.createCustomizeFail((Companion) error, str);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR error, String str, DATA data) {
        return Companion.createCustomizeFail((Companion) error, str, (String) data);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(DATA data, ERROR error, String str) {
        return Companion.createCustomizeFail((Companion) data, (DATA) error, str);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createErrorFrom(BaseOperateResult baseOperateResult) {
        return Companion.createErrorFrom(baseOperateResult);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createErrorFrom(BaseOperateResult baseOperateResult, DATA data) {
        return Companion.createErrorFrom(baseOperateResult, data);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createInternalError(String str) {
        return Companion.createInternalError(str);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createInternalError(String str, DATA data) {
        return Companion.createInternalError(str, data);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createNativeException(Throwable th) {
        return Companion.createNativeException(th);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createOK(DATA data) {
        return Companion.createOK(data);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createSpecifyCommonError(ResultType resultType, DATA data, String str) {
        return Companion.createSpecifyCommonError(resultType, data, str);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createSpecifyCommonError(ResultType resultType, String str) {
        return Companion.createSpecifyCommonError(resultType, str);
    }

    @JvmStatic
    public static final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createUnknownError(String str) {
        return Companion.createUnknownError(str);
    }

    public final DATA getData() {
        return this.data;
    }

    public final ERROR getFailType() {
        return this.failType;
    }

    public static final class Builder<DATA, ERROR extends Enum<ERROR>> {
        public DATA data;
        public String errMsg;
        public ERROR failType;
        public final ResultType resultType;
        public Throwable throwable;

        public final ExtendDataFetchResult<DATA, ERROR> build() {
            ExtendDataFetchResult<DATA, ERROR> extendDataFetchResult = new ExtendDataFetchResult<>(this.resultType, this.errMsg, this.throwable, this.data, this.failType);
            extendDataFetchResult.logIfFailure();
            return extendDataFetchResult;
        }

        public final Builder<DATA, ERROR> setData(DATA data) {
            this.data = data;
            return this;
        }

        public final Builder<DATA, ERROR> setErrMsg(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
            return this;
        }

        public final Builder<DATA, ERROR> setFailType(ERROR failType) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            this.failType = failType;
            return this;
        }

        public final Builder<DATA, ERROR> setThrowable(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
            return this;
        }

        public Builder(ResultType resultType) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            this.resultType = resultType;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult
    public String getFailureDescription() {
        String failureDescription = super.getFailureDescription();
        if (!TextUtils.isEmpty(failureDescription)) {
            return failureDescription;
        }
        if (isCustomerBizError() && this.failType != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getResultType().getDesc());
            sb.append(':');
            sb.append(this.failType.name());
            sb.append(" errMsg: ");
            sb.append(getErrMsg());
            return StringBuilderCache.release(sb);
        }
        return "custom error not found";
    }

    public static final class Companion {
        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createErrorFrom(BaseOperateResult baseOperateResult) {
            Intrinsics.checkNotNullParameter(baseOperateResult, "baseOperateResult");
            return createErrorFrom(baseOperateResult, null);
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createInternalError(String internalErrMsg) {
            Intrinsics.checkNotNullParameter(internalErrMsg, "internalErrMsg");
            return createInternalError(internalErrMsg, null);
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createOK(DATA data) {
            Builder builder = new Builder(ResultType.OK);
            builder.setData(data);
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR failType) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            return createCustomizeFail((Companion) failType, (ERROR) null);
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createNativeException(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Builder builder = new Builder(ResultType.ERROR_NATIVE_EXCEPTION);
            builder.setThrowable(throwable);
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createUnknownError(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            Builder builder = new Builder(ResultType.ERROR_UNKNOWN);
            builder.setErrMsg(method);
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR failType, String extraInfo) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            return createCustomizeFail((Companion) failType, extraInfo, (String) null);
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createInternalError(String internalErrMsg, DATA data) {
            Intrinsics.checkNotNullParameter(internalErrMsg, "internalErrMsg");
            Builder builder = new Builder(ResultType.ERROR_INTERNAL_ERROR);
            builder.setErrMsg(internalErrMsg);
            if (data != null) {
                builder.setData(data);
            }
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createSpecifyCommonError(ResultType resultType, String str) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            Builder builder = new Builder(resultType);
            if (str != null) {
                builder.setErrMsg(str);
            }
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR failType, DATA data) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            Builder builder = new Builder(ResultType.ERROR_CUSTOM);
            builder.setFailType(failType);
            if (data != null) {
                builder.setData(data);
            }
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createErrorFrom(BaseOperateResult baseOperateResult, DATA data) {
            Intrinsics.checkNotNullParameter(baseOperateResult, "baseOperateResult");
            Builder builder = new Builder(baseOperateResult.getResultType());
            if (baseOperateResult.getErrMsg() != null) {
                builder.setErrMsg(baseOperateResult.getErrMsg());
            }
            if (baseOperateResult.getThrowable() != null) {
                builder.setThrowable(baseOperateResult.getThrowable());
            }
            if (data != null) {
                builder.setData(data);
            }
            ExtendDataFetchResult<DATA, ERROR> extendDataFetchResultBuild = builder.build();
            extendDataFetchResultBuild.setNetErrorCode(baseOperateResult.getNetErrorCode());
            return extendDataFetchResultBuild;
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createSpecifyCommonError(ResultType resultType, DATA data, String str) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            Builder builder = new Builder(resultType);
            builder.setData(data);
            if (str != null) {
                builder.setErrMsg(str);
            }
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(ERROR failType, String extraInfo, DATA data) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            Builder builder = new Builder(ResultType.ERROR_CUSTOM);
            builder.setFailType(failType);
            builder.setErrMsg(extraInfo);
            if (data != null) {
                builder.setData(data);
            }
            return builder.build();
        }

        @JvmStatic
        public final <DATA, ERROR extends Enum<ERROR>> ExtendDataFetchResult<DATA, ERROR> createCustomizeFail(DATA data, ERROR failType, String extraInfo) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            Builder builder = new Builder(ResultType.ERROR_CUSTOM);
            builder.setData(data);
            builder.setFailType(failType);
            builder.setErrMsg(extraInfo);
            return builder.build();
        }
    }

    public ExtendDataFetchResult(ResultType resultType, String str, Throwable th, DATA data, ERROR error) {
        super(resultType, str, th);
        this.data = data;
        this.failType = error;
    }
}
