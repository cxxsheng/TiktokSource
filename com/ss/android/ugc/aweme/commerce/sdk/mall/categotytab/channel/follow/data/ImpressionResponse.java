package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImpressionResponse {

    @SerializedName("base")
    public final Base base;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_message")
    public final String statusMessage;

    public final ImpressionResponse copy(Integer num, String str, Base base) {
        return new ImpressionResponse(num, str, base);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImpressionResponse)) {
            return false;
        }
        ImpressionResponse impressionResponse = (ImpressionResponse) obj;
        return Intrinsics.areEqual(this.statusCode, impressionResponse.statusCode) && Intrinsics.areEqual(this.statusMessage, impressionResponse.statusMessage) && Intrinsics.areEqual(this.base, impressionResponse.base);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Base base = this.base;
        return iHashCode2 + (base != null ? base.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMessage=");
        sb.append(this.statusMessage);
        sb.append(", base=");
        sb.append(this.base);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Base {

        @SerializedName("status_code")
        public final Integer statusCode;

        @SerializedName("status_message")
        public final String statusMessage;

        public final Base copy(Integer num, String str) {
            return new Base(num, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Base)) {
                return false;
            }
            Base base = (Base) obj;
            return Intrinsics.areEqual(this.statusCode, base.statusCode) && Intrinsics.areEqual(this.statusMessage, base.statusMessage);
        }

        public int hashCode() {
            Integer num = this.statusCode;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.statusMessage;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Base(statusCode=");
            sb.append(this.statusCode);
            sb.append(", statusMessage=");
            sb.append(this.statusMessage);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMessage() {
            return this.statusMessage;
        }

        public Base() {
            this(null, null);
        }

        public Base(Integer num, String str) {
            this.statusCode = num;
            this.statusMessage = str;
        }
    }

    public final Base getBase() {
        return this.base;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public ImpressionResponse() {
        this(null, null, null);
    }

    public ImpressionResponse(Integer num, String str, Base base) {
        this.statusCode = num;
        this.statusMessage = str;
        this.base = base;
    }
}
