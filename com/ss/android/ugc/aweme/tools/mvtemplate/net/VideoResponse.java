package com.ss.android.ugc.aweme.tools.mvtemplate.net;

/* loaded from: classes9.dex */
public final class VideoResponse extends MvBaseResponse {
    public VideoItemInfo data;

    public final VideoItemInfo getData() {
        return this.data;
    }

    public VideoResponse() {
    }

    public final void setData(VideoItemInfo videoItemInfo) {
        this.data = videoItemInfo;
    }

    public VideoResponse(int i, String str, Throwable th) {
        super(i, str, th);
    }
}
