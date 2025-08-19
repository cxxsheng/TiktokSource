package com.bytedance.bdp.appbase.context.service.operate.sync;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Enum;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExtendOperateResult<E extends Enum<E>> extends BaseOperateResult {
    public static final Companion Companion = new Companion();
    public final E failType;

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createCustomizeFail(E e) {
        return Companion.createCustomizeFail(e);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createCustomizeFail(E e, String str) {
        return Companion.createCustomizeFail(e, str);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createErrorFrom(BaseOperateResult baseOperateResult) {
        return Companion.createErrorFrom(baseOperateResult);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createInternalError(String str) {
        return Companion.createInternalError(str);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createNativeException(Throwable th) {
        return Companion.createNativeException(th);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createOK() {
        return Companion.createOK();
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createSpecifyCommonError(ResultType resultType, String str) {
        return Companion.createSpecifyCommonError(resultType, str);
    }

    @JvmStatic
    public static final <E extends Enum<E>> ExtendOperateResult<E> createUnknownError(String str) {
        return Companion.createUnknownError(str);
    }

    public final E getFailType() {
        return this.failType;
    }

    public static final class Companion {
        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createOK() {
            return new Builder(ResultType.OK).build();
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createCustomizeFail(E failType) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            Builder builder = new Builder(ResultType.ERROR_CUSTOM);
            builder.setFailType(failType);
            return builder.build();
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createInternalError(String internalErrMsg) {
            Intrinsics.checkNotNullParameter(internalErrMsg, "internalErrMsg");
            Builder builder = new Builder(ResultType.ERROR_INTERNAL_ERROR);
            builder.setErrMsg(internalErrMsg);
            return builder.build();
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createNativeException(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Builder builder = new Builder(ResultType.ERROR_NATIVE_EXCEPTION);
            builder.setThrowable(throwable);
            return builder.build();
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createUnknownError(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            Builder builder = new Builder(ResultType.ERROR_UNKNOWN);
            builder.setErrMsg(method);
            return builder.build();
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createErrorFrom(BaseOperateResult baseOperateResult) {
            Intrinsics.checkNotNullParameter(baseOperateResult, "baseOperateResult");
            Builder builder = new Builder(baseOperateResult.getResultType());
            if (baseOperateResult.getErrMsg() != null) {
                builder.setErrMsg(baseOperateResult.getErrMsg());
            }
            if (baseOperateResult.getThrowable() != null) {
                builder.setThrowable(baseOperateResult.getThrowable());
            }
            ExtendOperateResult<E> extendOperateResultBuild = builder.build();
            extendOperateResultBuild.setNetErrorCode(baseOperateResult.getNetErrorCode());
            return extendOperateResultBuild;
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createSpecifyCommonError(ResultType resultType, String str) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            Builder builder = new Builder(resultType);
            if (str != null) {
                builder.setErrMsg(str);
            }
            return builder.build();
        }

        @JvmStatic
        public final <E extends Enum<E>> ExtendOperateResult<E> createCustomizeFail(E failType, String extraInfo) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            Builder builder = new Builder(ResultType.ERROR_CUSTOM);
            builder.setFailType(failType);
            builder.setErrMsg(extraInfo);
            return builder.build();
        }
    }

    public static final class Builder<ERROR extends Enum<ERROR>> {
        public String errMsg;
        public ERROR failType;
        public final ResultType resultType;
        public Throwable throwable;

        public final ExtendOperateResult<ERROR> build() {
            ExtendOperateResult<ERROR> extendOperateResult = new ExtendOperateResult<>(this.resultType, this.errMsg, this.throwable, this.failType);
            extendOperateResult.logIfFailure();
            return extendOperateResult;
        }

        public final Builder<ERROR> setErrMsg(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
            return this;
        }

        public final Builder<ERROR> setFailType(ERROR failType) {
            Intrinsics.checkNotNullParameter(failType, "failType");
            this.failType = failType;
            return this;
        }

        public final Builder<ERROR> setThrowable(Throwable throwable) {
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

    public ExtendOperateResult(ResultType resultType, String str, Throwable th, E e) {
        super(resultType, str, th);
        this.failType = e;
    }
}
