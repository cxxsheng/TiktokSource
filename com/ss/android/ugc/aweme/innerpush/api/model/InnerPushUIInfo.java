package com.ss.android.ugc.aweme.innerpush.api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushUIInfo implements Serializable {

    @SerializedName("action_area")
    public final Integer actionArea;

    @SerializedName("avatar")
    public final Integer avatar;

    @SerializedName("avatar_icon")
    public final Integer avatarIcon;

    @SerializedName("desc_icon")
    public final Integer descIcon;

    @SerializedName("desc_primary")
    public final Integer descPrimary;

    @SerializedName("desc_secondary")
    public final Integer descSecondary;

    @SerializedName("template_style")
    public final Integer templateStyle;

    @SerializedName("title_icon")
    public final Integer titleIcon;

    @SerializedName("title_primary")
    public final Integer titlePrimary;

    @SerializedName("title_secondary")
    public final Integer titleSecondary;

    @SerializedName("title_tag")
    public final Integer titleTag;

    public final InnerPushUIInfo copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11) {
        return new InnerPushUIInfo(num, num2, num3, num4, num5, num6, num7, num8, num9, num10, num11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPushUIInfo)) {
            return false;
        }
        InnerPushUIInfo innerPushUIInfo = (InnerPushUIInfo) obj;
        return Intrinsics.areEqual(this.templateStyle, innerPushUIInfo.templateStyle) && Intrinsics.areEqual(this.avatar, innerPushUIInfo.avatar) && Intrinsics.areEqual(this.avatarIcon, innerPushUIInfo.avatarIcon) && Intrinsics.areEqual(this.titlePrimary, innerPushUIInfo.titlePrimary) && Intrinsics.areEqual(this.titleIcon, innerPushUIInfo.titleIcon) && Intrinsics.areEqual(this.titleTag, innerPushUIInfo.titleTag) && Intrinsics.areEqual(this.titleSecondary, innerPushUIInfo.titleSecondary) && Intrinsics.areEqual(this.descIcon, innerPushUIInfo.descIcon) && Intrinsics.areEqual(this.descPrimary, innerPushUIInfo.descPrimary) && Intrinsics.areEqual(this.descSecondary, innerPushUIInfo.descSecondary) && Intrinsics.areEqual(this.actionArea, innerPushUIInfo.actionArea);
    }

    public int hashCode() {
        Integer num = this.templateStyle;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.avatar;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.avatarIcon;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.titlePrimary;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.titleIcon;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.titleTag;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.titleSecondary;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.descIcon;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.descPrimary;
        int iHashCode9 = (iHashCode8 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.descSecondary;
        int iHashCode10 = (iHashCode9 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.actionArea;
        return iHashCode10 + (num11 != null ? num11.hashCode() : 0);
    }

    public String toString() {
        return "InnerPushUIInfo(templateStyle=" + this.templateStyle + ", avatar=" + this.avatar + ", avatarIcon=" + this.avatarIcon + ", titlePrimary=" + this.titlePrimary + ", titleIcon=" + this.titleIcon + ", titleTag=" + this.titleTag + ", titleSecondary=" + this.titleSecondary + ", descIcon=" + this.descIcon + ", descPrimary=" + this.descPrimary + ", descSecondary=" + this.descSecondary + ", actionArea=" + this.actionArea + ')';
    }

    public final Integer getActionArea() {
        return this.actionArea;
    }

    public final Integer getAvatar() {
        return this.avatar;
    }

    public final Integer getAvatarIcon() {
        return this.avatarIcon;
    }

    public final Integer getDescIcon() {
        return this.descIcon;
    }

    public final Integer getDescPrimary() {
        return this.descPrimary;
    }

    public final Integer getDescSecondary() {
        return this.descSecondary;
    }

    public final Integer getTemplateStyle() {
        return this.templateStyle;
    }

    public final Integer getTitleIcon() {
        return this.titleIcon;
    }

    public final Integer getTitlePrimary() {
        return this.titlePrimary;
    }

    public final Integer getTitleSecondary() {
        return this.titleSecondary;
    }

    public final Integer getTitleTag() {
        return this.titleTag;
    }

    public InnerPushUIInfo() {
        this(1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public InnerPushUIInfo(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11) {
        this.templateStyle = num;
        this.avatar = num2;
        this.avatarIcon = num3;
        this.titlePrimary = num4;
        this.titleIcon = num5;
        this.titleTag = num6;
        this.titleSecondary = num7;
        this.descIcon = num8;
        this.descPrimary = num9;
        this.descSecondary = num10;
        this.actionArea = num11;
    }
}
