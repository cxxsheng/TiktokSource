package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ActivityMagicMessage")
/* loaded from: classes51.dex */
public class ActivityMagicMessage extends BaseLiveMessage {

    @SerializedName("push_content")
    public String push_content;

    @SerializedName("push_id")
    public String push_id;

    public ActivityMagicMessage() {
        this.type = MessageType.ACTIVITY_MAGIC_ASIAN_GAMES_MESSAGE;
    }
}
