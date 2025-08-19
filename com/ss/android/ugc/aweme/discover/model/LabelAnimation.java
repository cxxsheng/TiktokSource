package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LabelAnimation implements Serializable {

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final String type;

    public final LabelAnimation copy(String str, String str2, Long l, String str3) {
        return new LabelAnimation(str, str2, l, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelAnimation)) {
            return false;
        }
        LabelAnimation labelAnimation = (LabelAnimation) obj;
        return Intrinsics.areEqual(this.type, labelAnimation.type) && Intrinsics.areEqual(this.text, labelAnimation.text) && Intrinsics.areEqual(this.duration, labelAnimation.duration) && Intrinsics.areEqual(this.schema, labelAnimation.schema);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.duration;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelAnimation(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public LabelAnimation() {
        this("", "", 0L, null);
    }

    public LabelAnimation(String str, String str2, Long l, String str3) {
        this.type = str;
        this.text = str2;
        this.duration = l;
        this.schema = str3;
    }
}
