package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Item {

    @SerializedName("bundle")
    public final String bundle;

    @SerializedName("channel")
    public final String channel;

    @SerializedName("inject_schema")
    public final Boolean injectSchema;

    public final Item copy(String str, String str2, Boolean bool) {
        return new Item(str, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        return Intrinsics.areEqual(this.channel, item.channel) && Intrinsics.areEqual(this.bundle, item.bundle) && Intrinsics.areEqual(this.injectSchema, item.injectSchema);
    }

    public int hashCode() {
        String str = this.channel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bundle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.injectSchema;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(channel=");
        sb.append(this.channel);
        sb.append(", bundle=");
        sb.append(this.bundle);
        sb.append(", injectSchema=");
        sb.append(this.injectSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final Boolean getInjectSchema() {
        return this.injectSchema;
    }

    public Item() {
        this("", "", Boolean.TRUE);
    }

    public Item(String str, String str2, Boolean bool) {
        this.channel = str;
        this.bundle = str2;
        this.injectSchema = bool;
    }
}
