package com.ss.android.ugc.aweme.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DislikeReason {

    @SerializedName("id")
    public String id;

    @SerializedName("text")
    public String text;

    public final DislikeReason copy(String str, String str2) {
        return new DislikeReason(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DislikeReason)) {
            return false;
        }
        DislikeReason dislikeReason = (DislikeReason) obj;
        return Intrinsics.areEqual(this.id, dislikeReason.id) && Intrinsics.areEqual(this.text, dislikeReason.text);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeReason(id=");
        sb.append(this.id);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public DislikeReason() {
        this(null, null);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public DislikeReason(String str, String str2) {
        this.id = str;
        this.text = str2;
    }
}
