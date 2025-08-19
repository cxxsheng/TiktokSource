package com.bytedance.locallife.aweme.groupon.struct;

import X.C994320bsB;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyHalfScreenStruct {
    public static final C994320bsB Companion = new Object() { // from class: X.0bsB
    };

    @SerializedName("append_common_track_params")
    public final Boolean appendCommonParams;

    @SerializedName("arrow_color")
    public String arrowColor;

    @SerializedName("style_config")
    public final ArrowStyleConfigStruct arrowStyleconfig;

    @SerializedName("arrow_x_offset")
    public Integer arrowXOffset;

    @SerializedName("bubble_guide_scene")
    public final List<Integer> bubbleGuideScene;

    @SerializedName("container_type")
    public final Integer containerType;

    @SerializedName("content_url")
    public String contentUrl;
    public int dataFrom;

    @SerializedName("diamond_card_height")
    public final Integer diamondCardHeight;
    public String enterFrom;
    public String enterMethod;

    @SerializedName("fix_height")
    public Integer fixHeight;

    @SerializedName("force_drag_bar_style")
    public final Integer forceDragBarStyle;

    @SerializedName("full_screen_enable")
    public int fullScreenEnable;

    @SerializedName("gestures_info")
    public final GesturesInfo gesturesInfo;

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("half_closed_action")
    public final HalfClosedAction halfClosedAction;

    @SerializedName("half_show_action")
    public final HalfShowedAction halfShowedAction;

    @SerializedName("id")
    public String id;
    public boolean isColdStart;
    public boolean isPreParse;

    @SerializedName("max_percent")
    public Integer maxHeightPercent;

    @SerializedName("module_id")
    public final String moduleId;

    @SerializedName("native_close_btn")
    public int nativeCloseBtn;

    @SerializedName("native_close_style")
    public final int nativeCloseStyle;

    @SerializedName("native_view_type")
    public String nativeViewType;

    @SerializedName("need_highlight_feed")
    public final boolean needHighlightFeed;

    @SerializedName("origin_percent")
    public Integer originHeightPercent;

    @SerializedName("padding_top")
    public final Integer paddingTop;

    @SerializedName("request_source")
    public Integer requestSource;

    @SerializedName("event_back_action")
    public final boolean sendBackEvent;

    @SerializedName("event_view_appeared")
    public final boolean sendViewAppeared;

    @SerializedName("style")
    public Integer style;

    @SerializedName("track_params")
    public final Map<String, String> trackParams;
    public boolean used;

    @SerializedName("android_window_config")
    public final Integer windowHeightConfig;

    @Deprecated(message = "不用直接调用这个属性，通过getCloseType方法获取")
    public static /* synthetic */ void getNativeCloseBtn$annotations() {
    }

    public final NearbyHalfScreenStruct copy(String str, String str2, Integer num, Integer num2, Integer num3, String str3, Integer num4, Integer num5, Integer num6, int i, String arrowColor, int i2, String str4, int i3, Integer num7, boolean z, boolean z2, boolean z3, HalfClosedAction halfClosedAction, HalfShowedAction halfShowedAction, ArrowStyleConfigStruct arrowStyleConfigStruct, List<Integer> list, Boolean bool, Integer num8, GesturesInfo gesturesInfo, Integer num9, Integer num10, Map<String, String> map, String str5, Integer num11) {
        Intrinsics.checkNotNullParameter(arrowColor, "arrowColor");
        return new NearbyHalfScreenStruct(str, str2, num, num2, num3, str3, num4, num5, num6, i, arrowColor, i2, str4, i3, num7, z, z2, z3, halfClosedAction, halfShowedAction, arrowStyleConfigStruct, list, bool, num8, gesturesInfo, num9, num10, map, str5, num11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyHalfScreenStruct)) {
            return false;
        }
        NearbyHalfScreenStruct nearbyHalfScreenStruct = (NearbyHalfScreenStruct) obj;
        return Intrinsics.areEqual(this.contentUrl, nearbyHalfScreenStruct.contentUrl) && Intrinsics.areEqual(this.nativeViewType, nearbyHalfScreenStruct.nativeViewType) && Intrinsics.areEqual(this.originHeightPercent, nearbyHalfScreenStruct.originHeightPercent) && Intrinsics.areEqual(this.maxHeightPercent, nearbyHalfScreenStruct.maxHeightPercent) && Intrinsics.areEqual(this.style, nearbyHalfScreenStruct.style) && Intrinsics.areEqual(this.id, nearbyHalfScreenStruct.id) && Intrinsics.areEqual(this.requestSource, nearbyHalfScreenStruct.requestSource) && Intrinsics.areEqual(this.fixHeight, nearbyHalfScreenStruct.fixHeight) && Intrinsics.areEqual(this.arrowXOffset, nearbyHalfScreenStruct.arrowXOffset) && this.fullScreenEnable == nearbyHalfScreenStruct.fullScreenEnable && Intrinsics.areEqual(this.arrowColor, nearbyHalfScreenStruct.arrowColor) && this.nativeCloseBtn == nearbyHalfScreenStruct.nativeCloseBtn && Intrinsics.areEqual(this.groupId, nearbyHalfScreenStruct.groupId) && this.nativeCloseStyle == nearbyHalfScreenStruct.nativeCloseStyle && Intrinsics.areEqual(this.diamondCardHeight, nearbyHalfScreenStruct.diamondCardHeight) && this.sendViewAppeared == nearbyHalfScreenStruct.sendViewAppeared && this.needHighlightFeed == nearbyHalfScreenStruct.needHighlightFeed && this.sendBackEvent == nearbyHalfScreenStruct.sendBackEvent && Intrinsics.areEqual(this.halfClosedAction, nearbyHalfScreenStruct.halfClosedAction) && Intrinsics.areEqual(this.halfShowedAction, nearbyHalfScreenStruct.halfShowedAction) && Intrinsics.areEqual(this.arrowStyleconfig, nearbyHalfScreenStruct.arrowStyleconfig) && Intrinsics.areEqual(this.bubbleGuideScene, nearbyHalfScreenStruct.bubbleGuideScene) && Intrinsics.areEqual(this.appendCommonParams, nearbyHalfScreenStruct.appendCommonParams) && Intrinsics.areEqual(this.forceDragBarStyle, nearbyHalfScreenStruct.forceDragBarStyle) && Intrinsics.areEqual(this.gesturesInfo, nearbyHalfScreenStruct.gesturesInfo) && Intrinsics.areEqual(this.paddingTop, nearbyHalfScreenStruct.paddingTop) && Intrinsics.areEqual(this.windowHeightConfig, nearbyHalfScreenStruct.windowHeightConfig) && Intrinsics.areEqual(this.trackParams, nearbyHalfScreenStruct.trackParams) && Intrinsics.areEqual(this.moduleId, nearbyHalfScreenStruct.moduleId) && Intrinsics.areEqual(this.containerType, nearbyHalfScreenStruct.containerType);
    }

    public int hashCode() {
        String str = this.contentUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nativeViewType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.originHeightPercent;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxHeightPercent;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.style;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.requestSource;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.fixHeight;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.arrowXOffset;
        int iHashCode9 = (((((((iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31) + this.fullScreenEnable) * 31) + this.arrowColor.hashCode()) * 31) + this.nativeCloseBtn) * 31;
        String str4 = this.groupId;
        int iHashCode10 = (((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.nativeCloseStyle) * 31;
        Integer num7 = this.diamondCardHeight;
        int iHashCode11 = (((((((iHashCode10 + (num7 == null ? 0 : num7.hashCode())) * 31) + (this.sendViewAppeared ? 1231 : 1237)) * 31) + (this.needHighlightFeed ? 1231 : 1237)) * 31) + (this.sendBackEvent ? 1231 : 1237)) * 31;
        HalfClosedAction halfClosedAction = this.halfClosedAction;
        int iHashCode12 = (iHashCode11 + (halfClosedAction == null ? 0 : halfClosedAction.hashCode())) * 31;
        HalfShowedAction halfShowedAction = this.halfShowedAction;
        int iHashCode13 = (iHashCode12 + (halfShowedAction == null ? 0 : halfShowedAction.hashCode())) * 31;
        ArrowStyleConfigStruct arrowStyleConfigStruct = this.arrowStyleconfig;
        int iHashCode14 = (iHashCode13 + (arrowStyleConfigStruct == null ? 0 : arrowStyleConfigStruct.hashCode())) * 31;
        List<Integer> list = this.bubbleGuideScene;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.appendCommonParams;
        int iHashCode16 = (iHashCode15 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num8 = this.forceDragBarStyle;
        int iHashCode17 = (iHashCode16 + (num8 == null ? 0 : num8.hashCode())) * 31;
        GesturesInfo gesturesInfo = this.gesturesInfo;
        int iHashCode18 = (iHashCode17 + (gesturesInfo == null ? 0 : gesturesInfo.hashCode())) * 31;
        Integer num9 = this.paddingTop;
        int iHashCode19 = (iHashCode18 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.windowHeightConfig;
        int iHashCode20 = (iHashCode19 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Map<String, String> map = this.trackParams;
        int iHashCode21 = (iHashCode20 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.moduleId;
        int iHashCode22 = (iHashCode21 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num11 = this.containerType;
        return iHashCode22 + (num11 != null ? num11.hashCode() : 0);
    }

    public String toString() {
        return "NearbyHalfScreenStruct(contentUrl=" + this.contentUrl + ", nativeViewType=" + this.nativeViewType + ", originHeightPercent=" + this.originHeightPercent + ", maxHeightPercent=" + this.maxHeightPercent + ", style=" + this.style + ", id=" + this.id + ", requestSource=" + this.requestSource + ", fixHeight=" + this.fixHeight + ", arrowXOffset=" + this.arrowXOffset + ", fullScreenEnable=" + this.fullScreenEnable + ", arrowColor=" + this.arrowColor + ", nativeCloseBtn=" + this.nativeCloseBtn + ", groupId=" + this.groupId + ", nativeCloseStyle=" + this.nativeCloseStyle + ", diamondCardHeight=" + this.diamondCardHeight + ", sendViewAppeared=" + this.sendViewAppeared + ", needHighlightFeed=" + this.needHighlightFeed + ", sendBackEvent=" + this.sendBackEvent + ", halfClosedAction=" + this.halfClosedAction + ", halfShowedAction=" + this.halfShowedAction + ", arrowStyleconfig=" + this.arrowStyleconfig + ", bubbleGuideScene=" + this.bubbleGuideScene + ", appendCommonParams=" + this.appendCommonParams + ", forceDragBarStyle=" + this.forceDragBarStyle + ", gesturesInfo=" + this.gesturesInfo + ", paddingTop=" + this.paddingTop + ", windowHeightConfig=" + this.windowHeightConfig + ", trackParams=" + this.trackParams + ", moduleId=" + this.moduleId + ", containerType=" + this.containerType + ')';
    }

    public final Boolean getAppendCommonParams() {
        return this.appendCommonParams;
    }

    public final String getArrowColor() {
        return this.arrowColor;
    }

    public final ArrowStyleConfigStruct getArrowStyleconfig() {
        return this.arrowStyleconfig;
    }

    public final Integer getArrowXOffset() {
        return this.arrowXOffset;
    }

    public final List<Integer> getBubbleGuideScene() {
        return this.bubbleGuideScene;
    }

    public final Integer getContainerType() {
        return this.containerType;
    }

    public final String getContentUrl() {
        return this.contentUrl;
    }

    public final int getDataFrom() {
        return this.dataFrom;
    }

    public final Integer getDiamondCardHeight() {
        return this.diamondCardHeight;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Integer getFixHeight() {
        return this.fixHeight;
    }

    public final Integer getForceDragBarStyle() {
        return this.forceDragBarStyle;
    }

    public final int getFullScreenEnable() {
        return this.fullScreenEnable;
    }

    public final GesturesInfo getGesturesInfo() {
        return this.gesturesInfo;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final HalfClosedAction getHalfClosedAction() {
        return this.halfClosedAction;
    }

    public final HalfShowedAction getHalfShowedAction() {
        return this.halfShowedAction;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getMaxHeightPercent() {
        return this.maxHeightPercent;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final int getNativeCloseBtn() {
        return this.nativeCloseBtn;
    }

    public final int getNativeCloseStyle() {
        return this.nativeCloseStyle;
    }

    public final String getNativeViewType() {
        return this.nativeViewType;
    }

    public final boolean getNeedHighlightFeed() {
        return this.needHighlightFeed;
    }

    public final Integer getOriginHeightPercent() {
        return this.originHeightPercent;
    }

    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    public final Integer getRequestSource() {
        return this.requestSource;
    }

    public final boolean getSendBackEvent() {
        return this.sendBackEvent;
    }

    public final boolean getSendViewAppeared() {
        return this.sendViewAppeared;
    }

    public final Integer getStyle() {
        return this.style;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public final boolean getUsed() {
        return this.used;
    }

    public final Integer getWindowHeightConfig() {
        return this.windowHeightConfig;
    }

    public final boolean isColdStart() {
        return this.isColdStart;
    }

    public final boolean isPreParse() {
        return this.isPreParse;
    }

    public final SizeStyle getSizeStyle() {
        ArrowStyleConfigStruct arrowStyleConfigStruct;
        Integer arrowStyle;
        if (Intrinsics.areEqual(this.id, "groupon_tab") && (arrowStyleConfigStruct = this.arrowStyleconfig) != null && (arrowStyle = arrowStyleConfigStruct.getArrowStyle()) != null && arrowStyle.intValue() == 0) {
            return SizeStyle.SIZE_9;
        }
        return SizeStyle.SIZE_7;
    }

    public NearbyHalfScreenStruct() {
        this(null, null, null, null, null, null, null, null, null, 0, "#FFFFFF", 0, null, 4, null, false, true, false, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null);
    }

    public final int getCloseType() {
        int i = this.nativeCloseBtn;
        if (i != 0 && i != 1) {
            if (i == 2) {
                Integer num = this.style;
                if (num == null || num.intValue() != 0) {
                    return 4;
                }
            } else {
                return i;
            }
        } else {
            Integer num2 = this.style;
            if (num2 != null && num2.intValue() == 0) {
                if (this.fullScreenEnable == 1) {
                    return 3;
                }
            } else {
                return 6;
            }
        }
        return 5;
    }

    public final void setArrowXOffset(Integer num) {
        this.arrowXOffset = num;
    }

    public final void setColdStart(boolean z) {
        this.isColdStart = z;
    }

    public final void setContentUrl(String str) {
        this.contentUrl = str;
    }

    public final void setDataFrom(int i) {
        this.dataFrom = i;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFixHeight(Integer num) {
        this.fixHeight = num;
    }

    public final void setFullScreenEnable(int i) {
        this.fullScreenEnable = i;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMaxHeightPercent(Integer num) {
        this.maxHeightPercent = num;
    }

    public final void setNativeCloseBtn(int i) {
        this.nativeCloseBtn = i;
    }

    public final void setNativeViewType(String str) {
        this.nativeViewType = str;
    }

    public final void setOriginHeightPercent(Integer num) {
        this.originHeightPercent = num;
    }

    public final void setPreParse(boolean z) {
        this.isPreParse = z;
    }

    public final void setRequestSource(Integer num) {
        this.requestSource = num;
    }

    public final void setStyle(Integer num) {
        this.style = num;
    }

    public final void setUsed(boolean z) {
        this.used = z;
    }

    public final void setArrowColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.arrowColor = str;
    }

    public NearbyHalfScreenStruct(String str, String str2, Integer num, Integer num2, Integer num3, String str3, Integer num4, Integer num5, Integer num6, int i, String arrowColor, int i2, String str4, int i3, Integer num7, boolean z, boolean z2, boolean z3, HalfClosedAction halfClosedAction, HalfShowedAction halfShowedAction, ArrowStyleConfigStruct arrowStyleConfigStruct, List<Integer> list, Boolean bool, Integer num8, GesturesInfo gesturesInfo, Integer num9, Integer num10, Map<String, String> map, String str5, Integer num11) {
        Intrinsics.checkNotNullParameter(arrowColor, "arrowColor");
        this.contentUrl = str;
        this.nativeViewType = str2;
        this.originHeightPercent = num;
        this.maxHeightPercent = num2;
        this.style = num3;
        this.id = str3;
        this.requestSource = num4;
        this.fixHeight = num5;
        this.arrowXOffset = num6;
        this.fullScreenEnable = i;
        this.arrowColor = arrowColor;
        this.nativeCloseBtn = i2;
        this.groupId = str4;
        this.nativeCloseStyle = i3;
        this.diamondCardHeight = num7;
        this.sendViewAppeared = z;
        this.needHighlightFeed = z2;
        this.sendBackEvent = z3;
        this.halfClosedAction = halfClosedAction;
        this.halfShowedAction = halfShowedAction;
        this.arrowStyleconfig = arrowStyleConfigStruct;
        this.bubbleGuideScene = list;
        this.appendCommonParams = bool;
        this.forceDragBarStyle = num8;
        this.gesturesInfo = gesturesInfo;
        this.paddingTop = num9;
        this.windowHeightConfig = num10;
        this.trackParams = map;
        this.moduleId = str5;
        this.containerType = num11;
    }
}
