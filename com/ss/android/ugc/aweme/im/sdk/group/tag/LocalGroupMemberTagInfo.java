package com.ss.android.ugc.aweme.im.sdk.group.tag;

import com.bd.im.model.group.tag.TagItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LocalGroupMemberTagInfo implements Serializable {

    @SerializedName("display_tag_str")
    public String displayTagSettingStr;

    @SerializedName("group_owner_id")
    public Long groupOwnerId;

    @SerializedName("request_time")
    public long requestTime;

    @SerializedName("tag_item_map")
    public Map<String, TagItem> tagItemMap;

    public final LocalGroupMemberTagInfo copy(String str, Map<String, TagItem> map, long j, Long l) {
        return new LocalGroupMemberTagInfo(str, map, j, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalGroupMemberTagInfo)) {
            return false;
        }
        LocalGroupMemberTagInfo localGroupMemberTagInfo = (LocalGroupMemberTagInfo) obj;
        return Intrinsics.areEqual(this.displayTagSettingStr, localGroupMemberTagInfo.displayTagSettingStr) && Intrinsics.areEqual(this.tagItemMap, localGroupMemberTagInfo.tagItemMap) && this.requestTime == localGroupMemberTagInfo.requestTime && Intrinsics.areEqual(this.groupOwnerId, localGroupMemberTagInfo.groupOwnerId);
    }

    public int hashCode() {
        String str = this.displayTagSettingStr;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, TagItem> map = this.tagItemMap;
        int iHashCode2 = map == null ? 0 : map.hashCode();
        long j = this.requestTime;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.groupOwnerId;
        return i + (l != null ? l.hashCode() : 0);
    }

    public final String getDisplayTagSettingStr() {
        return this.displayTagSettingStr;
    }

    public final Long getGroupOwnerId() {
        return this.groupOwnerId;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final Map<String, TagItem> getTagItemMap() {
        return this.tagItemMap;
    }

    public LocalGroupMemberTagInfo() {
        this(null, new HashMap(), 0L, 0L);
    }

    public String toString() {
        Set<String> setKeySet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displayTagSettingStr:");
        sb.append(this.displayTagSettingStr);
        sb.append(", tagItemMap:");
        Map<String, TagItem> map = this.tagItemMap;
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        sb.append(setKeySet);
        sb.append(", requestTime:");
        sb.append(this.requestTime);
        sb.append(", groupOwnerId:");
        sb.append(this.groupOwnerId);
        return StringBuilderCache.release(sb);
    }

    public final void setDisplayTagSettingStr(String str) {
        this.displayTagSettingStr = str;
    }

    public final void setGroupOwnerId(Long l) {
        this.groupOwnerId = l;
    }

    public final void setRequestTime(long j) {
        this.requestTime = j;
    }

    public final void setTagItemMap(Map<String, TagItem> map) {
        this.tagItemMap = map;
    }

    public LocalGroupMemberTagInfo(String str, Map<String, TagItem> map, long j, Long l) {
        this.displayTagSettingStr = str;
        this.tagItemMap = map;
        this.requestTime = j;
        this.groupOwnerId = l;
    }
}
