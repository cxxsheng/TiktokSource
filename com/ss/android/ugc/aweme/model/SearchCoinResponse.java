package com.ss.android.ugc.aweme.model;

import X.C1166630gM6;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchCoinResponse {

    @SerializedName("search_status")
    public final int LIZ;

    @SerializedName("search_excitation_info")
    public final C1166630gM6 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchCoinResponse)) {
            return false;
        }
        SearchCoinResponse searchCoinResponse = (SearchCoinResponse) obj;
        return this.LIZ == searchCoinResponse.LIZ && Intrinsics.areEqual(this.LIZIZ, searchCoinResponse.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1166630gM6 c1166630gM6 = this.LIZIZ;
        return i + (c1166630gM6 == null ? 0 : c1166630gM6.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCoinResponse(searchStatus=");
        sb.append(this.LIZ);
        sb.append(", searchTaskModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getSearchStatus() {
        return this.LIZ;
    }

    public final C1166630gM6 getSearchTaskModel() {
        return this.LIZIZ;
    }

    public SearchCoinResponse() {
        this(0, null);
    }

    public SearchCoinResponse(int i, C1166630gM6 c1166630gM6) {
        this.LIZ = i;
        this.LIZIZ = c1166630gM6;
    }
}
