package com.ss.android.ugc.aweme.pineapple;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes44.dex */
public final class RPStatusResp extends BaseResponse {

    @SerializedName("is_openable")
    public boolean a;

    @SerializedName("toast_message")
    public String b;

    @SerializedName("recv_status")
    public Integer c;

    @SerializedName("red_packet_schema")
    public String d;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final String getSchema() {
        return this.d;
    }

    public final Integer getStatus() {
        return this.c;
    }
}
