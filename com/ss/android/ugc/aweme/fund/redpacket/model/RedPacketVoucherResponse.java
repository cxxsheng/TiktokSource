package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes26.dex */
public final class RedPacketVoucherResponse extends BaseResponse {

    @SerializedName("biz_code")
    public int a;

    @SerializedName("biz_msg")
    public String b;

    @SerializedName("promotions_info")
    public String c;

    @SerializedName("promotions_info_v2")
    public String d;

    @SerializedName("promotions_amount")
    public int e;

    @SerializedName("btn_title")
    public String f;

    @SerializedName("order_no")
    public String g;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("promotionsInfo=");
        sb.append(this.c);
        sb.append(", bizCode=");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
