package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.InRoomBannerMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class InRoomBannerMessage extends BaseLiveMessage implements FlexModel.Delegated<IInRoomBannerMessage>, IInRoomBannerMessage {

    @SerializedName("container_type")
    public int containerType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject extra;

    @SerializedName("container_url")
    public String h5Url;

    @SerializedName("lynx_container_url")
    public String lynxUrl;

    @SerializedName("op_type")
    public int operationType;

    @SerializedName("position")
    public int position = 1;
    public final transient FlexModelDelegate<IInRoomBannerMessage> delegate = new FlexModelDelegate<>(IInRoomBannerMessage.class, this);

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public JsonObject extra() {
        return this.extra;
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public int getContainerType() {
        return this.containerType;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IInRoomBannerMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public JsonObject getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public String getH5Url() {
        return this.h5Url;
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public String getLynxUrl() {
        return this.lynxUrl;
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public int getOperationType() {
        return this.operationType;
    }

    @Override // com.bytedance.android.live.base.model.message.IInRoomBannerMessage
    public int getPosition() {
        return this.position;
    }

    public InRoomBannerMessage() {
        this.type = MessageType.IN_ROOM_BANNER_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IInRoomBannerMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IInRoomBannerMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
