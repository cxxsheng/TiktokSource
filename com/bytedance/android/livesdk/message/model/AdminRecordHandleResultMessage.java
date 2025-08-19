package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.AdminRecordHandleMessage")
/* loaded from: classes34.dex */
public class AdminRecordHandleResultMessage extends BaseLiveMessage {

    @SerializedName("handle_type")
    public int handleType;

    public AdminRecordHandleResultMessage() {
        this.type = MessageType.ADMIN_RECORD_HANDLE_RESULT_MESSAGE;
    }
}
