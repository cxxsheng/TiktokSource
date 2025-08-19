package com.ss.android.ugc.aweme.im.sdk.workbench;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class WorkBenchModel extends BaseResponse implements Serializable {

    @SerializedName("work_space_card")
    public List<WorkBenchCellModel> cardsInfo;

    @SerializedName("new_work_space")
    public Boolean ifNewWorkBench = Boolean.FALSE;

    @SerializedName("jump_schema")
    public String newWorkBenchSchema = "";

    public final List<WorkBenchCellModel> getCardsInfo() {
        return this.cardsInfo;
    }

    public final Boolean getIfNewWorkBench() {
        return this.ifNewWorkBench;
    }

    public final String getNewWorkBenchSchema() {
        return this.newWorkBenchSchema;
    }

    public final void setCardsInfo(List<WorkBenchCellModel> list) {
        this.cardsInfo = list;
    }

    public final void setIfNewWorkBench(Boolean bool) {
        this.ifNewWorkBench = bool;
    }

    public final void setNewWorkBenchSchema(String str) {
        this.newWorkBenchSchema = str;
    }
}
