package com.ss.android.ugc.aweme.teen.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchAlbumResponse extends TeenSearchApiResult {

    @SerializedName("backup_albums")
    public List<TeenAlbumInfo> backupAlbumList;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("search_album_list")
    public List<TeenSearchAlbumPair> searchAlbumList;

    @SerializedName("search_id")
    public String searchId;

    public final TeenSearchAlbumResponse copy(String str, List<TeenSearchAlbumPair> searchAlbumList, boolean z, List<TeenAlbumInfo> backupAlbumList, int i) {
        Intrinsics.checkNotNullParameter(searchAlbumList, "searchAlbumList");
        Intrinsics.checkNotNullParameter(backupAlbumList, "backupAlbumList");
        return new TeenSearchAlbumResponse(str, searchAlbumList, z, backupAlbumList, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenSearchAlbumResponse)) {
            return false;
        }
        TeenSearchAlbumResponse teenSearchAlbumResponse = (TeenSearchAlbumResponse) obj;
        return Intrinsics.areEqual(this.searchId, teenSearchAlbumResponse.searchId) && Intrinsics.areEqual(this.searchAlbumList, teenSearchAlbumResponse.searchAlbumList) && this.hasMore == teenSearchAlbumResponse.hasMore && Intrinsics.areEqual(this.backupAlbumList, teenSearchAlbumResponse.backupAlbumList) && this.cursor == teenSearchAlbumResponse.cursor;
    }

    public int hashCode() {
        String str = this.searchId;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.searchAlbumList.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.backupAlbumList.hashCode()) * 31) + this.cursor;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSearchAlbumResponse(searchId=");
        sb.append(this.searchId);
        sb.append(", searchAlbumList=");
        sb.append(this.searchAlbumList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", backupAlbumList=");
        sb.append(this.backupAlbumList);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenAlbumInfo> getBackupAlbumList() {
        return this.backupAlbumList;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<TeenSearchAlbumPair> getSearchAlbumList() {
        return this.searchAlbumList;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final boolean ifAnySearchResult() {
        TeenSearchAlbumPair teenSearchAlbumPair;
        List<TeenSearchAlbumPair> list = this.searchAlbumList;
        if (list == null || list.isEmpty() || ((teenSearchAlbumPair = (TeenSearchAlbumPair) CollectionsKt___CollectionsKt.first((List) this.searchAlbumList)) != null && teenSearchAlbumPair.isRecommend())) {
            return false;
        }
        return true;
    }

    public TeenSearchAlbumResponse() {
        this("", new ArrayList(), false, new ArrayList(), 0);
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setBackupAlbumList(List<TeenAlbumInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.backupAlbumList = list;
    }

    public final void setSearchAlbumList(List<TeenSearchAlbumPair> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.searchAlbumList = list;
    }

    public TeenSearchAlbumResponse(String str, List<TeenSearchAlbumPair> searchAlbumList, boolean z, List<TeenAlbumInfo> backupAlbumList, int i) {
        Intrinsics.checkNotNullParameter(searchAlbumList, "searchAlbumList");
        Intrinsics.checkNotNullParameter(backupAlbumList, "backupAlbumList");
        this.searchId = str;
        this.searchAlbumList = searchAlbumList;
        this.hasMore = z;
        this.backupAlbumList = backupAlbumList;
        this.cursor = i;
    }
}
