package com.bytedance.android.shopping.anchorv4.floatwidget.replay.api;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class PlaybackVideoDataResponse extends CommerceBaseResponse {

    @SerializedName("cut_offset")
    public final Long cutOffset;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final PlaybackVideoStruct videoInfo;

    @SerializedName("video_v2")
    public final ECPDPBaseVideo videoInfoV2;

    public final Long getCutOffset() {
        return this.cutOffset;
    }

    public final PlaybackVideoStruct getVideoInfo() {
        return this.videoInfo;
    }

    public final ECPDPBaseVideo getVideoInfoV2() {
        return this.videoInfoV2;
    }
}
