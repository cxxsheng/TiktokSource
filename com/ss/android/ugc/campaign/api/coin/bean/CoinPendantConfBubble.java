package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfBubble {

    @SerializedName("background_is_gradient")
    public final Boolean backgroundIsGradient;

    @SerializedName("bubble_margin_end")
    public final Integer bubbleMarginEnd;

    @SerializedName("bubble_margin_start")
    public final Integer bubbleMarginStart;

    @SerializedName("bubble_show_seconds")
    public Integer bubbleShowSeconds;

    @SerializedName("bubble_style")
    public final String bubbleStyle;

    @SerializedName("sub_title")
    public final CoinPendantConfText bubbleSubTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final CoinPendantConfText bubbleTitle;

    @SerializedName("bubble_url")
    public final String bubbleUrl;

    @SerializedName("need_request_when_dismiss")
    public Boolean needRequestWhenDismiss;

    @SerializedName("bubble_remind_icon")
    public final CoinPendantExtendRemindIcon remindIcon;

    @SerializedName("show_delay_millisecond")
    public final Integer showDelayMillisecond;

    @SerializedName("title_sub_space")
    public final Integer titleSubSpace;

    public final CoinPendantConfBubble copy(Boolean bool, CoinPendantConfText coinPendantConfText, CoinPendantConfText coinPendantConfText2, Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5, Boolean bool2, CoinPendantExtendRemindIcon coinPendantExtendRemindIcon, String str2) {
        return new CoinPendantConfBubble(bool, coinPendantConfText, coinPendantConfText2, num, num2, num3, str, num4, num5, bool2, coinPendantExtendRemindIcon, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfBubble)) {
            return false;
        }
        CoinPendantConfBubble coinPendantConfBubble = (CoinPendantConfBubble) obj;
        return Intrinsics.areEqual(this.backgroundIsGradient, coinPendantConfBubble.backgroundIsGradient) && Intrinsics.areEqual(this.bubbleTitle, coinPendantConfBubble.bubbleTitle) && Intrinsics.areEqual(this.bubbleSubTitle, coinPendantConfBubble.bubbleSubTitle) && Intrinsics.areEqual(this.titleSubSpace, coinPendantConfBubble.titleSubSpace) && Intrinsics.areEqual(this.bubbleMarginStart, coinPendantConfBubble.bubbleMarginStart) && Intrinsics.areEqual(this.bubbleMarginEnd, coinPendantConfBubble.bubbleMarginEnd) && Intrinsics.areEqual(this.bubbleUrl, coinPendantConfBubble.bubbleUrl) && Intrinsics.areEqual(this.bubbleShowSeconds, coinPendantConfBubble.bubbleShowSeconds) && Intrinsics.areEqual(this.showDelayMillisecond, coinPendantConfBubble.showDelayMillisecond) && Intrinsics.areEqual(this.needRequestWhenDismiss, coinPendantConfBubble.needRequestWhenDismiss) && Intrinsics.areEqual(this.remindIcon, coinPendantConfBubble.remindIcon) && Intrinsics.areEqual(this.bubbleStyle, coinPendantConfBubble.bubbleStyle);
    }

    public int hashCode() {
        Boolean bool = this.backgroundIsGradient;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        CoinPendantConfText coinPendantConfText = this.bubbleTitle;
        int iHashCode2 = (iHashCode + (coinPendantConfText == null ? 0 : coinPendantConfText.hashCode())) * 31;
        CoinPendantConfText coinPendantConfText2 = this.bubbleSubTitle;
        int iHashCode3 = (iHashCode2 + (coinPendantConfText2 == null ? 0 : coinPendantConfText2.hashCode())) * 31;
        Integer num = this.titleSubSpace;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bubbleMarginStart;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.bubbleMarginEnd;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.bubbleUrl;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num4 = this.bubbleShowSeconds;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.showDelayMillisecond;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool2 = this.needRequestWhenDismiss;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        CoinPendantExtendRemindIcon coinPendantExtendRemindIcon = this.remindIcon;
        int iHashCode11 = (iHashCode10 + (coinPendantExtendRemindIcon == null ? 0 : coinPendantExtendRemindIcon.hashCode())) * 31;
        String str2 = this.bubbleStyle;
        return iHashCode11 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Boolean getBackgroundIsGradient() {
        return this.backgroundIsGradient;
    }

    public final Integer getBubbleMarginEnd() {
        return this.bubbleMarginEnd;
    }

    public final Integer getBubbleMarginStart() {
        return this.bubbleMarginStart;
    }

    public final Integer getBubbleShowSeconds() {
        return this.bubbleShowSeconds;
    }

    public final String getBubbleStyle() {
        return this.bubbleStyle;
    }

    public final CoinPendantConfText getBubbleSubTitle() {
        return this.bubbleSubTitle;
    }

    public final CoinPendantConfText getBubbleTitle() {
        return this.bubbleTitle;
    }

    public final String getBubbleUrl() {
        return this.bubbleUrl;
    }

    public final Boolean getNeedRequestWhenDismiss() {
        return this.needRequestWhenDismiss;
    }

    public final CoinPendantExtendRemindIcon getRemindIcon() {
        return this.remindIcon;
    }

    public final Integer getShowDelayMillisecond() {
        return this.showDelayMillisecond;
    }

    public final Integer getTitleSubSpace() {
        return this.titleSubSpace;
    }

    public CoinPendantConfBubble() {
        this(Boolean.FALSE, null, null, 0, 0, 0, null, null, 0, Boolean.FALSE, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfBubble(backgroundIsGradient=");
        sb.append(this.backgroundIsGradient);
        sb.append(", bubbleTitle=");
        sb.append(this.bubbleTitle);
        sb.append(", bubbleSubTitle=");
        sb.append(this.bubbleSubTitle);
        sb.append(", titleSubSpace=");
        sb.append(this.titleSubSpace);
        sb.append(", bubbleMarginStart=");
        sb.append(this.bubbleMarginStart);
        sb.append(", bubbleMarginEnd=");
        sb.append(this.bubbleMarginEnd);
        sb.append(", bubbleUrl=");
        sb.append(this.bubbleUrl);
        sb.append(", bubbleShowSeconds=");
        sb.append(this.bubbleShowSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBubbleShowSeconds(Integer num) {
        this.bubbleShowSeconds = num;
    }

    public final void setNeedRequestWhenDismiss(Boolean bool) {
        this.needRequestWhenDismiss = bool;
    }

    public CoinPendantConfBubble(Boolean bool, CoinPendantConfText coinPendantConfText, CoinPendantConfText coinPendantConfText2, Integer num, Integer num2, Integer num3, String str, Integer num4, Integer num5, Boolean bool2, CoinPendantExtendRemindIcon coinPendantExtendRemindIcon, String str2) {
        this.backgroundIsGradient = bool;
        this.bubbleTitle = coinPendantConfText;
        this.bubbleSubTitle = coinPendantConfText2;
        this.titleSubSpace = num;
        this.bubbleMarginStart = num2;
        this.bubbleMarginEnd = num3;
        this.bubbleUrl = str;
        this.bubbleShowSeconds = num4;
        this.showDelayMillisecond = num5;
        this.needRequestWhenDismiss = bool2;
        this.remindIcon = coinPendantExtendRemindIcon;
        this.bubbleStyle = str2;
    }
}
