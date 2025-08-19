package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;

/* loaded from: classes6.dex */
public final class MergeMsgInfo {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("conversation_short_id")
    public final long conversationShortId;

    @SerializedName("conversation_type")
    public final int conversationType;

    @SerializedName("create_time")
    public final long createTime;

    @SerializedName("ext")
    public final Map<String, String> ext;

    @SerializedName("index_in_conversation_v2")
    public final long indexInConversationV2;

    @SerializedName("server_message_id")
    public final long msgId;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final int msgType;

    @SerializedName("ref_msg_info")
    public final RefMsgInfo refMsgInfo;

    @SerializedName("sender")
    public final long sender;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("version")
    public final long version;

    @SerializedName("sec_sender")
    public final String secSender = "";

    @SerializedName("degrade_info")
    public final String degradeInfo = "";

    @SerializedName("conversation_id")
    public final String conversationId = "";

    public final String getContent() {
        return this.content;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getConversationShortId() {
        return this.conversationShortId;
    }

    public final int getConversationType() {
        return this.conversationType;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getDegradeInfo() {
        return this.degradeInfo;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final long getIndexInConversationV2() {
        return this.indexInConversationV2;
    }

    public final long getMsgId() {
        return this.msgId;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final RefMsgInfo getRefMsgInfo() {
        return this.refMsgInfo;
    }

    public final String getSecSender() {
        return this.secSender;
    }

    public final long getSender() {
        return this.sender;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final long getVersion() {
        return this.version;
    }
}
