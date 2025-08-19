package com.bytedance.android.livesdkapi.depend.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IShowMultiCameraMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.ShowMultiCameraChangeMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ShowMultiCameraMessage extends BaseLiveMessage implements FlexModel.Delegated<IShowMultiCameraMessage>, IShowMultiCameraMessage {

    @SerializedName("camera_infos")
    public List<IVSCameraInfo> cameraInfos;

    @SerializedName("randomly_break_up_time")
    public int randomTime;
    public String returnMainMessage = "";
    public final transient FlexModelDelegate<IShowMultiCameraMessage> delegate = new FlexModelDelegate<>(IShowMultiCameraMessage.class, this);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IShowMultiCameraMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IShowMultiCameraMessage
    public int randomTime() {
        return this.randomTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IShowMultiCameraMessage
    public String returnMainMessage() {
        return this.returnMainMessage;
    }

    public ShowMultiCameraMessage() {
        this.type = MessageType.SHOW_VS_CAMERA_MESSAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.IShowMultiCameraMessage
    public void setReturnMainMessage(String str) {
        this.returnMainMessage = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IShowMultiCameraMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IShowMultiCameraMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
