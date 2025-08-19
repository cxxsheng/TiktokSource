package com.ss.android.ugc.aweme.im.sdk.chat.media.photo;

import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;

/* loaded from: classes29.dex */
public final class LivePhotoParam extends PhotoParam {
    public VideoParam videoParam;

    public final VideoParam getVideoParam() {
        return this.videoParam;
    }

    public final void setVideoParam(VideoParam videoParam) {
        this.videoParam = videoParam;
    }
}
