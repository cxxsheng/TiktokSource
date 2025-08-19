package com.ss.android.ugc.aweme.fund.redpacket.model;

import X.C2185271AXq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class RedPacketPreConsultResponse extends BaseResponse {

    @SerializedName("info")
    public PromotionInfo a;

    @SerializedName("user")
    public C2185271AXq b;

    @SerializedName("promotion_status")
    public int c = -1;

    @SerializedName("jump_url")
    public String d = "";

    @SerializedName("biz_code")
    public int e;

    @SerializedName("biz_msg")
    public String f;

    public final int LJJLIIIJLJLI() {
        return this.e;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final int LJJLIIJ() {
        return this.c;
    }

    public final String getBizMsg() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPreConsultResponse(promotionInfo=");
        sb.append(this.a);
        sb.append(", userInfo=");
        sb.append(this.b);
        sb.append(", promotionStatus=");
        sb.append(this.c);
        sb.append(", jumpUrl='");
        sb.append(this.d);
        sb.append("', bizCode=");
        sb.append(this.e);
        sb.append(", bizMsg=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
