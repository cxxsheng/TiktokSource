package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class VideoTransNoteComposer implements Slab, Serializable {
    public Long frameTimeInVideo;
    public int selectFrameMethod;
    public String videoUrl;

    public final Long getFrameTimeInVideo() {
        return this.frameTimeInVideo;
    }

    public final int getSelectFrameMethod() {
        return this.selectFrameMethod;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final void setFrameTimeInVideo(Long l) {
        this.frameTimeInVideo = l;
    }

    public final void setSelectFrameMethod(int i) {
        this.selectFrameMethod = i;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }
}
