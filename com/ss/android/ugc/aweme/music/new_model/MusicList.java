package com.ss.android.ugc.aweme.music.new_model;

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

    @SerializedName("resp_json")
    public String i;
}
