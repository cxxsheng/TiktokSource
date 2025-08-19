package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class KtvAtmosphereVideoMessage extends BaseLiveMessage implements FlexModel.Delegated<IKtvAtmosphereVideoMessage>, IKtvAtmosphereVideoMessage {
    public transient FlexModelDelegate<IKtvAtmosphereVideoMessage> modelDefaultDelegate = new FlexModelDelegate<>(IKtvAtmosphereVideoMessage.class, this);

    @SerializedName("ktv_atmosphere_video_content")
    public KtvAtmosphereVideoContent videoContent;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvAtmosphereVideoMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvAtmosphereVideoMessage
    public KtvAtmosphereVideoContent getVideoContent() {
        return this.videoContent;
    }

    public KtvAtmosphereVideoMessage() {
        this.type = MessageType.KTV_MV_VIDEO_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvAtmosphereVideoMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvAtmosphereVideoMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
