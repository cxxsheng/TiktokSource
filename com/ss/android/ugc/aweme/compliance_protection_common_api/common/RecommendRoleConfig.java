package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RecommendRoleConfig implements Serializable {

    @SerializedName("first_recommend_subtitle")
    public final String firstRecommendSubtitle;

    @SerializedName("first_recommend_title")
    public final String firstRecommendTitle;

    @SerializedName("long_press_panel_bubble_text")
    public final String lppBubbleText;

    @SerializedName("long_press_panel_entrance_text")
    public final String lppEntranceText;

    @SerializedName("popup_background_image")
    public final String popupBackgroundImage;

    public final RecommendRoleConfig copy(String str, String str2, String str3, String str4, String str5) {
        return new RecommendRoleConfig(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendRoleConfig)) {
            return false;
        }
        RecommendRoleConfig recommendRoleConfig = (RecommendRoleConfig) obj;
        return Intrinsics.areEqual(this.lppEntranceText, recommendRoleConfig.lppEntranceText) && Intrinsics.areEqual(this.lppBubbleText, recommendRoleConfig.lppBubbleText) && Intrinsics.areEqual(this.firstRecommendTitle, recommendRoleConfig.firstRecommendTitle) && Intrinsics.areEqual(this.firstRecommendSubtitle, recommendRoleConfig.firstRecommendSubtitle) && Intrinsics.areEqual(this.popupBackgroundImage, recommendRoleConfig.popupBackgroundImage);
    }

    public int hashCode() {
        String str = this.lppEntranceText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lppBubbleText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstRecommendTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstRecommendSubtitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.popupBackgroundImage;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendRoleConfig(lppEntranceText=");
        sb.append(this.lppEntranceText);
        sb.append(", lppBubbleText=");
        sb.append(this.lppBubbleText);
        sb.append(", firstRecommendTitle=");
        sb.append(this.firstRecommendTitle);
        sb.append(", firstRecommendSubtitle=");
        sb.append(this.firstRecommendSubtitle);
        sb.append(", popupBackgroundImage=");
        sb.append(this.popupBackgroundImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFirstRecommendSubtitle() {
        return this.firstRecommendSubtitle;
    }

    public final String getFirstRecommendTitle() {
        return this.firstRecommendTitle;
    }

    public final String getLppBubbleText() {
        return this.lppBubbleText;
    }

    public final String getLppEntranceText() {
        return this.lppEntranceText;
    }

    public final String getPopupBackgroundImage() {
        return this.popupBackgroundImage;
    }

    public RecommendRoleConfig() {
        this("", "", "", "", "");
    }

    public RecommendRoleConfig(String str, String str2, String str3, String str4, String str5) {
        this.lppEntranceText = str;
        this.lppBubbleText = str2;
        this.firstRecommendTitle = str3;
        this.firstRecommendSubtitle = str4;
        this.popupBackgroundImage = str5;
    }
}
