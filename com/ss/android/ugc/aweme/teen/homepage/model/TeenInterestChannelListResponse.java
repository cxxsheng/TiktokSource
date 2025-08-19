package com.ss.android.ugc.aweme.teen.homepage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenInterestChannelListResponse extends BaseResponse {

    @SerializedName("channel_list")
    public List<TeenChannel> channelList;

    public final TeenInterestChannelListResponse copy(List<TeenChannel> list) {
        return new TeenInterestChannelListResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenInterestChannelListResponse) && Intrinsics.areEqual(this.channelList, ((TeenInterestChannelListResponse) obj).channelList);
    }

    public int hashCode() {
        List<TeenChannel> list = this.channelList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenInterestChannelListResponse(channelList=");
        sb.append(this.channelList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenChannel> getChannelList() {
        return this.channelList;
    }

    public TeenInterestChannelListResponse() {
        this(null);
    }

    public final void setChannelList(List<TeenChannel> list) {
        this.channelList = list;
    }

    public TeenInterestChannelListResponse(List<TeenChannel> list) {
        this.channelList = list;
    }
}
