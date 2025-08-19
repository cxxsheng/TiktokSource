package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkMic.LinkMicChannelInfo")
/* loaded from: classes51.dex */
public class LinkMicChannelInfo {

    @SerializedName("dimension")
    public int dimension;

    @SerializedName("layout")
    public int layout;

    @SerializedName("vendor")
    public int vendor;
}
