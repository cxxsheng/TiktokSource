package com.ss.android.ugc.aweme.shortvideo.edit.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiBiz implements Serializable {

    @SerializedName("microapp_id")
    public String microAppId;

    @SerializedName("src")
    public String src;

    public final PoiBiz copy(String str, String str2) {
        return new PoiBiz(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiBiz)) {
            return false;
        }
        PoiBiz poiBiz = (PoiBiz) obj;
        return Intrinsics.areEqual(this.src, poiBiz.src) && Intrinsics.areEqual(this.microAppId, poiBiz.microAppId);
    }

    public int hashCode() {
        String str = this.src;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.microAppId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiBiz(src=");
        sb.append(this.src);
        sb.append(", microAppId=");
        sb.append(this.microAppId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMicroAppId() {
        return this.microAppId;
    }

    public final String getSrc() {
        return this.src;
    }

    public PoiBiz() {
        this("", "");
    }

    public final void setMicroAppId(String str) {
        this.microAppId = str;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public PoiBiz(String str, String str2) {
        this.src = str;
        this.microAppId = str2;
    }
}
