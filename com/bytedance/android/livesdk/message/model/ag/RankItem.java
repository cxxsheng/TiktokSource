package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.RankItem")
/* loaded from: classes51.dex */
public class RankItem {

    @SerializedName("copper_medal")
    public long copper_medal;

    @SerializedName("country")
    public String country;

    @SerializedName("country_img_url")
    public String country_img_url;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("gold_medal")
    public long gold_medal;

    @SerializedName("rank")
    public long rank;

    @SerializedName("silver_medal")
    public long silver_medal;

    @SerializedName("total_medal")
    public long total_medal;

    @SerializedName("unique_id")
    public String unique_id;
}
