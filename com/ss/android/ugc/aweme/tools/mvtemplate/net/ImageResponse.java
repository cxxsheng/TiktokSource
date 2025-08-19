package com.ss.android.ugc.aweme.tools.mvtemplate.net;

/* loaded from: classes9.dex */
public final class ImageResponse extends MvBaseResponse {
    public AfrResponse data;

    public final AfrResponse getData() {
        return this.data;
    }

    public ImageResponse() {
    }

    public final void setData(AfrResponse afrResponse) {
        this.data = afrResponse;
    }

    public ImageResponse(int i, String str, Throwable th) {
        super(i, str, th);
    }
}
