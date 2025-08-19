package com.bytedance.android.livesdk.message.model;

import X.AbstractC1602990rhu;
import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.websocket.IWSMessage;
import com.google.gson.annotations.Expose;

/* loaded from: classes51.dex */
public abstract class BaseLiveMessage extends AbstractC1602990rhu implements IWSMessage {
    public boolean isFirstHistoryMessage;
    public boolean isLocalInsertMsg;
    public boolean isTooMuchMsg;

    @Expose
    public transient IMessageType type = MessageType.DEFAULT;

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.websocket.IWSMessage
    public IMessageType getMessageType() {
        return this.type;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFirstHistoryMessage() {
        return this.isFirstHistoryMessage;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isTooMuchMsg() {
        return this.isTooMuchMsg;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getIntType() {
        return this.type.getIntTypeExt();
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public String getMessageMethod() {
        return this.type.getWsMethod();
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setIsFirstHistoryMessage(boolean z) {
        this.isFirstHistoryMessage = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setLocalInsertMsg(boolean z) {
        this.isLocalInsertMsg = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setTooMuchMsg(boolean z) {
        this.isTooMuchMsg = z;
    }

    public void setType(IMessageType iMessageType) {
        this.type = iMessageType;
    }
}
