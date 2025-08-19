package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BroadcastPCUMessage")
/* loaded from: classes51.dex */
public class BroadcastPCUMessage extends BaseLiveMessage {

    @SerializedName("aweme_live_preview_pcu")
    public long aweme_live_preview_pcu;

    public BroadcastPCUMessage() {
        this.type = MessageType.FEARTURE_PCU;
    }
}
