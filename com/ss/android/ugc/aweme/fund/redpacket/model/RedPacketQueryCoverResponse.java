package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes26.dex */
public final class RedPacketQueryCoverResponse extends BaseResponse {

    @SerializedName("biz_code")
    public int a;

    @SerializedName("biz_msg")
    public String b;

    @SerializedName("is_customized_limit")
    public Boolean c;

    @SerializedName("customized_tips")
    public String d;

    @SerializedName("customized_text")
    public String e;

    @SerializedName("is_white_list_user")
    public Boolean f;

    @SerializedName("cover_info")
    public List<RedPacketCoverInfo> g;

    @SerializedName("sticker_id")
    public String h;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizCode=");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }
}
