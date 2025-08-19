package com.bytedance.bdp.appbase.context.service.operate.sync;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DataFetchResult<T> extends BaseOperateResult {
    public static final Companion Companion = new Companion();
    public final T data;

    @JvmStatic
    public static final <T> DataFetchResult<T> createErrorFrom(BaseOperateResult baseOperateResult) {
        return Companion.createErrorFrom(baseOperateResult);
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> createErrorFrom(BaseOperateResult baseOperateResult, T t2) {
        return Companion.createErrorFrom(baseOperateResult, t2);
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> createInternalError(String str) {
        return Companion.createInternalError(str);
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> createNativeException(Throwable th) {
        return Companion.createNativeException(th);
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> createOK(T t2) {
        return Companion.createOK(t2);
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> createSpecifyCommonError(ResultType resultType, String str, Throwable th) {
        return Companion.createSpecifyCommonError(resultType, str, th);
    }

    @JvmStatic
    public static final <T> DataFetchResult<T> createUnknownError(String str) {
        return Companion.createUnknownError(str);
    }

    public final T getData() {
        return this.data;
    }

    public static final class Builder<DATA> {
        public DATA data;
        public String errMsg;
        public final ResultType resultType;
        public Throwable throwable;

        public final DataFetchResult<DATA> build() {
            DataFetchResult<DATA> dataFetchResult = new DataFetchResult<>(this.resultType, this.errMsg, this.throwable, this.data);
            dataFetchResult.logIfFailure();
            return dataFetchResult;
        }

        public final Builder<DATA> setData(DATA data) {
            this.data = data;
            return this;
        }

        public final Builder<DATA> setErrMsg(String str) {
            this.errMsg = str;
            return this;
        }

        public final Builder<DATA> setThrowable(Throwable th) {
            this.throwable = th;
            return this;
        }

        public Builder(ResultType resultType) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            this.resultType = resultType;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final <T> DataFetchResult<T> createErrorFrom(BaseOperateResult baseResult) {
            Intrinsics.checkNotNullParameter(baseResult, "baseResult");
            return createErrorFrom(baseResult, null);
        }

        @JvmStatic
        public final <T> DataFetchResult<T> createOK(T t2) {
            Builder builder = new Builder(ResultType.OK);
            builder.setData(t2);
            return builder.build();
        }

        @JvmStatic
        public final <T> DataFetchResult<T> createInternalError(String internalErrMsg) {
            Intrinsics.checkNotNullParameter(internalErrMsg, "internalErrMsg");
            Builder builder = new Builder(ResultType.ERROR_INTERNAL_ERROR);
            builder.setErrMsg(internalErrMsg);
            return builder.build();
        }

        @JvmStatic
        public final <T> DataFetchResult<T> createNativeException(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Builder builder = new Builder(ResultType.ERROR_NATIVE_EXCEPTION);
            builder.setThrowable(throwable);
            return builder.build();
        }

        @JvmStatic
        public final <T> DataFetchResult<T> createUnknownError(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            Builder builder = new Builder(ResultType.ERROR_UNKNOWN);
            builder.setErrMsg(method);
            return builder.build();
        }

        public final <T> DataFetchResult<T> cloneErrorResult(DataFetchResult<?> dataFetchErrorResult) {
            Intrinsics.checkNotNullParameter(dataFetchErrorResult, "dataFetchErrorResult");
            Builder builder = new Builder(dataFetchErrorResult.getResultType());
            builder.setErrMsg(dataFetchErrorResult.getErrMsg());
            builder.setThrowable(dataFetchErrorResult.getThrowable());
            return builder.build();
        }

        @JvmStatic
        public final <T> DataFetchResult<T> createErrorFrom(BaseOperateResult baseResult, T t2) {
            Intrinsics.checkNotNullParameter(baseResult, "baseResult");
            Builder builder = new Builder(baseResult.getResultType());
            builder.setThrowable(baseResult.getThrowable());
            builder.setErrMsg(baseResult.getErrMsg());
            builder.setData(t2);
            DataFetchResult<T> dataFetchResultBuild = builder.build();
            dataFetchResultBuild.setNetErrorCode(baseResult.getNetErrorCode());
            return dataFetchResultBuild;
        }

        public final <T, O> DataFetchResult<T> mapData(DataFetchResult<O> result, Function1<? super O, ? extends T> map) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(map, "map");
            Builder builder = new Builder(result.getResultType());
            builder.setErrMsg(result.getErrMsg());
            builder.setThrowable(result.getThrowable());
            builder.setData(map.invoke(result.getData()));
            return builder.build();
        }

        @JvmStatic
        public final <T> DataFetchResult<T> createSpecifyCommonError(ResultType resultType, String str, Throwable th) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            Builder builder = new Builder(resultType);
            builder.setErrMsg(str);
            builder.setThrowable(th);
            return builder.build();
        }
    }

    public DataFetchResult(ResultType resultType, String str, Throwable th, T t2) {
        super(resultType, str, th);
        this.data = t2;
    }
}
