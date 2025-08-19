package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class EntranceData implements Serializable {

    @SerializedName("item_list")
    public List<Object> entrances;

    public final List<Object> getEntrances() {
        return this.entrances;
    }

    public final void setEntrances(List<Object> list) {
        this.entrances = list;
    }
}
