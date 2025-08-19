package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomButtonElement implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("background")
    public final Background background;

    @SerializedName("click_mask_color")
    public final String clickMaskColor;

    @SerializedName("count_down_template")
    public final String countDownTemplate;

    @SerializedName("display_as_count_down")
    public final boolean displayAsCountDown;

    @SerializedName("interval_time")
    public final Long intervalTime;

    @SerializedName("main_title")
    public final TextWithOneIconElement mainTitle;

    @SerializedName("states")
    public final List<TextElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("sub_title")
    public final TextWithOneIconElement subTitle;

    @SerializedName("weight")
    public final Float weight;

    public final BottomButtonElement copy(Action action, Background background, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, Float f, String str, List<TextElement> list, boolean z, String str2, String str3, Long l) {
        return new BottomButtonElement(action, background, textWithOneIconElement, textWithOneIconElement2, f, str, list, z, str2, str3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomButtonElement)) {
            return false;
        }
        BottomButtonElement bottomButtonElement = (BottomButtonElement) obj;
        return Intrinsics.areEqual(this.action, bottomButtonElement.action) && Intrinsics.areEqual(this.background, bottomButtonElement.background) && Intrinsics.areEqual(this.mainTitle, bottomButtonElement.mainTitle) && Intrinsics.areEqual(this.subTitle, bottomButtonElement.subTitle) && Intrinsics.areEqual((Object) this.weight, (Object) bottomButtonElement.weight) && Intrinsics.areEqual(this.statusId, bottomButtonElement.statusId) && Intrinsics.areEqual(this.states, bottomButtonElement.states) && this.displayAsCountDown == bottomButtonElement.displayAsCountDown && Intrinsics.areEqual(this.countDownTemplate, bottomButtonElement.countDownTemplate) && Intrinsics.areEqual(this.clickMaskColor, bottomButtonElement.clickMaskColor) && Intrinsics.areEqual(this.intervalTime, bottomButtonElement.intervalTime);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Background background = this.background;
        int iHashCode2 = (iHashCode + (background == null ? 0 : background.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement = this.mainTitle;
        int iHashCode3 = (iHashCode2 + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.subTitle;
        int iHashCode4 = (iHashCode3 + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31;
        Float f = this.weight;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.statusId;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<TextElement> list = this.states;
        int iHashCode7 = (((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + (this.displayAsCountDown ? 1231 : 1237)) * 31;
        String str2 = this.countDownTemplate;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickMaskColor;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.intervalTime;
        return iHashCode9 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "BottomButtonElement(action=" + this.action + ", background=" + this.background + ", mainTitle=" + this.mainTitle + ", subTitle=" + this.subTitle + ", weight=" + this.weight + ", statusId=" + this.statusId + ", states=" + this.states + ", displayAsCountDown=" + this.displayAsCountDown + ", countDownTemplate=" + this.countDownTemplate + ", clickMaskColor=" + this.clickMaskColor + ", intervalTime=" + this.intervalTime + ')';
    }

    public final Action getAction() {
        return this.action;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final String getClickMaskColor() {
        return this.clickMaskColor;
    }

    public final String getCountDownTemplate() {
        return this.countDownTemplate;
    }

    public final boolean getDisplayAsCountDown() {
        return this.displayAsCountDown;
    }

    public final Long getIntervalTime() {
        return this.intervalTime;
    }

    public final TextWithOneIconElement getMainTitle() {
        return this.mainTitle;
    }

    public final List<TextElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final TextWithOneIconElement getSubTitle() {
        return this.subTitle;
    }

    public final Float getWeight() {
        return this.weight;
    }

    public BottomButtonElement() {
        this(null, null, null, null, Float.valueOf(1.0f), null, null, false, null, null, null);
    }

    public BottomButtonElement(Action action, Background background, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, Float f, String str, List<TextElement> list, boolean z, String str2, String str3, Long l) {
        this.action = action;
        this.background = background;
        this.mainTitle = textWithOneIconElement;
        this.subTitle = textWithOneIconElement2;
        this.weight = f;
        this.statusId = str;
        this.states = list;
        this.displayAsCountDown = z;
        this.countDownTemplate = str2;
        this.clickMaskColor = str3;
        this.intervalTime = l;
    }
}
