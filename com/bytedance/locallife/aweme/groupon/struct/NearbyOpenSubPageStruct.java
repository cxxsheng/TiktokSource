package com.bytedance.locallife.aweme.groupon.struct;

import X.C998230byU;
import android.os.Bundle;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyOpenSubPageStruct {
    public static final C998230byU Companion = new Object() { // from class: X.0byU
    };

    @SerializedName("arrow_color")
    public String arrowColor;

    @SerializedName("style_config")
    public final ArrowStyleConfigStruct arrowStyleConfig;

    @SerializedName("disable_slide_close")
    public final int disableSlideClose;
    public Bundle extraParam;

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("half_closed_action")
    public final HalfCloseAction halfClosedAction;
    public Integer height;

    @SerializedName("highlight_id")
    public final String highlightId;
    public NearbyPageType nearbyPageType;
    public boolean needPreOpen;
    public int pageState;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int scene;

    @SerializedName("style")
    public final int style;

    @SerializedName("sub_page_type")
    public final String subPageType;

    @SerializedName("subpage_url")
    public String subPageURL;

    @SerializedName("target_view_id")
    public final String targetViewId;

    @SerializedName("track_params")
    public final Map<String, String> trackParams;

    @SerializedName("ui_style")
    public final int uiStyle;

    public final NearbyOpenSubPageStruct copy(int i, String str, ArrowStyleConfigStruct arrowStyleConfigStruct, String str2, String str3, int i2, int i3, String arrowColor, String str4, String str5, HalfCloseAction halfCloseAction, int i4, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(arrowColor, "arrowColor");
        return new NearbyOpenSubPageStruct(i, str, arrowStyleConfigStruct, str2, str3, i2, i3, arrowColor, str4, str5, halfCloseAction, i4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyOpenSubPageStruct)) {
            return false;
        }
        NearbyOpenSubPageStruct nearbyOpenSubPageStruct = (NearbyOpenSubPageStruct) obj;
        return this.scene == nearbyOpenSubPageStruct.scene && Intrinsics.areEqual(this.subPageURL, nearbyOpenSubPageStruct.subPageURL) && Intrinsics.areEqual(this.arrowStyleConfig, nearbyOpenSubPageStruct.arrowStyleConfig) && Intrinsics.areEqual(this.highlightId, nearbyOpenSubPageStruct.highlightId) && Intrinsics.areEqual(this.subPageType, nearbyOpenSubPageStruct.subPageType) && this.uiStyle == nearbyOpenSubPageStruct.uiStyle && this.style == nearbyOpenSubPageStruct.style && Intrinsics.areEqual(this.arrowColor, nearbyOpenSubPageStruct.arrowColor) && Intrinsics.areEqual(this.targetViewId, nearbyOpenSubPageStruct.targetViewId) && Intrinsics.areEqual(this.groupId, nearbyOpenSubPageStruct.groupId) && Intrinsics.areEqual(this.halfClosedAction, nearbyOpenSubPageStruct.halfClosedAction) && this.disableSlideClose == nearbyOpenSubPageStruct.disableSlideClose && Intrinsics.areEqual(this.trackParams, nearbyOpenSubPageStruct.trackParams);
    }

    public int hashCode() {
        int i = this.scene * 31;
        String str = this.subPageURL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrowStyleConfigStruct arrowStyleConfigStruct = this.arrowStyleConfig;
        int iHashCode2 = (iHashCode + (arrowStyleConfigStruct == null ? 0 : arrowStyleConfigStruct.hashCode())) * 31;
        String str2 = this.highlightId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subPageType;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uiStyle) * 31) + this.style) * 31) + this.arrowColor.hashCode()) * 31;
        String str4 = this.targetViewId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        HalfCloseAction halfCloseAction = this.halfClosedAction;
        int iHashCode7 = (((iHashCode6 + (halfCloseAction == null ? 0 : halfCloseAction.hashCode())) * 31) + this.disableSlideClose) * 31;
        Map<String, String> map = this.trackParams;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "NearbyOpenSubPageStruct(scene=" + this.scene + ", subPageURL=" + this.subPageURL + ", arrowStyleConfig=" + this.arrowStyleConfig + ", highlightId=" + this.highlightId + ", subPageType=" + this.subPageType + ", uiStyle=" + this.uiStyle + ", style=" + this.style + ", arrowColor=" + this.arrowColor + ", targetViewId=" + this.targetViewId + ", groupId=" + this.groupId + ", halfClosedAction=" + this.halfClosedAction + ", disableSlideClose=" + this.disableSlideClose + ", trackParams=" + this.trackParams + ')';
    }

    public final String getArrowColor() {
        return this.arrowColor;
    }

    public final ArrowStyleConfigStruct getArrowStyleConfig() {
        return this.arrowStyleConfig;
    }

    public final int getDisableSlideClose() {
        return this.disableSlideClose;
    }

    public final Bundle getExtraParam() {
        return this.extraParam;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final HalfCloseAction getHalfClosedAction() {
        return this.halfClosedAction;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getHighlightId() {
        return this.highlightId;
    }

    public final NearbyPageType getNearbyPageType() {
        return this.nearbyPageType;
    }

    public final boolean getNeedPreOpen() {
        return this.needPreOpen;
    }

    public final int getPageState() {
        return this.pageState;
    }

    public final int getScene() {
        return this.scene;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getSubPageType() {
        return this.subPageType;
    }

    public final String getSubPageURL() {
        return this.subPageURL;
    }

    public final String getTargetViewId() {
        return this.targetViewId;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    public final boolean isPageClose() {
        if (this.pageState >= 2) {
            return true;
        }
        return false;
    }

    public NearbyOpenSubPageStruct() {
        this(1, null, null, null, null, 0, 0, "#FFFFFF", null, null, null, 0, null);
    }

    public final SizeStyle getSizeStyle() {
        String str = this.highlightId;
        int i = this.uiStyle;
        if (Intrinsics.areEqual(str, "groupon_tab") && i == 1) {
            return SizeStyle.SIZE_9;
        }
        return SizeStyle.SIZE_7;
    }

    public final void setExtraParam(Bundle bundle) {
        this.extraParam = bundle;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setNeedPreOpen(boolean z) {
        this.needPreOpen = z;
    }

    public final void setSubPageURL(String str) {
        this.subPageURL = str;
    }

    public final void updatePageState(int i) {
        this.pageState = i;
    }

    public final void setArrowColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.arrowColor = str;
    }

    public final void setNearbyPageType(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        this.nearbyPageType = nearbyPageType;
    }

    public NearbyOpenSubPageStruct(int i, String str, ArrowStyleConfigStruct arrowStyleConfigStruct, String str2, String str3, int i2, int i3, String arrowColor, String str4, String str5, HalfCloseAction halfCloseAction, int i4, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(arrowColor, "arrowColor");
        this.scene = i;
        this.subPageURL = str;
        this.arrowStyleConfig = arrowStyleConfigStruct;
        this.highlightId = str2;
        this.subPageType = str3;
        this.uiStyle = i2;
        this.style = i3;
        this.arrowColor = arrowColor;
        this.targetViewId = str4;
        this.groupId = str5;
        this.halfClosedAction = halfCloseAction;
        this.disableSlideClose = i4;
        this.trackParams = map;
        this.nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        this.pageState = -1;
    }
}
