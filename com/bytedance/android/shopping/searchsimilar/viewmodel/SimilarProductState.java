package com.bytedance.android.shopping.searchsimilar.viewmodel;

import X.C0DE8;
import com.bytedance.android.shopping.searchsimilar.model.ProductFrame;
import com.bytedance.android.shopping.searchsimilar.model.SortRuleInfo;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimilarProductState implements State {
    public final boolean hasMore;
    public final boolean isInitializeLoadingSuccess;
    public final boolean isLoadingError;
    public final boolean isLoadingMore;
    public final boolean isNoData;
    public final boolean isRefreshLoad;
    public final List<ProductFrame> productFrameList;
    public final List<C0DE8> similarProductList;
    public final List<SortRuleInfo> sortRuleList;

    public final SimilarProductState copy(boolean z, boolean z2, boolean z3, List<C0DE8> similarProductList, List<ProductFrame> list, List<SortRuleInfo> list2, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(similarProductList, "similarProductList");
        return new SimilarProductState(z, z2, z3, similarProductList, list, list2, z4, z5, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarProductState)) {
            return false;
        }
        SimilarProductState similarProductState = (SimilarProductState) obj;
        return this.isLoadingMore == similarProductState.isLoadingMore && this.hasMore == similarProductState.hasMore && this.isInitializeLoadingSuccess == similarProductState.isInitializeLoadingSuccess && Intrinsics.areEqual(this.similarProductList, similarProductState.similarProductList) && Intrinsics.areEqual(this.productFrameList, similarProductState.productFrameList) && Intrinsics.areEqual(this.sortRuleList, similarProductState.sortRuleList) && this.isLoadingError == similarProductState.isLoadingError && this.isNoData == similarProductState.isNoData && this.isRefreshLoad == similarProductState.isRefreshLoad;
    }

    public int hashCode() {
        int iHashCode = (((((((this.isLoadingMore ? 1231 : 1237) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + (this.isInitializeLoadingSuccess ? 1231 : 1237)) * 31) + this.similarProductList.hashCode()) * 31;
        List<ProductFrame> list = this.productFrameList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SortRuleInfo> list2 = this.sortRuleList;
        return ((((((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.isLoadingError ? 1231 : 1237)) * 31) + (this.isNoData ? 1231 : 1237)) * 31) + (this.isRefreshLoad ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimilarProductState(isLoadingMore=");
        sb.append(this.isLoadingMore);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", isInitializeLoadingSuccess=");
        sb.append(this.isInitializeLoadingSuccess);
        sb.append(", similarProductList=");
        sb.append(this.similarProductList);
        sb.append(", productFrameList=");
        sb.append(this.productFrameList);
        sb.append(", sortRuleList=");
        sb.append(this.sortRuleList);
        sb.append(", isLoadingError=");
        sb.append(this.isLoadingError);
        sb.append(", isNoData=");
        sb.append(this.isNoData);
        sb.append(", isRefreshLoad=");
        sb.append(this.isRefreshLoad);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<ProductFrame> getProductFrameList() {
        return this.productFrameList;
    }

    public final List<C0DE8> getSimilarProductList() {
        return this.similarProductList;
    }

    public final List<SortRuleInfo> getSortRuleList() {
        return this.sortRuleList;
    }

    public final boolean isInitializeLoadingSuccess() {
        return this.isInitializeLoadingSuccess;
    }

    public final boolean isLoadingError() {
        return this.isLoadingError;
    }

    public final boolean isLoadingMore() {
        return this.isLoadingMore;
    }

    public final boolean isNoData() {
        return this.isNoData;
    }

    public final boolean isRefreshLoad() {
        return this.isRefreshLoad;
    }

    public SimilarProductState() {
        this(false, true, false, new ArrayList(), null, null, false, false, true);
    }

    public SimilarProductState(boolean z, boolean z2, boolean z3, List<C0DE8> similarProductList, List<ProductFrame> list, List<SortRuleInfo> list2, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(similarProductList, "similarProductList");
        this.isLoadingMore = z;
        this.hasMore = z2;
        this.isInitializeLoadingSuccess = z3;
        this.similarProductList = similarProductList;
        this.productFrameList = list;
        this.sortRuleList = list2;
        this.isLoadingError = z4;
        this.isNoData = z5;
        this.isRefreshLoad = z6;
    }
}
