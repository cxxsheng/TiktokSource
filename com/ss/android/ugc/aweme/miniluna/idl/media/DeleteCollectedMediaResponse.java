package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist;
import java.util.List;

/* loaded from: classes42.dex */
public final class DeleteCollectedMediaResponse extends BaseResponse {

    @SerializedName("deleted_media")
    public final List<NetMedia> a;

    @SerializedName("playlist")
    public NetPlaylist b;

    public final List<NetMedia> LJJLIIIJLJLI() {
        return this.a;
    }

    public final NetPlaylist LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
