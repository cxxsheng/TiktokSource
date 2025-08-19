package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes42.dex */
public final class UpdatePlaylistResponse extends BaseResponse {

    @SerializedName("playlist_id")
    public String a = "";

    @SerializedName("name")
    public String b;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String c;

    @SerializedName("is_private")
    public Boolean d;

    @SerializedName("cover_uri")
    public String e;

    @SerializedName("playlist")
    public NetPlaylist f;

    public final NetPlaylist LJJLIIIJLJLI() {
        return this.f;
    }
}
