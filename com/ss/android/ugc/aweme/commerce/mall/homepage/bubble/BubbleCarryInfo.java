package com.ss.android.ugc.aweme.commerce.mall.homepage.bubble;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BubbleCarryInfo {
    public long clickTabDismissTimestamp;
    public String enterFrom;
    public String enterMethod;
    public String enterWithToast;
    public boolean isConsumed;
    public boolean isStrongEffect;
    public String isToastShowing;
    public final Integer msgShowType;
    public String msgSubType;
    public long showTimestamp;
    public String skipUrl;
    public String strongEffectSkipUrl;
    public String toastImg;
    public String toastText;

    public final BubbleCarryInfo copy(Integer num, String str, String str2, String skipUrl, boolean z, String strongEffectSkipUrl, String enterWithToast, String msgSubType, String str3, String str4, long j, String isToastShowing, boolean z2, long j2) {
        Intrinsics.checkNotNullParameter(skipUrl, "skipUrl");
        Intrinsics.checkNotNullParameter(strongEffectSkipUrl, "strongEffectSkipUrl");
        Intrinsics.checkNotNullParameter(enterWithToast, "enterWithToast");
        Intrinsics.checkNotNullParameter(msgSubType, "msgSubType");
        Intrinsics.checkNotNullParameter(isToastShowing, "isToastShowing");
        return new BubbleCarryInfo(num, str, str2, skipUrl, z, strongEffectSkipUrl, enterWithToast, msgSubType, str3, str4, j, isToastShowing, z2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleCarryInfo)) {
            return false;
        }
        BubbleCarryInfo bubbleCarryInfo = (BubbleCarryInfo) obj;
        return Intrinsics.areEqual(this.msgShowType, bubbleCarryInfo.msgShowType) && Intrinsics.areEqual(this.enterFrom, bubbleCarryInfo.enterFrom) && Intrinsics.areEqual(this.enterMethod, bubbleCarryInfo.enterMethod) && Intrinsics.areEqual(this.skipUrl, bubbleCarryInfo.skipUrl) && this.isStrongEffect == bubbleCarryInfo.isStrongEffect && Intrinsics.areEqual(this.strongEffectSkipUrl, bubbleCarryInfo.strongEffectSkipUrl) && Intrinsics.areEqual(this.enterWithToast, bubbleCarryInfo.enterWithToast) && Intrinsics.areEqual(this.msgSubType, bubbleCarryInfo.msgSubType) && Intrinsics.areEqual(this.toastImg, bubbleCarryInfo.toastImg) && Intrinsics.areEqual(this.toastText, bubbleCarryInfo.toastText) && this.showTimestamp == bubbleCarryInfo.showTimestamp && Intrinsics.areEqual(this.isToastShowing, bubbleCarryInfo.isToastShowing) && this.isConsumed == bubbleCarryInfo.isConsumed && this.clickTabDismissTimestamp == bubbleCarryInfo.clickTabDismissTimestamp;
    }

    public int hashCode() {
        Integer num = this.msgShowType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.enterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.skipUrl.hashCode()) * 31) + (this.isStrongEffect ? 1231 : 1237)) * 31) + this.strongEffectSkipUrl.hashCode()) * 31) + this.enterWithToast.hashCode()) * 31) + this.msgSubType.hashCode()) * 31;
        String str3 = this.toastImg;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.toastText;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j = this.showTimestamp;
        int iHashCode6 = (((iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31) + this.isToastShowing.hashCode()) * 31;
        int i = this.isConsumed ? 1231 : 1237;
        long j2 = this.clickTabDismissTimestamp;
        return ((iHashCode6 + i) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "BubbleCarryInfo(msgShowType=" + this.msgShowType + ", enterFrom=" + this.enterFrom + ", enterMethod=" + this.enterMethod + ", skipUrl=" + this.skipUrl + ", isStrongEffect=" + this.isStrongEffect + ", strongEffectSkipUrl=" + this.strongEffectSkipUrl + ", enterWithToast=" + this.enterWithToast + ", msgSubType=" + this.msgSubType + ", toastImg=" + this.toastImg + ", toastText=" + this.toastText + ", showTimestamp=" + this.showTimestamp + ", isToastShowing=" + this.isToastShowing + ", isConsumed=" + this.isConsumed + ", clickTabDismissTimestamp=" + this.clickTabDismissTimestamp + ')';
    }

    public final long getClickTabDismissTimestamp() {
        return this.clickTabDismissTimestamp;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterWithToast() {
        return this.enterWithToast;
    }

    public final Integer getMsgShowType() {
        return this.msgShowType;
    }

    public final String getMsgSubType() {
        return this.msgSubType;
    }

    public final long getShowTimestamp() {
        return this.showTimestamp;
    }

    public final String getSkipUrl() {
        return this.skipUrl;
    }

    public final String getStrongEffectSkipUrl() {
        return this.strongEffectSkipUrl;
    }

    public final String getToastImg() {
        return this.toastImg;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final boolean isConsumed() {
        return this.isConsumed;
    }

    public final boolean isStrongEffect() {
        return this.isStrongEffect;
    }

    public final String isToastShowing() {
        return this.isToastShowing;
    }

    public final boolean showRedBadge() {
        Integer num = this.msgShowType;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final void setClickTabDismissTimestamp(long j) {
        this.clickTabDismissTimestamp = j;
    }

    public final void setConsumed(boolean z) {
        this.isConsumed = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setShowTimestamp(long j) {
        this.showTimestamp = j;
    }

    public final void setStrongEffect(boolean z) {
        this.isStrongEffect = z;
    }

    public final void setToastImg(String str) {
        this.toastImg = str;
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }

    public final void setEnterWithToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterWithToast = str;
    }

    public final void setMsgSubType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.msgSubType = str;
    }

    public final void setSkipUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skipUrl = str;
    }

    public final void setStrongEffectSkipUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.strongEffectSkipUrl = str;
    }

    public final void setToastShowing(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isToastShowing = str;
    }

    public BubbleCarryInfo(Integer num, String str, String str2, String skipUrl, boolean z, String strongEffectSkipUrl, String enterWithToast, String msgSubType, String str3, String str4, long j, String isToastShowing, boolean z2, long j2) {
        Intrinsics.checkNotNullParameter(skipUrl, "skipUrl");
        Intrinsics.checkNotNullParameter(strongEffectSkipUrl, "strongEffectSkipUrl");
        Intrinsics.checkNotNullParameter(enterWithToast, "enterWithToast");
        Intrinsics.checkNotNullParameter(msgSubType, "msgSubType");
        Intrinsics.checkNotNullParameter(isToastShowing, "isToastShowing");
        this.msgShowType = num;
        this.enterFrom = str;
        this.enterMethod = str2;
        this.skipUrl = skipUrl;
        this.isStrongEffect = z;
        this.strongEffectSkipUrl = strongEffectSkipUrl;
        this.enterWithToast = enterWithToast;
        this.msgSubType = msgSubType;
        this.toastImg = str3;
        this.toastText = str4;
        this.showTimestamp = j;
        this.isToastShowing = isToastShowing;
        this.isConsumed = z2;
        this.clickTabDismissTimestamp = j2;
    }
}
