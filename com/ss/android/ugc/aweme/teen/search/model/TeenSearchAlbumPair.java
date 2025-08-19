package com.ss.android.ugc.aweme.teen.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchAlbumPair implements Serializable {

    @SerializedName("album")
    public TeenAlbumInfo album;

    @SerializedName("is_recommend")
    public boolean isRecommend;

    @SerializedName("match_contents")
    public List<TeenSearchAlbumMatchContent> matchContents;

    @SerializedName("search_attached_info")
    public String searchAttachedInfo;

    @SerializedName("search_id")
    public String searchId;

    public final TeenSearchAlbumPair copy(TeenAlbumInfo teenAlbumInfo, List<TeenSearchAlbumMatchContent> matchContents, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(matchContents, "matchContents");
        return new TeenSearchAlbumPair(teenAlbumInfo, matchContents, str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenSearchAlbumPair)) {
            return false;
        }
        TeenSearchAlbumPair teenSearchAlbumPair = (TeenSearchAlbumPair) obj;
        return Intrinsics.areEqual(this.album, teenSearchAlbumPair.album) && Intrinsics.areEqual(this.matchContents, teenSearchAlbumPair.matchContents) && Intrinsics.areEqual(this.searchId, teenSearchAlbumPair.searchId) && Intrinsics.areEqual(this.searchAttachedInfo, teenSearchAlbumPair.searchAttachedInfo) && this.isRecommend == teenSearchAlbumPair.isRecommend;
    }

    public int hashCode() {
        TeenAlbumInfo teenAlbumInfo = this.album;
        int iHashCode = (((teenAlbumInfo == null ? 0 : teenAlbumInfo.hashCode()) * 31) + this.matchContents.hashCode()) * 31;
        String str = this.searchId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.searchAttachedInfo;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isRecommend ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSearchAlbumPair(album=");
        sb.append(this.album);
        sb.append(", matchContents=");
        sb.append(this.matchContents);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(", searchAttachedInfo=");
        sb.append(this.searchAttachedInfo);
        sb.append(", isRecommend=");
        sb.append(this.isRecommend);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TeenAlbumInfo getAlbum() {
        return this.album;
    }

    public final List<TeenSearchAlbumMatchContent> getMatchContents() {
        return this.matchContents;
    }

    public final String getSearchAttachedInfo() {
        return this.searchAttachedInfo;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }

    public TeenSearchAlbumPair() {
        this(null, new ArrayList(), null, null, false);
    }

    public final void setAlbum(TeenAlbumInfo teenAlbumInfo) {
        this.album = teenAlbumInfo;
    }

    public final void setRecommend(boolean z) {
        this.isRecommend = z;
    }

    public final void setSearchAttachedInfo(String str) {
        this.searchAttachedInfo = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setMatchContents(List<TeenSearchAlbumMatchContent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.matchContents = list;
    }

    public TeenSearchAlbumPair(TeenAlbumInfo teenAlbumInfo, List<TeenSearchAlbumMatchContent> matchContents, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(matchContents, "matchContents");
        this.album = teenAlbumInfo;
        this.matchContents = matchContents;
        this.searchId = str;
        this.searchAttachedInfo = str2;
        this.isRecommend = z;
    }
}
