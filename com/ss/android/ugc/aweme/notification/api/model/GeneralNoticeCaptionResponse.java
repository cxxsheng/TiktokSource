package com.ss.android.ugc.aweme.notification.api.model;

import X.C783640Uhr;
import X.C965960b8R;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes37.dex */
public final class GeneralNoticeCaptionResponse extends BaseResponse {

    @SerializedName("caption")
    public C783640Uhr caption;

    @SerializedName("notice")
    public C965960b8R notice;

    public final C783640Uhr getCaption() {
        return this.caption;
    }

    public final C965960b8R getNotice() {
        return this.notice;
    }

    public final void setCaption(C783640Uhr c783640Uhr) {
        this.caption = c783640Uhr;
    }

    public final void setNotice(C965960b8R c965960b8R) {
        this.notice = c965960b8R;
    }
}
