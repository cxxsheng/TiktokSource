package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.GuideMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuideMessage extends BaseLiveMessage implements FlexModel.Delegated<IGuideMessage>, IGuideMessage {
    public final transient FlexModelDelegate<IGuideMessage> delegate = new FlexModelDelegate<>(IGuideMessage.class, this);

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("gift_id")
    public long giftId;

    @SerializedName("guide_type")
    public long guideType;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGuideMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGuideMessage
    public String getDescription() {
        return this.description;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGuideMessage
    public long getGiftId() {
        return this.giftId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGuideMessage
    public long getGuideType() {
        return this.guideType;
    }

    public GuideMessage() {
        this.type = MessageType.GUIDE_MESSAGE;
    }

    @SerializedName(MiPushMessage.KEY_DESC)
    public void setDescription(String str) {
        this.description = str;
    }

    @SerializedName("gift_id")
    public void setGiftId(long j) {
        this.giftId = j;
    }

    @SerializedName("guide_type")
    public void setGuideType(long j) {
        this.guideType = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGuideMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGuideMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
