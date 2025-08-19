package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AttrItem implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final AttrItem copy(String str, String str2) {
        return new AttrItem(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttrItem)) {
            return false;
        }
        AttrItem attrItem = (AttrItem) obj;
        return Intrinsics.areEqual(this.title, attrItem.title) && Intrinsics.areEqual(this.desc, attrItem.desc);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AttrItem(title=");
        sb.append(this.title);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getTitle() {
        return this.title;
    }

    public AttrItem() {
        this(null, null);
    }

    public AttrItem(String str, String str2) {
        this.title = str;
        this.desc = str2;
    }
}
