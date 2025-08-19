package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import java.util.ArrayList;

/* loaded from: classes42.dex */
public final class SortPlaylistTracksResponse extends BaseResponse {

    @SerializedName("media")
    public ArrayList<NetMedia> a = new ArrayList<>();

    @SerializedName("playlist_id")
    public String b = "";

    @SerializedName("playlist")
    public NetPlaylist c;

    public final NetPlaylist LJJLIIIJLJLI() {
        return this.c;
    }
}
