package com.ss.android.ugc.aweme.search.common.result.recreate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecreateParam implements Serializable {

    @SerializedName("page_hash_code")
    public int pageHashCode;

    @SerializedName("tab_type")
    public String tabType;

    public final RecreateParam copy(int i, String str) {
        return new RecreateParam(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecreateParam)) {
            return false;
        }
        RecreateParam recreateParam = (RecreateParam) obj;
        return this.pageHashCode == recreateParam.pageHashCode && Intrinsics.areEqual(this.tabType, recreateParam.tabType);
    }

    public int hashCode() {
        int i = this.pageHashCode * 31;
        String str = this.tabType;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecreateParam(pageHashCode=");
        sb.append(this.pageHashCode);
        sb.append(", tabType=");
        sb.append(this.tabType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getPageHashCode() {
        return this.pageHashCode;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public RecreateParam() {
        this(0, null);
    }

    public final void setPageHashCode(int i) {
        this.pageHashCode = i;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }

    public RecreateParam(int i, String str) {
        this.pageHashCode = i;
        this.tabType = str;
    }
}
