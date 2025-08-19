package com.bytedance.android.livesdk.message.model;

import X.C0ADU;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BindingGiftMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BindingGiftMessage extends C0ADU implements FlexModel.Delegated<IBindingGiftMessage>, IBindingGiftMessage {
    public final transient FlexModelDelegate<IBindingGiftMessage> delegate = new FlexModelDelegate<>(IBindingGiftMessage.class, this);

    @SerializedName("msg")
    public GiftMessage giftMessage;

    public boolean isLocal() {
        return false;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IBindingGiftMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IBindingGiftMessage
    public IGiftMessage getGiftMessage() {
        return this.giftMessage;
    }

    /* renamed from: getGiftIMPriority, reason: merged with bridge method [inline-methods] */
    public GiftIMPriority m312getGiftIMPriority() {
        GiftMessage giftMessage = this.giftMessage;
        if (giftMessage != null) {
            return giftMessage.getGiftIMPriority();
        }
        return null;
    }

    public String getPriorityInfo() {
        GiftMessage giftMessage = this.giftMessage;
        if (giftMessage != null) {
            return giftMessage.getPriorityInfo();
        }
        return "";
    }

    public BindingGiftMessage() {
        this.type = MessageType.BINDING_GIFT_MESSAGE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBindingGiftMessage>> R castTo(Class<R> cls) {
        return (R) getDelegate().castTo(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBindingGiftMessage>> R castToOrNull(Class<R> cls) {
        return (R) getDelegate().castToOrNull(cls);
    }
}
