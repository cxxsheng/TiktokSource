package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model;

import X.C20628315h0;
import X.C20631515hW;
import com.bytedance.jedi.arch.State;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TagDetailState implements State {
    public final int cursor;
    public final boolean hasMore;
    public final String id;
    public final boolean isHeaderReady;
    public final boolean isHeaderTitleReady;
    public final boolean isProductCardApiFail;
    public final boolean isProductCardReady;
    public final boolean isVideoLoadingMore;
    public final List<Object> mixedFeedItemList;
    public final boolean productCardHasMore;
    public final List<C20628315h0> productCardList;
    public final String searchSchema;
    public final C20631515hW tagDetailHeadResponse;

    public final TagDetailState copy(String str, boolean z, boolean z2, int i, List<Object> mixedFeedItemList, C20631515hW c20631515hW, boolean z3, String str2, boolean z4, boolean z5, boolean z6, boolean z7, List<C20628315h0> productCardList) {
        Intrinsics.checkNotNullParameter(mixedFeedItemList, "mixedFeedItemList");
        Intrinsics.checkNotNullParameter(productCardList, "productCardList");
        return new TagDetailState(str, z, z2, i, mixedFeedItemList, c20631515hW, z3, str2, z4, z5, z6, z7, productCardList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagDetailState)) {
            return false;
        }
        TagDetailState tagDetailState = (TagDetailState) obj;
        return Intrinsics.areEqual(this.id, tagDetailState.id) && this.isVideoLoadingMore == tagDetailState.isVideoLoadingMore && this.hasMore == tagDetailState.hasMore && this.cursor == tagDetailState.cursor && Intrinsics.areEqual(this.mixedFeedItemList, tagDetailState.mixedFeedItemList) && Intrinsics.areEqual(this.tagDetailHeadResponse, tagDetailState.tagDetailHeadResponse) && this.productCardHasMore == tagDetailState.productCardHasMore && Intrinsics.areEqual(this.searchSchema, tagDetailState.searchSchema) && this.isHeaderTitleReady == tagDetailState.isHeaderTitleReady && this.isProductCardReady == tagDetailState.isProductCardReady && this.isProductCardApiFail == tagDetailState.isProductCardApiFail && this.isHeaderReady == tagDetailState.isHeaderReady && Intrinsics.areEqual(this.productCardList, tagDetailState.productCardList);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + (this.isVideoLoadingMore ? 1231 : 1237)) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.cursor) * 31) + this.mixedFeedItemList.hashCode()) * 31;
        C20631515hW c20631515hW = this.tagDetailHeadResponse;
        int iHashCode2 = (((iHashCode + (c20631515hW == null ? 0 : c20631515hW.hashCode())) * 31) + (this.productCardHasMore ? 1231 : 1237)) * 31;
        String str2 = this.searchSchema;
        return ((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isHeaderTitleReady ? 1231 : 1237)) * 31) + (this.isProductCardReady ? 1231 : 1237)) * 31) + (this.isProductCardApiFail ? 1231 : 1237)) * 31) + (this.isHeaderReady ? 1231 : 1237)) * 31) + this.productCardList.hashCode();
    }

    public String toString() {
        return "TagDetailState(id=" + this.id + ", isVideoLoadingMore=" + this.isVideoLoadingMore + ", hasMore=" + this.hasMore + ", cursor=" + this.cursor + ", mixedFeedItemList=" + this.mixedFeedItemList + ", tagDetailHeadResponse=" + this.tagDetailHeadResponse + ", productCardHasMore=" + this.productCardHasMore + ", searchSchema=" + this.searchSchema + ", isHeaderTitleReady=" + this.isHeaderTitleReady + ", isProductCardReady=" + this.isProductCardReady + ", isProductCardApiFail=" + this.isProductCardApiFail + ", isHeaderReady=" + this.isHeaderReady + ", productCardList=" + this.productCardList + ')';
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getId() {
        return this.id;
    }

    public final List<Object> getMixedFeedItemList() {
        return this.mixedFeedItemList;
    }

    public final boolean getProductCardHasMore() {
        return this.productCardHasMore;
    }

    public final List<C20628315h0> getProductCardList() {
        return this.productCardList;
    }

    public final String getSearchSchema() {
        return this.searchSchema;
    }

    public final C20631515hW getTagDetailHeadResponse() {
        return this.tagDetailHeadResponse;
    }

    public final boolean isHeaderReady() {
        return this.isHeaderReady;
    }

    public final boolean isHeaderTitleReady() {
        return this.isHeaderTitleReady;
    }

    public final boolean isProductCardApiFail() {
        return this.isProductCardApiFail;
    }

    public final boolean isProductCardReady() {
        return this.isProductCardReady;
    }

    public final boolean isVideoLoadingMore() {
        return this.isVideoLoadingMore;
    }

    public TagDetailState() {
        this(null, false, true, 0, new ArrayList(), null, false, null, false, false, false, false, new ArrayList());
    }

    public TagDetailState(String str, boolean z, boolean z2, int i, List<Object> mixedFeedItemList, C20631515hW c20631515hW, boolean z3, String str2, boolean z4, boolean z5, boolean z6, boolean z7, List<C20628315h0> productCardList) {
        Intrinsics.checkNotNullParameter(mixedFeedItemList, "mixedFeedItemList");
        Intrinsics.checkNotNullParameter(productCardList, "productCardList");
        this.id = str;
        this.isVideoLoadingMore = z;
        this.hasMore = z2;
        this.cursor = i;
        this.mixedFeedItemList = mixedFeedItemList;
        this.tagDetailHeadResponse = c20631515hW;
        this.productCardHasMore = z3;
        this.searchSchema = str2;
        this.isHeaderTitleReady = z4;
        this.isProductCardReady = z5;
        this.isProductCardApiFail = z6;
        this.isHeaderReady = z7;
        this.productCardList = productCardList;
    }
}
