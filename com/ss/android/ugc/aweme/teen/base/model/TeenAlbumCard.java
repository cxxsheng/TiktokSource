package com.ss.android.ugc.aweme.teen.base.model;

import X.C404590Fmw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumCard extends C404590Fmw {

    @SerializedName("album_info")
    public final TeenAlbumInfo albumInfo;

    @SerializedName("aweme_info")
    public final Aweme awemeInfo;

    @SerializedName("aweme_list")
    public final List<Aweme> awemeList;

    @SerializedName("has_more")
    public final boolean hasMore;

    public final TeenAlbumCard copy(TeenAlbumInfo teenAlbumInfo, Aweme aweme, List<Aweme> list, boolean z) {
        return new TeenAlbumCard(teenAlbumInfo, aweme, list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenAlbumCard)) {
            return false;
        }
        TeenAlbumCard teenAlbumCard = (TeenAlbumCard) obj;
        return Intrinsics.areEqual(this.albumInfo, teenAlbumCard.albumInfo) && Intrinsics.areEqual(this.awemeInfo, teenAlbumCard.awemeInfo) && Intrinsics.areEqual(this.awemeList, teenAlbumCard.awemeList) && this.hasMore == teenAlbumCard.hasMore;
    }

    public int hashCode() {
        TeenAlbumInfo teenAlbumInfo = this.albumInfo;
        int iHashCode = (teenAlbumInfo == null ? 0 : teenAlbumInfo.hashCode()) * 31;
        Aweme aweme = this.awemeInfo;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        List<Aweme> list = this.awemeList;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.hasMore ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAlbumCard(albumInfo=");
        sb.append(this.albumInfo);
        sb.append(", awemeInfo=");
        sb.append(this.awemeInfo);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TeenAlbumInfo getAlbumInfo() {
        return this.albumInfo;
    }

    public final Aweme getAwemeInfo() {
        return this.awemeInfo;
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public TeenAlbumCard() {
        this(null, null, null, false);
    }

    public TeenAlbumCard(TeenAlbumInfo teenAlbumInfo, Aweme aweme, List<Aweme> list, boolean z) {
        this.albumInfo = teenAlbumInfo;
        this.awemeInfo = aweme;
        this.awemeList = list;
        this.hasMore = z;
    }
}
