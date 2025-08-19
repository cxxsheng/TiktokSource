package com.ss.android.ugc.aweme.shortvideo.edit;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class LiveResponseModel implements Serializable {

    @SerializedName("code")
    public Integer code = 0;

    @SerializedName("type")
    public String type = "highlight";

    @SerializedName("status")
    public String status = "draft";

    public final Integer getCode() {
        return this.code;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getType() {
        return this.type;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
