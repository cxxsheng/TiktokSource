package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class RedPacketPromotionInfo implements Serializable {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("button_url")
    public String buttonUrl;

    @SerializedName("group_no")
    public String groupNo;

    @SerializedName("page_url")
    public String pageUrl;

    @SerializedName("promotion_biz_code")
    public String promotionBizCode;

    @SerializedName("promotion_desc")
    public String promotionDesc;

    @SerializedName("promotion_icon")
    public String promotionIcon;

    @SerializedName("promotion_type")
    public String promotionType;

    public final RedPacketPromotionInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new RedPacketPromotionInfo(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketPromotionInfo)) {
            return false;
        }
        RedPacketPromotionInfo redPacketPromotionInfo = (RedPacketPromotionInfo) obj;
        return Intrinsics.areEqual(this.promotionDesc, redPacketPromotionInfo.promotionDesc) && Intrinsics.areEqual(this.promotionIcon, redPacketPromotionInfo.promotionIcon) && Intrinsics.areEqual(this.buttonText, redPacketPromotionInfo.buttonText) && Intrinsics.areEqual(this.buttonUrl, redPacketPromotionInfo.buttonUrl) && Intrinsics.areEqual(this.activityId, redPacketPromotionInfo.activityId) && Intrinsics.areEqual(this.promotionBizCode, redPacketPromotionInfo.promotionBizCode) && Intrinsics.areEqual(this.groupNo, redPacketPromotionInfo.groupNo) && Intrinsics.areEqual(this.promotionType, redPacketPromotionInfo.promotionType) && Intrinsics.areEqual(this.pageUrl, redPacketPromotionInfo.pageUrl);
    }

    public int hashCode() {
        String str = this.promotionDesc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.activityId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.promotionBizCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.groupNo;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.promotionType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pageUrl;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPromotionInfo(promotionDesc=");
        sb.append(this.promotionDesc);
        sb.append(", promotionIcon=");
        sb.append(this.promotionIcon);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", buttonUrl=");
        sb.append(this.buttonUrl);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", promotionBizCode=");
        sb.append(this.promotionBizCode);
        sb.append(", groupNo=");
        sb.append(this.groupNo);
        sb.append(", promotionType=");
        sb.append(this.promotionType);
        sb.append(", pageUrl=");
        sb.append(this.pageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    public final String getGroupNo() {
        return this.groupNo;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final String getPromotionBizCode() {
        return this.promotionBizCode;
    }

    public final String getPromotionDesc() {
        return this.promotionDesc;
    }

    public final String getPromotionIcon() {
        return this.promotionIcon;
    }

    public final String getPromotionType() {
        return this.promotionType;
    }

    public RedPacketPromotionInfo() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final boolean isNewPageValid() {
        if (this.pageUrl == null || !(!StringsKt__StringsKt.isBlank(r0)) || !Intrinsics.areEqual(this.promotionType, "new_page")) {
            return false;
        }
        return true;
    }

    public final boolean isValid() {
        String str;
        if (this.buttonUrl == null || !(!StringsKt__StringsKt.isBlank(r0)) || (str = this.promotionDesc) == null || !(!StringsKt__StringsKt.isBlank(str))) {
            return false;
        }
        return true;
    }

    public final int[] getHighLightPos() {
        String str = this.promotionDesc;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int i2 = 0;
            while (i < str.length()) {
                int i3 = i2 + 1;
                if ('#' == str.charAt(i)) {
                    arrayList.add(Integer.valueOf(i2));
                }
                i++;
                i2 = i3;
            }
            if (arrayList.size() >= 2) {
                Object obj = arrayList.get(arrayList.size() - 2);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                int iIntValue = ((Number) obj).intValue();
                Object obj2 = arrayList.get(arrayList.size() - 1);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                int iIntValue2 = ((Number) obj2).intValue();
                if (iIntValue >= 0 && iIntValue < str.length() && iIntValue2 >= 0 && iIntValue2 < str.length()) {
                    return new int[]{iIntValue, iIntValue2};
                }
            }
        }
        return null;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setButtonUrl(String str) {
        this.buttonUrl = str;
    }

    public final void setGroupNo(String str) {
        this.groupNo = str;
    }

    public final void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public final void setPromotionBizCode(String str) {
        this.promotionBizCode = str;
    }

    public final void setPromotionDesc(String str) {
        this.promotionDesc = str;
    }

    public final void setPromotionIcon(String str) {
        this.promotionIcon = str;
    }

    public final void setPromotionType(String str) {
        this.promotionType = str;
    }

    public RedPacketPromotionInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.promotionDesc = str;
        this.promotionIcon = str2;
        this.buttonText = str3;
        this.buttonUrl = str4;
        this.activityId = str5;
        this.promotionBizCode = str6;
        this.groupNo = str7;
        this.promotionType = str8;
        this.pageUrl = str9;
    }
}
