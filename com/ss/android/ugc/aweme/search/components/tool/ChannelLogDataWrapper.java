package com.ss.android.ugc.aweme.search.components.tool;

import X.C871740Y1p;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import java.io.Serializable;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "直接使用ChannelLogData，去掉白名单逻辑")
/* loaded from: classes15.dex */
public final class ChannelLogDataWrapper implements Serializable {
    public ChannelLogData channelLogData;
    public Set<String> coverWhiteList;

    public final ChannelLogDataWrapper copy(ChannelLogData channelLogData, Set<String> set) {
        return new ChannelLogDataWrapper(channelLogData, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelLogDataWrapper)) {
            return false;
        }
        ChannelLogDataWrapper channelLogDataWrapper = (ChannelLogDataWrapper) obj;
        return Intrinsics.areEqual(this.channelLogData, channelLogDataWrapper.channelLogData) && Intrinsics.areEqual(this.coverWhiteList, channelLogDataWrapper.coverWhiteList);
    }

    public int hashCode() {
        ChannelLogData channelLogData = this.channelLogData;
        int iHashCode = (channelLogData == null ? 0 : channelLogData.hashCode()) * 31;
        Set<String> set = this.coverWhiteList;
        return iHashCode + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelLogDataWrapper(channelLogData=");
        sb.append(this.channelLogData);
        sb.append(", coverWhiteList=");
        sb.append(this.coverWhiteList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChannelLogData getChannelLogData() {
        return this.channelLogData;
    }

    public final Set<String> getCoverWhiteList() {
        return this.coverWhiteList;
    }

    public final void setChannelLogData(ChannelLogData channelLogData) {
        this.channelLogData = channelLogData;
    }

    public final void setCoverWhiteList(Set<String> set) {
        this.coverWhiteList = set;
    }

    public ChannelLogDataWrapper(ChannelLogData channelLogData) {
        this(channelLogData, (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ));
    }

    public ChannelLogDataWrapper(ChannelLogData channelLogData, Set<String> set) {
        this.channelLogData = channelLogData;
        this.coverWhiteList = set;
    }
}
