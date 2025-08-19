package com.ss.android.ugc.aweme.experiment;

import O.O;
import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginAndContactGuideConfig {

    @SerializedName("alert_cancel")
    public final String alertCancel;

    @SerializedName("alert_confirm")
    public final String alertConfirm;

    @SerializedName("alert_desc")
    public final String alertDesc;

    @SerializedName("alert_title")
    public final String alertTitle;

    @SerializedName("contact_guide_desc")
    public final String contactGuideDesc;

    @SerializedName("contact_guide_title")
    public final String contactGuideTitle;

    @SerializedName("delay_days")
    public final int delayDays;

    @SerializedName("login_guide_title")
    public final String loginGuideTitle;

    @SerializedName("refuse_max_limit")
    public final int refuseMaxLimit;

    @SerializedName("refuse_max_show_frequency")
    public final int refuseMaxShowFrequency;

    @SerializedName("show_frequency")
    public final int showFrequency;

    @SerializedName("show_max_limit")
    public final int showMaxLimit;

    public final LoginAndContactGuideConfig copy(int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new LoginAndContactGuideConfig(i, i2, i3, i4, i5, str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginAndContactGuideConfig)) {
            return false;
        }
        LoginAndContactGuideConfig loginAndContactGuideConfig = (LoginAndContactGuideConfig) obj;
        return this.delayDays == loginAndContactGuideConfig.delayDays && this.showFrequency == loginAndContactGuideConfig.showFrequency && this.showMaxLimit == loginAndContactGuideConfig.showMaxLimit && this.refuseMaxLimit == loginAndContactGuideConfig.refuseMaxLimit && this.refuseMaxShowFrequency == loginAndContactGuideConfig.refuseMaxShowFrequency && Intrinsics.areEqual(this.alertTitle, loginAndContactGuideConfig.alertTitle) && Intrinsics.areEqual(this.alertDesc, loginAndContactGuideConfig.alertDesc) && Intrinsics.areEqual(this.alertConfirm, loginAndContactGuideConfig.alertConfirm) && Intrinsics.areEqual(this.alertCancel, loginAndContactGuideConfig.alertCancel) && Intrinsics.areEqual(this.loginGuideTitle, loginAndContactGuideConfig.loginGuideTitle) && Intrinsics.areEqual(this.contactGuideTitle, loginAndContactGuideConfig.contactGuideTitle) && Intrinsics.areEqual(this.contactGuideDesc, loginAndContactGuideConfig.contactGuideDesc);
    }

    public Class getGsonSetClass() {
        return LoginAndContactGuideConfig.class;
    }

    public int hashCode() {
        int i = ((((((((this.delayDays * 31) + this.showFrequency) * 31) + this.showMaxLimit) * 31) + this.refuseMaxLimit) * 31) + this.refuseMaxShowFrequency) * 31;
        String str = this.alertTitle;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.alertDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.alertConfirm;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.alertCancel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loginGuideTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contactGuideTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.contactGuideDesc;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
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
            case -2129414562:
                if (str.equals("show_max_limit")) {
                    this.showMaxLimit = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -2077187395:
                if (str.equals("alert_cancel")) {
                    this.alertCancel = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -1958313318:
                if (str.equals("show_frequency")) {
                    this.showFrequency = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1789362976:
                if (str.equals("refuse_max_show_frequency")) {
                    this.refuseMaxShowFrequency = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1647351405:
                if (str.equals("delay_days")) {
                    this.delayDays = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1297118539:
                if (str.equals("refuse_max_limit")) {
                    this.refuseMaxLimit = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -605251147:
                if (str.equals("alert_title")) {
                    this.alertTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 432601821:
                if (str.equals("alert_confirm")) {
                    this.alertConfirm = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 891180915:
                if (str.equals("contact_guide_desc")) {
                    this.contactGuideDesc = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 1871701430:
                if (str.equals("contact_guide_title")) {
                    this.contactGuideTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 1904413567:
                if (str.equals("login_guide_title")) {
                    this.loginGuideTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 1919657876:
                if (str.equals("alert_desc")) {
                    this.alertDesc = C02TQ.LJI(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return O.C("LoginAndContactGuideConfig(delayDays=", Integer.valueOf(this.delayDays), ", showFrequency=", Integer.valueOf(this.showFrequency), ", showMaxLimit=", Integer.valueOf(this.showMaxLimit), ", refuseMaxLimit=", Integer.valueOf(this.refuseMaxLimit), ", refuseMaxShowFrequency=", Integer.valueOf(this.refuseMaxShowFrequency), ", alertTitle=", this.alertTitle, ", alertDesc=", this.alertDesc, ", alertConfirm=", this.alertConfirm, ", alertCancel=", this.alertCancel, ", loginGuideTitle=", this.loginGuideTitle, ", contactGuideTitle=", this.contactGuideTitle, ", contactGuideDesc=", this.contactGuideDesc, ')');
    }

    public final String getAlertCancel() {
        return this.alertCancel;
    }

    public final String getAlertConfirm() {
        return this.alertConfirm;
    }

    public final String getAlertDesc() {
        return this.alertDesc;
    }

    public final String getAlertTitle() {
        return this.alertTitle;
    }

    public final String getContactGuideDesc() {
        return this.contactGuideDesc;
    }

    public final String getContactGuideTitle() {
        return this.contactGuideTitle;
    }

    public final int getDelayDays() {
        return this.delayDays;
    }

    public final String getLoginGuideTitle() {
        return this.loginGuideTitle;
    }

    public final int getRefuseMaxLimit() {
        return this.refuseMaxLimit;
    }

    public final int getRefuseMaxShowFrequency() {
        return this.refuseMaxShowFrequency;
    }

    public final int getShowFrequency() {
        return this.showFrequency;
    }

    public final int getShowMaxLimit() {
        return this.showMaxLimit;
    }

    public LoginAndContactGuideConfig() {
        this(3, 3, 4, 2, 14, "发现抖音朋友", "登录后才能找到朋友，查看朋友发布的作品，收到朋友分享的视频。", "继续", "拒绝", "登录，发现更多抖音中的朋友", "发现通讯录朋友", "看看哪些通讯录朋友也在用抖音");
    }

    public LoginAndContactGuideConfig(int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.delayDays = i;
        this.showFrequency = i2;
        this.showMaxLimit = i3;
        this.refuseMaxLimit = i4;
        this.refuseMaxShowFrequency = i5;
        this.alertTitle = str;
        this.alertDesc = str2;
        this.alertConfirm = str3;
        this.alertCancel = str4;
        this.loginGuideTitle = str5;
        this.contactGuideTitle = str6;
        this.contactGuideDesc = str7;
    }
}
