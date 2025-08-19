package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes32.dex */
public final class VCAudioResponse extends BaseNetResponse {

    @SerializedName("responses")
    public final List<VCAudioResult> responses = new ArrayList();

    @SerializedName("status_text")
    public final String statusText = "";

    @SerializedName("task_id")
    public final String taskId = "";

    public final List<VCAudioResult> getResponses() {
        return this.responses;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getTaskId() {
        return this.taskId;
    }
}
