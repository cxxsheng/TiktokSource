package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SugIconText implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_size")
    public final String contentSize;

    @SerializedName("corner")
    public final Integer corner;

    @SerializedName("text_color")
    public final String textColor;

    public final SugIconText copy(String str, String str2, Integer num, String str3, String str4) {
        return new SugIconText(str, str2, num, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SugIconText)) {
            return false;
        }
        SugIconText sugIconText = (SugIconText) obj;
        return Intrinsics.areEqual(this.backgroundColor, sugIconText.backgroundColor) && Intrinsics.areEqual(this.textColor, sugIconText.textColor) && Intrinsics.areEqual(this.corner, sugIconText.corner) && Intrinsics.areEqual(this.content, sugIconText.content) && Intrinsics.areEqual(this.contentSize, sugIconText.contentSize);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.corner;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentSize;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SugIconText(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", corner=");
        sb.append(this.corner);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", contentSize=");
        sb.append(this.contentSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getContentSize() {
        return this.contentSize;
    }

    public final Integer getCorner() {
        return this.corner;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public SugIconText() {
        this(null, null, null, null, null);
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public SugIconText(String str, String str2, Integer num, String str3, String str4) {
        this.backgroundColor = str;
        this.textColor = str2;
        this.corner = num;
        this.content = str3;
        this.contentSize = str4;
    }
}
