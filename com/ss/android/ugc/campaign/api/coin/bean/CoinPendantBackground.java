package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinPendantBackground {

    @SerializedName("alpha")
    public final float alpha;

    @SerializedName("color")
    public final String color;

    public final CoinPendantBackground copy(String str, float f) {
        return new CoinPendantBackground(str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinPendantBackground)) {
            return false;
        }
        CoinPendantBackground coinPendantBackground = (CoinPendantBackground) obj;
        return Intrinsics.areEqual(this.color, coinPendantBackground.color) && Float.compare(this.alpha, coinPendantBackground.alpha) == 0;
    }

    public int hashCode() {
        String str = this.color;
        return ((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.alpha);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinPendantBackground(color=");
        sb.append(this.color);
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final String getColor() {
        return this.color;
    }

    public CoinPendantBackground() {
        this(null, 1.0f);
    }

    public CoinPendantBackground(String str, float f) {
        this.color = str;
        this.alpha = f;
    }
}
