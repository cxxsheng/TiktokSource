package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.MatchLive")
/* loaded from: classes51.dex */
public class MatchLive {

    @SerializedName("ag_live_status")
    public int ag_live_status;

    @SerializedName("appointment_id")
    public String appointment_id;

    @SerializedName("camera_id")
    public String camera_id;

    @SerializedName("has_subscribe")
    public boolean has_subscribe;

    @SerializedName("room_id")
    public String room_id;
}
