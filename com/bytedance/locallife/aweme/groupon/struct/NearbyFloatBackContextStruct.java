package com.bytedance.locallife.aweme.groupon.struct;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFloatBackContextStruct {

    @SerializedName("back_hot_feed")
    public boolean backHotFeed;

    @SerializedName("back_url")
    public String backUrl;

    @SerializedName("button_type")
    public String buttonType;

    @SerializedName("close_sub_page_type")
    public String closeSubType;

    @SerializedName("double_hidden_count")
    public Integer doubleHiddenCount;

    @SerializedName("inactive_display")
    public Integer inactiveDisplay;

    @SerializedName("offset_from_bottom")
    public int offsetFromBottom;

    @SerializedName("resident")
    public Integer resident;

    @SerializedName("shrink_count")
    public Integer shrinkCount;

    @SerializedName("single_hidden_count")
    public Integer singleHiddenCount;

    @SerializedName("text")
    public String text;

    public final NearbyFloatBackContextStruct copy(String str, boolean z, String str2, String str3, Integer num, Integer num2, String str4, int i, Integer num3, Integer num4, Integer num5) {
        return new NearbyFloatBackContextStruct(str, z, str2, str3, num, num2, str4, i, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyFloatBackContextStruct)) {
            return false;
        }
        NearbyFloatBackContextStruct nearbyFloatBackContextStruct = (NearbyFloatBackContextStruct) obj;
        return Intrinsics.areEqual(this.buttonType, nearbyFloatBackContextStruct.buttonType) && this.backHotFeed == nearbyFloatBackContextStruct.backHotFeed && Intrinsics.areEqual(this.backUrl, nearbyFloatBackContextStruct.backUrl) && Intrinsics.areEqual(this.text, nearbyFloatBackContextStruct.text) && Intrinsics.areEqual(this.singleHiddenCount, nearbyFloatBackContextStruct.singleHiddenCount) && Intrinsics.areEqual(this.doubleHiddenCount, nearbyFloatBackContextStruct.doubleHiddenCount) && Intrinsics.areEqual(this.closeSubType, nearbyFloatBackContextStruct.closeSubType) && this.offsetFromBottom == nearbyFloatBackContextStruct.offsetFromBottom && Intrinsics.areEqual(this.inactiveDisplay, nearbyFloatBackContextStruct.inactiveDisplay) && Intrinsics.areEqual(this.resident, nearbyFloatBackContextStruct.resident) && Intrinsics.areEqual(this.shrinkCount, nearbyFloatBackContextStruct.shrinkCount);
    }

    public int hashCode() {
        String str = this.buttonType;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.backHotFeed ? 1231 : 1237)) * 31;
        String str2 = this.backUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.singleHiddenCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.doubleHiddenCount;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.closeSubType;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.offsetFromBottom) * 31;
        Integer num3 = this.inactiveDisplay;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.resident;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.shrinkCount;
        return iHashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        return "NearbyFloatBackContextStruct(buttonType=" + this.buttonType + ", backHotFeed=" + this.backHotFeed + ", backUrl=" + this.backUrl + ", text=" + this.text + ", singleHiddenCount=" + this.singleHiddenCount + ", doubleHiddenCount=" + this.doubleHiddenCount + ", closeSubType=" + this.closeSubType + ", offsetFromBottom=" + this.offsetFromBottom + ", inactiveDisplay=" + this.inactiveDisplay + ", resident=" + this.resident + ", shrinkCount=" + this.shrinkCount + ')';
    }

    public final boolean getBackHotFeed() {
        return this.backHotFeed;
    }

    public final String getBackUrl() {
        return this.backUrl;
    }

    public final String getButtonType() {
        return this.buttonType;
    }

    public final String getCloseSubType() {
        return this.closeSubType;
    }

    public final Integer getDoubleHiddenCount() {
        return this.doubleHiddenCount;
    }

    public final Integer getInactiveDisplay() {
        return this.inactiveDisplay;
    }

    public final int getOffsetFromBottom() {
        return this.offsetFromBottom;
    }

    public final Integer getResident() {
        return this.resident;
    }

    public final Integer getShrinkCount() {
        return this.shrinkCount;
    }

    public final Integer getSingleHiddenCount() {
        return this.singleHiddenCount;
    }

    public final String getText() {
        return this.text;
    }

    public NearbyFloatBackContextStruct() {
        this(null, false, null, null, null, null, null, 0, null, null, null);
    }

    public final void setBackHotFeed(boolean z) {
        this.backHotFeed = z;
    }

    public final void setBackUrl(String str) {
        this.backUrl = str;
    }

    public final void setButtonType(String str) {
        this.buttonType = str;
    }

    public final void setCloseSubType(String str) {
        this.closeSubType = str;
    }

    public final void setDoubleHiddenCount(Integer num) {
        this.doubleHiddenCount = num;
    }

    public final void setInactiveDisplay(Integer num) {
        this.inactiveDisplay = num;
    }

    public final void setOffsetFromBottom(int i) {
        this.offsetFromBottom = i;
    }

    public final void setResident(Integer num) {
        this.resident = num;
    }

    public final void setShrinkCount(Integer num) {
        this.shrinkCount = num;
    }

    public final void setSingleHiddenCount(Integer num) {
        this.singleHiddenCount = num;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public NearbyFloatBackContextStruct(String str, boolean z, String str2, String str3, Integer num, Integer num2, String str4, int i, Integer num3, Integer num4, Integer num5) {
        this.buttonType = str;
        this.backHotFeed = z;
        this.backUrl = str2;
        this.text = str3;
        this.singleHiddenCount = num;
        this.doubleHiddenCount = num2;
        this.closeSubType = str4;
        this.offsetFromBottom = i;
        this.inactiveDisplay = num3;
        this.resident = num4;
        this.shrinkCount = num5;
    }
}
