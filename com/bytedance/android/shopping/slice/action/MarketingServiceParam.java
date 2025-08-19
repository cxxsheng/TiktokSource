package com.bytedance.android.shopping.slice.action;

import X.C0D15;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MarketingServiceParam implements Serializable {
    public static final C0D15 Companion = new Object() { // from class: X.0D15
    };

    @SerializedName("page_data")
    public final String pageData;

    public final MarketingServiceParam copy(String str) {
        return new MarketingServiceParam(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MarketingServiceParam) && Intrinsics.areEqual(this.pageData, ((MarketingServiceParam) obj).pageData);
    }

    public int hashCode() {
        String str = this.pageData;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingServiceParam(pageData=");
        sb.append(this.pageData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPageData() {
        return this.pageData;
    }

    public MarketingServiceParam(String str) {
        this.pageData = str;
    }
}
