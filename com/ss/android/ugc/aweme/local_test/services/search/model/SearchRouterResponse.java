package com.ss.android.ugc.aweme.local_test.services.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchRouterResponse implements Serializable {

    @SerializedName("data")
    public final Set<String> data;

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final Integer statusCode;

    public final SearchRouterResponse copy(Set<String> set, Integer num, String str) {
        return new SearchRouterResponse(set, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchRouterResponse)) {
            return false;
        }
        SearchRouterResponse searchRouterResponse = (SearchRouterResponse) obj;
        return Intrinsics.areEqual(this.data, searchRouterResponse.data) && Intrinsics.areEqual(this.statusCode, searchRouterResponse.statusCode) && Intrinsics.areEqual(this.message, searchRouterResponse.message);
    }

    public int hashCode() {
        Set<String> set = this.data;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.message;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRouterResponse(data=");
        sb.append(this.data);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public SearchRouterResponse() {
        this(null, null, null);
    }

    public final boolean isSuccess() {
        Integer num = this.statusCode;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public SearchRouterResponse(Set<String> set, Integer num, String str) {
        this.data = set;
        this.statusCode = num;
        this.message = str;
    }
}
