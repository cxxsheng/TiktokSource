package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.StatsParam")
/* loaded from: classes51.dex */
public class StatsParam {

    @SerializedName("ep_id")
    public long ep_id;

    @SerializedName("r_id")
    public long r_id;

    @SerializedName("sec_id")
    public long sec_id;
}
