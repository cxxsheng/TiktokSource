package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.GiftIMPriority")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GiftIMPriority extends FlexModelBase<IGiftIMPriority> implements IGiftIMPriority {

    @SerializedName("priority")
    public int priority;

    @SerializedName("queue_sizes")
    public List<Long> queueSizes;

    @SerializedName("self_queue_priority")
    public long selfQueuePriority;

    @Override // com.bytedance.android.livesdk.message.model.IGiftIMPriority
    public int getPriority() {
        return this.priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftIMPriority
    public List<Long> getQueueSizes() {
        return this.queueSizes;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftIMPriority
    public long getSelfQueuePriority() {
        return this.selfQueuePriority;
    }

    public GiftIMPriority() {
        super(IGiftIMPriority.class);
    }
}
