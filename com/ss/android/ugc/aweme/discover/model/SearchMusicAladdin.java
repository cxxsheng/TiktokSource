package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchMusicAladdin implements Serializable {

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("music_list")
    public List<MusicList> musicList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getDocId() {
        return this.docId;
    }

    public final List<MusicList> getMusicList() {
        return this.musicList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDocId(String str) {
        this.docId = str;
    }

    public final void setMusicList(List<MusicList> list) {
        this.musicList = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
