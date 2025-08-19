package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class FeDataParamsDrawDataReward implements Serializable {

    @SerializedName("amount")
    public int amount;

    @SerializedName("icon")
    public String icon;

    public final int getAmount() {
        return this.amount;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }
}
