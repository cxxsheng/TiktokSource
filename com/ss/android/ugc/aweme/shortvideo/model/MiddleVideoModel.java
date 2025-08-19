package com.ss.android.ugc.aweme.shortvideo.model;

import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class MiddleVideoModel implements Serializable {
    public boolean isFromAppletPublish;
    public VideoSyncStruct videoSyncStruct;

    public final VideoSyncStruct getVideoSyncStruct() {
        return this.videoSyncStruct;
    }

    public final boolean isFromAppletPublish() {
        return this.isFromAppletPublish;
    }

    public final void setFromAppletPublish(boolean z) {
        this.isFromAppletPublish = z;
    }

    public final void setVideoSyncStruct(VideoSyncStruct videoSyncStruct) {
        this.videoSyncStruct = videoSyncStruct;
    }
}
