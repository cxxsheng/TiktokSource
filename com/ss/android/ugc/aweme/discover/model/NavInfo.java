package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NavInfo {

    @SerializedName("live_icon_end_color")
    public String liveIconEndColor;

    @SerializedName("live_icon_start_color")
    public String liveIconStartColor;

    @SerializedName("live_text")
    public String liveText;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavInfo)) {
            return false;
        }
        NavInfo navInfo = (NavInfo) obj;
        return Intrinsics.areEqual(this.text, navInfo.text) && Intrinsics.areEqual(this.liveText, navInfo.liveText) && Intrinsics.areEqual(this.liveIconStartColor, navInfo.liveIconStartColor) && Intrinsics.areEqual(this.liveIconEndColor, navInfo.liveIconEndColor) && Intrinsics.areEqual(this.schema, navInfo.schema);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.liveText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.liveIconStartColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.liveIconEndColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.schema;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavInfo(text=");
        sb.append(this.text);
        sb.append(", liveText=");
        sb.append(this.liveText);
        sb.append(", liveIconStartColor=");
        sb.append(this.liveIconStartColor);
        sb.append(", liveIconEndColor=");
        sb.append(this.liveIconEndColor);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public NavInfo() {
        this("", "", "", "", "");
    }

    public NavInfo(String str, String str2, String str3, String str4, String str5) {
        this.text = str;
        this.liveText = str2;
        this.liveIconStartColor = str3;
        this.liveIconEndColor = str4;
        this.schema = str5;
    }
}
