package com.ss.android.ugc.aweme.creation;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OldSchemaCheck {

    @SerializedName("block_interval")
    public final Integer alertButtonNextBlockInterval;

    @SerializedName("alert_button_next_text")
    public final String alertButtonNextText;

    @SerializedName("allow_params")
    public final AllowParams allowParams;
    public final String document;
    public final Boolean enabled;

    @SerializedName("prompt_detail")
    public final String promptDetail;

    @SerializedName("prompt_detail_owner")
    public final String promptDetailOwner;

    @SerializedName("prompt_live_detail")
    public final String promptLiveDetail;

    @SerializedName("prompt_live_owner_ios")
    public final String promptLiveOwnerIos;

    @SerializedName("prompt_title")
    public final String promptTitle;
    public final List<String> schemas;

    public final OldSchemaCheck copy(Boolean bool, List<String> list, AllowParams allowParams, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7) {
        return new OldSchemaCheck(bool, list, allowParams, str, str2, str3, str4, str5, str6, num, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OldSchemaCheck)) {
            return false;
        }
        OldSchemaCheck oldSchemaCheck = (OldSchemaCheck) obj;
        return Intrinsics.areEqual(this.enabled, oldSchemaCheck.enabled) && Intrinsics.areEqual(this.schemas, oldSchemaCheck.schemas) && Intrinsics.areEqual(this.allowParams, oldSchemaCheck.allowParams) && Intrinsics.areEqual(this.promptTitle, oldSchemaCheck.promptTitle) && Intrinsics.areEqual(this.promptDetail, oldSchemaCheck.promptDetail) && Intrinsics.areEqual(this.promptDetailOwner, oldSchemaCheck.promptDetailOwner) && Intrinsics.areEqual(this.promptLiveDetail, oldSchemaCheck.promptLiveDetail) && Intrinsics.areEqual(this.promptLiveOwnerIos, oldSchemaCheck.promptLiveOwnerIos) && Intrinsics.areEqual(this.document, oldSchemaCheck.document) && Intrinsics.areEqual(this.alertButtonNextBlockInterval, oldSchemaCheck.alertButtonNextBlockInterval) && Intrinsics.areEqual(this.alertButtonNextText, oldSchemaCheck.alertButtonNextText);
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.schemas;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        AllowParams allowParams = this.allowParams;
        int iHashCode3 = (iHashCode2 + (allowParams == null ? 0 : allowParams.hashCode())) * 31;
        String str = this.promptTitle;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.promptDetail;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promptDetailOwner;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promptLiveDetail;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.promptLiveOwnerIos;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.document;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.alertButtonNextBlockInterval;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.alertButtonNextText;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "OldSchemaCheck(enabled=" + this.enabled + ", schemas=" + this.schemas + ", allowParams=" + this.allowParams + ", promptTitle=" + this.promptTitle + ", promptDetail=" + this.promptDetail + ", promptDetailOwner=" + this.promptDetailOwner + ", promptLiveDetail=" + this.promptLiveDetail + ", promptLiveOwnerIos=" + this.promptLiveOwnerIos + ", document=" + this.document + ", alertButtonNextBlockInterval=" + this.alertButtonNextBlockInterval + ", alertButtonNextText=" + this.alertButtonNextText + ')';
    }

    public final Integer getAlertButtonNextBlockInterval() {
        return this.alertButtonNextBlockInterval;
    }

    public final String getAlertButtonNextText() {
        return this.alertButtonNextText;
    }

    public final AllowParams getAllowParams() {
        return this.allowParams;
    }

    public final String getDocument() {
        return this.document;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getPromptDetail() {
        return this.promptDetail;
    }

    public final String getPromptDetailOwner() {
        return this.promptDetailOwner;
    }

    public final String getPromptLiveDetail() {
        return this.promptLiveDetail;
    }

    public final String getPromptLiveOwnerIos() {
        return this.promptLiveOwnerIos;
    }

    public final String getPromptTitle() {
        return this.promptTitle;
    }

    public final List<String> getSchemas() {
        return this.schemas;
    }

    public OldSchemaCheck(Boolean bool, List<String> list, AllowParams allowParams, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7) {
        this.enabled = bool;
        this.schemas = list;
        this.allowParams = allowParams;
        this.promptTitle = str;
        this.promptDetail = str2;
        this.promptDetailOwner = str3;
        this.promptLiveDetail = str4;
        this.promptLiveOwnerIos = str5;
        this.document = str6;
        this.alertButtonNextBlockInterval = num;
        this.alertButtonNextText = str7;
    }
}
