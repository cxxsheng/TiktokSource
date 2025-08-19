package com.ss.android.ugc.aweme.music.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public final class MusicRelatedDetailInfo extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("backup_music_ids")
    public String backupMusicIds;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("aweme_feed_list")
    public List<Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("music_list")
    public final List<MusicDetail> musicList;

    @SerializedName("rid")
    public String requestId;

    public final String getBackupMusicIds() {
        return this.backupMusicIds;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final List<MusicDetail> getMusicList() {
        return this.musicList;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public final void setBackupMusicIds(String str) {
        this.backupMusicIds = str;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setItems(List<Aweme> list) {
        this.items = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        this.requestId = str;
    }
}
