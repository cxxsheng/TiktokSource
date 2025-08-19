package com.ss.android.ecom.pigeon.base.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonError {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public String LIZJ;
    public Throwable LIZLLL;
    public int LJIIIIZZ;
    public String LIZIZ = "网络错误，请重试";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(148));

    public final String getCheckCode() {
        return this.LJFF;
    }

    public final String getCheckMsg() {
        return this.LJI;
    }

    public final int getErrorCode() {
        return this.LIZ;
    }

    public final String getErrorMsg() {
        return this.LIZIZ;
    }

    public final String getLogId() {
        return this.LJ;
    }

    public final Throwable getThrowable() {
        return this.LIZLLL;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", internalMsg=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", throwable=");
        sb.append(this.LIZLLL);
        sb.append(", logId=");
        sb.append(this.LJ);
        sb.append(", checkCode='");
        sb.append(this.LJFF);
        sb.append("', checkMsg='");
        sb.append(this.LJI);
        sb.append("', statusMsg='");
        sb.append(this.LJII);
        sb.append("', extra=");
        sb.append(this.LJIIIZ.getValue());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setLogId(String str) {
        this.LJ = str;
    }

    public static final class Companion {
        public static PigeonError LIZIZ(Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            PigeonError pigeonError = new PigeonError(10500);
            String message = exception.getMessage();
            if (message == null) {
                message = "";
            }
            pigeonError.LIZJ = message;
            pigeonError.LIZIZ = "网络错误，请重试。";
            pigeonError.LIZLLL = exception;
            pigeonError.setLogId("");
            return pigeonError;
        }

        public static PigeonError LIZJ(IMProxyError stateBean) {
            Intrinsics.checkNotNullParameter(stateBean, "stateBean");
            PigeonError pigeonError = new PigeonError(stateBean.getCode());
            pigeonError.LIZJ = stateBean.toString();
            pigeonError.LIZLLL = stateBean.getThrowable();
            pigeonError.setLogId(stateBean.getLogId());
            String strValueOf = String.valueOf(stateBean.getCheck());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            pigeonError.LJFF = strValueOf;
            String checkMsg = stateBean.getCheckMsg();
            String str = "";
            if (checkMsg == null) {
                checkMsg = "";
            }
            pigeonError.LJI = checkMsg;
            String statusMsg = stateBean.getStatusMsg();
            if (statusMsg != null) {
                str = statusMsg;
            }
            pigeonError.LJII = str;
            pigeonError.LJIIIIZZ = stateBean.getStatus();
            return pigeonError;
        }

        public static PigeonError LIZ(BizResponse bizResponse, String extraString) {
            String strRelease;
            Intrinsics.checkNotNullParameter(bizResponse, "bizResponse");
            Intrinsics.checkNotNullParameter(extraString, "extraString");
            PigeonError pigeonError = new PigeonError(bizResponse.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bizResponse.LIZJ);
            if (extraString.length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(';');
                sb2.append(extraString);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            pigeonError.LIZJ = StringBuilderCache.release(sb);
            String str = bizResponse.LIZJ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            pigeonError.LIZIZ = str;
            pigeonError.setLogId(bizResponse.LJII);
            ((Map) pigeonError.LJIIIZ.getValue()).put("code", String.valueOf(bizResponse.LIZIZ));
            return pigeonError;
        }

        public static PigeonError createFromErrorMsg$default(Companion companion, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str2 = null;
            }
            companion.getClass();
            PigeonError pigeonError = new PigeonError(i);
            if (str != null) {
                pigeonError.LIZJ = str;
            }
            if (str2 != null) {
                pigeonError.LIZIZ = str2;
            }
            return pigeonError;
        }
    }

    public PigeonError(int i) {
        this.LIZ = i;
    }
}
