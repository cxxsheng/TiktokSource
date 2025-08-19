package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ImpressionItem {

    @SerializedName("id")
    public final String id;

    @SerializedName("type")
    public final int type;

    public final ImpressionItem copy(int i, String str) {
        return new ImpressionItem(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImpressionItem)) {
            return false;
        }
        ImpressionItem impressionItem = (ImpressionItem) obj;
        return this.type == impressionItem.type && Intrinsics.areEqual(this.id, impressionItem.id);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.id;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionItem(type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
    }

    public ImpressionItem() {
        this(0, "");
    }

    public ImpressionItem(int i, String str) {
        this.type = i;
        this.id = str;
    }
}
