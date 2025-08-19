package com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class ECMarketingPreloadResourceModel implements Serializable {

    @SerializedName("priority_high_group")
    public final ECMarketingResourceGroup priorityHighResourceGroup;

    @SerializedName("priority_medium_group")
    public final ECMarketingResourceGroup priorityMediumResourceGroup;

    public final ECMarketingResourceGroup getPriorityHighResourceGroup() {
        return this.priorityHighResourceGroup;
    }

    public final ECMarketingResourceGroup getPriorityMediumResourceGroup() {
        return this.priorityMediumResourceGroup;
    }
}
