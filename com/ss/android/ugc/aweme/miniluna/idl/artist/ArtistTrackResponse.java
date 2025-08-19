package com.ss.android.ugc.aweme.miniluna.idl.artist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import java.util.List;

/* loaded from: classes42.dex */
public final class ArtistTrackResponse extends LunaBaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("next_cursor")
    public String nextCursor;

    @SerializedName("tracks")
    public List<NetTrack> tracks;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final List<NetTrack> getTracks() {
        return this.tracks;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNextCursor(String str) {
        this.nextCursor = str;
    }

    public final void setTracks(List<NetTrack> list) {
        this.tracks = list;
    }
}
