package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes45.dex */
public final class ClickAction {

    @SerializedName("steps")
    public final List<ClickStep> steps;

    public final List<ClickStep> getSteps() {
        return this.steps;
    }

    public ClickAction() {
        this(null);
    }

    public ClickAction(List<ClickStep> list) {
        this.steps = list;
    }
}
