package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChannelNameList {

    @SerializedName("channel_names")
    public final Map<String, Integer> channel_names;

    public final ChannelNameList copy(Map<String, Integer> map) {
        return new ChannelNameList(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChannelNameList) && Intrinsics.areEqual(this.channel_names, ((ChannelNameList) obj).channel_names);
    }

    public int hashCode() {
        Map<String, Integer> map = this.channel_names;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelNameList(channel_names=");
        sb.append(this.channel_names);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Integer> getChannel_names() {
        return this.channel_names;
    }

    public ChannelNameList() {
        this(new LinkedHashMap());
    }

    public ChannelNameList(Map<String, Integer> map) {
        this.channel_names = map;
    }
}
