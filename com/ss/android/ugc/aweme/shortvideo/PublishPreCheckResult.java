package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.Required;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class PublishPreCheckResult extends BaseResponse implements Serializable {

    @SerializedName("is_passed")
    @Required
    public Boolean isPassed;

    @SerializedName("reason_body")
    public String reasonBody;

    @SerializedName("reason_title")
    public String reasonTitle;

    public final String getReasonBody() {
        return this.reasonBody;
    }

    public final String getReasonTitle() {
        return this.reasonTitle;
    }

    public final Boolean isPassed() {
        return this.isPassed;
    }

    public final void setPassed(Boolean bool) {
        this.isPassed = bool;
    }

    public final void setReasonBody(String str) {
        this.reasonBody = str;
    }

    public final void setReasonTitle(String str) {
        this.reasonTitle = str;
    }
}
