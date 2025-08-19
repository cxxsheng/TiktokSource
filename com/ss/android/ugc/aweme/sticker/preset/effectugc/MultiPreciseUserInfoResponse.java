package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MultiPreciseUserInfoResponse implements Serializable {

    @SerializedName("data")
    public final Map<Long, MediaUserInfo> data;

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final int statusCode;

    public final MultiPreciseUserInfoResponse copy(int i, String str, Map<Long, MediaUserInfo> map) {
        return new MultiPreciseUserInfoResponse(i, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiPreciseUserInfoResponse)) {
            return false;
        }
        MultiPreciseUserInfoResponse multiPreciseUserInfoResponse = (MultiPreciseUserInfoResponse) obj;
        return this.statusCode == multiPreciseUserInfoResponse.statusCode && Intrinsics.areEqual(this.message, multiPreciseUserInfoResponse.message) && Intrinsics.areEqual(this.data, multiPreciseUserInfoResponse.data);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.message;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<Long, MediaUserInfo> map = this.data;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiPreciseUserInfoResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Long, MediaUserInfo> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public MultiPreciseUserInfoResponse() {
        this(-1, null, null);
    }

    public MultiPreciseUserInfoResponse(int i, String str, Map<Long, MediaUserInfo> map) {
        this.statusCode = i;
        this.message = str;
        this.data = map;
    }
}
