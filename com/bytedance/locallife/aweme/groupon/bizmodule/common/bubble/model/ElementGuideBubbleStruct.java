package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model;

import X.C984120bbj;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ElementGuideBubbleStruct {
    public static final C984120bbj Companion = new Object() { // from class: X.0bbj
    };

    @SerializedName("bubble_category")
    public final int bubbleCategory;

    @SerializedName("button")
    public final BubbleButton button;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final BubbleContent content;

    @SerializedName("frequency_data")
    public final FrequencyInfo frequencyData;

    @SerializedName("guide_element")
    public String guideElement;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("live_seconds")
    public final int liveSeconds;

    @SerializedName("style")
    public final String style;

    @SerializedName("target")
    public final String target;

    @SerializedName("track_params")
    public final Map<String, Object> trackParams;

    public final ElementGuideBubbleStruct copy(String str, int i, int i2, BubbleButton bubbleButton, String str2, BubbleContent bubbleContent, String str3, FrequencyInfo frequencyInfo, Map<String, ? extends Object> map, String str4) {
        return new ElementGuideBubbleStruct(str, i, i2, bubbleButton, str2, bubbleContent, str3, frequencyInfo, map, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ElementGuideBubbleStruct)) {
            return false;
        }
        ElementGuideBubbleStruct elementGuideBubbleStruct = (ElementGuideBubbleStruct) obj;
        return Intrinsics.areEqual(this.style, elementGuideBubbleStruct.style) && this.bubbleCategory == elementGuideBubbleStruct.bubbleCategory && this.liveSeconds == elementGuideBubbleStruct.liveSeconds && Intrinsics.areEqual(this.button, elementGuideBubbleStruct.button) && Intrinsics.areEqual(this.target, elementGuideBubbleStruct.target) && Intrinsics.areEqual(this.content, elementGuideBubbleStruct.content) && Intrinsics.areEqual(this.jumpUrl, elementGuideBubbleStruct.jumpUrl) && Intrinsics.areEqual(this.frequencyData, elementGuideBubbleStruct.frequencyData) && Intrinsics.areEqual(this.trackParams, elementGuideBubbleStruct.trackParams) && Intrinsics.areEqual(this.guideElement, elementGuideBubbleStruct.guideElement);
    }

    public int hashCode() {
        String str = this.style;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.bubbleCategory) * 31) + this.liveSeconds) * 31;
        BubbleButton bubbleButton = this.button;
        int iHashCode2 = (iHashCode + (bubbleButton == null ? 0 : bubbleButton.hashCode())) * 31;
        String str2 = this.target;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BubbleContent bubbleContent = this.content;
        int iHashCode4 = (iHashCode3 + (bubbleContent == null ? 0 : bubbleContent.hashCode())) * 31;
        String str3 = this.jumpUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FrequencyInfo frequencyInfo = this.frequencyData;
        int iHashCode6 = (iHashCode5 + (frequencyInfo == null ? 0 : frequencyInfo.hashCode())) * 31;
        Map<String, Object> map = this.trackParams;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.guideElement;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ElementGuideBubbleStruct(style=");
        sb.append(this.style);
        sb.append(", bubbleCategory=");
        sb.append(this.bubbleCategory);
        sb.append(", liveSeconds=");
        sb.append(this.liveSeconds);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(", target=");
        sb.append(this.target);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", frequencyData=");
        sb.append(this.frequencyData);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", guideElement=");
        sb.append(this.guideElement);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBubbleCategory() {
        return this.bubbleCategory;
    }

    public final BubbleButton getButton() {
        return this.button;
    }

    public final BubbleContent getContent() {
        return this.content;
    }

    public final FrequencyInfo getFrequencyData() {
        return this.frequencyData;
    }

    public final String getGuideElement() {
        return this.guideElement;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getLiveSeconds() {
        return this.liveSeconds;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getTarget() {
        return this.target;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public ElementGuideBubbleStruct() {
        this(null, 0, 0, null, null, null, null, null, null, null);
    }

    public final void setGuideElement(String str) {
        this.guideElement = str;
    }

    public ElementGuideBubbleStruct(String str, int i, int i2, BubbleButton bubbleButton, String str2, BubbleContent bubbleContent, String str3, FrequencyInfo frequencyInfo, Map<String, ? extends Object> map, String str4) {
        this.style = str;
        this.bubbleCategory = i;
        this.liveSeconds = i2;
        this.button = bubbleButton;
        this.target = str2;
        this.content = bubbleContent;
        this.jumpUrl = str3;
        this.frequencyData = frequencyInfo;
        this.trackParams = map;
        this.guideElement = str4;
    }
}
