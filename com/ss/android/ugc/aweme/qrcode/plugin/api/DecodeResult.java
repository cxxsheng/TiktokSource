package com.ss.android.ugc.aweme.qrcode.plugin.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DecodeResult {
    public static final Companion Companion = new Companion();
    public final int extCode;
    public final String message;
    public final String result;
    public final int status;

    public final DecodeResult copy(int i, String str, String message, int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new DecodeResult(i, str, message, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DecodeResult)) {
            return false;
        }
        DecodeResult decodeResult = (DecodeResult) obj;
        return this.status == decodeResult.status && Intrinsics.areEqual(this.result, decodeResult.result) && Intrinsics.areEqual(this.message, decodeResult.message) && this.extCode == decodeResult.extCode;
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.result;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.message.hashCode()) * 31) + this.extCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecodeResult(status=");
        sb.append(this.status);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", extCode=");
        sb.append(this.extCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getExtCode() {
        return this.extCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public static final class Companion {
        public final DecodeResult successResult(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new DecodeResult(0, result, "", 0);
        }

        public final DecodeResult errorResult(int i, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new DecodeResult(-1, null, message, i);
        }
    }

    public DecodeResult(int i, String str, String message, int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = i;
        this.result = str;
        this.message = message;
        this.extCode = i2;
    }
}
