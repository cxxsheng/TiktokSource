package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleButton;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleContent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondGuideTipVO {

    @SerializedName("bubble_category")
    public final int bubbleCategory;
    public final Lazy bubbleStruct$delegate;

    @SerializedName("button")
    public final BubbleButton button;

    @SerializedName("card_type")
    public int cardType;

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

    @SerializedName("node_tag")
    public String nodeTag;

    @SerializedName("style")
    public final String style;

    @SerializedName("target")
    public final String target;

    @SerializedName("track_params")
    public final Map<String, Object> trackParams;

    public final DiamondGuideTipVO copy(String str, int i, int i2, BubbleButton bubbleButton, String str2, BubbleContent bubbleContent, String str3, FrequencyInfo frequencyInfo, Map<String, ? extends Object> map, String str4, String str5, int i3) {
        return new DiamondGuideTipVO(str, i, i2, bubbleButton, str2, bubbleContent, str3, frequencyInfo, map, str4, str5, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiamondGuideTipVO)) {
            return false;
        }
        DiamondGuideTipVO diamondGuideTipVO = (DiamondGuideTipVO) obj;
        return Intrinsics.areEqual(this.style, diamondGuideTipVO.style) && this.bubbleCategory == diamondGuideTipVO.bubbleCategory && this.liveSeconds == diamondGuideTipVO.liveSeconds && Intrinsics.areEqual(this.button, diamondGuideTipVO.button) && Intrinsics.areEqual(this.target, diamondGuideTipVO.target) && Intrinsics.areEqual(this.content, diamondGuideTipVO.content) && Intrinsics.areEqual(this.jumpUrl, diamondGuideTipVO.jumpUrl) && Intrinsics.areEqual(this.frequencyData, diamondGuideTipVO.frequencyData) && Intrinsics.areEqual(this.trackParams, diamondGuideTipVO.trackParams) && Intrinsics.areEqual(this.guideElement, diamondGuideTipVO.guideElement) && Intrinsics.areEqual(this.nodeTag, diamondGuideTipVO.nodeTag) && this.cardType == diamondGuideTipVO.cardType;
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
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.nodeTag;
        return ((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.cardType;
    }

    public String toString() {
        return "DiamondGuideTipVO(style=" + this.style + ", bubbleCategory=" + this.bubbleCategory + ", liveSeconds=" + this.liveSeconds + ", button=" + this.button + ", target=" + this.target + ", content=" + this.content + ", jumpUrl=" + this.jumpUrl + ", frequencyData=" + this.frequencyData + ", trackParams=" + this.trackParams + ", guideElement=" + this.guideElement + ", nodeTag=" + this.nodeTag + ", cardType=" + this.cardType + ')';
    }

    public final int getBubbleCategory() {
        return this.bubbleCategory;
    }

    public final BubbleButton getButton() {
        return this.button;
    }

    public final int getCardType() {
        return this.cardType;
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

    public final String getNodeTag() {
        return this.nodeTag;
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

    public final ElementGuideBubbleStruct asElementGuideBubbleStruct() {
        return getBubbleStruct();
    }

    private final ElementGuideBubbleStruct getBubbleStruct() {
        return (ElementGuideBubbleStruct) this.bubbleStruct$delegate.getValue();
    }

    public DiamondGuideTipVO() {
        this(null, 0, 0, null, null, null, null, null, null, null, null, 0);
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setGuideElement(String str) {
        this.guideElement = str;
    }

    public final void setNodeTag(String str) {
        this.nodeTag = str;
    }

    public DiamondGuideTipVO(String str, int i, int i2, BubbleButton bubbleButton, String str2, BubbleContent bubbleContent, String str3, FrequencyInfo frequencyInfo, Map<String, ? extends Object> map, String str4, String str5, int i3) {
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
        this.nodeTag = str5;
        this.cardType = i3;
        this.bubbleStruct$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 38));
    }
}
