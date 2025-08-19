package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class InteractInfo implements Slab, Serializable {
    public boolean enable;
    public VideoShareInfoStruct videoShareInfo;

    public final boolean getEnable() {
        return this.enable;
    }

    public final VideoShareInfoStruct getVideoShareInfo() {
        return this.videoShareInfo;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setVideoShareInfo(VideoShareInfoStruct videoShareInfoStruct) {
        this.videoShareInfo = videoShareInfoStruct;
    }
}
