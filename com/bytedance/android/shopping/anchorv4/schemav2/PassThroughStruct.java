package com.bytedance.android.shopping.anchorv4.schemav2;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PassThroughStruct implements Serializable {

    @SerializedName("data")
    public final String data;

    @SerializedName("to")
    public final List<String> to;

    public final PassThroughStruct copy(List<String> list, String str) {
        return new PassThroughStruct(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PassThroughStruct)) {
            return false;
        }
        PassThroughStruct passThroughStruct = (PassThroughStruct) obj;
        return Intrinsics.areEqual(this.to, passThroughStruct.to) && Intrinsics.areEqual(this.data, passThroughStruct.data);
    }

    public int hashCode() {
        List<String> list = this.to;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.data;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PassThroughStruct(to=");
        sb.append(this.to);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final List<String> getTo() {
        return this.to;
    }

    public PassThroughStruct() {
        this(null, null);
    }

    public PassThroughStruct(List<String> list, String str) {
        this.to = list;
        this.data = str;
    }
}
