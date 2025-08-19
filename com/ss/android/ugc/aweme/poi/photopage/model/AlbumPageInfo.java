package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AlbumPageInfo implements Serializable {

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("next_page")
    public Integer nextOffset;

    @SerializedName("photo_info")
    public List<PhotoData> photoData;

    @SerializedName("photo_info_string")
    public List<String> photoDataForLynx;

    @SerializedName("total_count")
    public final Integer tabCount;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("tab_name")
    public final String tabName;

    public final AlbumPageInfo copy(String str, String str2, Integer num, List<PhotoData> list, List<String> list2, Boolean bool, Integer num2) {
        return new AlbumPageInfo(str, str2, num, list, list2, bool, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumPageInfo)) {
            return false;
        }
        AlbumPageInfo albumPageInfo = (AlbumPageInfo) obj;
        return Intrinsics.areEqual(this.tabName, albumPageInfo.tabName) && Intrinsics.areEqual(this.tabId, albumPageInfo.tabId) && Intrinsics.areEqual(this.tabCount, albumPageInfo.tabCount) && Intrinsics.areEqual(this.photoData, albumPageInfo.photoData) && Intrinsics.areEqual(this.photoDataForLynx, albumPageInfo.photoDataForLynx) && Intrinsics.areEqual(this.hasMore, albumPageInfo.hasMore) && Intrinsics.areEqual(this.nextOffset, albumPageInfo.nextOffset);
    }

    public int hashCode() {
        String str = this.tabName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tabId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.tabCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<PhotoData> list = this.photoData;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.photoDataForLynx;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.hasMore;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.nextOffset;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumPageInfo(tabName=");
        sb.append(this.tabName);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(", tabCount=");
        sb.append(this.tabCount);
        sb.append(", photoData=");
        sb.append(this.photoData);
        sb.append(", photoDataForLynx=");
        sb.append(this.photoDataForLynx);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", nextOffset=");
        sb.append(this.nextOffset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final Integer getNextOffset() {
        return this.nextOffset;
    }

    public final List<PhotoData> getPhotoData() {
        return this.photoData;
    }

    public final List<String> getPhotoDataForLynx() {
        return this.photoDataForLynx;
    }

    public final Integer getTabCount() {
        return this.tabCount;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public AlbumPageInfo() {
        this("", "", 100, null, null, Boolean.TRUE, 1);
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public final void setPhotoData(List<PhotoData> list) {
        this.photoData = list;
    }

    public final void setPhotoDataForLynx(List<String> list) {
        this.photoDataForLynx = list;
    }

    public AlbumPageInfo(String str, String str2, Integer num, List<PhotoData> list, List<String> list2, Boolean bool, Integer num2) {
        this.tabName = str;
        this.tabId = str2;
        this.tabCount = num;
        this.photoData = list;
        this.photoDataForLynx = list2;
        this.hasMore = bool;
        this.nextOffset = num2;
    }
}
