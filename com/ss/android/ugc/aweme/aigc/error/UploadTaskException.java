package com.ss.android.ugc.aweme.aigc.error;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class UploadTaskException extends IllegalStateException {
    public final String effectId;
    public final int errorCode;
    public final String errorMsg;
    public final Object result;

    public final String getEffectId() {
        return this.effectId;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Object getResult() {
        return this.result;
    }

    public static final class ApiException extends UploadTaskException {
        public ApiException() {
            this(null);
        }

        public ApiException(Object obj) {
            super(-100030, null, null, obj, null);
        }
    }

    public static final class DownloadException extends UploadTaskException {
        public DownloadException() {
            this(null);
        }

        public DownloadException(Object obj) {
            super(-100026, null, "download failed", obj, null);
        }
    }

    public static final class CheckResultException extends UploadTaskException {
        public static final CheckResultException INSTANCE = new CheckResultException();

        public CheckResultException() {
            super(-100022, null, null, null, null);
        }
    }

    public static final class NetError extends UploadTaskException {
        public static final NetError INSTANCE = new NetError();

        public NetError() {
            super(-100031, null, "网络异常，请检查网络", null, null);
        }
    }

    public static final class TimeoutException extends UploadTaskException {
        public static final TimeoutException INSTANCE = new TimeoutException();

        public TimeoutException() {
            super(-100031, null, "任务超时", null, null);
        }
    }

    public static final class AuthException extends UploadTaskException {
        public AuthException(String str) {
            super(-100023, null, str, null, null);
        }
    }

    public static final class UploadImageException extends UploadTaskException {
        public UploadImageException(String str) {
            super(-100024, null, str, null, null);
        }
    }

    public static final class ClientReviewException extends UploadTaskException {
        public ClientReviewException(String str, Object obj) {
            super(-100029, null, str, obj, null);
        }
    }

    public static final class GetEffectException extends UploadTaskException {
        public GetEffectException(String str, String str2) {
            super(-100025, str, str2, null, null);
        }
    }

    public static final class QueryException extends UploadTaskException {
        public QueryException(String str, Object obj) {
            super(-100018, null, null, obj, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UploadTaskException(int i, String str, String str2, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        if (str2 == null) {
            str3 = "upload task failed";
        } else {
            str3 = str2;
        }
        super(str3);
        this.errorCode = i;
        this.effectId = str;
        this.errorMsg = str2;
        this.result = obj;
    }
}
