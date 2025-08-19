package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09Z8;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.TaskRewardToastMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TaskRewardToastMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ITaskRewardToastMessage>, ITaskRewardToastMessage {
    public final transient FlexModelDelegate<ITaskRewardToastMessage> delegate = new FlexModelDelegate<>(ITaskRewardToastMessage.class, this);

    @SerializedName("data")
    public C09Z8 mTaskRewardStruct;

    @Override // com.bytedance.android.livesdk.message.model.ITaskRewardToastMessage
    public C09Z8 getData() {
        return this.mTaskRewardStruct;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ITaskRewardToastMessage> getDelegate() {
        return this.delegate;
    }

    public TaskRewardToastMessage() {
        setType(MessageType.TASK_REWARD_TOAST_MESSAGE);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITaskRewardToastMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITaskRewardToastMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
