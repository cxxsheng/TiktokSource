package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes26.dex */
public final class RedPacketShareResponse extends BaseResponse {

    @SerializedName("share_text")
    public String a;

    @SerializedName("im_msg_type")
    public Integer b;

    @SerializedName("biz_code")
    public int c;

    @SerializedName("biz_msg")
    public String d;

    @SerializedName("biz_title")
    public String e;

    public final Integer LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketShareResponse{shareText=");
        sb.append(this.a);
        sb.append(", bizCode=");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
