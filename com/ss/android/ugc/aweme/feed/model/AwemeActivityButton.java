package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AwemeActivityButton implements Serializable {

    @SerializedName("color")
    public final String color;

    @SerializedName("label")
    public final String label;

    public final AwemeActivityButton copy(String str, String str2) {
        return new AwemeActivityButton(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeActivityButton)) {
            return false;
        }
        AwemeActivityButton awemeActivityButton = (AwemeActivityButton) obj;
        return Intrinsics.areEqual(this.label, awemeActivityButton.label) && Intrinsics.areEqual(this.color, awemeActivityButton.color);
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeActivityButton(label=");
        sb.append(this.label);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getLabel() {
        return this.label;
    }

    public AwemeActivityButton() {
        this(null, null);
    }

    public AwemeActivityButton(String str, String str2) {
        this.label = str;
        this.color = str2;
    }
}
