package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$ActionBarDynamicDataEntry {

    @SerializedName("force_show")
    public Boolean forceShow;

    @SerializedName("timestamp")
    public Long timestamp;

    public final Boolean getForceShow() {
        return this.forceShow;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }

    public final void setForceShow(Boolean bool) {
        this.forceShow = bool;
    }

    public final void setTimestamp(Long l) {
        this.timestamp = l;
    }
}
