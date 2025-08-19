package com.ss.android.ugc.playerkit.model.bright;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public class BootBrightStrategy {

    @SerializedName("strategy")
    public Map<String, List<BootBrightCondition>> strategy;

    public Map<String, List<BootBrightCondition>> getStrategy() {
        return this.strategy;
    }
}
