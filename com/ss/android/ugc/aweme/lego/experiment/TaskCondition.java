package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class TaskCondition {

    @SerializedName("conditions")
    public List<Integer> conditions;

    @SerializedName("type")
    public int type;

    public final List<Integer> getConditions() {
        return this.conditions;
    }

    public final int getType() {
        return this.type;
    }

    public final void setConditions(List<Integer> list) {
        this.conditions = list;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
