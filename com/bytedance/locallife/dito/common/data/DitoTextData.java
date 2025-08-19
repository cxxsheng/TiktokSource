package com.bytedance.locallife.dito.common.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DitoTextData implements Serializable {
    public final String color;
    public final String content;

    public final DitoTextData copy(String str, String str2) {
        return new DitoTextData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoTextData)) {
            return false;
        }
        DitoTextData ditoTextData = (DitoTextData) obj;
        return Intrinsics.areEqual(this.content, ditoTextData.content) && Intrinsics.areEqual(this.color, ditoTextData.color);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoTextData(content=");
        sb.append(this.content);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    public DitoTextData() {
        this(null, null);
    }

    public DitoTextData(String str, String str2) {
        this.content = str;
        this.color = str2;
    }
}
