package com.ss.android.ecom.pigeon.user.repo;

/* loaded from: classes19.dex */
public final class VideoSTSTokenResponse {
    public static final /* synthetic */ int LIZJ = 0;
    public VideoTokenResponse LIZ;
    public String LIZIZ;

    public final String getAccessKey() {
        return this.LIZIZ;
    }

    public final VideoTokenResponse getToken() {
        return this.LIZ;
    }

    public final void setAccessKey(String str) {
        this.LIZIZ = str;
    }

    public final void setToken(VideoTokenResponse videoTokenResponse) {
        this.LIZ = videoTokenResponse;
    }
}
