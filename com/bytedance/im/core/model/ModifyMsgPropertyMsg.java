package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.proto.ModifyMessagePropertyStatus;
import com.bytedance.im.core.proto.ModifyPropertyContent;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes37.dex */
public class ModifyMsgPropertyMsg implements Serializable, Cloneable {
    public String clientMessageId;
    public String conversationId;
    public long conversationShortId;
    public int conversationType;
    public int inboxType;
    public ModifyMessagePropertyStatus modifyMsgPropertyStatus;
    public int msgType;
    public boolean mute;
    public List<ModifyPropertyContent> propertyContentList;
    public long serverMessageId;
    public String ticket;

    public String getClientMessageId() {
        return this.clientMessageId;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public long getConversationShortId() {
        return this.conversationShortId;
    }

    public int getConversationType() {
        return this.conversationType;
    }

    public int getInboxType() {
        return this.inboxType;
    }

    public ModifyMessagePropertyStatus getModifyMsgPropertyStatus() {
        return this.modifyMsgPropertyStatus;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public boolean getMute() {
        return this.mute;
    }

    public List<ModifyPropertyContent> getPropertyContentList() {
        return this.propertyContentList;
    }

    public long getServerMessageId() {
        return this.serverMessageId;
    }

    public String getTicket() {
        return this.ticket;
    }

    public String toString() {
        return GsonProtectorUtils.toJson(GsonUtil.getGson(), this);
    }

    public boolean invalid() {
        if (!TextUtils.isEmpty(this.conversationId) && !TextUtils.isEmpty(this.ticket)) {
            return false;
        }
        return true;
    }

    public ModifyMsgPropertyMsg copy() {
        ModifyMsgPropertyMsg modifyMsgPropertyMsg = new ModifyMsgPropertyMsg();
        modifyMsgPropertyMsg.conversationId = getConversationId();
        modifyMsgPropertyMsg.conversationShortId = getConversationShortId();
        modifyMsgPropertyMsg.conversationType = getConversationType();
        modifyMsgPropertyMsg.ticket = getTicket();
        modifyMsgPropertyMsg.inboxType = getInboxType();
        modifyMsgPropertyMsg.serverMessageId = getServerMessageId();
        modifyMsgPropertyMsg.clientMessageId = getClientMessageId();
        modifyMsgPropertyMsg.msgType = getMsgType();
        modifyMsgPropertyMsg.propertyContentList = getPropertyContentList();
        modifyMsgPropertyMsg.modifyMsgPropertyStatus = getModifyMsgPropertyStatus();
        return modifyMsgPropertyMsg;
    }

    public void setClientMessageId(String str) {
        this.clientMessageId = str;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setConversationShortId(long j) {
        this.conversationShortId = j;
    }

    public void setConversationType(int i) {
        this.conversationType = i;
    }

    public void setInboxType(int i) {
        this.inboxType = i;
    }

    public void setModifyMsgPropertyStatus(ModifyMessagePropertyStatus modifyMessagePropertyStatus) {
        this.modifyMsgPropertyStatus = modifyMessagePropertyStatus;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    public void setMute(boolean z) {
        this.mute = z;
    }

    public void setPropertyContentList(List<ModifyPropertyContent> list) {
        this.propertyContentList = list;
    }

    public void setServerMessageId(long j) {
        this.serverMessageId = j;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }

    /* loaded from: classes29.dex */
    public static final class Builder {
        public final ModifyMsgPropertyMsg LIZ = new ModifyMsgPropertyMsg();

        public final void LIZIZ(Message message) {
            if (message != null) {
                this.LIZ.serverMessageId = message.getMsgId();
                this.LIZ.clientMessageId = message.getUuid();
            }
        }

        public final void LIZ(Conversation conversation) {
            this.LIZ.conversationId = conversation.getConversationId();
            this.LIZ.conversationType = conversation.getConversationType();
            this.LIZ.conversationShortId = conversation.getConversationShortId();
            this.LIZ.ticket = conversation.getTicket();
            this.LIZ.inboxType = conversation.getInboxType();
        }
    }

    public void addPropertyContent(ModifyPropertyContent modifyPropertyContent) {
        if (this.propertyContentList == null) {
            this.propertyContentList = new CopyOnWriteArrayList();
        }
        this.propertyContentList.add(modifyPropertyContent);
    }

    public void addPropertyContent(LocalPropertyItem localPropertyItem) {
        OPERATION_TYPE operation_type;
        if (localPropertyItem == null) {
            return;
        }
        if (localPropertyItem.deleted == 1) {
            operation_type = OPERATION_TYPE.REMOVE_PROPERTY_ITEM;
        } else {
            operation_type = OPERATION_TYPE.ADD_PROPERTY_ITEM;
        }
        addPropertyContent(new ModifyPropertyContent(operation_type, localPropertyItem.key, localPropertyItem.value, localPropertyItem.idempotent_id));
    }

    public void removePropertyContent(LocalPropertyItem localPropertyItem) {
        List<ModifyPropertyContent> list;
        if (localPropertyItem != null && (list = this.propertyContentList) != null && !list.isEmpty()) {
            int size = this.propertyContentList.size();
            for (int i = 0; i < size; i++) {
                ModifyPropertyContent modifyPropertyContent = this.propertyContentList.get(i);
                if (modifyPropertyContent != null && TextUtils.equals(localPropertyItem.key, modifyPropertyContent.key) && TextUtils.equals(localPropertyItem.idempotent_id, modifyPropertyContent.idempotent_id)) {
                    this.propertyContentList.remove(i);
                    return;
                }
            }
        }
    }
}
