package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.StampMessage")
/* loaded from: classes51.dex */
public class StampMessage extends BaseLiveMessage {

    @SerializedName("stamps")
    public List<StampMessageInfo> stamps;

    public StampMessage() {
        this.type = MessageType.STAMP_MESSAGE;
    }
}
