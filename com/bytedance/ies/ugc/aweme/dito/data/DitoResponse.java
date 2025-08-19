package com.bytedance.ies.ugc.aweme.dito.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoResponse extends BaseResponse implements Serializable {

    @SerializedName("dito_data")
    public final DitoPage ditoPage;

    @SerializedName("total_cost")
    public final int totalCost;

    public final DitoResponse copy(DitoPage ditoPage, int i) {
        return new DitoResponse(ditoPage, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoResponse)) {
            return false;
        }
        DitoResponse ditoResponse = (DitoResponse) obj;
        return Intrinsics.areEqual(this.ditoPage, ditoResponse.ditoPage) && this.totalCost == ditoResponse.totalCost;
    }

    public int hashCode() {
        DitoPage ditoPage = this.ditoPage;
        return ((ditoPage == null ? 0 : ditoPage.hashCode()) * 31) + this.totalCost;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoResponse(ditoPage=");
        sb.append(this.ditoPage);
        sb.append(", totalCost=");
        sb.append(this.totalCost);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DitoPage getDitoPage() {
        return this.ditoPage;
    }

    public final int getTotalCost() {
        return this.totalCost;
    }

    public DitoResponse() {
        this(null, 0);
    }

    public DitoResponse(DitoPage ditoPage, int i) {
        this.ditoPage = ditoPage;
        this.totalCost = i;
    }
}
