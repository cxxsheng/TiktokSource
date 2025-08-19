package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IActivityInteractiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.ActivityInteractiveMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ActivityInteractiveMessage extends BaseLiveMessage implements FlexModel.Delegated<IActivityInteractiveMessage>, IActivityInteractiveMessage {
    public final transient FlexModelDelegate<IActivityInteractiveMessage> delegate = new FlexModelDelegate<>(IActivityInteractiveMessage.class, this);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject extra;

    @Override // com.bytedance.android.live.base.model.message.IActivityInteractiveMessage
    public JsonObject extra() {
        return this.extra;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IActivityInteractiveMessage> getDelegate() {
        return this.delegate;
    }

    public JsonObject getExtra() {
        return this.extra;
    }

    public ActivityInteractiveMessage() {
        this.type = MessageType.ACTIVITY_INTERACTIVE_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IActivityInteractiveMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IActivityInteractiveMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
