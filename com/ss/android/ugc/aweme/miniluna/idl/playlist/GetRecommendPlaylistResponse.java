package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class GetRecommendPlaylistResponse extends LunaBaseResponse {

    @SerializedName("playlists")
    public List<NetPlaylist> a;

    @SerializedName("next_cursor")
    public String b;

    @SerializedName("has_more")
    public final boolean c;

    public final List<NetPlaylist> LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final String getNextCursor() {
        return this.b;
    }
}
