package com.ss.android.ugc.aweme.innerpush.banner.widget.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class GeneralPushExtraContent {

    @SerializedName("ext_image_type")
    public Integer avatarIconType;

    @SerializedName("single_avatar_res_type")
    public Integer avatarResType;

    @SerializedName("double_avatar_right")
    public String avatarRightUrl;

    @SerializedName("single_avatar_style")
    public Integer avatarStyle;

    @SerializedName("ext_button_emphasize")
    public Integer extButtonEmphasize;

    @SerializedName("ext_button_text")
    public String extButtonText;

    @SerializedName("ext_content")
    public String extContent;

    @SerializedName("inner_cover_image_url")
    public String extCoverImg;

    @SerializedName("ext_image_url")
    public String extImageUrl;

    @SerializedName("ext_first_order")
    public Integer[] extLine1Order;

    @SerializedName("ext_second_order")
    public Integer[] extLine2Order;

    @SerializedName("ext_tag")
    public String extTag;

    @SerializedName("ext_tag_bg_color")
    public String extTagBgColor;

    @SerializedName("ext_tag_bg_color_alpha")
    public String extTagBgColorAlpha;

    @SerializedName("ext_tag_text_color")
    public String extTagTextColor;

    @SerializedName("ext_tag_text_color_alpha")
    public String extTagTextColorAlpha;

    @SerializedName("ext_title")
    public String extTitle;

    @SerializedName("ext_first_icon_num")
    public String firstIconNum;

    @SerializedName("ext_first_icon_img")
    public String firstIconUrl;

    @SerializedName("ext_mob_map")
    public String mobMapStr;

    @SerializedName("open_by_deeplink")
    public Integer openByDeepLink;

    @SerializedName("ext_second_icon_num")
    public String secondIconNum;

    @SerializedName("ext_second_icon_img")
    public String secondIconUrl;

    @SerializedName("first_schema_deeplinked")
    public Integer tailAction1ForceDeepLink;

    @SerializedName("ext_first_schema")
    public String tailAction1Schema;

    @SerializedName("second_schema_deeplinked")
    public Integer tailAction2ForceDeepLink;

    @SerializedName("ext_second_schema")
    public String tailAction2Schema;

    @SerializedName("ext_tail_circle_bg_color")
    public String tailCircleBgColor;

    @SerializedName("ext_tail_circle_bg_color_alpha")
    public String tailCircleBgColorAlpha;

    @SerializedName("ext_tail_circle_img")
    public String tailCircleImg;

    @SerializedName("ext_tail_first_icon")
    public String tailLeftImgUrl;

    @SerializedName("ext_tail_second_icon")
    public String tailRightImgUrl;

    @SerializedName("ext_tail_text_img")
    public String tailTextImg;

    @SerializedName("ext_tail_text_img_position")
    public int tailTextImgPosi;

    @SerializedName("ext_tail_type")
    public Integer tailType;

    public final GeneralPushExtraContent copy(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, Integer num2, Integer num3, Integer num4, String str10, Integer num5, String str11, String str12, String str13, String str14, Integer[] numArr, Integer[] numArr2, Integer num6, String str15, String str16, String str17, String str18, String str19, int i, String str20, String str21, String str22, Integer num7, String str23, Integer num8, String str24) {
        return new GeneralPushExtraContent(str, str2, str3, str4, num, str5, str6, str7, str8, str9, num2, num3, num4, str10, num5, str11, str12, str13, str14, numArr, numArr2, num6, str15, str16, str17, str18, str19, i, str20, str21, str22, num7, str23, num8, str24);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralPushExtraContent)) {
            return false;
        }
        GeneralPushExtraContent generalPushExtraContent = (GeneralPushExtraContent) obj;
        return Intrinsics.areEqual(this.extImageUrl, generalPushExtraContent.extImageUrl) && Intrinsics.areEqual(this.extTitle, generalPushExtraContent.extTitle) && Intrinsics.areEqual(this.extContent, generalPushExtraContent.extContent) && Intrinsics.areEqual(this.extButtonText, generalPushExtraContent.extButtonText) && Intrinsics.areEqual(this.extButtonEmphasize, generalPushExtraContent.extButtonEmphasize) && Intrinsics.areEqual(this.extTag, generalPushExtraContent.extTag) && Intrinsics.areEqual(this.extTagTextColor, generalPushExtraContent.extTagTextColor) && Intrinsics.areEqual(this.extTagTextColorAlpha, generalPushExtraContent.extTagTextColorAlpha) && Intrinsics.areEqual(this.extTagBgColor, generalPushExtraContent.extTagBgColor) && Intrinsics.areEqual(this.extTagBgColorAlpha, generalPushExtraContent.extTagBgColorAlpha) && Intrinsics.areEqual(this.openByDeepLink, generalPushExtraContent.openByDeepLink) && Intrinsics.areEqual(this.avatarStyle, generalPushExtraContent.avatarStyle) && Intrinsics.areEqual(this.avatarResType, generalPushExtraContent.avatarResType) && Intrinsics.areEqual(this.avatarRightUrl, generalPushExtraContent.avatarRightUrl) && Intrinsics.areEqual(this.avatarIconType, generalPushExtraContent.avatarIconType) && Intrinsics.areEqual(this.firstIconUrl, generalPushExtraContent.firstIconUrl) && Intrinsics.areEqual(this.firstIconNum, generalPushExtraContent.firstIconNum) && Intrinsics.areEqual(this.secondIconUrl, generalPushExtraContent.secondIconUrl) && Intrinsics.areEqual(this.secondIconNum, generalPushExtraContent.secondIconNum) && Intrinsics.areEqual(this.extLine1Order, generalPushExtraContent.extLine1Order) && Intrinsics.areEqual(this.extLine2Order, generalPushExtraContent.extLine2Order) && Intrinsics.areEqual(this.tailType, generalPushExtraContent.tailType) && Intrinsics.areEqual(this.extCoverImg, generalPushExtraContent.extCoverImg) && Intrinsics.areEqual(this.tailCircleImg, generalPushExtraContent.tailCircleImg) && Intrinsics.areEqual(this.tailCircleBgColor, generalPushExtraContent.tailCircleBgColor) && Intrinsics.areEqual(this.tailCircleBgColorAlpha, generalPushExtraContent.tailCircleBgColorAlpha) && Intrinsics.areEqual(this.tailTextImg, generalPushExtraContent.tailTextImg) && this.tailTextImgPosi == generalPushExtraContent.tailTextImgPosi && Intrinsics.areEqual(this.tailLeftImgUrl, generalPushExtraContent.tailLeftImgUrl) && Intrinsics.areEqual(this.tailRightImgUrl, generalPushExtraContent.tailRightImgUrl) && Intrinsics.areEqual(this.tailAction1Schema, generalPushExtraContent.tailAction1Schema) && Intrinsics.areEqual(this.tailAction1ForceDeepLink, generalPushExtraContent.tailAction1ForceDeepLink) && Intrinsics.areEqual(this.tailAction2Schema, generalPushExtraContent.tailAction2Schema) && Intrinsics.areEqual(this.tailAction2ForceDeepLink, generalPushExtraContent.tailAction2ForceDeepLink) && Intrinsics.areEqual(this.mobMapStr, generalPushExtraContent.mobMapStr);
    }

    public int hashCode() {
        String str = this.extImageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.extTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extContent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extButtonText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.extButtonEmphasize;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.extTag;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.extTagTextColor;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.extTagTextColorAlpha;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.extTagBgColor;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.extTagBgColorAlpha;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num2 = this.openByDeepLink;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.avatarStyle;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.avatarResType;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str10 = this.avatarRightUrl;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num5 = this.avatarIconType;
        int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str11 = this.firstIconUrl;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.firstIconNum;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.secondIconUrl;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.secondIconNum;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer[] numArr = this.extLine1Order;
        int iHashCode20 = (iHashCode19 + (numArr == null ? 0 : Arrays.hashCode(numArr))) * 31;
        Integer[] numArr2 = this.extLine2Order;
        int iHashCode21 = (iHashCode20 + (numArr2 == null ? 0 : Arrays.hashCode(numArr2))) * 31;
        Integer num6 = this.tailType;
        int iHashCode22 = (iHashCode21 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str15 = this.extCoverImg;
        int iHashCode23 = (iHashCode22 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.tailCircleImg;
        int iHashCode24 = (iHashCode23 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.tailCircleBgColor;
        int iHashCode25 = (iHashCode24 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.tailCircleBgColorAlpha;
        int iHashCode26 = (iHashCode25 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.tailTextImg;
        int iHashCode27 = (((iHashCode26 + (str19 == null ? 0 : str19.hashCode())) * 31) + this.tailTextImgPosi) * 31;
        String str20 = this.tailLeftImgUrl;
        int iHashCode28 = (iHashCode27 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.tailRightImgUrl;
        int iHashCode29 = (iHashCode28 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.tailAction1Schema;
        int iHashCode30 = (iHashCode29 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Integer num7 = this.tailAction1ForceDeepLink;
        int iHashCode31 = (iHashCode30 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str23 = this.tailAction2Schema;
        int iHashCode32 = (iHashCode31 + (str23 == null ? 0 : str23.hashCode())) * 31;
        Integer num8 = this.tailAction2ForceDeepLink;
        int iHashCode33 = (iHashCode32 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str24 = this.mobMapStr;
        return iHashCode33 + (str24 != null ? str24.hashCode() : 0);
    }

    public String toString() {
        return "GeneralPushExtraContent(extImageUrl=" + this.extImageUrl + ", extTitle=" + this.extTitle + ", extContent=" + this.extContent + ", extButtonText=" + this.extButtonText + ", extButtonEmphasize=" + this.extButtonEmphasize + ", extTag=" + this.extTag + ", extTagTextColor=" + this.extTagTextColor + ", extTagTextColorAlpha=" + this.extTagTextColorAlpha + ", extTagBgColor=" + this.extTagBgColor + ", extTagBgColorAlpha=" + this.extTagBgColorAlpha + ", openByDeepLink=" + this.openByDeepLink + ", avatarStyle=" + this.avatarStyle + ", avatarResType=" + this.avatarResType + ", avatarRightUrl=" + this.avatarRightUrl + ", avatarIconType=" + this.avatarIconType + ", firstIconUrl=" + this.firstIconUrl + ", firstIconNum=" + this.firstIconNum + ", secondIconUrl=" + this.secondIconUrl + ", secondIconNum=" + this.secondIconNum + ", extLine1Order=" + Arrays.toString(this.extLine1Order) + ", extLine2Order=" + Arrays.toString(this.extLine2Order) + ", tailType=" + this.tailType + ", extCoverImg=" + this.extCoverImg + ", tailCircleImg=" + this.tailCircleImg + ", tailCircleBgColor=" + this.tailCircleBgColor + ", tailCircleBgColorAlpha=" + this.tailCircleBgColorAlpha + ", tailTextImg=" + this.tailTextImg + ", tailTextImgPosi=" + this.tailTextImgPosi + ", tailLeftImgUrl=" + this.tailLeftImgUrl + ", tailRightImgUrl=" + this.tailRightImgUrl + ", tailAction1Schema=" + this.tailAction1Schema + ", tailAction1ForceDeepLink=" + this.tailAction1ForceDeepLink + ", tailAction2Schema=" + this.tailAction2Schema + ", tailAction2ForceDeepLink=" + this.tailAction2ForceDeepLink + ", mobMapStr=" + this.mobMapStr + ')';
    }

    public final Integer getAvatarIconType() {
        return this.avatarIconType;
    }

    /* renamed from: getAvatarResType, reason: collision with other method in class */
    public final Integer m925getAvatarResType() {
        return this.avatarResType;
    }

    public final String getAvatarRightUrl() {
        return this.avatarRightUrl;
    }

    public final Integer getAvatarStyle() {
        return this.avatarStyle;
    }

    public final Integer getExtButtonEmphasize() {
        return this.extButtonEmphasize;
    }

    public final String getExtButtonText() {
        return this.extButtonText;
    }

    public final String getExtContent() {
        return this.extContent;
    }

    public final String getExtCoverImg() {
        return this.extCoverImg;
    }

    public final String getExtImageUrl() {
        return this.extImageUrl;
    }

    public final Integer[] getExtLine1Order() {
        return this.extLine1Order;
    }

    public final Integer[] getExtLine2Order() {
        return this.extLine2Order;
    }

    public final String getExtTag() {
        return this.extTag;
    }

    public final String getExtTagBgColor() {
        return this.extTagBgColor;
    }

    public final String getExtTagBgColorAlpha() {
        return this.extTagBgColorAlpha;
    }

    public final String getExtTagTextColor() {
        return this.extTagTextColor;
    }

    public final String getExtTagTextColorAlpha() {
        return this.extTagTextColorAlpha;
    }

    public final String getExtTitle() {
        return this.extTitle;
    }

    public final String getFirstIconNum() {
        return this.firstIconNum;
    }

    public final String getFirstIconUrl() {
        return this.firstIconUrl;
    }

    public final String getMobMapStr() {
        return this.mobMapStr;
    }

    public final Integer getOpenByDeepLink() {
        return this.openByDeepLink;
    }

    public final String getSecondIconNum() {
        return this.secondIconNum;
    }

    public final String getSecondIconUrl() {
        return this.secondIconUrl;
    }

    public final Integer getTailAction1ForceDeepLink() {
        return this.tailAction1ForceDeepLink;
    }

    public final String getTailAction1Schema() {
        return this.tailAction1Schema;
    }

    public final Integer getTailAction2ForceDeepLink() {
        return this.tailAction2ForceDeepLink;
    }

    public final String getTailAction2Schema() {
        return this.tailAction2Schema;
    }

    public final String getTailCircleBgColor() {
        return this.tailCircleBgColor;
    }

    public final String getTailCircleBgColorAlpha() {
        return this.tailCircleBgColorAlpha;
    }

    public final String getTailCircleImg() {
        return this.tailCircleImg;
    }

    public final String getTailLeftImgUrl() {
        return this.tailLeftImgUrl;
    }

    public final String getTailRightImgUrl() {
        return this.tailRightImgUrl;
    }

    public final String getTailTextImg() {
        return this.tailTextImg;
    }

    public final int getTailTextImgPosi() {
        return this.tailTextImgPosi;
    }

    public final Integer getTailType() {
        return this.tailType;
    }

    public final String buildExtTagBgColor() {
        return buildColorWithAlpha(this.extTagBgColor, this.extTagBgColorAlpha);
    }

    public final String buildExtTagTextColor() {
        return buildColorWithAlpha(this.extTagTextColor, this.extTagTextColorAlpha);
    }

    public final String buildTailCircleBgColor() {
        return buildColorWithAlpha(this.tailCircleBgColor, this.tailCircleBgColorAlpha);
    }

    public final AvatarResType getAvatarResType() {
        Integer num = this.avatarResType;
        if (num != null) {
            if (num.intValue() == 0) {
                return AvatarResType.STATIC;
            }
            if (num.intValue() == 1) {
                return AvatarResType.GIF;
            }
            if (num.intValue() == 2) {
                return AvatarResType.LOTTIE;
            }
        }
        return AvatarResType.STATIC;
    }

    /* renamed from: getAvatarStyle, reason: collision with other method in class */
    public final String m926getAvatarStyle() {
        Integer num = this.avatarStyle;
        if (num == null || num.intValue() == 0) {
            return "circle";
        }
        if (num.intValue() == 1) {
            return "square_48";
        }
        if (num.intValue() == 2) {
            return "square_42";
        }
        if (num.intValue() == 3) {
            return "square_36";
        }
        if (num.intValue() == 4) {
            return "square_24";
        }
        if (num.intValue() == 5) {
            return "rectangle";
        }
        if (num.intValue() != 6) {
            return "circle";
        }
        return "square_28";
    }

    public GeneralPushExtraContent() {
        this(null, null, null, null, 0, null, null, null, null, null, 0, 0, 0, null, 0, null, null, null, null, null, null, Integer.valueOf(GeneralPushTailType.TEXT.getValue()), null, null, null, null, null, 0, null, null, null, 0, null, 0, null);
    }

    public final void setAvatarIconType(Integer num) {
        this.avatarIconType = num;
    }

    public final void setAvatarResType(Integer num) {
        this.avatarResType = num;
    }

    public final void setAvatarRightUrl(String str) {
        this.avatarRightUrl = str;
    }

    public final void setAvatarStyle(Integer num) {
        this.avatarStyle = num;
    }

    public final void setExtButtonEmphasize(Integer num) {
        this.extButtonEmphasize = num;
    }

    public final void setExtButtonText(String str) {
        this.extButtonText = str;
    }

    public final void setExtContent(String str) {
        this.extContent = str;
    }

    public final void setExtCoverImg(String str) {
        this.extCoverImg = str;
    }

    public final void setExtImageUrl(String str) {
        this.extImageUrl = str;
    }

    public final void setExtLine1Order(Integer[] numArr) {
        this.extLine1Order = numArr;
    }

    public final void setExtLine2Order(Integer[] numArr) {
        this.extLine2Order = numArr;
    }

    public final void setExtTag(String str) {
        this.extTag = str;
    }

    public final void setExtTagBgColor(String str) {
        this.extTagBgColor = str;
    }

    public final void setExtTagBgColorAlpha(String str) {
        this.extTagBgColorAlpha = str;
    }

    public final void setExtTagTextColor(String str) {
        this.extTagTextColor = str;
    }

    public final void setExtTagTextColorAlpha(String str) {
        this.extTagTextColorAlpha = str;
    }

    public final void setExtTitle(String str) {
        this.extTitle = str;
    }

    public final void setFirstIconNum(String str) {
        this.firstIconNum = str;
    }

    public final void setFirstIconUrl(String str) {
        this.firstIconUrl = str;
    }

    public final void setMobMapStr(String str) {
        this.mobMapStr = str;
    }

    public final void setOpenByDeepLink(Integer num) {
        this.openByDeepLink = num;
    }

    public final void setSecondIconNum(String str) {
        this.secondIconNum = str;
    }

    public final void setSecondIconUrl(String str) {
        this.secondIconUrl = str;
    }

    public final void setTailAction1ForceDeepLink(Integer num) {
        this.tailAction1ForceDeepLink = num;
    }

    public final void setTailAction1Schema(String str) {
        this.tailAction1Schema = str;
    }

    public final void setTailAction2ForceDeepLink(Integer num) {
        this.tailAction2ForceDeepLink = num;
    }

    public final void setTailAction2Schema(String str) {
        this.tailAction2Schema = str;
    }

    public final void setTailCircleBgColor(String str) {
        this.tailCircleBgColor = str;
    }

    public final void setTailCircleBgColorAlpha(String str) {
        this.tailCircleBgColorAlpha = str;
    }

    public final void setTailCircleImg(String str) {
        this.tailCircleImg = str;
    }

    public final void setTailLeftImgUrl(String str) {
        this.tailLeftImgUrl = str;
    }

    public final void setTailRightImgUrl(String str) {
        this.tailRightImgUrl = str;
    }

    public final void setTailTextImg(String str) {
        this.tailTextImg = str;
    }

    public final void setTailTextImgPosi(int i) {
        this.tailTextImgPosi = i;
    }

    public final void setTailType(Integer num) {
        this.tailType = num;
    }

    public final String buildColorWithAlpha(String str, String str2) {
        String strReplace$default;
        float fFloatValue;
        float fFloatValue2;
        if (str2 != null && str2.length() != 0) {
            if (str != null) {
                if (str.length() == 0) {
                    return str;
                }
                if (str != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "#", "", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                int iIntValue = 255;
                if (StringsKt__StringsJVMKt.endsWith$default(str2, "%", false, 2, null)) {
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(StringsKt__StringsJVMKt.replace$default(str2, "%", "", false, 4, (Object) null));
                    if (floatOrNull != null) {
                        fFloatValue2 = floatOrNull.floatValue();
                    } else {
                        fFloatValue2 = 100.0f;
                    }
                    iIntValue = RangesKt___RangesKt.coerceIn((int) ((fFloatValue2 * 255) / 100), 0, 255);
                } else if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) ".", false, 2, (Object) null)) {
                    Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str2);
                    if (floatOrNull2 != null) {
                        fFloatValue = floatOrNull2.floatValue();
                    } else {
                        fFloatValue = 1.0f;
                    }
                    iIntValue = RangesKt___RangesKt.coerceIn((int) (fFloatValue * 255), 0, 255);
                } else {
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    }
                }
                CharsKt.checkRadix(16);
                String string = Integer.toString(iIntValue, 16);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strPadStart = StringsKt__StringsKt.padStart(string, 2, '0');
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(strPadStart);
                sb.append(strReplace$default);
                return StringBuilderCache.release(sb);
            }
        } else if (str != null) {
            return str;
        }
        return "";
    }

    public GeneralPushExtraContent(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, Integer num2, Integer num3, Integer num4, String str10, Integer num5, String str11, String str12, String str13, String str14, Integer[] numArr, Integer[] numArr2, Integer num6, String str15, String str16, String str17, String str18, String str19, int i, String str20, String str21, String str22, Integer num7, String str23, Integer num8, String str24) {
        this.extImageUrl = str;
        this.extTitle = str2;
        this.extContent = str3;
        this.extButtonText = str4;
        this.extButtonEmphasize = num;
        this.extTag = str5;
        this.extTagTextColor = str6;
        this.extTagTextColorAlpha = str7;
        this.extTagBgColor = str8;
        this.extTagBgColorAlpha = str9;
        this.openByDeepLink = num2;
        this.avatarStyle = num3;
        this.avatarResType = num4;
        this.avatarRightUrl = str10;
        this.avatarIconType = num5;
        this.firstIconUrl = str11;
        this.firstIconNum = str12;
        this.secondIconUrl = str13;
        this.secondIconNum = str14;
        this.extLine1Order = numArr;
        this.extLine2Order = numArr2;
        this.tailType = num6;
        this.extCoverImg = str15;
        this.tailCircleImg = str16;
        this.tailCircleBgColor = str17;
        this.tailCircleBgColorAlpha = str18;
        this.tailTextImg = str19;
        this.tailTextImgPosi = i;
        this.tailLeftImgUrl = str20;
        this.tailRightImgUrl = str21;
        this.tailAction1Schema = str22;
        this.tailAction1ForceDeepLink = num7;
        this.tailAction2Schema = str23;
        this.tailAction2ForceDeepLink = num8;
        this.mobMapStr = str24;
    }
}
