package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.DeleteMessageRequestBody;
import com.bytedance.im.core.proto.DeleteStrangerMessageRequestBody;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public class DeleteMsgRequest implements Serializable {

    @SerializedName("cid")
    public String conversationId;

    @SerializedName("short_id")
    public Long conversationShortId;

    @SerializedName("c_type")
    public Integer conversationType;

    @SerializedName("inbox")
    public Integer inboxType;

    @SerializedName("server_message_id")
    public Long server_message_id;

    @SerializedName("del_time")
    public Long userDelTime;

    @SerializedName("retry_times")
    public Integer retryTimes = 0;

    @SerializedName("is_stranger")
    public boolean isStranger = false;

    public DeleteMessageRequestBody toMsgReqBody() {
        DeleteMessageRequestBody.Builder builder = new DeleteMessageRequestBody.Builder();
        builder.conversation_id(this.conversationId);
        builder.conversation_short_id(this.conversationShortId);
        builder.conversation_type(this.conversationType);
        builder.message_id(this.server_message_id);
        return builder.build();
    }

    public DeleteStrangerMessageRequestBody toStrangeMsgReqBody() {
        DeleteStrangerMessageRequestBody.Builder builder = new DeleteStrangerMessageRequestBody.Builder();
        builder.conversation_short_id(this.conversationShortId);
        builder.server_message_id(this.server_message_id);
        return builder.build();
    }

    public static DeleteMsgRequest fromReqBody(int i, DeleteStrangerMessageRequestBody deleteStrangerMessageRequestBody) {
        DeleteMsgRequest deleteMsgRequest = new DeleteMsgRequest();
        deleteMsgRequest.inboxType = Integer.valueOf(i);
        deleteMsgRequest.conversationShortId = deleteStrangerMessageRequestBody.conversation_short_id;
        deleteMsgRequest.isStranger = true;
        deleteMsgRequest.userDelTime = Long.valueOf(System.currentTimeMillis());
        return deleteMsgRequest;
    }

    public static DeleteMsgRequest fromReqBody(int i, DeleteMessageRequestBody deleteMessageRequestBody) {
        DeleteMsgRequest deleteMsgRequest = new DeleteMsgRequest();
        deleteMsgRequest.inboxType = Integer.valueOf(i);
        deleteMsgRequest.conversationId = deleteMessageRequestBody.conversation_id;
        deleteMsgRequest.conversationShortId = deleteMessageRequestBody.conversation_short_id;
        deleteMsgRequest.conversationType = deleteMessageRequestBody.conversation_type;
        deleteMsgRequest.server_message_id = deleteMessageRequestBody.message_id;
        deleteMsgRequest.isStranger = false;
        deleteMsgRequest.userDelTime = Long.valueOf(System.currentTimeMillis());
        return deleteMsgRequest;
    }
}
