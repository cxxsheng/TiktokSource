package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class MusicList implements Serializable {

    @SerializedName("is_selected")
    public Boolean isSelected;

    @SerializedName("more_url")
    public String moreUrl;

    @SerializedName("music")
    public List<? extends Music> music;

    @SerializedName("name")
    public String name;

    public final String getMoreUrl() {
        return this.moreUrl;
    }

    public final List<Music> getMusic() {
        return this.music;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean isSelected() {
        return this.isSelected;
    }

    public final void setMoreUrl(String str) {
        this.moreUrl = str;
    }

    public final void setMusic(List<? extends Music> list) {
        this.music = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSelected(Boolean bool) {
        this.isSelected = bool;
    }
}
