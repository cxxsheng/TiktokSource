package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class VideoItemInfo extends DataBaseResponse {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public VideoItem videoItem;

    public final VideoItem getVideoItem() {
        return this.videoItem;
    }

    public final void setVideoItem(VideoItem videoItem) {
        this.videoItem = videoItem;
    }
}
