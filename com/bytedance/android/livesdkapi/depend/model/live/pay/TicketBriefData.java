package com.bytedance.android.livesdkapi.depend.model.live.pay;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.api.room.TicketBriefInfoResponse.TicketBriefData")
/* loaded from: classes51.dex */
public class TicketBriefData {

    @SerializedName("pay_ab_type")
    public int jumpType;

    @SerializedName("price")
    public String price;

    @SerializedName("price_info")
    public TicketPriceInfo ticketPriceInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
}
