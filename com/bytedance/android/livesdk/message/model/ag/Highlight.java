package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.Highlight")
/* loaded from: classes51.dex */
public class Highlight {

    @SerializedName("cover_img_url")
    public String cover_img_url;

    @SerializedName("group_name")
    public String group_name;

    @SerializedName("highlight_type")
    public int highlight_type;

    @SerializedName("item_id")
    public String item_id;

    @SerializedName("play_time_ms")
    public long play_time_ms;

    @SerializedName("replay_id")
    public String replay_id;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("unique_id")
    public String unique_id;

    @SerializedName("video_source")
    public String video_source;
}
