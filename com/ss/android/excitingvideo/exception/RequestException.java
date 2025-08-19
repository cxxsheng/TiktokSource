package com.ss.android.excitingvideo.exception;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes35.dex */
public abstract class RequestException extends RuntimeException {
    public final int errorCode;
    public final String errorMsg;

    public static final class FetchException extends RequestException {
        public final String codeString;

        public final String getCodeString() {
            return this.codeString;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public FetchException(String str, String str2) {
            int iIntValue;
            Integer intOrNull;
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            super(iIntValue, str2, null);
            this.codeString = str;
        }
    }

    public static final class PostSendException extends RequestException {
        public final String errorMsg;

        @Override // com.ss.android.excitingvideo.exception.RequestException
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostSendException(int i, String errorMsg) {
            super(i, errorMsg, null);
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.errorMsg = errorMsg;
        }
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public static final class LoadMoreException extends RequestException {
        public LoadMoreException(int i, String str) {
            super(i, str, null);
        }
    }

    public static final class PreloadNGRequestException extends RequestException {
        public PreloadNGRequestException(int i, String str) {
            super(i, str, null);
        }
    }

    public RequestException(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        super(str);
        this.errorCode = i;
        this.errorMsg = str;
    }
}
