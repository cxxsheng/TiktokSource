package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class DynamicStrategyAcbResult implements Serializable {

    @SerializedName("button_list")
    public List<ActionbarButtonConf> btnConf;

    @SerializedName("replace_all")
    public boolean replaceAll;

    public final List<ActionbarButtonConf> getBtnConf() {
        return this.btnConf;
    }

    public final boolean getReplaceAll() {
        return this.replaceAll;
    }

    public final void setBtnConf(List<ActionbarButtonConf> list) {
        this.btnConf = list;
    }

    public final void setReplaceAll(boolean z) {
        this.replaceAll = z;
    }
}
