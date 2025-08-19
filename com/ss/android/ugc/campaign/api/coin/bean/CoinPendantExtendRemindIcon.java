package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantExtendRemindIcon {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("need_bold")
    public final Boolean needBold;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    public final CoinPendantExtendRemindIcon copy(String str, String str2, Integer num, String str3, Boolean bool) {
        return new CoinPendantExtendRemindIcon(str, str2, num, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantExtendRemindIcon)) {
            return false;
        }
        CoinPendantExtendRemindIcon coinPendantExtendRemindIcon = (CoinPendantExtendRemindIcon) obj;
        return Intrinsics.areEqual(this.bgColor, coinPendantExtendRemindIcon.bgColor) && Intrinsics.areEqual(this.content, coinPendantExtendRemindIcon.content) && Intrinsics.areEqual(this.textSize, coinPendantExtendRemindIcon.textSize) && Intrinsics.areEqual(this.textColor, coinPendantExtendRemindIcon.textColor) && Intrinsics.areEqual(this.needBold, coinPendantExtendRemindIcon.needBold);
    }

    public int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.textSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.needBold;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantExtendRemindIcon(bgColor=");
        sb.append(this.bgColor);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", needBold=");
        sb.append(this.needBold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getContent() {
        return this.content;
    }

    public final Boolean getNeedBold() {
        return this.needBold;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public CoinPendantExtendRemindIcon() {
        this(null, null, 14, null, Boolean.FALSE);
    }

    public CoinPendantExtendRemindIcon(String str, String str2, Integer num, String str3, Boolean bool) {
        this.bgColor = str;
        this.content = str2;
        this.textSize = num;
        this.textColor = str3;
        this.needBold = bool;
    }
}
