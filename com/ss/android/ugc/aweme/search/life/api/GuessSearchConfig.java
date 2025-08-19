package com.ss.android.ugc.aweme.search.life.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GuessSearchConfig implements Serializable {

    @SerializedName("count")
    public int count;

    @SerializedName("business_id")
    public String businessTd = "";

    @SerializedName("pd")
    public String pd = "";

    public final String getBusinessTd() {
        return this.businessTd;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getPd() {
        return this.pd;
    }

    public final void setBusinessTd(String str) {
        this.businessTd = str;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setPd(String str) {
        this.pd = str;
    }
}
