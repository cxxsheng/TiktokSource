package com.ss.android.ugc.aweme.qrcode.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ImplicitCodeInfo implements Serializable {

    @SerializedName("activity_end")
    public final boolean activityEnd;

    @SerializedName("activity_info")
    public final String activityInfo;

    @SerializedName("confirm_button_text")
    public final String confirmBtnText;

    @SerializedName("hide_popup")
    public final boolean hidePopup;

    @SerializedName("popup_cover")
    public final String popupCover;

    @SerializedName("reflow_fail_toast")
    public final String reflowFailToast;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("share_scene")
    public final String shareScene;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName("share_user_info")
    public final User userInfo;

    public final ImplicitCodeInfo copy(String str, String str2, boolean z, String str3, String str4, String str5, boolean z2, String str6, User user, String str7) {
        return new ImplicitCodeInfo(str, str2, z, str3, str4, str5, z2, str6, user, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImplicitCodeInfo)) {
            return false;
        }
        ImplicitCodeInfo implicitCodeInfo = (ImplicitCodeInfo) obj;
        return Intrinsics.areEqual(this.schema, implicitCodeInfo.schema) && Intrinsics.areEqual(this.shareScene, implicitCodeInfo.shareScene) && this.activityEnd == implicitCodeInfo.activityEnd && Intrinsics.areEqual(this.activityInfo, implicitCodeInfo.activityInfo) && Intrinsics.areEqual(this.confirmBtnText, implicitCodeInfo.confirmBtnText) && Intrinsics.areEqual(this.subTitle, implicitCodeInfo.subTitle) && this.hidePopup == implicitCodeInfo.hidePopup && Intrinsics.areEqual(this.popupCover, implicitCodeInfo.popupCover) && Intrinsics.areEqual(this.userInfo, implicitCodeInfo.userInfo) && Intrinsics.areEqual(this.reflowFailToast, implicitCodeInfo.reflowFailToast);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shareScene;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.activityEnd ? 1231 : 1237)) * 31;
        String str3 = this.activityInfo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.confirmBtnText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subTitle;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.hidePopup ? 1231 : 1237)) * 31;
        String str6 = this.popupCover;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        User user = this.userInfo;
        int iHashCode7 = (iHashCode6 + (user == null ? 0 : user.hashCode())) * 31;
        String str7 = this.reflowFailToast;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImplicitCodeInfo(schema=");
        sb.append(this.schema);
        sb.append(", shareScene=");
        sb.append(this.shareScene);
        sb.append(", activityEnd=");
        sb.append(this.activityEnd);
        sb.append(", activityInfo=");
        sb.append(this.activityInfo);
        sb.append(", confirmBtnText=");
        sb.append(this.confirmBtnText);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", hidePopup=");
        sb.append(this.hidePopup);
        sb.append(", popupCover=");
        sb.append(this.popupCover);
        sb.append(", userInfo=");
        sb.append(this.userInfo);
        sb.append(", reflowFailToast=");
        sb.append(this.reflowFailToast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getActivityEnd() {
        return this.activityEnd;
    }

    public final String getActivityInfo() {
        return this.activityInfo;
    }

    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    public final boolean getHidePopup() {
        return this.hidePopup;
    }

    public final String getPopupCover() {
        return this.popupCover;
    }

    public final String getReflowFailToast() {
        return this.reflowFailToast;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShareScene() {
        return this.shareScene;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final User getUserInfo() {
        return this.userInfo;
    }

    public ImplicitCodeInfo() {
        this("", null, false, null, null, null, false, null, null, null);
    }

    public ImplicitCodeInfo(String str, String str2, boolean z, String str3, String str4, String str5, boolean z2, String str6, User user, String str7) {
        this.schema = str;
        this.shareScene = str2;
        this.activityEnd = z;
        this.activityInfo = str3;
        this.confirmBtnText = str4;
        this.subTitle = str5;
        this.hidePopup = z2;
        this.popupCover = str6;
        this.userInfo = user;
        this.reflowFailToast = str7;
    }
}
