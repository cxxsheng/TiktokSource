package com.bytedance.ies.ui_for_d.downlaod;

import X.C18ED;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DefaultRes implements Serializable {

    @SerializedName("category_key")
    public String categoryKey;

    @SerializedName("info")
    public C18ED resInfo;

    public final DefaultRes copy(String str, C18ED c18ed) {
        return new DefaultRes(str, c18ed);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultRes)) {
            return false;
        }
        DefaultRes defaultRes = (DefaultRes) obj;
        return Intrinsics.areEqual(this.categoryKey, defaultRes.categoryKey) && Intrinsics.areEqual(this.resInfo, defaultRes.resInfo);
    }

    public int hashCode() {
        String str = this.categoryKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C18ED c18ed = this.resInfo;
        return iHashCode + (c18ed != null ? c18ed.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultRes(categoryKey=");
        sb.append(this.categoryKey);
        sb.append(", resInfo=");
        sb.append(this.resInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCategoryKey() {
        return this.categoryKey;
    }

    public final C18ED getResInfo() {
        return this.resInfo;
    }

    public DefaultRes() {
        this("", new C18ED(0, "", 0, ""));
    }

    public final void setCategoryKey(String str) {
        this.categoryKey = str;
    }

    public final void setResInfo(C18ED c18ed) {
        this.resInfo = c18ed;
    }

    public DefaultRes(String str, C18ED c18ed) {
        this.categoryKey = str;
        this.resInfo = c18ed;
    }
}
