package com.bytedance.android.livesdkapi.paid;

import X.C1752006mp;
import com.bytedance.android.live.api.IImageModel;
import java.io.Serializable;

/* loaded from: classes34.dex */
public final class SimpleVideoItem implements Serializable {
    public static final C1752006mp Companion = new Object() { // from class: X.06mp
    };
    public IImageModel cover;
    public String videoId;
    public String videoModelStr;

    public final IImageModel getCover() {
        return this.cover;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoModelStr() {
        return this.videoModelStr;
    }

    public final void setCover(IImageModel iImageModel) {
        this.cover = iImageModel;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setVideoModelStr(String str) {
        this.videoModelStr = str;
    }
}
