package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import java.util.ArrayList;

/* loaded from: classes42.dex */
public final class PlaylistDetailResponse extends LunaBaseResponse {

    @SerializedName("has_more")
    public boolean a;

    @SerializedName("next_cursor")
    public String b = "";

    @SerializedName("playlist")
    public NetPlaylist c = new NetPlaylist();

    @SerializedName("media_resources")
    public ArrayList<NetMediaResource> d = new ArrayList<>();

    public final ArrayList<NetMediaResource> LJJLIIIJLJLI() {
        return this.d;
    }

    public final NetPlaylist LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.a;
    }

    public final String getNextCursor() {
        return this.b;
    }
}
