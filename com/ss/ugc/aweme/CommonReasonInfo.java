package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes42.dex */
public final class CommonReasonInfo implements Serializable {

    @SerializedName("ID")
    public final String id;

    @SerializedName("priority")
    public final int priority = 1;

    @SerializedName("ReasonIcon")
    public final ReasonIconStruct reasonIcon;

    @SerializedName("ReasonText")
    public final String reasonText;

    public final String getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final ReasonIconStruct getReasonIcon() {
        return this.reasonIcon;
    }

    public final String getReasonText() {
        return this.reasonText;
    }
}
