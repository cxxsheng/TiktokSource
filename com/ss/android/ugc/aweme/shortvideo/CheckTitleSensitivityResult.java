package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.Required;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class CheckTitleSensitivityResult implements Serializable {

    @SerializedName("post_prompts")
    public PostPrompts postPrompts;

    @SerializedName("status_code")
    @Required
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMessage;

    public final PostPrompts getPostPrompts() {
        return this.postPrompts;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final void setPostPrompts(PostPrompts postPrompts) {
        this.postPrompts = postPrompts;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMessage(String str) {
        this.statusMessage = str;
    }
}
