package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.FeaturedPublicScreenSettingMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PSFeaturedSettingMessage extends BaseLiveMessage implements FlexModel.Delegated<IPSFeaturedSettingMessage>, IPSFeaturedSettingMessage {

    @SerializedName("inner_tips")
    public String innerTips;

    @SerializedName("mode")
    public long mode;

    @SerializedName("setting_source")
    public String settingSource;

    @SerializedName("status")
    public long status;

    @SerializedName("toast")
    public String toast;
    public final transient FlexModelDelegate<IPSFeaturedSettingMessage> delegate = new FlexModelDelegate<>(IPSFeaturedSettingMessage.class, this);
    public String source = "Server";

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IPSFeaturedSettingMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public String getInnerTips() {
        return this.innerTips;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public long getMode() {
        return this.mode;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public String getSettingSource() {
        return this.settingSource;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public String getSource() {
        return this.source;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public long getStatus() {
        return this.status;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public String getToast() {
        return this.toast;
    }

    public PSFeaturedSettingMessage() {
        MessageType messageType = MessageType.SELECTED_MESSAGE_SETTING;
        this.type = messageType;
        setMessageMethod(messageType.getWsMethod());
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public void setSource(String str) {
        this.source = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public void setStatus(long j) {
        this.status = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage
    public void setToast(String str) {
        this.toast = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPSFeaturedSettingMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPSFeaturedSettingMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
