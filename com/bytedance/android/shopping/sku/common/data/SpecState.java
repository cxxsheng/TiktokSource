package com.bytedance.android.shopping.sku.common.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpecState implements Serializable {

    @SerializedName("cur_show_mode")
    public final String curShowMode;

    @SerializedName("selected_spec_item_id")
    public final String selectedSpecItemId;

    public final String getCurShowMode() {
        return this.curShowMode;
    }

    public final String getSelectedSpecItemId() {
        return this.selectedSpecItemId;
    }

    public SpecState() {
        this("", "");
    }

    public SpecState(String curShowMode, String selectedSpecItemId) {
        Intrinsics.checkNotNullParameter(curShowMode, "curShowMode");
        Intrinsics.checkNotNullParameter(selectedSpecItemId, "selectedSpecItemId");
        this.curShowMode = curShowMode;
        this.selectedSpecItemId = selectedSpecItemId;
    }
}
