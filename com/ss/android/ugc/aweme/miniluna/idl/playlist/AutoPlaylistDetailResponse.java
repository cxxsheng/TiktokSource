package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import java.util.ArrayList;

/* loaded from: classes42.dex */
public final class AutoPlaylistDetailResponse extends LunaBaseResponse {

    @SerializedName("has_more")
    public boolean a;

    @SerializedName("next_cursor")
    public String b = "";

    @SerializedName("media_resources")
    public ArrayList<NetMediaResource> c = new ArrayList<>();

    @SerializedName("playlist")
    public NetPlaylist d;

    public final ArrayList<NetMediaResource> LJJLIIIJLJLI() {
        return this.c;
    }

    public final NetPlaylist LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final boolean getHasMore() {
        return this.a;
    }

    public final String getNextCursor() {
        return this.b;
    }
}
