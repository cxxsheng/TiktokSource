package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.News")
/* loaded from: classes51.dex */
public class News {

    @SerializedName("link_info")
    public LinkInfo link_info;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("unique_id")
    public String unique_id;

    @SerializedName("update_time_ms")
    public long update_time_ms;
}
