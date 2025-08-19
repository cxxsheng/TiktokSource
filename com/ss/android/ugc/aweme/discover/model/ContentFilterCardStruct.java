package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateSelect;

/* loaded from: classes15.dex */
public final class ContentFilterCardStruct {

    @SerializedName("control_info")
    public ControlInfo controlInfo;

    @SerializedName("select_info")
    public SelectInfo selectInfo;

    @SerializedName("update_select")
    public UpdateSelect updateSelectInfo;

    public final ControlInfo LIZ() {
        return this.controlInfo;
    }

    public final SelectInfo LIZIZ() {
        return this.selectInfo;
    }

    public final UpdateSelect LIZJ() {
        return this.updateSelectInfo;
    }
}
