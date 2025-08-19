package com.ss.android.ugc.aweme.search.dynamic.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes15.dex */
public final class SceneConfig implements Serializable {

    @SerializedName("card_filter_rules")
    public CopyOnWriteArrayList<String> cardFilterRules;

    @SerializedName("enable")
    public boolean enable;

    public final CopyOnWriteArrayList<String> getCardFilterRules() {
        return this.cardFilterRules;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setCardFilterRules(CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        this.cardFilterRules = copyOnWriteArrayList;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
