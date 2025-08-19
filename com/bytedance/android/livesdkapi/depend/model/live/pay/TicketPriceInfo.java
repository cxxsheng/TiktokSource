package com.bytedance.android.livesdkapi.depend.model.live.pay;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.room.PriceInfo")
/* loaded from: classes51.dex */
public class TicketPriceInfo {

    @SerializedName("amount")
    public String amount;

    @SerializedName("currency")
    public String currency;

    @SerializedName("full_price")
    public String fullPrice;

    @SerializedName("pay_type")
    public List<Integer> payTypeList;

    @SerializedName("pos")
    public long unitPosition;
}
