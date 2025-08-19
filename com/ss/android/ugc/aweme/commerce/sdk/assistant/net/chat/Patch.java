package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Patch {

    @SerializedName("field")
    public final String field;

    @SerializedName("op")
    public final String op;

    @SerializedName("value")
    public final String value;

    public final Patch copy(String str, String str2, String str3) {
        return new Patch(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Patch)) {
            return false;
        }
        Patch patch = (Patch) obj;
        return Intrinsics.areEqual(this.op, patch.op) && Intrinsics.areEqual(this.field, patch.field) && Intrinsics.areEqual(this.value, patch.value);
    }

    public int hashCode() {
        String str = this.op;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.field;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Patch(op=");
        sb.append(this.op);
        sb.append(", field=");
        sb.append(this.field);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getField() {
        return this.field;
    }

    public final String getOp() {
        return this.op;
    }

    public final String getValue() {
        return this.value;
    }

    public Patch() {
        this(null, null, null);
    }

    public Patch(String str, String str2, String str3) {
        this.op = str;
        this.field = str2;
        this.value = str3;
    }
}
