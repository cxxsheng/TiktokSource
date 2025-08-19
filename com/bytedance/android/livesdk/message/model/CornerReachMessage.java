package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CornerReachMessage")
/* loaded from: classes34.dex */
public class CornerReachMessage extends BaseLiveMessage {

    @SerializedName("duration")
    public long duration;

    @SerializedName("elem_type")
    public long elemType;

    public CornerReachMessage() {
        setType(MessageType.CORNER_REACH_MESSAGE);
    }
}
