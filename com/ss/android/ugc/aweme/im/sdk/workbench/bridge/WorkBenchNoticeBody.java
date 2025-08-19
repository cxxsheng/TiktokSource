package com.ss.android.ugc.aweme.im.sdk.workbench.bridge;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.ConversationCardBody;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class WorkBenchNoticeBody implements Serializable {

    @SerializedName("cell_info")
    public WorkBenchCellModel cellModel;

    @SerializedName("conv_info")
    public List<ConversationCardBody> conversationList;

    public final WorkBenchCellModel getCellModel() {
        return this.cellModel;
    }

    public final List<ConversationCardBody> getConversationList() {
        return this.conversationList;
    }

    public final void setCellModel(WorkBenchCellModel workBenchCellModel) {
        this.cellModel = workBenchCellModel;
    }

    public final void setConversationList(List<ConversationCardBody> list) {
        this.conversationList = list;
    }
}
