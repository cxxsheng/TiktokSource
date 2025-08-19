package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CampaignInfo {

    @SerializedName("campaign_type")
    public final Integer campaignType;

    public final CampaignInfo copy(Integer num) {
        return new CampaignInfo(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CampaignInfo) && Intrinsics.areEqual(this.campaignType, ((CampaignInfo) obj).campaignType);
    }

    public int hashCode() {
        Integer num = this.campaignType;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CampaignInfo(campaignType=");
        sb.append(this.campaignType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCampaignType() {
        return this.campaignType;
    }

    public CampaignInfo() {
        this(null);
    }

    public CampaignInfo(Integer num) {
        this.campaignType = num;
    }
}
