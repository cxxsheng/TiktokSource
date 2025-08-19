package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes22.dex */
public final class DiversionSongInfo implements Serializable {

    @SerializedName("album_name")
    public String albumName;

    @SerializedName("artist_names")
    public List<String> artistNames;

    @SerializedName("name")
    public String name;

    @SerializedName("type")
    public String type;

    public final String getAlbumName() {
        return this.albumName;
    }

    public final List<String> getArtistNames() {
        return this.artistNames;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final void setAlbumName(String str) {
        this.albumName = str;
    }

    public final void setArtistNames(List<String> list) {
        this.artistNames = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
