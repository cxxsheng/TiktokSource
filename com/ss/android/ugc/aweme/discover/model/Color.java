package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Color implements Serializable {

    @SerializedName("argb_hex")
    public final String argbHex;

    public final Color copy(String str) {
        return new Color(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Color) && Intrinsics.areEqual(this.argbHex, ((Color) obj).argbHex);
    }

    public int hashCode() {
        String str = this.argbHex;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Color(argbHex=");
        sb.append(this.argbHex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArgbHex() {
        return this.argbHex;
    }

    public Color() {
        this(null);
    }

    public Color(String str) {
        this.argbHex = str;
    }
}
