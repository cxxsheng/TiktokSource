package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class RedPacketSendResponse extends BaseResponse {

    @SerializedName("redpacket_info")
    public RedPacketPaymentInfo a;

    @SerializedName("swap_rp_result")
    public RedPacketSendToSwap b;

    @SerializedName("biz_code")
    public int c;

    @SerializedName("biz_msg")
    public String d;

    @SerializedName("biz_title")
    public String e;

    @SerializedName("favour_rp_effect_info")
    public FavourRpEffectInfo f;

    public final String LJJLIIIJLJLI() {
        return this.e;
    }

    public final FavourRpEffectInfo LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final RedPacketPaymentInfo LJJLIIJ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        String debugString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketSendResponse{info=");
        RedPacketPaymentInfo redPacketPaymentInfo = this.a;
        if (redPacketPaymentInfo != null) {
            debugString = redPacketPaymentInfo.toDebugString();
        } else {
            debugString = null;
        }
        sb.append(debugString);
        sb.append(", bizCode=");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
