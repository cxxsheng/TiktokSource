package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class RedPacketQueryLotteryResultResponse extends BaseResponse {

    @SerializedName("biz_code")
    public int a;

    @SerializedName("biz_msg")
    public String b;

    @SerializedName("query_lottery_result")
    public QueryLotteryResult c;

    public final QueryLotteryResult LJJLIIIJLJLI() {
        return this.c;
    }
}
