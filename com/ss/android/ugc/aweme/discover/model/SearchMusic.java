package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.bean.MusicMultiVideoList;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes15.dex */
public class SearchMusic implements Serializable {

    @SerializedName("aweme_video")
    public MusicMultiVideoList awemeVideo;

    @SerializedName("card_name")
    public String cardName;

    @SerializedName("card_type")
    public int cardType = 1;

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;
    public boolean hasMobShow;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("items")
    public List<SearchMusicHeaderInfoItem> items;
    public LogPbBean logPb;

    @SerializedName("music")
    public Music music;

    @SerializedName("musics")
    public List<Music> musicList;

    @SerializedName("search_result_id")
    public String searchResultId;

    public List<SearchMusicHeaderInfoItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        Music music = this.music;
        if (music == null) {
            return 0;
        }
        return music.hashCode();
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setRequestId(String str) {
        Music music = this.music;
        if (music != null) {
            music.setRequestId(str);
        }
        List<Music> list = this.musicList;
        if (list != null) {
            Iterator<Music> it = list.iterator();
            while (it.hasNext()) {
                it.next().setRequestId(str);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchMusic searchMusic = (SearchMusic) obj;
        if (Objects.equals(Integer.valueOf(this.cardType), Integer.valueOf(searchMusic.cardType)) && Objects.equals(this.music, searchMusic.music) && Objects.equals(this.dynamicPatch, searchMusic.dynamicPatch) && Objects.equals(this.items, searchMusic.items)) {
            return true;
        }
        return false;
    }
}
