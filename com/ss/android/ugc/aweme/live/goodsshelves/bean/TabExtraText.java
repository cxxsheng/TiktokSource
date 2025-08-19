package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TabExtraText implements Serializable {

    @SerializedName("empty_tip")
    public final String emptyTip;

    public final TabExtraText copy(String str) {
        return new TabExtraText(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TabExtraText) && Intrinsics.areEqual(this.emptyTip, ((TabExtraText) obj).emptyTip);
    }

    public int hashCode() {
        String str = this.emptyTip;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabExtraText(emptyTip=");
        sb.append(this.emptyTip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEmptyTip() {
        return this.emptyTip;
    }

    public TabExtraText() {
        this(null);
    }

    public TabExtraText(String str) {
        this.emptyTip = str;
    }
}
