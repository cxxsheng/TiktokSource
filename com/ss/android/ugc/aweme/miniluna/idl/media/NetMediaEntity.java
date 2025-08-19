package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2190811Ahw;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetMediaEntity {

    @SerializedName("track")
    public NetTrack backTrack;

    @SerializedName("track_wrapper")
    public C2190811Ahw trackWrapper;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public NetVideo video;

    public final NetVideo getVideo() {
        return this.video;
    }

    public final NetTrack getTrack() {
        NetTrack netTrackLIZ;
        C2190811Ahw c2190811Ahw = this.trackWrapper;
        if (c2190811Ahw == null || (netTrackLIZ = c2190811Ahw.LIZ()) == null) {
            return this.backTrack;
        }
        return netTrackLIZ;
    }

    public final void setVideo(NetVideo netVideo) {
        this.video = netVideo;
    }

    public final void setTrack(NetTrack netTrack) {
        C2190811Ahw c2190811Ahw = this.trackWrapper;
        if (c2190811Ahw != null) {
            c2190811Ahw.LIZIZ(netTrack);
        }
        this.backTrack = netTrack;
    }
}
