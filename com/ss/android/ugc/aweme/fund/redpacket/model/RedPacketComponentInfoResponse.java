package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class RedPacketComponentInfoResponse extends BaseResponse {

    @SerializedName("info")
    public String a;

    @SerializedName("components_url")
    public String b = "";

    @SerializedName("biz_code")
    public int c;

    @SerializedName("biz_msg")
    public String d;

    public final int LJJLIIIJLJLI() {
        return this.c;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final String getBizMsg() {
        return this.d;
    }

    public final String getSchema() {
        return this.b;
    }
}
