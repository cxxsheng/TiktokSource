package com.ss.android.ugc.aweme.miniluna.idl.search;

import X.C2190811Ahw;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;

/* loaded from: classes42.dex */
public final class NetSearchEntity {

    @SerializedName("track")
    public NetTrack backTrack;

    @SerializedName("track_wrapper")
    public C2190811Ahw trackWrapper;

    public final NetTrack getTrack() {
        NetTrack netTrackLIZ;
        C2190811Ahw c2190811Ahw = this.trackWrapper;
        if (c2190811Ahw == null || (netTrackLIZ = c2190811Ahw.LIZ()) == null) {
            return this.backTrack;
        }
        return netTrackLIZ;
    }

    public final void setTrack(NetTrack netTrack) {
        C2190811Ahw c2190811Ahw = this.trackWrapper;
        if (c2190811Ahw != null) {
            c2190811Ahw.LIZIZ(netTrack);
        }
        this.backTrack = netTrack;
    }
}
