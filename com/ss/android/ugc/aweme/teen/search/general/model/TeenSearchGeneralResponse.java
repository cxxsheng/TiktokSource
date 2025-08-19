package com.ss.android.ugc.aweme.teen.search.general.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchGeneralResponse extends TeenSearchApiResult {

    @SerializedName("card_list")
    public final List<GeneralCard> cardList;

    @SerializedName("cursor")
    public final int cursor;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("search_id")
    public final String searchId;

    public final TeenSearchGeneralResponse copy(String searchId, boolean z, int i, List<GeneralCard> list) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return new TeenSearchGeneralResponse(searchId, z, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenSearchGeneralResponse)) {
            return false;
        }
        TeenSearchGeneralResponse teenSearchGeneralResponse = (TeenSearchGeneralResponse) obj;
        return Intrinsics.areEqual(this.searchId, teenSearchGeneralResponse.searchId) && this.hasMore == teenSearchGeneralResponse.hasMore && this.cursor == teenSearchGeneralResponse.cursor && Intrinsics.areEqual(this.cardList, teenSearchGeneralResponse.cardList);
    }

    public int hashCode() {
        int iHashCode = ((((this.searchId.hashCode() * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.cursor) * 31;
        List<GeneralCard> list = this.cardList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSearchGeneralResponse(searchId=");
        sb.append(this.searchId);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", cardList=");
        sb.append(this.cardList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GeneralCard> getCardList() {
        return this.cardList;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public TeenSearchGeneralResponse() {
        this("", false, 0, null);
    }

    public TeenSearchGeneralResponse(String searchId, boolean z, int i, List<GeneralCard> list) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.searchId = searchId;
        this.hasMore = z;
        this.cursor = i;
        this.cardList = list;
    }
}
