package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class QAInfo implements Serializable {

    @SerializedName("show_load_more_top_right")
    public final int folded;

    @SerializedName("footer_prompt_text")
    public final String footerPromptText;

    @SerializedName("full_prompt_text")
    public final String fullPromptText;

    @SerializedName("header_module_title")
    public final String headerModuleTitle;

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("mob_params")
    public final String mobParams;

    @SerializedName("next_rate_content")
    public final String nextRateContent;

    @SerializedName("qa_discussion_count_text")
    public final String qaCount;

    @SerializedName("rate_content")
    public final String rateContent;

    @SerializedName("rate_img")
    public final UrlModel rateImg;

    @SerializedName("qa_page_redirect_url")
    public final String redirectUrl;

    @SerializedName("schema_content")
    public final String schemaContent;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("short_prompt_text")
    public final String shortPromptText;

    @SerializedName("show_empty_rate_card")
    public final int showEmptyRateCard;

    @SerializedName("ugc_empty")
    public final boolean ugcEmtpy;

    public final QAInfo copy(String str, String str2, String str3, String str4, UrlModel urlModel, String str5, boolean z, int i, String str6, String str7, String str8, UrlModel urlModel2, String str9, String str10, int i2, String str11) {
        return new QAInfo(str, str2, str3, str4, urlModel, str5, z, i, str6, str7, str8, urlModel2, str9, str10, i2, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QAInfo)) {
            return false;
        }
        QAInfo qAInfo = (QAInfo) obj;
        return Intrinsics.areEqual(this.redirectUrl, qAInfo.redirectUrl) && Intrinsics.areEqual(this.qaCount, qAInfo.qaCount) && Intrinsics.areEqual(this.fullPromptText, qAInfo.fullPromptText) && Intrinsics.areEqual(this.shortPromptText, qAInfo.shortPromptText) && Intrinsics.areEqual(this.iconUrl, qAInfo.iconUrl) && Intrinsics.areEqual(this.footerPromptText, qAInfo.footerPromptText) && this.ugcEmtpy == qAInfo.ugcEmtpy && this.showEmptyRateCard == qAInfo.showEmptyRateCard && Intrinsics.areEqual(this.headerModuleTitle, qAInfo.headerModuleTitle) && Intrinsics.areEqual(this.schemaUrl, qAInfo.schemaUrl) && Intrinsics.areEqual(this.schemaContent, qAInfo.schemaContent) && Intrinsics.areEqual(this.rateImg, qAInfo.rateImg) && Intrinsics.areEqual(this.rateContent, qAInfo.rateContent) && Intrinsics.areEqual(this.nextRateContent, qAInfo.nextRateContent) && this.folded == qAInfo.folded && Intrinsics.areEqual(this.mobParams, qAInfo.mobParams);
    }

    public int hashCode() {
        String str = this.redirectUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.qaCount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fullPromptText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shortPromptText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlModel urlModel = this.iconUrl;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str5 = this.footerPromptText;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.ugcEmtpy ? 1231 : 1237)) * 31) + this.showEmptyRateCard) * 31;
        String str6 = this.headerModuleTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.schemaUrl;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.schemaContent;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        UrlModel urlModel2 = this.rateImg;
        int iHashCode10 = (iHashCode9 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str9 = this.rateContent;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nextRateContent;
        int iHashCode12 = (((iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.folded) * 31;
        String str11 = this.mobParams;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "QAInfo(redirectUrl=" + this.redirectUrl + ", qaCount=" + this.qaCount + ", fullPromptText=" + this.fullPromptText + ", shortPromptText=" + this.shortPromptText + ", iconUrl=" + this.iconUrl + ", footerPromptText=" + this.footerPromptText + ", ugcEmtpy=" + this.ugcEmtpy + ", showEmptyRateCard=" + this.showEmptyRateCard + ", headerModuleTitle=" + this.headerModuleTitle + ", schemaUrl=" + this.schemaUrl + ", schemaContent=" + this.schemaContent + ", rateImg=" + this.rateImg + ", rateContent=" + this.rateContent + ", nextRateContent=" + this.nextRateContent + ", folded=" + this.folded + ", mobParams=" + this.mobParams + ')';
    }

    public final int getFolded() {
        return this.folded;
    }

    public final String getFooterPromptText() {
        return this.footerPromptText;
    }

    public final String getFullPromptText() {
        return this.fullPromptText;
    }

    public final String getHeaderModuleTitle() {
        return this.headerModuleTitle;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getMobParams() {
        return this.mobParams;
    }

    public final String getNextRateContent() {
        return this.nextRateContent;
    }

    public final String getQaCount() {
        return this.qaCount;
    }

    public final String getRateContent() {
        return this.rateContent;
    }

    public final UrlModel getRateImg() {
        return this.rateImg;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final String getSchemaContent() {
        return this.schemaContent;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getShortPromptText() {
        return this.shortPromptText;
    }

    public final int getShowEmptyRateCard() {
        return this.showEmptyRateCard;
    }

    public final boolean getUgcEmtpy() {
        return this.ugcEmtpy;
    }

    public QAInfo() {
        this("", "", "", "", null, "", false, 0, null, null, null, null, null, null, 0, null);
    }

    public QAInfo(String str, String str2, String str3, String str4, UrlModel urlModel, String str5, boolean z, int i, String str6, String str7, String str8, UrlModel urlModel2, String str9, String str10, int i2, String str11) {
        this.redirectUrl = str;
        this.qaCount = str2;
        this.fullPromptText = str3;
        this.shortPromptText = str4;
        this.iconUrl = urlModel;
        this.footerPromptText = str5;
        this.ugcEmtpy = z;
        this.showEmptyRateCard = i;
        this.headerModuleTitle = str6;
        this.schemaUrl = str7;
        this.schemaContent = str8;
        this.rateImg = urlModel2;
        this.rateContent = str9;
        this.nextRateContent = str10;
        this.folded = i2;
        this.mobParams = str11;
    }
}
