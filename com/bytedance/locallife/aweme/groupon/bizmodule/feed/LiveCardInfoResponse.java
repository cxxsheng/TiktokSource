package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveCardInfoResponse {

    @SerializedName("data")
    public final String data;

    public final LiveCardInfoResponse copy(String str) {
        return new LiveCardInfoResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveCardInfoResponse) && Intrinsics.areEqual(this.data, ((LiveCardInfoResponse) obj).data);
    }

    public int hashCode() {
        String str = this.data;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCardInfoResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public LiveCardInfoResponse() {
        this(null);
    }

    public LiveCardInfoResponse(String str) {
        this.data = str;
    }
}
