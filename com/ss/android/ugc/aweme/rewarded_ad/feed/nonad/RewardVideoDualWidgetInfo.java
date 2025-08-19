package com.ss.android.ugc.aweme.rewarded_ad.feed.nonad;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.reward.DualWidgetInfo;

/* loaded from: classes40.dex */
public final class RewardVideoDualWidgetInfo extends DualWidgetInfo {

    @SerializedName("benefit_item_count")
    public final int benefitItemCount;

    @SerializedName("benefit_item_exit")
    public final int benefitItemExit;

    @SerializedName("benefit_item_percent")
    public final int benefitItemPercent;

    @SerializedName("benefit_live_time")
    public final int benefitLiveTime;
    public String rawData;

    @SerializedName("uri")
    public final String uri;

    public final int getBenefitItemCount() {
        return this.benefitItemCount;
    }

    public final int getBenefitItemExit() {
        return this.benefitItemExit;
    }

    public final int getBenefitItemPercent() {
        return this.benefitItemPercent;
    }

    public final int getBenefitLiveTime() {
        return this.benefitLiveTime;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getUri() {
        return this.uri;
    }

    public RewardVideoDualWidgetInfo() {
        this(0, 0, 0, null, 0);
    }

    @Override // com.ss.android.ugc.aweme.feed.model.reward.DualWidgetInfo
    public boolean isValid() {
        int i;
        String logId;
        String str;
        if (getStyleType() != 4 || getBenefitValue() <= 0 || this.benefitItemCount <= 0 || this.benefitItemExit <= 0 || getBenefitTime() <= 0 || this.benefitLiveTime <= 0 || (i = this.benefitItemPercent) < 0 || i >= 101 || getBenefitType() != 10026 || (logId = getLogId()) == null || logId.length() <= 0 || (str = this.uri) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public RewardVideoDualWidgetInfo(int i, int i2, int i3, String str, int i4) {
        super(0, null, 0, 0, 0, true, null, null);
        this.benefitItemCount = i;
        this.benefitItemPercent = i2;
        this.benefitItemExit = i3;
        this.uri = str;
        this.benefitLiveTime = i4;
    }
}
