package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class NoticeResponse {

    @SerializedName("detail_url")
    public String detailUrl;

    @SerializedName("notice_text")
    public String noticeText;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final String LIZ() {
        return this.detailUrl;
    }

    public final String LIZIZ() {
        return this.noticeText;
    }

    public final int LIZJ() {
        return this.statusCode;
    }

    public final String LIZLLL() {
        return this.statusMsg;
    }
}
