package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import X.C977710bRO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedPartyRefreshParams {
    public static final C977710bRO Companion = new Object() { // from class: X.0bRO
    };

    @SerializedName("feed_update_id_list")
    public final List<String> feedUpdateIdList;

    @SerializedName("feed_update_req_list")
    public final List<String> feedUpdateReqList;

    @SerializedName("refresh_mode")
    public final Integer refreshMode;

    @SerializedName("tab_id")
    public final Integer tabId;

    @SerializedName("trigger_event")
    public final String triggerEvent;

    public final FeedPartyRefreshParams copy(String str, Integer num, Integer num2, List<String> list, List<String> list2) {
        return new FeedPartyRefreshParams(str, num, num2, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedPartyRefreshParams)) {
            return false;
        }
        FeedPartyRefreshParams feedPartyRefreshParams = (FeedPartyRefreshParams) obj;
        return Intrinsics.areEqual(this.triggerEvent, feedPartyRefreshParams.triggerEvent) && Intrinsics.areEqual(this.refreshMode, feedPartyRefreshParams.refreshMode) && Intrinsics.areEqual(this.tabId, feedPartyRefreshParams.tabId) && Intrinsics.areEqual(this.feedUpdateIdList, feedPartyRefreshParams.feedUpdateIdList) && Intrinsics.areEqual(this.feedUpdateReqList, feedPartyRefreshParams.feedUpdateReqList);
    }

    public int hashCode() {
        String str = this.triggerEvent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.refreshMode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.tabId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.feedUpdateIdList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.feedUpdateReqList;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPartyRefreshParams(triggerEvent=");
        sb.append(this.triggerEvent);
        sb.append(", refreshMode=");
        sb.append(this.refreshMode);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(", feedUpdateIdList=");
        sb.append(this.feedUpdateIdList);
        sb.append(", feedUpdateReqList=");
        sb.append(this.feedUpdateReqList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getFeedUpdateIdList() {
        return this.feedUpdateIdList;
    }

    public final List<String> getFeedUpdateReqList() {
        return this.feedUpdateReqList;
    }

    public final Integer getRefreshMode() {
        return this.refreshMode;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final String getTriggerEvent() {
        return this.triggerEvent;
    }

    public FeedPartyRefreshParams() {
        this("", 0, null, null, null);
    }

    public FeedPartyRefreshParams(String str, Integer num, Integer num2, List<String> list, List<String> list2) {
        this.triggerEvent = str;
        this.refreshMode = num;
        this.tabId = num2;
        this.feedUpdateIdList = list;
        this.feedUpdateReqList = list2;
    }
}
