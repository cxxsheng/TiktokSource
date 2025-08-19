package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.SkyEyeAnchorSetMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SkyEyeAnchorSetMessage extends BaseLiveMessage implements FlexModel.Delegated<ISkyEyeAnchorSetMessage>, ISkyEyeAnchorSetMessage {

    @SerializedName("bottom_tip")
    public String bottomTip;
    public transient FlexModelDelegate<ISkyEyeAnchorSetMessage> modelDefaultDelegate = new FlexModelDelegate<>(ISkyEyeAnchorSetMessage.class, this);

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_image")
    public ImageModel titleImage;

    @SerializedName("top_tip")
    public String topTip;

    @Override // com.bytedance.android.livesdk.message.model.ISkyEyeAnchorSetMessage
    public String getBottomTip() {
        return this.bottomTip;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ISkyEyeAnchorSetMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISkyEyeAnchorSetMessage
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISkyEyeAnchorSetMessage
    public IImageModel getTitleImage() {
        return this.titleImage;
    }

    @Override // com.bytedance.android.livesdk.message.model.ISkyEyeAnchorSetMessage
    public String getTopTip() {
        return this.topTip;
    }

    public SkyEyeAnchorSetMessage() {
        setType(MessageType.SKY_EYE_ANCHOR_SET_MESSAGE);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISkyEyeAnchorSetMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISkyEyeAnchorSetMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
