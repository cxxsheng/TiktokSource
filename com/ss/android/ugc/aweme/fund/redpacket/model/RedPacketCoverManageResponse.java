package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class RedPacketCoverManageResponse extends BaseResponse {

    @SerializedName("biz_code")
    public int a;

    @SerializedName("biz_msg")
    public String b;

    @SerializedName("ret_code")
    public String c;

    @SerializedName("ret_msg")
    public String d;

    @SerializedName("cover_info")
    public RedPacketCoverInfo e;

    @SerializedName("recv_status")
    public Integer f;

    @SerializedName("opt_type")
    public Integer g;

    @SerializedName("has_effect")
    public final boolean h;

    @SerializedName("effect_key")
    public final String i = "";

    public final RedPacketCoverInfo LJJLIIIJLJLI() {
        return this.e;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.g;
    }

    public final Integer LJJLIIJ() {
        return this.f;
    }

    public final String LJJLJ() {
        return this.c;
    }

    public final String LJJLJLI() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizCode=");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    public final void LJJLL(Integer num) {
        this.g = num;
    }
}
