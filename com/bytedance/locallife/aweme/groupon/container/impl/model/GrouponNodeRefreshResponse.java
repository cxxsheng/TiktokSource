package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes17.dex */
public final class GrouponNodeRefreshResponse extends BaseResponse {

    @SerializedName("task_config")
    public final AtomicTaskConfig atomicTaskConfig;

    @SerializedName("node_refresh")
    public NodeRefresh nodeRefresh;

    public final AtomicTaskConfig getAtomicTaskConfig() {
        return this.atomicTaskConfig;
    }

    public final NodeRefresh getNodeRefresh() {
        return this.nodeRefresh;
    }

    public final void setNodeRefresh(NodeRefresh nodeRefresh) {
        this.nodeRefresh = nodeRefresh;
    }
}
