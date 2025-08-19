package com.ss.android.ugc.aweme.im.bullet.bean;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.UiInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ClientData implements Serializable {

    @SerializedName("card_info")
    public final CardInfo cardInfo;

    @SerializedName("conversation_info")
    public final ConversationInfo conversationInfo;

    @SerializedName("extra_info")
    public ExtraInfo extraInfo;

    @SerializedName("is_sample_load")
    public boolean isSampleLoad;

    @SerializedName("load_type")
    public String loadType;

    @SerializedName("message_info")
    public final MessageInfo messageInfo;
    public transient Conversation rawConversation;
    public transient Message rawMessage;

    @SerializedName("ui_info")
    public final UiInfo uiInfo;

    public final CardInfo getCardInfo() {
        return this.cardInfo;
    }

    public final ConversationInfo getConversationInfo() {
        return this.conversationInfo;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final String getLoadType() {
        return this.loadType;
    }

    public final MessageInfo getMessageInfo() {
        return this.messageInfo;
    }

    public final Conversation getRawConversation() {
        return this.rawConversation;
    }

    public final Message getRawMessage() {
        return this.rawMessage;
    }

    public final UiInfo getUiInfo() {
        return this.uiInfo;
    }

    public final boolean isSampleLoad() {
        return this.isSampleLoad;
    }

    public final String getUniqueIdentifier() {
        String messageId;
        MessageInfo messageInfo = this.messageInfo;
        if (messageInfo == null || (messageId = messageInfo.getMessageId()) == null) {
            return "";
        }
        return messageId;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        ConversationInfo conversationInfo = this.conversationInfo;
        int iHashCode4 = 0;
        if (conversationInfo != null) {
            iHashCode = conversationInfo.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        MessageInfo messageInfo = this.messageInfo;
        if (messageInfo != null) {
            iHashCode2 = messageInfo.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        UiInfo uiInfo = this.uiInfo;
        if (uiInfo != null) {
            iHashCode3 = uiInfo.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        CardInfo cardInfo = this.cardInfo;
        if (cardInfo != null) {
            iHashCode4 = cardInfo.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public final void setLoadType(String str) {
        this.loadType = str;
    }

    public final void setRawConversation(Conversation conversation) {
        this.rawConversation = conversation;
    }

    public final void setRawMessage(Message message) {
        this.rawMessage = message;
    }

    public final void setSampleLoad(boolean z) {
        this.isSampleLoad = z;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.bullet.bean.ClientData");
        ClientData clientData = (ClientData) obj;
        if (Intrinsics.areEqual(this.conversationInfo, clientData.conversationInfo) && Intrinsics.areEqual(this.messageInfo, clientData.messageInfo) && Intrinsics.areEqual(this.uiInfo, clientData.uiInfo) && Intrinsics.areEqual(this.cardInfo, clientData.cardInfo)) {
            return true;
        }
        return false;
    }

    public ClientData(ConversationInfo conversationInfo, MessageInfo messageInfo, UiInfo uiInfo, CardInfo cardInfo, String str, ExtraInfo extraInfo, boolean z) {
        this.conversationInfo = conversationInfo;
        this.messageInfo = messageInfo;
        this.uiInfo = uiInfo;
        this.cardInfo = cardInfo;
        this.loadType = str;
        this.extraInfo = extraInfo;
        this.isSampleLoad = z;
    }
}
