package com.ss.android.ugc.aweme.tools.mvtemplate.net;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes9.dex */
public final class AfrResponse extends DataBaseResponse {

    @SerializedName("afr_data")
    public List<AfrData> afrData;

    public final List<AfrData> getAfrData() {
        return this.afrData;
    }

    public final void setAfrData(List<AfrData> list) {
        this.afrData = list;
    }
}
