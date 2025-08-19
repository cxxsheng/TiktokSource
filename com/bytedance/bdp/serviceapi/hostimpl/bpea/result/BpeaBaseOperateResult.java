package com.bytedance.bdp.serviceapi.hostimpl.bpea.result;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class BpeaBaseOperateResult {
    public static final Companion Companion = new Companion();
    public final String errMsg;
    public final ResultType resultType;
    public final Throwable throwable;

    @JvmStatic
    public static final BpeaBaseOperateResult createBpeaCertInvalidError(Throwable th) {
        return Companion.createBpeaCertInvalidError(th);
    }

    @JvmStatic
    public static final BpeaBaseOperateResult createOK() {
        return Companion.createOK();
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final ResultType getResultType() {
        return this.resultType;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public static final class Builder {
        public String errMsg;
        public final ResultType resultType;
        public Throwable throwable;

        public final BpeaBaseOperateResult build() {
            return new BpeaBaseOperateResult(this.resultType, this.errMsg, this.throwable);
        }

        public final Builder setErrMsg(String errMsg) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errMsg = errMsg;
            return this;
        }

        public Builder(ResultType resultType) {
            Intrinsics.checkNotNullParameter(resultType, "resultType");
            this.resultType = resultType;
            this.errMsg = "";
        }

        public final Builder setThrowable(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
            return this;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final BpeaBaseOperateResult createOK() {
            return new Builder(ResultType.OK).build();
        }

        @JvmStatic
        public final BpeaBaseOperateResult createBpeaCertInvalidError(Throwable throwable) {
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

    public final boolean isBpeaCertInvalidError() {
        if (this.resultType == ResultType.ERROR_BPEA_CERT_INVALID) {
            return true;
        }
        return false;
    }

    public final boolean isSccuess() {
        if (this.resultType == ResultType.OK) {
            return true;
        }
        return false;
    }

    public BpeaBaseOperateResult(ResultType resultType, String errMsg, Throwable th) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.resultType = resultType;
        this.errMsg = errMsg;
        this.throwable = th;
    }
}
