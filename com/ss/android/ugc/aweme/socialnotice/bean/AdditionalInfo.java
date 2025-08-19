package com.ss.android.ugc.aweme.socialnotice.bean;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class AdditionalInfo implements Serializable {

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public AdditionalComment additionalComment;

    @SerializedName("digg")
    public AdditionalDigg additionalDigg;

    @SerializedName("type")
    public Integer additionalInfoType = 0;

    public final AdditionalComment getAdditionalComment() {
        return this.additionalComment;
    }

    public final AdditionalDigg getAdditionalDigg() {
        return this.additionalDigg;
    }

    public final Integer getAdditionalInfoType() {
        return this.additionalInfoType;
    }

    public final void setAdditionalComment(AdditionalComment additionalComment) {
        this.additionalComment = additionalComment;
    }

    public final void setAdditionalDigg(AdditionalDigg additionalDigg) {
        this.additionalDigg = additionalDigg;
    }

    public final void setAdditionalInfoType(Integer num) {
        this.additionalInfoType = num;
    }
}
