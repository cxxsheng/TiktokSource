package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class CreatePlaylistResponse extends BaseResponse {

    @SerializedName("playlist")
    public NetPlaylist a;

    public final NetPlaylist LJJLIIIJLJLI() {
        return this.a;
    }

    public CreatePlaylistResponse(NetPlaylist netPlaylist) {
        this.a = netPlaylist;
    }
}
