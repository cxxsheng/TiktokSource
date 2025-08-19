package com.ss.android.ugc.aweme.multitab.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MultiTabRouterParams implements Serializable {

    @SerializedName("lmt_anchor_tag")
    public String anchorTag;

    @SerializedName("lmt_anchor_type")
    public String anchorType;

    @SerializedName("lmt_anchor_url")
    public String anchorUrl;

    @SerializedName("lmt_api_dsl_key")
    public String apiDslKey;

    @SerializedName("lmt_container_bg_color")
    public String containerBgColor;

    @SerializedName("lmt_disable_outside_click_close")
    public String disableOutsideClickClose;

    @SerializedName("lmt_drag_back")
    public String dragBack;

    @SerializedName("lmt_drag_by_gesture")
    public String dragByGesture;

    @SerializedName("lmt_enable_pull_down_close")
    public String enablePullDownClose;

    @SerializedName("lmt_height_percent")
    public String heightPercent;

    @SerializedName("lmt_is_popup")
    public String isPopup;

    @SerializedName("lmt_mask_bg_color")
    public String maskBgColor;

    @SerializedName("lmt_radius")
    public String radius;

    @SerializedName("lmt_resize_video")
    public String resizeVideo;

    @SerializedName("lmt_url_query_params")
    public Map<? extends String, ? extends Object> urlQueryParams;

    public final MultiTabRouterParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Map<? extends String, ? extends Object> map, String str11, String str12, String str13, String str14) {
        return new MultiTabRouterParams(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, map, str11, str12, str13, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiTabRouterParams)) {
            return false;
        }
        MultiTabRouterParams multiTabRouterParams = (MultiTabRouterParams) obj;
        return Intrinsics.areEqual(this.resizeVideo, multiTabRouterParams.resizeVideo) && Intrinsics.areEqual(this.isPopup, multiTabRouterParams.isPopup) && Intrinsics.areEqual(this.heightPercent, multiTabRouterParams.heightPercent) && Intrinsics.areEqual(this.dragBack, multiTabRouterParams.dragBack) && Intrinsics.areEqual(this.radius, multiTabRouterParams.radius) && Intrinsics.areEqual(this.maskBgColor, multiTabRouterParams.maskBgColor) && Intrinsics.areEqual(this.containerBgColor, multiTabRouterParams.containerBgColor) && Intrinsics.areEqual(this.anchorTag, multiTabRouterParams.anchorTag) && Intrinsics.areEqual(this.anchorUrl, multiTabRouterParams.anchorUrl) && Intrinsics.areEqual(this.apiDslKey, multiTabRouterParams.apiDslKey) && Intrinsics.areEqual(this.urlQueryParams, multiTabRouterParams.urlQueryParams) && Intrinsics.areEqual(this.disableOutsideClickClose, multiTabRouterParams.disableOutsideClickClose) && Intrinsics.areEqual(this.anchorType, multiTabRouterParams.anchorType) && Intrinsics.areEqual(this.enablePullDownClose, multiTabRouterParams.enablePullDownClose) && Intrinsics.areEqual(this.dragByGesture, multiTabRouterParams.dragByGesture);
    }

    public int hashCode() {
        String str = this.resizeVideo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.isPopup;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.heightPercent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dragBack;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.radius;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.maskBgColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.containerBgColor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.anchorTag;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.anchorUrl;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.apiDslKey;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Map<? extends String, ? extends Object> map = this.urlQueryParams;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        String str11 = this.disableOutsideClickClose;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.anchorType;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.enablePullDownClose;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.dragByGesture;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        return "MultiTabRouterParams(resizeVideo=" + this.resizeVideo + ", isPopup=" + this.isPopup + ", heightPercent=" + this.heightPercent + ", dragBack=" + this.dragBack + ", radius=" + this.radius + ", maskBgColor=" + this.maskBgColor + ", containerBgColor=" + this.containerBgColor + ", anchorTag=" + this.anchorTag + ", anchorUrl=" + this.anchorUrl + ", apiDslKey=" + this.apiDslKey + ", urlQueryParams=" + this.urlQueryParams + ", disableOutsideClickClose=" + this.disableOutsideClickClose + ", anchorType=" + this.anchorType + ", enablePullDownClose=" + this.enablePullDownClose + ", dragByGesture=" + this.dragByGesture + ')';
    }

    public final String getAnchorTag() {
        return this.anchorTag;
    }

    public final String getAnchorType() {
        return this.anchorType;
    }

    public final String getAnchorUrl() {
        return this.anchorUrl;
    }

    public final String getApiDslKey() {
        return this.apiDslKey;
    }

    public final String getContainerBgColor() {
        return this.containerBgColor;
    }

    public final String getDisableOutsideClickClose() {
        return this.disableOutsideClickClose;
    }

    public final String getDragBack() {
        return this.dragBack;
    }

    public final String getDragByGesture() {
        return this.dragByGesture;
    }

    public final String getEnablePullDownClose() {
        return this.enablePullDownClose;
    }

    public final String getHeightPercent() {
        return this.heightPercent;
    }

    public final String getMaskBgColor() {
        return this.maskBgColor;
    }

    public final String getRadius() {
        return this.radius;
    }

    public final String getResizeVideo() {
        return this.resizeVideo;
    }

    public final Map<? extends String, Object> getUrlQueryParams() {
        return this.urlQueryParams;
    }

    public final String isPopup() {
        return this.isPopup;
    }

    public MultiTabRouterParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, "h5", null, null);
    }

    public final void setAnchorTag(String str) {
        this.anchorTag = str;
    }

    public final void setAnchorType(String str) {
        this.anchorType = str;
    }

    public final void setAnchorUrl(String str) {
        this.anchorUrl = str;
    }

    public final void setApiDslKey(String str) {
        this.apiDslKey = str;
    }

    public final void setContainerBgColor(String str) {
        this.containerBgColor = str;
    }

    public final void setDisableOutsideClickClose(String str) {
        this.disableOutsideClickClose = str;
    }

    public final void setDragBack(String str) {
        this.dragBack = str;
    }

    public final void setDragByGesture(String str) {
        this.dragByGesture = str;
    }

    public final void setEnablePullDownClose(String str) {
        this.enablePullDownClose = str;
    }

    public final void setHeightPercent(String str) {
        this.heightPercent = str;
    }

    public final void setMaskBgColor(String str) {
        this.maskBgColor = str;
    }

    public final void setPopup(String str) {
        this.isPopup = str;
    }

    public final void setRadius(String str) {
        this.radius = str;
    }

    public final void setResizeVideo(String str) {
        this.resizeVideo = str;
    }

    public final void setUrlQueryParams(Map<? extends String, ? extends Object> map) {
        this.urlQueryParams = map;
    }

    public MultiTabRouterParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Map<? extends String, ? extends Object> map, String str11, String str12, String str13, String str14) {
        this.resizeVideo = str;
        this.isPopup = str2;
        this.heightPercent = str3;
        this.dragBack = str4;
        this.radius = str5;
        this.maskBgColor = str6;
        this.containerBgColor = str7;
        this.anchorTag = str8;
        this.anchorUrl = str9;
        this.apiDslKey = str10;
        this.urlQueryParams = map;
        this.disableOutsideClickClose = str11;
        this.anchorType = str12;
        this.enablePullDownClose = str13;
        this.dragByGesture = str14;
    }
}
