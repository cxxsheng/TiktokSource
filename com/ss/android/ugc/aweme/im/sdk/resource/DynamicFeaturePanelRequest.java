package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.FeaturePanelConf;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class DynamicFeaturePanelRequest implements Serializable {

    @SerializedName("items")
    public List<FeaturePanelConf> featurePanelRequests;

    public final List<FeaturePanelConf> getFeaturePanelRequests() {
        return this.featurePanelRequests;
    }

    public final void setFeaturePanelRequests(List<FeaturePanelConf> list) {
        this.featurePanelRequests = list;
    }
}
