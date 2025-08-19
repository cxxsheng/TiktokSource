package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BenefitInfo implements Serializable {

    @SerializedName("benefit_point")
    public final List<BenefitPoint> benefitPoint;

    @SerializedName("edit_text")
    public final String editText;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("group_info")
    public final String groupInfo;

    @SerializedName("land_page")
    public final String landPage;

    @SerializedName("land_page_dec")
    public final String landPageDec;

    @SerializedName("subtitle")
    public final String subTitle;

    @SerializedName("subtitle_high")
    public final String subTitleHigh;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final BenefitInfo copy(String str, String str2, String str3, String str4, String str5, String str6, List<BenefitPoint> list, String str7, Map<String, String> map) {
        return new BenefitInfo(str, str2, str3, str4, str5, str6, list, str7, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BenefitInfo)) {
            return false;
        }
        BenefitInfo benefitInfo = (BenefitInfo) obj;
        return Intrinsics.areEqual(this.title, benefitInfo.title) && Intrinsics.areEqual(this.subTitle, benefitInfo.subTitle) && Intrinsics.areEqual(this.subTitleHigh, benefitInfo.subTitleHigh) && Intrinsics.areEqual(this.landPage, benefitInfo.landPage) && Intrinsics.areEqual(this.landPageDec, benefitInfo.landPageDec) && Intrinsics.areEqual(this.groupInfo, benefitInfo.groupInfo) && Intrinsics.areEqual(this.benefitPoint, benefitInfo.benefitPoint) && Intrinsics.areEqual(this.editText, benefitInfo.editText) && Intrinsics.areEqual(this.extra, benefitInfo.extra);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTitleHigh;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.landPage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.landPageDec;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupInfo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<BenefitPoint> list = this.benefitPoint;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.editText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.extra;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BenefitInfo(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", subTitleHigh=");
        sb.append(this.subTitleHigh);
        sb.append(", landPage=");
        sb.append(this.landPage);
        sb.append(", landPageDec=");
        sb.append(this.landPageDec);
        sb.append(", groupInfo=");
        sb.append(this.groupInfo);
        sb.append(", benefitPoint=");
        sb.append(this.benefitPoint);
        sb.append(", editText=");
        sb.append(this.editText);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BenefitPoint> getBenefitPoint() {
        return this.benefitPoint;
    }

    public final String getEditText() {
        return this.editText;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getGroupInfo() {
        return this.groupInfo;
    }

    public final String getLandPage() {
        return this.landPage;
    }

    public final String getLandPageDec() {
        return this.landPageDec;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getSubTitleHigh() {
        return this.subTitleHigh;
    }

    public final String getTitle() {
        return this.title;
    }

    public BenefitInfo() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public BenefitInfo(String str, String str2, String str3, String str4, String str5, String str6, List<BenefitPoint> list, String str7, Map<String, String> map) {
        this.title = str;
        this.subTitle = str2;
        this.subTitleHigh = str3;
        this.landPage = str4;
        this.landPageDec = str5;
        this.groupInfo = str6;
        this.benefitPoint = list;
        this.editText = str7;
        this.extra = map;
    }
}
