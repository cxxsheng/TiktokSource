package com.ss.android.ugc.aweme.interaction.api.browserecord.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BrowseListResponse extends BaseResponse implements Serializable {
    public long cacheExpireTimeStamp;

    @SerializedName("cold_start_play_count")
    public final int coldStartPlayCount;

    @SerializedName("expire_time")
    public final long expireTime;

    @SerializedName("favorite_time")
    public final long favoriteTime;

    @SerializedName("favorite_uid")
    public final String favoriteUid;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("like_list")
    public final List<BrowseItem> listList;

    @SerializedName("max_cursor")
    public final long maxCursor;

    @SerializedName("min_cursor")
    public final long minCursor;

    @SerializedName("play_count")
    public final long playCount;

    @SerializedName("play_uv_count")
    public final long playUvCount;

    @SerializedName("ttl_days")
    public final long ttlDays;

    @SerializedName("valid_cached_visitors")
    public final List<CachedVisitorStruct> validCachedVisitors;

    @SerializedName("visitor_list")
    public List<BrowseItem> visitorList;

    public final BrowseListResponse copy(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, List<CachedVisitorStruct> list3, int i, long j8, String str) {
        return new BrowseListResponse(j, list, list2, j2, j3, z, j4, j5, j6, j7, list3, i, j8, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowseListResponse)) {
            return false;
        }
        BrowseListResponse browseListResponse = (BrowseListResponse) obj;
        return this.cacheExpireTimeStamp == browseListResponse.cacheExpireTimeStamp && Intrinsics.areEqual(this.visitorList, browseListResponse.visitorList) && Intrinsics.areEqual(this.listList, browseListResponse.listList) && this.maxCursor == browseListResponse.maxCursor && this.minCursor == browseListResponse.minCursor && this.hasMore == browseListResponse.hasMore && this.expireTime == browseListResponse.expireTime && this.playCount == browseListResponse.playCount && this.playUvCount == browseListResponse.playUvCount && this.ttlDays == browseListResponse.ttlDays && Intrinsics.areEqual(this.validCachedVisitors, browseListResponse.validCachedVisitors) && this.coldStartPlayCount == browseListResponse.coldStartPlayCount && this.favoriteTime == browseListResponse.favoriteTime && Intrinsics.areEqual(this.favoriteUid, browseListResponse.favoriteUid);
    }

    public int hashCode() {
        long j = this.cacheExpireTimeStamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<BrowseItem> list = this.visitorList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<BrowseItem> list2 = this.listList;
        int iHashCode2 = list2 == null ? 0 : list2.hashCode();
        long j2 = this.maxCursor;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.minCursor;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        int i4 = this.hasMore ? 1231 : 1237;
        long j4 = this.expireTime;
        int i5 = (((i3 + i4) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.playCount;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.playUvCount;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.ttlDays;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        List<CachedVisitorStruct> list3 = this.validCachedVisitors;
        int iHashCode3 = (((i8 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.coldStartPlayCount) * 31;
        long j8 = this.favoriteTime;
        int i9 = (iHashCode3 + ((int) ((j8 >>> 32) ^ j8))) * 31;
        String str = this.favoriteUid;
        return i9 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return "BrowseListResponse(cacheExpireTimeStamp=" + this.cacheExpireTimeStamp + ", visitorList=" + this.visitorList + ", listList=" + this.listList + ", maxCursor=" + this.maxCursor + ", minCursor=" + this.minCursor + ", hasMore=" + this.hasMore + ", expireTime=" + this.expireTime + ", playCount=" + this.playCount + ", playUvCount=" + this.playUvCount + ", ttlDays=" + this.ttlDays + ", validCachedVisitors=" + this.validCachedVisitors + ", coldStartPlayCount=" + this.coldStartPlayCount + ", favoriteTime=" + this.favoriteTime + ", favoriteUid=" + this.favoriteUid + ')';
    }

    public final long getCacheExpireTimeStamp() {
        return this.cacheExpireTimeStamp;
    }

    public final int getColdStartPlayCount() {
        return this.coldStartPlayCount;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final long getFavoriteTime() {
        return this.favoriteTime;
    }

    public final String getFavoriteUid() {
        return this.favoriteUid;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<BrowseItem> getListList() {
        return this.listList;
    }

    public final long getMaxCursor() {
        return this.maxCursor;
    }

    public final long getMinCursor() {
        return this.minCursor;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final long getPlayUvCount() {
        return this.playUvCount;
    }

    public final long getTtlDays() {
        return this.ttlDays;
    }

    public final List<CachedVisitorStruct> getValidCachedVisitors() {
        return this.validCachedVisitors;
    }

    public final List<BrowseItem> getVisitorList() {
        return this.visitorList;
    }

    public BrowseListResponse() {
        this(0L, new ArrayList(), new ArrayList(), 0L, 0L, false, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j) {
        this(j, new ArrayList(), new ArrayList(), 0L, 0L, false, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list) {
        this(j, list, new ArrayList(), 0L, 0L, false, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2) {
        this(j, list, list2, 0L, 0L, false, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2) {
        this(j, list, list2, j2, 0L, false, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3) {
        this(j, list, list2, j2, j3, false, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6) {
        this(j, list, list2, j2, j3, z, j4, j5, j6, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, List<CachedVisitorStruct> list3, int i, long j8, String str) {
        this.cacheExpireTimeStamp = j;
        this.visitorList = list;
        this.listList = list2;
        this.maxCursor = j2;
        this.minCursor = j3;
        this.hasMore = z;
        this.expireTime = j4;
        this.playCount = j5;
        this.playUvCount = j6;
        this.ttlDays = j7;
        this.validCachedVisitors = list3;
        this.coldStartPlayCount = i;
        this.favoriteTime = j8;
        this.favoriteUid = str;
    }

    public final void setCacheExpireTimeStamp(long j) {
        this.cacheExpireTimeStamp = j;
    }

    public final void setVisitorList(List<BrowseItem> list) {
        this.visitorList = list;
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z) {
        this(j, list, list2, j2, j3, z, 0L, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4) {
        this(j, list, list2, j2, j3, z, j4, 0L, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5) {
        this(j, list, list2, j2, j3, z, j4, j5, 0L, 30L, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6, long j7) {
        this(j, list, list2, j2, j3, z, j4, j5, j6, j7, null, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, List<CachedVisitorStruct> list3) {
        this(j, list, list2, j2, j3, z, j4, j5, j6, j7, list3, 0, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, List<CachedVisitorStruct> list3, int i) {
        this(j, list, list2, j2, j3, z, j4, j5, j6, j7, list3, i, 0L, null);
    }

    public BrowseListResponse(long j, List<BrowseItem> list, List<BrowseItem> list2, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, List<CachedVisitorStruct> list3, int i, long j8) {
        this(j, list, list2, j2, j3, z, j4, j5, j6, j7, list3, i, j8, null);
    }
}
