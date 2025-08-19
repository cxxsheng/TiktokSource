package com.ss.android.ugc.aweme.live.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public class RequestError {

    @SerializedName("alert")
    public String alert;

    @SerializedName("message")
    public String message;

    @SerializedName("prompts")
    public String prompts = "操作失败, 请稍后重试";
    public transient String url;
}
