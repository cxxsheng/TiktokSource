package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FollowYellowPointDisplayExtendSettings {

    @SerializedName("follow_live_label_display_settings")
    public final FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings;

    @SerializedName("follow_number_dot_display_settings")
    public final FollowNumberDotDisplaySettings followNumberDotDisplaySettings;

    @SerializedName("interest_group_settings")
    public final InterestGroupNumberDisplaySettings interestGroupSettings;

    public final FollowYellowPointDisplayExtendSettings copy(FollowNumberDotDisplaySettings followNumberDotDisplaySettings, FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings, InterestGroupNumberDisplaySettings interestGroupNumberDisplaySettings) {
        return new FollowYellowPointDisplayExtendSettings(followNumberDotDisplaySettings, followLiveLabelDisplaySettings, interestGroupNumberDisplaySettings);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowYellowPointDisplayExtendSettings)) {
            return false;
        }
        FollowYellowPointDisplayExtendSettings followYellowPointDisplayExtendSettings = (FollowYellowPointDisplayExtendSettings) obj;
        return Intrinsics.areEqual(this.followNumberDotDisplaySettings, followYellowPointDisplayExtendSettings.followNumberDotDisplaySettings) && Intrinsics.areEqual(this.followLiveLabelDisplaySettings, followYellowPointDisplayExtendSettings.followLiveLabelDisplaySettings) && Intrinsics.areEqual(this.interestGroupSettings, followYellowPointDisplayExtendSettings.interestGroupSettings);
    }

    public int hashCode() {
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings = this.followNumberDotDisplaySettings;
        int iHashCode = (followNumberDotDisplaySettings == null ? 0 : followNumberDotDisplaySettings.hashCode()) * 31;
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings = this.followLiveLabelDisplaySettings;
        int iHashCode2 = (iHashCode + (followLiveLabelDisplaySettings == null ? 0 : followLiveLabelDisplaySettings.hashCode())) * 31;
        InterestGroupNumberDisplaySettings interestGroupNumberDisplaySettings = this.interestGroupSettings;
        return iHashCode2 + (interestGroupNumberDisplaySettings != null ? interestGroupNumberDisplaySettings.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowYellowPointDisplayExtendSettings(followNumberDotDisplaySettings=");
        sb.append(this.followNumberDotDisplaySettings);
        sb.append(", followLiveLabelDisplaySettings=");
        sb.append(this.followLiveLabelDisplaySettings);
        sb.append(", interestGroupSettings=");
        sb.append(this.interestGroupSettings);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FollowLiveLabelDisplaySettings getFollowLiveLabelDisplaySettings() {
        return this.followLiveLabelDisplaySettings;
    }

    public final FollowNumberDotDisplaySettings getFollowNumberDotDisplaySettings() {
        return this.followNumberDotDisplaySettings;
    }

    public final InterestGroupNumberDisplaySettings getInterestGroupSettings() {
        return this.interestGroupSettings;
    }

    public FollowYellowPointDisplayExtendSettings() {
        this(null, null, null);
    }

    public FollowYellowPointDisplayExtendSettings(FollowNumberDotDisplaySettings followNumberDotDisplaySettings, FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings, InterestGroupNumberDisplaySettings interestGroupNumberDisplaySettings) {
        this.followNumberDotDisplaySettings = followNumberDotDisplaySettings;
        this.followLiveLabelDisplaySettings = followLiveLabelDisplaySettings;
        this.interestGroupSettings = interestGroupNumberDisplaySettings;
    }
}
