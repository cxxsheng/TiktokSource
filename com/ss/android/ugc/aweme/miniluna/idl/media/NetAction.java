package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C20793616Ih;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NetAction {
    public static final C20793616Ih Companion = new Object() { // from class: X.16Ih
    };

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName("feed_related_items")
    public final List<FeedRelatedItem> feedRelatedItems;

    @SerializedName("feed_request_id")
    public final String feedRequestId;

    @SerializedName("is_collected")
    public final boolean isCollected;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("item_type")
    public final String itemType;

    @SerializedName("need_report_feed")
    public final Boolean needReportFeed;

    @SerializedName("queue_type")
    public final String queueType;

    @SerializedName("scene_name")
    public final String sceneName;

    public final NetAction copy(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, List<FeedRelatedItem> list, String str6) {
        return new NetAction(str, str2, str3, str4, str5, z, bool, list, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetAction)) {
            return false;
        }
        NetAction netAction = (NetAction) obj;
        return Intrinsics.areEqual(this.actionType, netAction.actionType) && Intrinsics.areEqual(this.itemType, netAction.itemType) && Intrinsics.areEqual(this.itemId, netAction.itemId) && Intrinsics.areEqual(this.sceneName, netAction.sceneName) && Intrinsics.areEqual(this.queueType, netAction.queueType) && this.isCollected == netAction.isCollected && Intrinsics.areEqual(this.needReportFeed, netAction.needReportFeed) && Intrinsics.areEqual(this.feedRelatedItems, netAction.feedRelatedItems) && Intrinsics.areEqual(this.feedRequestId, netAction.feedRequestId);
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sceneName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.queueType;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isCollected ? 1231 : 1237)) * 31;
        Boolean bool = this.needReportFeed;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<FeedRelatedItem> list = this.feedRelatedItems;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.feedRequestId;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetAction(actionType=");
        sb.append(this.actionType);
        sb.append(", itemType=");
        sb.append(this.itemType);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", sceneName=");
        sb.append(this.sceneName);
        sb.append(", queueType=");
        sb.append(this.queueType);
        sb.append(", isCollected=");
        sb.append(this.isCollected);
        sb.append(", needReportFeed=");
        sb.append(this.needReportFeed);
        sb.append(", feedRelatedItems=");
        sb.append(this.feedRelatedItems);
        sb.append(", feedRequestId=");
        sb.append(this.feedRequestId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final List<FeedRelatedItem> getFeedRelatedItems() {
        return this.feedRelatedItems;
    }

    public final String getFeedRequestId() {
        return this.feedRequestId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Boolean getNeedReportFeed() {
        return this.needReportFeed;
    }

    public final String getQueueType() {
        return this.queueType;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public NetAction() {
        this(null, null, null, null, null, false, null, null, null);
    }

    public NetAction(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, List<FeedRelatedItem> list, String str6) {
        this.actionType = str;
        this.itemType = str2;
        this.itemId = str3;
        this.sceneName = str4;
        this.queueType = str5;
        this.isCollected = z;
        this.needReportFeed = bool;
        this.feedRelatedItems = list;
        this.feedRequestId = str6;
    }
}
