package com.bytedance.android.ug.legacy.material.userservey;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SurveyResearchContent extends BannerInfo {
    public final String avatarUrl;
    public final String businessType;
    public final String buttonText;
    public final CharSequence description;
    public final String extraStr;
    public final Integer imageId;
    public final boolean isAssemble;
    public final Function0<Unit> onWindowShow;
    public final String pushType;
    public final String schema;
    public final String title;

    public final SurveyResearchContent copy(String str, CharSequence charSequence, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, Integer num, Function0<Unit> function0) {
        return new SurveyResearchContent(str, charSequence, str2, str3, str4, z, str5, str6, str7, num, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurveyResearchContent)) {
            return false;
        }
        SurveyResearchContent surveyResearchContent = (SurveyResearchContent) obj;
        return Intrinsics.areEqual(this.title, surveyResearchContent.title) && Intrinsics.areEqual(this.description, surveyResearchContent.description) && Intrinsics.areEqual(this.avatarUrl, surveyResearchContent.avatarUrl) && Intrinsics.areEqual(this.schema, surveyResearchContent.schema) && Intrinsics.areEqual(this.businessType, surveyResearchContent.businessType) && this.isAssemble == surveyResearchContent.isAssemble && Intrinsics.areEqual(this.extraStr, surveyResearchContent.extraStr) && Intrinsics.areEqual(this.pushType, surveyResearchContent.pushType) && Intrinsics.areEqual(this.buttonText, surveyResearchContent.buttonText) && Intrinsics.areEqual(this.imageId, surveyResearchContent.imageId) && Intrinsics.areEqual(this.onWindowShow, surveyResearchContent.onWindowShow);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.description;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str2 = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.businessType;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isAssemble ? 1231 : 1237)) * 31;
        String str5 = this.extraStr;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pushType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.buttonText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.imageId;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Function0<Unit> function0 = this.onWindowShow;
        return iHashCode9 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "SurveyResearchContent(title=" + this.title + ", description=" + ((Object) this.description) + ", avatarUrl=" + this.avatarUrl + ", schema=" + this.schema + ", businessType=" + this.businessType + ", isAssemble=" + this.isAssemble + ", extraStr=" + this.extraStr + ", pushType=" + this.pushType + ", buttonText=" + this.buttonText + ", imageId=" + this.imageId + ", onWindowShow=" + this.onWindowShow + ')';
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final Integer getImageId() {
        return this.imageId;
    }

    public final Function0<Unit> getOnWindowShow() {
        return this.onWindowShow;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isAssemble() {
        return this.isAssemble;
    }

    public SurveyResearchContent() {
        this(null, null, null, null, null, false, null, null, null, null, null);
    }

    public SurveyResearchContent(String str, CharSequence charSequence, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, Integer num, Function0<Unit> function0) {
        this.title = str;
        this.description = charSequence;
        this.avatarUrl = str2;
        this.schema = str3;
        this.businessType = str4;
        this.isAssemble = z;
        this.extraStr = str5;
        this.pushType = str6;
        this.buttonText = str7;
        this.imageId = num;
        this.onWindowShow = function0;
    }
}
