package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class MediaItem implements Serializable {

    @SerializedName("image")
    public CommentImageStruct image;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public VideoPlayInfo video;

    public final CommentImageStruct getImage() {
        return this.image;
    }

    public final VideoPlayInfo getVideo() {
        return this.video;
    }

    public final void setImage(CommentImageStruct commentImageStruct) {
        this.image = commentImageStruct;
    }

    public final void setVideo(VideoPlayInfo videoPlayInfo) {
        this.video = videoPlayInfo;
    }
}
