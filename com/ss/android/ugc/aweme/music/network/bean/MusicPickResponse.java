package com.ss.android.ugc.aweme.music.network.bean;

import X.C2259071DNm;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.ChartItem;
import java.util.List;

/* loaded from: classes44.dex */
public class MusicPickResponse extends BaseResponse {

    @SerializedName("banner_list")
    public List<Banner> a;

    @SerializedName("mc_list")
    public List<C2259071DNm> b;

    @SerializedName("music_list")
    public List<Music> c;

    @SerializedName("playlist_music_list")
    public List<Music> d;

    @SerializedName("extra_music_list")
    public List<Music> e;

    @SerializedName("music_list_type")
    public int f;

    @SerializedName("radio_cursor")
    public int g;

    @SerializedName("pm_has_more")
    public int h;

    @SerializedName("chart_list")
    public List<ChartItem> i;

    public final List<ChartItem> LJJLIIIJLJLI() {
        return this.i;
    }

    public final List<Music> LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final List<C2259071DNm> LJJLIIJ() {
        return this.b;
    }

    public final List<Music> LJJLJ() {
        return this.d;
    }

    public final List<Banner> getBannerList() {
        return this.a;
    }

    public final int getHasMore() {
        return this.h;
    }

    public final List<Music> getMusicList() {
        return this.c;
    }
}
