package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class PlayletWidgetUgTaskData implements Serializable {

    @SerializedName("amount")
    public int amount;

    @SerializedName("amount_type")
    public String amountType;

    @SerializedName("success_desc")
    public String successDesc;

    public final int getAmount() {
        return this.amount;
    }

    public final String getAmountType() {
        return this.amountType;
    }

    public final String getSuccessDesc() {
        return this.successDesc;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }

    public final void setAmountType(String str) {
        this.amountType = str;
    }

    public final void setSuccessDesc(String str) {
        this.successDesc = str;
    }
}
