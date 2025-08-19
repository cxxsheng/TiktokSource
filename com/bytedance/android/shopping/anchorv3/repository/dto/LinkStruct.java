package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LinkStruct implements Serializable {

    @SerializedName("key")
    public final String key;

    @SerializedName("link")
    public final String link;

    public final LinkStruct copy(String str, String str2) {
        return new LinkStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkStruct)) {
            return false;
        }
        LinkStruct linkStruct = (LinkStruct) obj;
        return Intrinsics.areEqual(this.key, linkStruct.key) && Intrinsics.areEqual(this.link, linkStruct.link);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.link;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkStruct(key=");
        sb.append(this.key);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLink() {
        return this.link;
    }

    public LinkStruct() {
        this(null, null);
    }

    public LinkStruct(String str, String str2) {
        this.key = str;
        this.link = str2;
    }
}
