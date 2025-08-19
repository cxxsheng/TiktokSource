package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TlabExpandConfig {

    @SerializedName("items")
    public TlabExpandConfigItem[] items;

    public final TlabExpandConfig copy(TlabExpandConfigItem[] tlabExpandConfigItemArr) {
        return new TlabExpandConfig(tlabExpandConfigItemArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TlabExpandConfig) && Intrinsics.areEqual(this.items, ((TlabExpandConfig) obj).items);
    }

    public int hashCode() {
        TlabExpandConfigItem[] tlabExpandConfigItemArr = this.items;
        if (tlabExpandConfigItemArr == null) {
            return 0;
        }
        return Arrays.hashCode(tlabExpandConfigItemArr);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TlabExpandConfig(items=");
        sb.append(Arrays.toString(this.items));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TlabExpandConfigItem[] getItems() {
        return this.items;
    }

    public TlabExpandConfig() {
        this(null);
    }

    public final void setItems(TlabExpandConfigItem[] tlabExpandConfigItemArr) {
        this.items = tlabExpandConfigItemArr;
    }

    public TlabExpandConfig(TlabExpandConfigItem[] tlabExpandConfigItemArr) {
        this.items = tlabExpandConfigItemArr;
    }
}
