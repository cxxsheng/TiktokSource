package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchSuggestWordDataParams {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String reason;

    public final SearchSuggestWordDataParams copy(String str) {
        return new SearchSuggestWordDataParams(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchSuggestWordDataParams) && Intrinsics.areEqual(this.reason, ((SearchSuggestWordDataParams) obj).reason);
    }

    public int hashCode() {
        String str = this.reason;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSuggestWordDataParams(reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getReason() {
        return this.reason;
    }

    public SearchSuggestWordDataParams() {
        this(null);
    }

    public SearchSuggestWordDataParams(String str) {
        this.reason = str;
    }
}
