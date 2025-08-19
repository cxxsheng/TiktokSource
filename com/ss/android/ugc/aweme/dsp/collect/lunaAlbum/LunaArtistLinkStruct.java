package com.ss.android.ugc.aweme.dsp.collect.lunaAlbum;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LunaArtistLinkStruct implements Serializable {

    @SerializedName("state")
    public LunaMyArtistStateStruct artistState;

    @SerializedName("url_avatar")
    public LunaURLInfoStruct avatarUrl;

    @SerializedName("count_tracks")
    public Integer countTracks;

    @SerializedName("id")
    public Long id;

    @SerializedName("name")
    public String title;

    public final LunaArtistLinkStruct copy(Long l, String str, LunaURLInfoStruct lunaURLInfoStruct, Integer num, LunaMyArtistStateStruct lunaMyArtistStateStruct) {
        return new LunaArtistLinkStruct(l, str, lunaURLInfoStruct, num, lunaMyArtistStateStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LunaArtistLinkStruct)) {
            return false;
        }
        LunaArtistLinkStruct lunaArtistLinkStruct = (LunaArtistLinkStruct) obj;
        return Intrinsics.areEqual(this.id, lunaArtistLinkStruct.id) && Intrinsics.areEqual(this.title, lunaArtistLinkStruct.title) && Intrinsics.areEqual(this.avatarUrl, lunaArtistLinkStruct.avatarUrl) && Intrinsics.areEqual(this.countTracks, lunaArtistLinkStruct.countTracks) && Intrinsics.areEqual(this.artistState, lunaArtistLinkStruct.artistState);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LunaURLInfoStruct lunaURLInfoStruct = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (lunaURLInfoStruct == null ? 0 : lunaURLInfoStruct.hashCode())) * 31;
        Integer num = this.countTracks;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        LunaMyArtistStateStruct lunaMyArtistStateStruct = this.artistState;
        return iHashCode4 + (lunaMyArtistStateStruct != null ? lunaMyArtistStateStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaArtistLinkStruct(id=");
        sb.append(this.id);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", countTracks=");
        sb.append(this.countTracks);
        sb.append(", artistState=");
        sb.append(this.artistState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LunaMyArtistStateStruct getArtistState() {
        return this.artistState;
    }

    public final LunaURLInfoStruct getAvatarUrl() {
        return this.avatarUrl;
    }

    public final Integer getCountTracks() {
        return this.countTracks;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public LunaArtistLinkStruct() {
        this(null, null, null, null, null);
    }

    public final void setArtistState(LunaMyArtistStateStruct lunaMyArtistStateStruct) {
        this.artistState = lunaMyArtistStateStruct;
    }

    public final void setAvatarUrl(LunaURLInfoStruct lunaURLInfoStruct) {
        this.avatarUrl = lunaURLInfoStruct;
    }

    public final void setCountTracks(Integer num) {
        this.countTracks = num;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public LunaArtistLinkStruct(Long l, String str, LunaURLInfoStruct lunaURLInfoStruct, Integer num, LunaMyArtistStateStruct lunaMyArtistStateStruct) {
        this.id = l;
        this.title = str;
        this.avatarUrl = lunaURLInfoStruct;
        this.countTracks = num;
        this.artistState = lunaMyArtistStateStruct;
    }
}
