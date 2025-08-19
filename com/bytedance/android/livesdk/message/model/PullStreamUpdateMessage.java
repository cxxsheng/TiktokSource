package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.PullStreamUpdateMessage")
/* loaded from: classes51.dex */
public class PullStreamUpdateMessage extends BaseLiveMessage {

    @SerializedName("push_stream_level")
    public int pushStreamLevel;

    @SerializedName("random_seconds")
    public int recommendSeconds;

    public PullStreamUpdateMessage() {
        this.type = MessageType.PULL_STREAM_UPDATE;
    }
}
