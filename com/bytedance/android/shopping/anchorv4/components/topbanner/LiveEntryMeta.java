package com.bytedance.android.shopping.anchorv4.components.topbanner;

import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LiveEntryMeta implements Serializable {
    public String itemId;

    @SerializedName("log_extras")
    public final String logExtras;

    @SerializedName("schema")
    public final String schema;

    public final LiveEntryMeta copy(String str, String str2, String str3) {
        return new LiveEntryMeta(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveEntryMeta)) {
            return false;
        }
        LiveEntryMeta liveEntryMeta = (LiveEntryMeta) obj;
        return Intrinsics.areEqual(this.logExtras, liveEntryMeta.logExtras) && Intrinsics.areEqual(this.schema, liveEntryMeta.schema) && Intrinsics.areEqual(this.itemId, liveEntryMeta.itemId);
    }

    public int hashCode() {
        String str = this.logExtras;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEntryMeta(logExtras=");
        sb.append(this.logExtras);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLogExtras() {
        return this.logExtras;
    }

    public final String getSchema() {
        return this.schema;
    }

    public LiveEntryMeta() {
        this(null, null, null);
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final LiveEntryMeta fillCommonMeta(CommonMeta commonMeta) {
        String itemId;
        if (commonMeta != null) {
            itemId = commonMeta.getItemId();
        } else {
            itemId = null;
        }
        this.itemId = itemId;
        return this;
    }

    public LiveEntryMeta(String str, String str2, String str3) {
        this.logExtras = str;
        this.schema = str2;
        this.itemId = str3;
    }
}
