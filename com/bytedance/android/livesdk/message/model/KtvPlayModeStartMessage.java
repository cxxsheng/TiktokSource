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
public class KtvPlayModeStartMessage extends BaseLiveMessage implements FlexModel.Delegated<IKtvPlayModeStartMessage>, IKtvPlayModeStartMessage {
    public transient FlexModelDelegate<IKtvPlayModeStartMessage> modelDefaultDelegate = new FlexModelDelegate<>(IKtvPlayModeStartMessage.class, this);

    @SerializedName("play_mode_type")
    public int playModeType;

    @SerializedName("prompt")
    public String prompt;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvPlayModeStartMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvPlayModeStartMessage
    public int getPlayModeType() {
        return this.playModeType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvPlayModeStartMessage
    public String getPrompt() {
        return this.prompt;
    }

    public boolean isForColdStartRecommend() {
        if (this.playModeType == 1) {
            return true;
        }
        return false;
    }

    public KtvPlayModeStartMessage() {
        this.type = MessageType.KTV_PLAY_MODE_START_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvPlayModeStartMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvPlayModeStartMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
