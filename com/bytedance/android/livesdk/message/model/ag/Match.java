package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.Match")
/* loaded from: classes51.dex */
public class Match {

    @SerializedName("ag_match_info")
    public AGMatchInfo ag_match_info;

    @SerializedName("focus")
    public String focus;

    @SerializedName("match_live")
    public MatchLive match_live;

    @SerializedName("start_time_ms")
    public long start_time_ms;

    @SerializedName("tag_type")
    public int tag_type;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("unique_id")
    public String unique_id;
}
