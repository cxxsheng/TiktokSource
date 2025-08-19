package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MinorStatus implements Serializable {

    @SerializedName("enter_u14_mode_ts")
    public final long enterU14ModeTimestamp;

    @SerializedName("has_age")
    public final boolean hasAge;

    @SerializedName("has_password")
    public final Boolean hasPassword;

    @SerializedName("has_phone_number")
    public final boolean hasPhoneNumber;

    @SerializedName("is_oversea")
    public final boolean isOversea;

    @SerializedName("minor_mode")
    public final boolean minorMode;

    @SerializedName("minor_mode_type")
    public final int minorModeType;

    @SerializedName("quick_switch_enable")
    public Boolean quickSwitchEnable;

    @SerializedName("screen_time")
    public final int screenTime;

    @SerializedName("window_config")
    public final PopupWindowStruct windowConfig;

    public final MinorStatus copy(Boolean bool, PopupWindowStruct popupWindowStruct, boolean z, int i, int i2, Boolean bool2, long j, boolean z2, boolean z3, boolean z4) {
        return new MinorStatus(bool, popupWindowStruct, z, i, i2, bool2, j, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinorStatus)) {
            return false;
        }
        MinorStatus minorStatus = (MinorStatus) obj;
        return Intrinsics.areEqual(this.quickSwitchEnable, minorStatus.quickSwitchEnable) && Intrinsics.areEqual(this.windowConfig, minorStatus.windowConfig) && this.minorMode == minorStatus.minorMode && this.minorModeType == minorStatus.minorModeType && this.screenTime == minorStatus.screenTime && Intrinsics.areEqual(this.hasPassword, minorStatus.hasPassword) && this.enterU14ModeTimestamp == minorStatus.enterU14ModeTimestamp && this.hasPhoneNumber == minorStatus.hasPhoneNumber && this.hasAge == minorStatus.hasAge && this.isOversea == minorStatus.isOversea;
    }

    public int hashCode() {
        Boolean bool = this.quickSwitchEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        PopupWindowStruct popupWindowStruct = this.windowConfig;
        int iHashCode2 = (((((((iHashCode + (popupWindowStruct == null ? 0 : popupWindowStruct.hashCode())) * 31) + (this.minorMode ? 1231 : 1237)) * 31) + this.minorModeType) * 31) + this.screenTime) * 31;
        Boolean bool2 = this.hasPassword;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        long j = this.enterU14ModeTimestamp;
        return ((((((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + (this.hasPhoneNumber ? 1231 : 1237)) * 31) + (this.hasAge ? 1231 : 1237)) * 31) + (this.isOversea ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorStatus(quickSwitchEnable=");
        sb.append(this.quickSwitchEnable);
        sb.append(", windowConfig=");
        sb.append(this.windowConfig);
        sb.append(", minorMode=");
        sb.append(this.minorMode);
        sb.append(", minorModeType=");
        sb.append(this.minorModeType);
        sb.append(", screenTime=");
        sb.append(this.screenTime);
        sb.append(", hasPassword=");
        sb.append(this.hasPassword);
        sb.append(", enterU14ModeTimestamp=");
        sb.append(this.enterU14ModeTimestamp);
        sb.append(", hasPhoneNumber=");
        sb.append(this.hasPhoneNumber);
        sb.append(", hasAge=");
        sb.append(this.hasAge);
        sb.append(", isOversea=");
        sb.append(this.isOversea);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getEnterU14ModeTimestamp() {
        return this.enterU14ModeTimestamp;
    }

    public final boolean getHasAge() {
        return this.hasAge;
    }

    public final Boolean getHasPassword() {
        return this.hasPassword;
    }

    public final boolean getHasPhoneNumber() {
        return this.hasPhoneNumber;
    }

    public final boolean getMinorMode() {
        return this.minorMode;
    }

    public final int getMinorModeType() {
        return this.minorModeType;
    }

    public final Boolean getQuickSwitchEnable() {
        return this.quickSwitchEnable;
    }

    public final int getScreenTime() {
        return this.screenTime;
    }

    public final PopupWindowStruct getWindowConfig() {
        return this.windowConfig;
    }

    public final boolean isOversea() {
        return this.isOversea;
    }

    public MinorStatus() {
        this(Boolean.FALSE, null, false, 0, 0, Boolean.FALSE, 0L, false, false, false);
    }

    public final void setQuickSwitchEnable(Boolean bool) {
        this.quickSwitchEnable = bool;
    }

    public MinorStatus(Boolean bool, PopupWindowStruct popupWindowStruct, boolean z, int i, int i2, Boolean bool2, long j, boolean z2, boolean z3, boolean z4) {
        this.quickSwitchEnable = bool;
        this.windowConfig = popupWindowStruct;
        this.minorMode = z;
        this.minorModeType = i;
        this.screenTime = i2;
        this.hasPassword = bool2;
        this.enterU14ModeTimestamp = j;
        this.hasPhoneNumber = z2;
        this.hasAge = z3;
        this.isOversea = z4;
    }
}
