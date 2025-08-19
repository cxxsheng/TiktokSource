package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantConfText {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_tpl")
    public final JsonElement contentTpl;

    @SerializedName("has_arrow")
    public final Boolean hasArrow;

    @SerializedName("need_bold")
    public final Boolean needBold;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    public final CoinPendantConfText copy(String str, Integer num, String str2, Boolean bool, Boolean bool2, JsonElement jsonElement) {
        return new CoinPendantConfText(str, num, str2, bool, bool2, jsonElement);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantConfText)) {
            return false;
        }
        CoinPendantConfText coinPendantConfText = (CoinPendantConfText) obj;
        return Intrinsics.areEqual(this.content, coinPendantConfText.content) && Intrinsics.areEqual(this.textSize, coinPendantConfText.textSize) && Intrinsics.areEqual(this.textColor, coinPendantConfText.textColor) && Intrinsics.areEqual(this.hasArrow, coinPendantConfText.hasArrow) && Intrinsics.areEqual(this.needBold, coinPendantConfText.needBold) && Intrinsics.areEqual(this.contentTpl, coinPendantConfText.contentTpl);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.textSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.hasArrow;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.needBold;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        JsonElement jsonElement = this.contentTpl;
        return iHashCode5 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String getContent() {
        return this.content;
    }

    public final JsonElement getContentTpl() {
        return this.contentTpl;
    }

    public final Boolean getHasArrow() {
        return this.hasArrow;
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

    public CoinPendantConfText() {
        this(null, 14, null, Boolean.FALSE, Boolean.FALSE, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantConfText(content=");
        sb.append(this.content);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", hasArrow=");
        sb.append(this.hasArrow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public CoinPendantConfText(String str, Integer num, String str2, Boolean bool, Boolean bool2, JsonElement jsonElement) {
        this.content = str;
        this.textSize = num;
        this.textColor = str2;
        this.hasArrow = bool;
        this.needBold = bool2;
        this.contentTpl = jsonElement;
    }
}
