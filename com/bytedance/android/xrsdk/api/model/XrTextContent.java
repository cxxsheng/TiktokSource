package com.bytedance.android.xrsdk.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class XrTextContent {

    @SerializedName("text")
    public final String text;

    public final XrTextContent copy(String str) {
        return new XrTextContent(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XrTextContent) && Intrinsics.areEqual(this.text, ((XrTextContent) obj).text);
    }

    public int hashCode() {
        String str = this.text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrTextContent(text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public XrTextContent() {
        this("");
    }

    public XrTextContent(String str) {
        this.text = str;
    }
}
