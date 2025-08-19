package com.ss.android.ugc.aweme.goldbooster_api.innerpush.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LongLinkStationLetterTextConfig {

    @SerializedName("color")
    public final String color;

    @SerializedName("value")
    public final String value;

    public final LongLinkStationLetterTextConfig copy(String str, String str2) {
        return new LongLinkStationLetterTextConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongLinkStationLetterTextConfig)) {
            return false;
        }
        LongLinkStationLetterTextConfig longLinkStationLetterTextConfig = (LongLinkStationLetterTextConfig) obj;
        return Intrinsics.areEqual(this.value, longLinkStationLetterTextConfig.value) && Intrinsics.areEqual(this.color, longLinkStationLetterTextConfig.color);
    }

    public int hashCode() {
        String str = this.value;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongLinkStationLetterTextConfig(value=");
        sb.append(this.value);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getValue() {
        return this.value;
    }

    public LongLinkStationLetterTextConfig() {
        this("", "");
    }

    public LongLinkStationLetterTextConfig(String str, String str2) {
        this.value = str;
        this.color = str2;
    }
}
