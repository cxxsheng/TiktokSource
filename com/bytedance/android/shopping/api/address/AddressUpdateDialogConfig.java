package com.bytedance.android.shopping.api.address;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes47.dex */
public final class AddressUpdateDialogConfig implements Serializable {

    @SerializedName("max_show_times")
    public final int maxShowTimes;

    @SerializedName("show_times")
    public final int showTimes;

    public final int getMaxShowTimes() {
        return this.maxShowTimes;
    }

    public final int getShowTimes() {
        return this.showTimes;
    }

    public AddressUpdateDialogConfig(int i, int i2) {
        this.showTimes = i;
        this.maxShowTimes = i2;
    }
}
