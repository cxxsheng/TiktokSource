package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import java.util.ArrayList;

/* loaded from: classes42.dex */
public final class AppendPlaylistMediaResponse extends BaseResponse {

    @SerializedName("media")
    public ArrayList<NetMedia> a = new ArrayList<>();

    @SerializedName("playlist_id")
    public String b = "";

    @SerializedName("url_cover")
    public UrlInfo c = new UrlInfo();

    @SerializedName("playlist")
    public NetPlaylist d;

    public final ArrayList<NetMedia> LJJLIIIJLJLI() {
        return this.a;
    }

    public final NetPlaylist LJJLIIIJLLLLLLLZ() {
        return this.d;
    }
}
