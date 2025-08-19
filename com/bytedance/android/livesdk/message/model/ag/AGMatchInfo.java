package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.AGMatchInfo")
/* loaded from: classes51.dex */
public class AGMatchInfo {

    @SerializedName("l_country")
    public String l_country;

    @SerializedName("l_country_img_url")
    public String l_country_img_url;

    @SerializedName("l_score")
    public String l_score;

    @SerializedName("r_country")
    public String r_country;

    @SerializedName("r_country_img_url")
    public String r_country_img_url;

    @SerializedName("r_score")
    public String r_score;
}
