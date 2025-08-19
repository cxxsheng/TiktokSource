package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkInfo")
/* loaded from: classes51.dex */
public class LinkInfo {

    @SerializedName("link_type")
    public int link_type;

    @SerializedName("link_url")
    public String link_url;
}
