package com.bytedance.ies.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CheckContent implements Serializable {

    @SerializedName("tips")
    public final String tips;

    public final CheckContent copy(String str) {
        return new CheckContent(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CheckContent) && Intrinsics.areEqual(this.tips, ((CheckContent) obj).tips);
    }

    public int hashCode() {
        String str = this.tips;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckContent(tips=");
        sb.append(this.tips);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTips() {
        return this.tips;
    }

    public CheckContent(String str) {
        this.tips = str;
    }
}
