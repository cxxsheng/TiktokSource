package com.ss.android.ugc.aweme.commerce.sdk.markanchor.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AggregatedTerm implements Serializable {

    @SerializedName("background")
    public final String background;

    @SerializedName("id")
    public final Long id;

    @SerializedName("prefix_text")
    public final String prefixText;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("ui_type")
    public final Long uiType;

    public final AggregatedTerm copy(Long l, Long l2, String str, String str2, String str3, String str4) {
        return new AggregatedTerm(l, l2, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregatedTerm)) {
            return false;
        }
        AggregatedTerm aggregatedTerm = (AggregatedTerm) obj;
        return Intrinsics.areEqual(this.uiType, aggregatedTerm.uiType) && Intrinsics.areEqual(this.id, aggregatedTerm.id) && Intrinsics.areEqual(this.text, aggregatedTerm.text) && Intrinsics.areEqual(this.prefixText, aggregatedTerm.prefixText) && Intrinsics.areEqual(this.textColor, aggregatedTerm.textColor) && Intrinsics.areEqual(this.background, aggregatedTerm.background);
    }

    public int hashCode() {
        Long l = this.uiType;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.id;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.prefixText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.background;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggregatedTerm(uiType=");
        sb.append(this.uiType);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", prefixText=");
        sb.append(this.prefixText);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackground() {
        return this.background;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getPrefixText() {
        return this.prefixText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Long getUiType() {
        return this.uiType;
    }

    public AggregatedTerm() {
        this(null, null, null, null, null, null);
    }

    public AggregatedTerm(Long l, Long l2, String str, String str2, String str3, String str4) {
        this.uiType = l;
        this.id = l2;
        this.text = str;
        this.prefixText = str2;
        this.textColor = str3;
        this.background = str4;
    }
}
