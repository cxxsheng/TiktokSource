package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ShootWayCheck {

    @SerializedName("alert_button_next_block_interval")
    public final Integer alertButtonNextBlockInterval;

    @SerializedName("alert_button_next_text")
    public final String alertButtonNextText;

    @SerializedName("alert_button_register_text")
    public final String alertButtonRegisterText;

    @SerializedName("alert_message")
    public final String alertMessage;

    @SerializedName("alert_title")
    public final String alertTitle;
    public final Boolean enabled;

    @SerializedName("register_message")
    public final String registerMessage;

    @SerializedName("register_name_placeholder")
    public final String registerNamePlaceholder;

    @SerializedName("register_owner_placeholder")
    public final String registerOwnerPlaceholder;

    @SerializedName("register_title")
    public final String registerTitle;

    public final ShootWayCheck copy(Boolean bool, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8) {
        return new ShootWayCheck(bool, str, str2, str3, num, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootWayCheck)) {
            return false;
        }
        ShootWayCheck shootWayCheck = (ShootWayCheck) obj;
        return Intrinsics.areEqual(this.enabled, shootWayCheck.enabled) && Intrinsics.areEqual(this.alertTitle, shootWayCheck.alertTitle) && Intrinsics.areEqual(this.alertMessage, shootWayCheck.alertMessage) && Intrinsics.areEqual(this.alertButtonNextText, shootWayCheck.alertButtonNextText) && Intrinsics.areEqual(this.alertButtonNextBlockInterval, shootWayCheck.alertButtonNextBlockInterval) && Intrinsics.areEqual(this.alertButtonRegisterText, shootWayCheck.alertButtonRegisterText) && Intrinsics.areEqual(this.registerTitle, shootWayCheck.registerTitle) && Intrinsics.areEqual(this.registerMessage, shootWayCheck.registerMessage) && Intrinsics.areEqual(this.registerNamePlaceholder, shootWayCheck.registerNamePlaceholder) && Intrinsics.areEqual(this.registerOwnerPlaceholder, shootWayCheck.registerOwnerPlaceholder);
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.alertTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.alertMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.alertButtonNextText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.alertButtonNextBlockInterval;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.alertButtonRegisterText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.registerTitle;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.registerMessage;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.registerNamePlaceholder;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.registerOwnerPlaceholder;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootWayCheck(enabled=");
        sb.append(this.enabled);
        sb.append(", alertTitle=");
        sb.append(this.alertTitle);
        sb.append(", alertMessage=");
        sb.append(this.alertMessage);
        sb.append(", alertButtonNextText=");
        sb.append(this.alertButtonNextText);
        sb.append(", alertButtonNextBlockInterval=");
        sb.append(this.alertButtonNextBlockInterval);
        sb.append(", alertButtonRegisterText=");
        sb.append(this.alertButtonRegisterText);
        sb.append(", registerTitle=");
        sb.append(this.registerTitle);
        sb.append(", registerMessage=");
        sb.append(this.registerMessage);
        sb.append(", registerNamePlaceholder=");
        sb.append(this.registerNamePlaceholder);
        sb.append(", registerOwnerPlaceholder=");
        sb.append(this.registerOwnerPlaceholder);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAlertButtonNextBlockInterval() {
        return this.alertButtonNextBlockInterval;
    }

    public final String getAlertButtonNextText() {
        return this.alertButtonNextText;
    }

    public final String getAlertButtonRegisterText() {
        return this.alertButtonRegisterText;
    }

    public final String getAlertMessage() {
        return this.alertMessage;
    }

    public final String getAlertTitle() {
        return this.alertTitle;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getRegisterMessage() {
        return this.registerMessage;
    }

    public final String getRegisterNamePlaceholder() {
        return this.registerNamePlaceholder;
    }

    public final String getRegisterOwnerPlaceholder() {
        return this.registerOwnerPlaceholder;
    }

    public final String getRegisterTitle() {
        return this.registerTitle;
    }

    public ShootWayCheck(Boolean bool, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8) {
        this.enabled = bool;
        this.alertTitle = str;
        this.alertMessage = str2;
        this.alertButtonNextText = str3;
        this.alertButtonNextBlockInterval = num;
        this.alertButtonRegisterText = str4;
        this.registerTitle = str5;
        this.registerMessage = str6;
        this.registerNamePlaceholder = str7;
        this.registerOwnerPlaceholder = str8;
    }
}
