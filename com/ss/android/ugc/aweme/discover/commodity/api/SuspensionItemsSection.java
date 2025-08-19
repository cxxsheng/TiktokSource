package com.ss.android.ugc.aweme.discover.commodity.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SuspensionItemsSection implements Serializable {

    @SerializedName("ecom_search_path_hint_card")
    public final EcomSearchPathHintCard ecomSearchPathHintCard;
    public LogPbBean logPb;

    @SerializedName("use_server_update")
    public final Boolean useServerUpdate;

    public final EcomSearchPathHintCard getEcomSearchPathHintCard() {
        return this.ecomSearchPathHintCard;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Boolean getUseServerUpdate() {
        return this.useServerUpdate;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }
}
