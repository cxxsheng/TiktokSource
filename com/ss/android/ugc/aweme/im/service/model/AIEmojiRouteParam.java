package com.ss.android.ugc.aweme.im.service.model;

import X.C1DDG;
import X.InterfaceC2167108Ug;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AIEmojiRouteParam implements Serializable, InterfaceC2167108Ug {
    public static final C1DDG Companion = new Object() { // from class: X.1DDG
    };

    @SerializedName("activity_video_type")
    public String activityVideoType;

    @SerializedName("art_id")
    public String artID;

    @SerializedName("url")
    public String artUrl;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("emoticon_package_id")
    public Long emoticonPackageId;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("fill_color")
    public String fillColor;

    @SerializedName("group_id")
    public String groupID;

    @SerializedName("is_festival")
    public Boolean isFestival;

    @SerializedName("male_prob")
    public float maleProb;

    @SerializedName("params_for_activity")
    public String paramsForActivity;

    @SerializedName("photo_path")
    public String photoPath;

    @SerializedName("shoot_count")
    public int shootCount;

    @SerializedName("stroke_color")
    public String strokeColor;

    @SerializedName("task_id")
    public String taskID;

    @SerializedName("task_token")
    public String taskToken;

    public final AIEmojiRouteParam copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool, Long l) {
        return new AIEmojiRouteParam(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, bool, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIEmojiRouteParam)) {
            return false;
        }
        AIEmojiRouteParam aIEmojiRouteParam = (AIEmojiRouteParam) obj;
        return Intrinsics.areEqual(this.artID, aIEmojiRouteParam.artID) && Intrinsics.areEqual(this.displayName, aIEmojiRouteParam.displayName) && Intrinsics.areEqual(this.artUrl, aIEmojiRouteParam.artUrl) && Intrinsics.areEqual(this.strokeColor, aIEmojiRouteParam.strokeColor) && Intrinsics.areEqual(this.fillColor, aIEmojiRouteParam.fillColor) && Intrinsics.areEqual(this.taskID, aIEmojiRouteParam.taskID) && Intrinsics.areEqual(this.taskToken, aIEmojiRouteParam.taskToken) && Intrinsics.areEqual(this.enterFrom, aIEmojiRouteParam.enterFrom) && Intrinsics.areEqual(this.groupID, aIEmojiRouteParam.groupID) && Intrinsics.areEqual(this.activityVideoType, aIEmojiRouteParam.activityVideoType) && Intrinsics.areEqual(this.paramsForActivity, aIEmojiRouteParam.paramsForActivity) && Intrinsics.areEqual(this.enterMethod, aIEmojiRouteParam.enterMethod) && Intrinsics.areEqual(this.isFestival, aIEmojiRouteParam.isFestival) && Intrinsics.areEqual(this.emoticonPackageId, aIEmojiRouteParam.emoticonPackageId);
    }

    public int hashCode() {
        String str = this.artID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.artUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.strokeColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fillColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.taskID;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.taskToken;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.enterFrom;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.groupID;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.activityVideoType;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.paramsForActivity;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.enterMethod;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool = this.isFestival;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.emoticonPackageId;
        return iHashCode13 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "AIEmojiRouteParam(artID=" + this.artID + ", displayName=" + this.displayName + ", artUrl=" + this.artUrl + ", strokeColor=" + this.strokeColor + ", fillColor=" + this.fillColor + ", taskID=" + this.taskID + ", taskToken=" + this.taskToken + ", enterFrom=" + this.enterFrom + ", groupID=" + this.groupID + ", activityVideoType=" + this.activityVideoType + ", paramsForActivity=" + this.paramsForActivity + ", enterMethod=" + this.enterMethod + ", isFestival=" + this.isFestival + ", emoticonPackageId=" + this.emoticonPackageId + ')';
    }

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public final String getArtID() {
        return this.artID;
    }

    public final String getArtUrl() {
        return this.artUrl;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Long getEmoticonPackageId() {
        return this.emoticonPackageId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFillColor() {
        return this.fillColor;
    }

    public final String getGroupID() {
        return this.groupID;
    }

    public final float getMaleProb() {
        return this.maleProb;
    }

    public final String getParamsForActivity() {
        return this.paramsForActivity;
    }

    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final int getShootCount() {
        return this.shootCount;
    }

    public final String getStrokeColor() {
        return this.strokeColor;
    }

    public final String getTaskID() {
        return this.taskID;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final Boolean isFestival() {
        return this.isFestival;
    }

    public AIEmojiRouteParam() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null);
    }

    public final void setActivityVideoType(String str) {
        this.activityVideoType = str;
    }

    public final void setArtID(String str) {
        this.artID = str;
    }

    public final void setArtUrl(String str) {
        this.artUrl = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setEmoticonPackageId(Long l) {
        this.emoticonPackageId = l;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFestival(Boolean bool) {
        this.isFestival = bool;
    }

    public final void setFillColor(String str) {
        this.fillColor = str;
    }

    public final void setGroupID(String str) {
        this.groupID = str;
    }

    public final void setMaleProb(float f) {
        this.maleProb = f;
    }

    public final void setParamsForActivity(String str) {
        this.paramsForActivity = str;
    }

    public final void setPhotoPath(String str) {
        this.photoPath = str;
    }

    public final void setShootCount(int i) {
        this.shootCount = i;
    }

    public final void setStrokeColor(String str) {
        this.strokeColor = str;
    }

    public final void setTaskID(String str) {
        this.taskID = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }

    public AIEmojiRouteParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool, Long l) {
        this.artID = str;
        this.displayName = str2;
        this.artUrl = str3;
        this.strokeColor = str4;
        this.fillColor = str5;
        this.taskID = str6;
        this.taskToken = str7;
        this.enterFrom = str8;
        this.groupID = str9;
        this.activityVideoType = str10;
        this.paramsForActivity = str11;
        this.enterMethod = str12;
        this.isFestival = bool;
        this.emoticonPackageId = l;
        this.photoPath = "";
        this.shootCount = -1;
        this.maleProb = 1.0f;
    }
}
