package com.bytedance.classroom.hostapi.dependency.network;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NameValuePair implements Cloneable, Serializable {
    public final String name;
    public final String value;

    public final NameValuePair copy(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new NameValuePair(name, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NameValuePair)) {
            return false;
        }
        NameValuePair nameValuePair = (NameValuePair) obj;
        return Intrinsics.areEqual(this.name, nameValuePair.name) && Intrinsics.areEqual(this.value, nameValuePair.value);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NameValuePair(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public Object clone() {
        return super.clone();
    }

    public NameValuePair(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = str;
    }
}
