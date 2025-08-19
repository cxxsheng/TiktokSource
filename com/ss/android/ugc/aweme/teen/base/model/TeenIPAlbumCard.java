package com.ss.android.ugc.aweme.teen.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenIPAlbumCard implements Serializable {

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public final String alias;

    @SerializedName("key_word")
    public final String keyWord;

    @SerializedName("key_word_alias")
    public final String keyWordAlias;

    @SerializedName("series_album_cnt")
    public final Integer seriesAlbumCount;

    @SerializedName("series_album_list")
    public final List<TeenAlbumInfo> seriesAlbumList;

    @SerializedName("specific_album")
    public final TeenAlbumInfo specificAlbum;

    public final TeenIPAlbumCard copy(TeenAlbumInfo teenAlbumInfo, List<TeenAlbumInfo> list, Integer num, String str, String str2, String str3) {
        return new TeenIPAlbumCard(teenAlbumInfo, list, num, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenIPAlbumCard)) {
            return false;
        }
        TeenIPAlbumCard teenIPAlbumCard = (TeenIPAlbumCard) obj;
        return Intrinsics.areEqual(this.specificAlbum, teenIPAlbumCard.specificAlbum) && Intrinsics.areEqual(this.seriesAlbumList, teenIPAlbumCard.seriesAlbumList) && Intrinsics.areEqual(this.seriesAlbumCount, teenIPAlbumCard.seriesAlbumCount) && Intrinsics.areEqual(this.alias, teenIPAlbumCard.alias) && Intrinsics.areEqual(this.keyWord, teenIPAlbumCard.keyWord) && Intrinsics.areEqual(this.keyWordAlias, teenIPAlbumCard.keyWordAlias);
    }

    public int hashCode() {
        TeenAlbumInfo teenAlbumInfo = this.specificAlbum;
        int iHashCode = (teenAlbumInfo == null ? 0 : teenAlbumInfo.hashCode()) * 31;
        List<TeenAlbumInfo> list = this.seriesAlbumList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.seriesAlbumCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.alias;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.keyWord;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.keyWordAlias;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenIPAlbumCard(specificAlbum=");
        sb.append(this.specificAlbum);
        sb.append(", seriesAlbumList=");
        sb.append(this.seriesAlbumList);
        sb.append(", seriesAlbumCount=");
        sb.append(this.seriesAlbumCount);
        sb.append(", alias=");
        sb.append(this.alias);
        sb.append(", keyWord=");
        sb.append(this.keyWord);
        sb.append(", keyWordAlias=");
        sb.append(this.keyWordAlias);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final String getKeyWordAlias() {
        return this.keyWordAlias;
    }

    public final Integer getSeriesAlbumCount() {
        return this.seriesAlbumCount;
    }

    public final List<TeenAlbumInfo> getSeriesAlbumList() {
        return this.seriesAlbumList;
    }

    public final TeenAlbumInfo getSpecificAlbum() {
        return this.specificAlbum;
    }

    public TeenIPAlbumCard() {
        this(null, null, null, "", "", "");
    }

    public TeenIPAlbumCard(TeenAlbumInfo teenAlbumInfo, List<TeenAlbumInfo> list, Integer num, String str, String str2, String str3) {
        this.specificAlbum = teenAlbumInfo;
        this.seriesAlbumList = list;
        this.seriesAlbumCount = num;
        this.alias = str;
        this.keyWord = str2;
        this.keyWordAlias = str3;
    }
}
