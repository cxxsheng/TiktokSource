package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RateDiggHint implements Serializable {

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("show_digg_hint")
    public Boolean showDiggHint;

    public final RateDiggHint copy(Boolean bool, String str) {
        return new RateDiggHint(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateDiggHint)) {
            return false;
        }
        RateDiggHint rateDiggHint = (RateDiggHint) obj;
        return Intrinsics.areEqual(this.showDiggHint, rateDiggHint.showDiggHint) && Intrinsics.areEqual(this.hintText, rateDiggHint.hintText);
    }

    public int hashCode() {
        Boolean bool = this.showDiggHint;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.hintText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateDiggHint(showDiggHint=");
        sb.append(this.showDiggHint);
        sb.append(", hintText=");
        sb.append(this.hintText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final Boolean getShowDiggHint() {
        return this.showDiggHint;
    }

    public RateDiggHint() {
        this(Boolean.FALSE, "");
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setShowDiggHint(Boolean bool) {
        this.showDiggHint = bool;
    }

    public RateDiggHint(Boolean bool, String str) {
        this.showDiggHint = bool;
        this.hintText = str;
    }
}
