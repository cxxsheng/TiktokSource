package com.bytedance.locallife.aweme.groupon.guesslike.router;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ChannelConfig {

    @SerializedName("channel_list")
    public final List<String> channelList;

    public final ChannelConfig copy(List<String> list) {
        return new ChannelConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChannelConfig) && Intrinsics.areEqual(this.channelList, ((ChannelConfig) obj).channelList);
    }

    public int hashCode() {
        List<String> list = this.channelList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelConfig(channelList=");
        sb.append(this.channelList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getChannelList() {
        return this.channelList;
    }

    public ChannelConfig() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"life_trade_c_order_detail", "poi_lynx_trade_rebuy_recommendation", "poi_lynx_trade_payment_complete", "poi_lynx_trade_verification_complete"}));
    }

    public ChannelConfig(List<String> list) {
        this.channelList = list;
    }
}
