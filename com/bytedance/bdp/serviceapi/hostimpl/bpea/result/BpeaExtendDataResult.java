package com.bytedance.bdp.serviceapi.hostimpl.bpea.result;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BpeaExtendDataResult<DATA> extends BpeaBaseOperateResult {
    public static final Companion Companion = new Companion();
    public final DATA data;

    @JvmStatic
    public static final <DATA> BpeaExtendDataResult<DATA> createBpeaCertInvalidError(Throwable th) {
        return Companion.createBpeaCertInvalidError(th);
    }

    @JvmStatic
    public static final <DATA> BpeaExtendDataResult<DATA> createOK(DATA data) {
        return Companion.createOK(data);
    }

    public final DATA getData() {
        return this.data;
    }

    public static final class Builder<DATA> {
        public DATA data;
        public String errMsg;
        public final ResultType resultType;
        public Throwable throwable;

        public final BpeaExtendDataResult<DATA> build() {
            return new BpeaExtendDataResult<>(this.resultType, this.errMsg, this.throwable, this.data);
        }

        public final Builder<DATA> setData(DATA data) {
            this.data = data;
            return this;
        }

        public final Builder<DATA> setErrMsg(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
            return this;
        }

        public Builder(ResultType resultType) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            this.resultType = resultType;
            this.errMsg = "";
        }

        public final Builder<DATA> setThrowable(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
            return this;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final <DATA> BpeaExtendDataResult<DATA> createOK(DATA data) {
            Builder builder = new Builder(ResultType.OK);
            builder.setData(data);
            return builder.build();
        }

        @JvmStatic
        public final <DATA> BpeaExtendDataResult<DATA> createBpeaCertInvalidError(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Builder builder = new Builder(ResultType.ERROR_BPEA_CERT_INVALID);
            builder.setThrowable(throwable);
            String message = throwable.getMessage();
            if (message == null) {
                message = "";
            }
            builder.setErrMsg(message);
            return builder.build();
        }
    }

    public BpeaExtendDataResult(ResultType resultType, String str, Throwable th, DATA data) {
        super(resultType, str, th);
        this.data = data;
    }
}
