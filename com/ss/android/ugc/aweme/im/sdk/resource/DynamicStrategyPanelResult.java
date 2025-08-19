package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.FeaturePanelConf;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class DynamicStrategyPanelResult implements Serializable {

    @SerializedName("item_list")
    public List<FeaturePanelConf> btnConf;

    @SerializedName("replace_all")
    public boolean replaceAll;

    public final List<FeaturePanelConf> getBtnConf() {
        return this.btnConf;
    }

    public final boolean getReplaceAll() {
        return this.replaceAll;
    }

    public final void setBtnConf(List<FeaturePanelConf> list) {
        this.btnConf = list;
    }

    public final void setReplaceAll(boolean z) {
        this.replaceAll = z;
    }
}
