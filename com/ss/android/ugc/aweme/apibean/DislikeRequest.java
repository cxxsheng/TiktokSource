package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DislikeRequest {

    @SerializedName("action_type")
    public final Integer actionType;

    @SerializedName("author_ids")
    public final List<String> authorIds;

    @SerializedName("dislike_item_type")
    public final Integer dislikeItemType;

    @SerializedName("item_id")
    public final String itemId;

    public final DislikeRequest copy(String str, List<String> list, Integer num, Integer num2) {
        return new DislikeRequest(str, list, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DislikeRequest)) {
            return false;
        }
        DislikeRequest dislikeRequest = (DislikeRequest) obj;
        return Intrinsics.areEqual(this.itemId, dislikeRequest.itemId) && Intrinsics.areEqual(this.authorIds, dislikeRequest.authorIds) && Intrinsics.areEqual(this.dislikeItemType, dislikeRequest.dislikeItemType) && Intrinsics.areEqual(this.actionType, dislikeRequest.actionType);
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.authorIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.dislikeItemType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.actionType;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeRequest(itemId=");
        sb.append(this.itemId);
        sb.append(", authorIds=");
        sb.append(this.authorIds);
        sb.append(", dislikeItemType=");
        sb.append(this.dislikeItemType);
        sb.append(", actionType=");
        sb.append(this.actionType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final List<String> getAuthorIds() {
        return this.authorIds;
    }

    public final Integer getDislikeItemType() {
        return this.dislikeItemType;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public DislikeRequest() {
        this(null, null, null, null);
    }

    public DislikeRequest(String str, List<String> list, Integer num, Integer num2) {
        this.itemId = str;
        this.authorIds = list;
        this.dislikeItemType = num;
        this.actionType = num2;
    }
}
