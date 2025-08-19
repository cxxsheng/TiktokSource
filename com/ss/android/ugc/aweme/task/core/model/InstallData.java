package com.ss.android.ugc.aweme.task.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InstallData {

    @SerializedName("center_reward_number")
    public final String centerRewardNumber;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("guide_pic")
    public final String guidePic;

    @SerializedName("left_button_text")
    public final String leftButtonText;

    @SerializedName("reward_type")
    public final Integer rewardType;

    @SerializedName("right_button_icon")
    public final String rightButtonIcon;

    @SerializedName("right_button_text")
    public final String rightButtonText;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final InstallData copy(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7) {
        return new InstallData(str, str2, str3, str4, num, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstallData)) {
            return false;
        }
        InstallData installData = (InstallData) obj;
        return Intrinsics.areEqual(this.centerRewardNumber, installData.centerRewardNumber) && Intrinsics.areEqual(this.title, installData.title) && Intrinsics.areEqual(this.description, installData.description) && Intrinsics.areEqual(this.guidePic, installData.guidePic) && Intrinsics.areEqual(this.rewardType, installData.rewardType) && Intrinsics.areEqual(this.leftButtonText, installData.leftButtonText) && Intrinsics.areEqual(this.rightButtonText, installData.rightButtonText) && Intrinsics.areEqual(this.rightButtonIcon, installData.rightButtonIcon);
    }

    public int hashCode() {
        String str = this.centerRewardNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guidePic;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.rewardType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.leftButtonText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rightButtonText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.rightButtonIcon;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstallData(centerRewardNumber=");
        sb.append(this.centerRewardNumber);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", guidePic=");
        sb.append(this.guidePic);
        sb.append(", rewardType=");
        sb.append(this.rewardType);
        sb.append(", leftButtonText=");
        sb.append(this.leftButtonText);
        sb.append(", rightButtonText=");
        sb.append(this.rightButtonText);
        sb.append(", rightButtonIcon=");
        sb.append(this.rightButtonIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCenterRewardNumber() {
        return this.centerRewardNumber;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGuidePic() {
        return this.guidePic;
    }

    public final String getLeftButtonText() {
        return this.leftButtonText;
    }

    public final Integer getRewardType() {
        return this.rewardType;
    }

    public final String getRightButtonIcon() {
        return this.rightButtonIcon;
    }

    public final String getRightButtonText() {
        return this.rightButtonText;
    }

    public final String getTitle() {
        return this.title;
    }

    public InstallData() {
        this("", "", "", "", 0, "", "", "");
    }

    public InstallData(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7) {
        this.centerRewardNumber = str;
        this.title = str2;
        this.description = str3;
        this.guidePic = str4;
        this.rewardType = num;
        this.leftButtonText = str5;
        this.rightButtonText = str6;
        this.rightButtonIcon = str7;
    }
}
