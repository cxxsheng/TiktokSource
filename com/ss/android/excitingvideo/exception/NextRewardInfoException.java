package com.ss.android.excitingvideo.exception;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class NextRewardInfoException extends RuntimeException {
    public final String errorCode;
    public final String errorMsg;

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public static final class NullableCheckException extends NextRewardInfoException {
        /* JADX WARN: Illegal instructions before constructor call */
        public NullableCheckException(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(className);
            sb.append(" is Null.");
            super(GeckoXAdapter.INVALID_BUCKET_ID, StringBuilderCache.release(sb), null);
        }
    }

    public static final class RequestHostFinalRewardInfoError extends NextRewardInfoException {
        public RequestHostFinalRewardInfoError(String str, String str2) {
            super(str, str2, null);
        }
    }

    public static final class RequestHostPreRewardInfoError extends NextRewardInfoException {
        public RequestHostPreRewardInfoError(String str, String str2) {
            super(str, str2, null);
        }
    }

    public static final class RequestNextRewardAdError extends NextRewardInfoException {
        public RequestNextRewardAdError(String str, String str2) {
            super(str, str2, null);
        }
    }

    public NextRewardInfoException(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        super(str2);
        this.errorCode = str;
        this.errorMsg = str2;
    }
}
