package com.ss.android.ugc.aweme.ad.personality;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PersonalityAdData implements Serializable {

    @SerializedName("ad_switch_status")
    public final Boolean adSwitchStatus;

    @SerializedName(Constants.APP_ID)
    public final Long appId;

    @SerializedName("first_label")
    public final List<Object> firstLabel;

    @SerializedName("recommend_switch_status")
    public final Boolean recommendSwitchStatus;

    public final PersonalityAdData copy(Long l, Boolean bool, Boolean bool2, List<Object> list) {
        return new PersonalityAdData(l, bool, bool2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalityAdData)) {
            return false;
        }
        PersonalityAdData personalityAdData = (PersonalityAdData) obj;
        return Intrinsics.areEqual(this.appId, personalityAdData.appId) && Intrinsics.areEqual(this.adSwitchStatus, personalityAdData.adSwitchStatus) && Intrinsics.areEqual(this.recommendSwitchStatus, personalityAdData.recommendSwitchStatus) && Intrinsics.areEqual(this.firstLabel, personalityAdData.firstLabel);
    }

    public int hashCode() {
        Long l = this.appId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.adSwitchStatus;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.recommendSwitchStatus;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Object> list = this.firstLabel;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PersonalityAdData(appId=");
        sb.append(this.appId);
        sb.append(", adSwitchStatus=");
        sb.append(this.adSwitchStatus);
        sb.append(", recommendSwitchStatus=");
        sb.append(this.recommendSwitchStatus);
        sb.append(", firstLabel=");
        sb.append(this.firstLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getAdSwitchStatus() {
        return this.adSwitchStatus;
    }

    public final Long getAppId() {
        return this.appId;
    }

    public final List<Object> getFirstLabel() {
        return this.firstLabel;
    }

    public final Boolean getRecommendSwitchStatus() {
        return this.recommendSwitchStatus;
    }

    public PersonalityAdData() {
        this(null, null, null, null);
    }

    public PersonalityAdData(Long l, Boolean bool, Boolean bool2, List<Object> list) {
        this.appId = l;
        this.adSwitchStatus = bool;
        this.recommendSwitchStatus = bool2;
        this.firstLabel = list;
    }
}
