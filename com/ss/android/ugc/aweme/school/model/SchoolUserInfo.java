package com.ss.android.ugc.aweme.school.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes52.dex */
public final class SchoolUserInfo extends BaseResponse {

    @SerializedName("default_school_name")
    public String a;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String b;

    @SerializedName("should_show")
    public Boolean c = Boolean.FALSE;

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public final Boolean LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String getDesc() {
        return this.b;
    }

    public final void LJJLIIJ(String str) {
        this.a = str;
    }

    public final void setDesc(String str) {
        this.b = "";
    }
}
