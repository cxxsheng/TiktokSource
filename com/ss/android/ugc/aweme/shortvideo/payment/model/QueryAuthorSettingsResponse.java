package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QueryAuthorSettingsResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public final String data;

    public final QueryAuthorSettingsResponse copy(String str) {
        return new QueryAuthorSettingsResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QueryAuthorSettingsResponse) && Intrinsics.areEqual(this.data, ((QueryAuthorSettingsResponse) obj).data);
    }

    public int hashCode() {
        String str = this.data;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryAuthorSettingsResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public QueryAuthorSettingsResponse(String str) {
        this.data = str;
    }
}
