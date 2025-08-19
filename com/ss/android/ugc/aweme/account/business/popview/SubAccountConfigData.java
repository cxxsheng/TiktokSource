package com.ss.android.ugc.aweme.account.business.popview;

import O.O;
import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SubAccountConfigData {

    @SerializedName("after_bind_after_content")
    public final String afterBindAfterContent;

    @SerializedName("after_bind_before_content")
    public final String afterBindBeforeContent;

    @SerializedName("after_bind_title")
    public final String afterBindTitle;

    @SerializedName("bind_phone_content")
    public final String bindContent;

    @SerializedName("bind_frequency")
    public final int bindFrequency;

    @SerializedName("bind_max_limits")
    public final int bindMaxLimits;

    @SerializedName("bind_phone_page_sub_title")
    public final String bindPageSubTitle;

    @SerializedName("bind_phone_page_title")
    public final String bindPageTitle;

    @SerializedName("bind_phone_enable")
    public final boolean bindPhoneEnable;

    @SerializedName("bind_phone_title")
    public final String bindTitle;

    @SerializedName("unbind_safe_after_content")
    public final String unbindAfterContent;

    @SerializedName("unbind_safe_before_content")
    public final String unbindBeforeContent;

    @SerializedName("unbind_frequency")
    public final int unbindFrequency;

    @SerializedName("unbind_max_limits")
    public final int unbindMaxLimits;

    @SerializedName("unbind_safe_enable")
    public final boolean unbindSafePhoneEnable;

    @SerializedName("unbind_safe_title")
    public final String unbindTitle;

    public final SubAccountConfigData copy(boolean z, String str, String str2, int i, int i2, boolean z2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, String str8, String str9, String str10) {
        return new SubAccountConfigData(z, str, str2, i, i2, z2, str3, str4, str5, i3, i4, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubAccountConfigData)) {
            return false;
        }
        SubAccountConfigData subAccountConfigData = (SubAccountConfigData) obj;
        return this.bindPhoneEnable == subAccountConfigData.bindPhoneEnable && Intrinsics.areEqual(this.bindTitle, subAccountConfigData.bindTitle) && Intrinsics.areEqual(this.bindContent, subAccountConfigData.bindContent) && this.bindFrequency == subAccountConfigData.bindFrequency && this.bindMaxLimits == subAccountConfigData.bindMaxLimits && this.unbindSafePhoneEnable == subAccountConfigData.unbindSafePhoneEnable && Intrinsics.areEqual(this.unbindTitle, subAccountConfigData.unbindTitle) && Intrinsics.areEqual(this.unbindBeforeContent, subAccountConfigData.unbindBeforeContent) && Intrinsics.areEqual(this.unbindAfterContent, subAccountConfigData.unbindAfterContent) && this.unbindFrequency == subAccountConfigData.unbindFrequency && this.unbindMaxLimits == subAccountConfigData.unbindMaxLimits && Intrinsics.areEqual(this.bindPageTitle, subAccountConfigData.bindPageTitle) && Intrinsics.areEqual(this.bindPageSubTitle, subAccountConfigData.bindPageSubTitle) && Intrinsics.areEqual(this.afterBindTitle, subAccountConfigData.afterBindTitle) && Intrinsics.areEqual(this.afterBindBeforeContent, subAccountConfigData.afterBindBeforeContent) && Intrinsics.areEqual(this.afterBindAfterContent, subAccountConfigData.afterBindAfterContent);
    }

    public Class getGsonSetClass() {
        return SubAccountConfigData.class;
    }

    public int hashCode() {
        int i = (this.bindPhoneEnable ? 1231 : 1237) * 31;
        String str = this.bindTitle;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bindContent;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.bindFrequency) * 31) + this.bindMaxLimits) * 31) + (this.unbindSafePhoneEnable ? 1231 : 1237)) * 31;
        String str3 = this.unbindTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unbindBeforeContent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.unbindAfterContent;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.unbindFrequency) * 31) + this.unbindMaxLimits) * 31;
        String str6 = this.bindPageTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bindPageSubTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.afterBindTitle;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.afterBindBeforeContent;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.afterBindAfterContent;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void setGsonField(String str, Object obj) {
        switch (str.hashCode()) {
            case -1960747466:
                if (str.equals("bind_phone_enable")) {
                    this.bindPhoneEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1788123027:
                if (str.equals("unbind_safe_after_content")) {
                    this.unbindAfterContent = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -1651046900:
                if (str.equals("unbind_safe_enable")) {
                    this.unbindSafePhoneEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1351870951:
                if (str.equals("after_bind_title")) {
                    this.afterBindTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -1282086953:
                if (str.equals("after_bind_after_content")) {
                    this.afterBindAfterContent = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -783912126:
                if (str.equals("unbind_safe_before_content")) {
                    this.unbindBeforeContent = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -716418852:
                if (str.equals("unbind_max_limits")) {
                    this.unbindMaxLimits = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -590667876:
                if (str.equals("bind_phone_page_sub_title")) {
                    this.bindPageSubTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 184321173:
                if (str.equals("bind_max_limits")) {
                    this.bindMaxLimits = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 425085619:
                if (str.equals("unbind_frequency")) {
                    this.unbindFrequency = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 504661829:
                if (str.equals("bind_phone_title")) {
                    this.bindTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 850995163:
                if (str.equals("bind_phone_page_title")) {
                    this.bindPageTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 1701067738:
                if (str.equals("bind_frequency")) {
                    this.bindFrequency = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1761578159:
                if (str.equals("unbind_safe_title")) {
                    this.unbindTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 1907495462:
                if (str.equals("bind_phone_content")) {
                    this.bindContent = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 2018304280:
                if (str.equals("after_bind_before_content")) {
                    this.afterBindBeforeContent = C02TQ.LJI(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return O.C("SubAccountConfigData(bindPhoneEnable=", Boolean.valueOf(this.bindPhoneEnable), ", bindTitle=", this.bindTitle, ", bindContent=", this.bindContent, ", bindFrequency=", Integer.valueOf(this.bindFrequency), ", bindMaxLimits=", Integer.valueOf(this.bindMaxLimits), ", unbindSafePhoneEnable=", Boolean.valueOf(this.unbindSafePhoneEnable), ", unbindTitle=", this.unbindTitle, ", unbindBeforeContent=", this.unbindBeforeContent, ", unbindAfterContent=", this.unbindAfterContent, ", unbindFrequency=", Integer.valueOf(this.unbindFrequency), ", unbindMaxLimits=", Integer.valueOf(this.unbindMaxLimits), ", bindPageTitle=", this.bindPageTitle, ", bindPageSubTitle=", this.bindPageSubTitle, ", afterBindTitle=", this.afterBindTitle, ", afterBindBeforeContent=", this.afterBindBeforeContent, ", afterBindAfterContent=", this.afterBindAfterContent, ')');
    }

    public final String getAfterBindAfterContent() {
        return this.afterBindAfterContent;
    }

    public final String getAfterBindBeforeContent() {
        return this.afterBindBeforeContent;
    }

    public final String getAfterBindTitle() {
        return this.afterBindTitle;
    }

    public final String getBindContent() {
        return this.bindContent;
    }

    public final int getBindFrequency() {
        return this.bindFrequency;
    }

    public final int getBindMaxLimits() {
        return this.bindMaxLimits;
    }

    public final String getBindPageSubTitle() {
        return this.bindPageSubTitle;
    }

    public final String getBindPageTitle() {
        return this.bindPageTitle;
    }

    public final boolean getBindPhoneEnable() {
        return this.bindPhoneEnable;
    }

    public final String getBindTitle() {
        return this.bindTitle;
    }

    public final String getUnbindAfterContent() {
        return this.unbindAfterContent;
    }

    public final String getUnbindBeforeContent() {
        return this.unbindBeforeContent;
    }

    public final int getUnbindFrequency() {
        return this.unbindFrequency;
    }

    public final int getUnbindMaxLimits() {
        return this.unbindMaxLimits;
    }

    public final boolean getUnbindSafePhoneEnable() {
        return this.unbindSafePhoneEnable;
    }

    public final String getUnbindTitle() {
        return this.unbindTitle;
    }

    public SubAccountConfigData() {
        this(false, "手机号绑定", "根据相关法律法规要求，辅助手机号关联功能即将下线，为保障你后续正常登录使用，请尽快绑定新的常用手机号。", 0, 0, false, "辅助手机号解绑", "根据相关法律法规要求，辅助手机号相关功能即将下线。平台建议你解绑当前帐号所绑定的辅助手机号", "。", 0, 0, "绑定常用手机号", "当前帐号仅绑定辅助手机号，基于法律法规要求，请尽快绑定常用手机号。", "辅助手机号解绑", "辅助手机号相关功能即将下线。平台建议你解绑当前帐号所绑定的辅助手机号", "。");
    }

    public SubAccountConfigData(boolean z, String str, String str2, int i, int i2, boolean z2, String str3, String str4, String str5, int i3, int i4, String str6, String str7, String str8, String str9, String str10) {
        this.bindPhoneEnable = z;
        this.bindTitle = str;
        this.bindContent = str2;
        this.bindFrequency = i;
        this.bindMaxLimits = i2;
        this.unbindSafePhoneEnable = z2;
        this.unbindTitle = str3;
        this.unbindBeforeContent = str4;
        this.unbindAfterContent = str5;
        this.unbindFrequency = i3;
        this.unbindMaxLimits = i4;
        this.bindPageTitle = str6;
        this.bindPageSubTitle = str7;
        this.afterBindTitle = str8;
        this.afterBindBeforeContent = str9;
        this.afterBindAfterContent = str10;
    }
}
