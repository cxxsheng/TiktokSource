package com.ss.android.ugc.aweme.music.network.bean;

import X.C2259071DNm;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;

/* loaded from: classes44.dex */
public class MusicList extends BaseResponse {

    @SerializedName("music_list")
    public List<Music> a;

    @SerializedName("mc_info")
    public C2259071DNm b;

    @SerializedName("cursor")
    public int c;

    @SerializedName("radio_cursor")
    public int d;

    @SerializedName("has_more")
    public int e;

    @SerializedName("music_type")
    public int f;

    @SerializedName("log_pb")
    public LogPbBean g;

    @SerializedName("child_collections")
    public List<C2259071DNm> h;

    public final int LJJLIIIJLJLI() {
        return this.f;
    }

    public final int getHasMore() {
        return this.e;
    }

    public final List<Music> getItems() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.g;
    }

    public final int getCursor() {
        int i = this.d;
        if (i > 0) {
            return i;
        }
        return this.c;
    }

    public final boolean isHasMore() {
        if (this.e == 1) {
            return true;
        }
        return false;
    }

    public final void setCursor(int i) {
        this.c = i;
    }

    public final void setHasMore(int i) {
        this.e = i;
    }

    public final void setItems(List<Music> list) {
        this.a = list;
    }
}
