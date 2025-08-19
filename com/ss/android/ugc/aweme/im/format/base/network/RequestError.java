package com.ss.android.ugc.aweme.im.format.base.network;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class RequestError {

    @SerializedName("alert")
    public String alert;
    public transient boolean isBlockNotice;

    @SerializedName("message")
    public String message;

    @SerializedName("prompts")
    public String prompts = "操作失败, 请稍后重试";
    public transient String url;

    public final String getAlert() {
        return this.alert;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPrompts() {
        return this.prompts;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isBlockNotice() {
        return this.isBlockNotice;
    }

    public final void setAlert(String str) {
        this.alert = str;
    }

    public final void setBlockNotice(boolean z) {
        this.isBlockNotice = z;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setPrompts(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prompts = str;
    }
}
