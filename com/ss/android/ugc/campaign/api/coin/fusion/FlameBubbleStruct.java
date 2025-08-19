package com.ss.android.ugc.campaign.api.coin.fusion;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FlameBubbleStruct {

    @SerializedName("defer_time")
    public final long duration;

    @SerializedName("sub_text")
    public final String subText;

    @SerializedName("text")
    public final String text;

    public final FlameBubbleStruct copy(String str, String str2, long j) {
        return new FlameBubbleStruct(str, str2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlameBubbleStruct)) {
            return false;
        }
        FlameBubbleStruct flameBubbleStruct = (FlameBubbleStruct) obj;
        return Intrinsics.areEqual(this.text, flameBubbleStruct.text) && Intrinsics.areEqual(this.subText, flameBubbleStruct.subText) && this.duration == flameBubbleStruct.duration;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subText;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.duration;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlameBubbleStruct(text=");
        sb.append(this.text);
        sb.append(", subText=");
        sb.append(this.subText);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getText() {
        return this.text;
    }

    public FlameBubbleStruct(String str, String str2, long j) {
        this.text = str;
        this.subText = str2;
        this.duration = j;
    }
}
