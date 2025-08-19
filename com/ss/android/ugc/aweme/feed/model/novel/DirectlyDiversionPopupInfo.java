package com.ss.android.ugc.aweme.feed.model.novel;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DirectlyDiversionPopupInfo implements Serializable {

    @SerializedName("book_background_url")
    public final String bookBackgroundUrl;

    @SerializedName("button_icon")
    public final String btnIconUrl;

    @SerializedName("button_text")
    public final String btnStr;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("header_url")
    public final String headerUrl;

    @SerializedName("landing_page_strategy")
    public final String landingPageStrategy;

    @SerializedName("remember_action")
    public final String rememberAction;

    @SerializedName("remember_content")
    public final String rememberStr;

    @SerializedName("score_mask_url")
    public final String scoreMaskUrl;

    @SerializedName("score_text")
    public final String scoreText;

    @SerializedName("stay_dy_btn_text")
    public final String stayBtnText;

    @SerializedName("style")
    public final String style;

    @SerializedName("thumb_url")
    public final String thumbUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final DirectlyDiversionPopupInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        return new DirectlyDiversionPopupInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectlyDiversionPopupInfo)) {
            return false;
        }
        DirectlyDiversionPopupInfo directlyDiversionPopupInfo = (DirectlyDiversionPopupInfo) obj;
        return Intrinsics.areEqual(this.headerUrl, directlyDiversionPopupInfo.headerUrl) && Intrinsics.areEqual(this.stayBtnText, directlyDiversionPopupInfo.stayBtnText) && Intrinsics.areEqual(this.title, directlyDiversionPopupInfo.title) && Intrinsics.areEqual(this.content, directlyDiversionPopupInfo.content) && Intrinsics.areEqual(this.rememberStr, directlyDiversionPopupInfo.rememberStr) && Intrinsics.areEqual(this.btnStr, directlyDiversionPopupInfo.btnStr) && Intrinsics.areEqual(this.btnIconUrl, directlyDiversionPopupInfo.btnIconUrl) && Intrinsics.areEqual(this.thumbUrl, directlyDiversionPopupInfo.thumbUrl) && Intrinsics.areEqual(this.scoreText, directlyDiversionPopupInfo.scoreText) && Intrinsics.areEqual(this.rememberAction, directlyDiversionPopupInfo.rememberAction) && Intrinsics.areEqual(this.landingPageStrategy, directlyDiversionPopupInfo.landingPageStrategy) && Intrinsics.areEqual(this.style, directlyDiversionPopupInfo.style) && Intrinsics.areEqual(this.bookBackgroundUrl, directlyDiversionPopupInfo.bookBackgroundUrl) && Intrinsics.areEqual(this.scoreMaskUrl, directlyDiversionPopupInfo.scoreMaskUrl);
    }

    public int hashCode() {
        String str = this.headerUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stayBtnText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rememberStr;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.btnStr;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.btnIconUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.thumbUrl;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.scoreText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.rememberAction;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.landingPageStrategy;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.style;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.bookBackgroundUrl;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.scoreMaskUrl;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        return O.C("DirectlyDiversionPopupInfo(headerUrl=", this.headerUrl, ", stayBtnText=", this.stayBtnText, ", title=", this.title, ", content=", this.content, ", rememberStr=", this.rememberStr, ", btnStr=", this.btnStr, ", btnIconUrl=", this.btnIconUrl, ", thumbUrl=", this.thumbUrl, ", scoreText=", this.scoreText, ", rememberAction=", this.rememberAction, ", landingPageStrategy=", this.landingPageStrategy, ", style=", this.style, ", bookBackgroundUrl=", this.bookBackgroundUrl, ", scoreMaskUrl=", this.scoreMaskUrl, ')');
    }

    public final String getBookBackgroundUrl() {
        return this.bookBackgroundUrl;
    }

    public final String getBtnIconUrl() {
        return this.btnIconUrl;
    }

    public final String getBtnStr() {
        return this.btnStr;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHeaderUrl() {
        return this.headerUrl;
    }

    public final String getLandingPageStrategy() {
        return this.landingPageStrategy;
    }

    public final String getRememberAction() {
        return this.rememberAction;
    }

    public final String getRememberStr() {
        return this.rememberStr;
    }

    public final String getScoreMaskUrl() {
        return this.scoreMaskUrl;
    }

    public final String getScoreText() {
        return this.scoreText;
    }

    public final String getStayBtnText() {
        return this.stayBtnText;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public DirectlyDiversionPopupInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public DirectlyDiversionPopupInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.headerUrl = str;
        this.stayBtnText = str2;
        this.title = str3;
        this.content = str4;
        this.rememberStr = str5;
        this.btnStr = str6;
        this.btnIconUrl = str7;
        this.thumbUrl = str8;
        this.scoreText = str9;
        this.rememberAction = str10;
        this.landingPageStrategy = str11;
        this.style = str12;
        this.bookBackgroundUrl = str13;
        this.scoreMaskUrl = str14;
    }
}
