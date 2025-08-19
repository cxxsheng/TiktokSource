package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EntryType implements Serializable {

    @SerializedName("entry_content")
    public final String entryContent;

    @SerializedName("type")
    public final Integer type;

    public final EntryType copy(Integer num, String str) {
        return new EntryType(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryType)) {
            return false;
        }
        EntryType entryType = (EntryType) obj;
        return Intrinsics.areEqual(this.type, entryType.type) && Intrinsics.areEqual(this.entryContent, entryType.entryContent);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.entryContent;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntryType(type=");
        sb.append(this.type);
        sb.append(", entryContent=");
        sb.append(this.entryContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEntryContent() {
        return this.entryContent;
    }

    public final Integer getType() {
        return this.type;
    }

    public EntryType() {
        this(null, null);
    }

    public EntryType(Integer num, String str) {
        this.type = num;
        this.entryContent = str;
    }
}
