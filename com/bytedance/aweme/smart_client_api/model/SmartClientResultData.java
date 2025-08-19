package com.bytedance.aweme.smart_client_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SmartClientResultData {

    @SerializedName("feed")
    public List<SmartClientAwemeInfo> feed;

    public final SmartClientResultData copy(List<SmartClientAwemeInfo> list) {
        return new SmartClientResultData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SmartClientResultData) && Intrinsics.areEqual(this.feed, ((SmartClientResultData) obj).feed);
    }

    public int hashCode() {
        List<SmartClientAwemeInfo> list = this.feed;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartClientResultData(feed=");
        sb.append(this.feed);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SmartClientAwemeInfo> getFeed() {
        return this.feed;
    }

    public final void setFeed(List<SmartClientAwemeInfo> list) {
        this.feed = list;
    }

    public SmartClientResultData(List<SmartClientAwemeInfo> list) {
        this.feed = list;
    }
}
