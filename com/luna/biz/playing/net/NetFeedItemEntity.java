package com.luna.biz.playing.net;

import X.C2190811Ahw;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetVideo;

/* loaded from: classes42.dex */
public final class NetFeedItemEntity {

    @SerializedName("track")
    public final NetTrack backTrack;

    @SerializedName("track_wrapper")
    public C2190811Ahw trackWrapper;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final NetVideo video;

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
}
