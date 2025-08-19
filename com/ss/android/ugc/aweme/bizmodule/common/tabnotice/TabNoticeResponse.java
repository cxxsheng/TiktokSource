package com.ss.android.ugc.aweme.bizmodule.common.tabnotice;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.GrouponFeedInsertCards;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TabNoticeResponse extends BaseResponse {

    @SerializedName("groupon_feed_insert_cards")
    public final GrouponFeedInsertCards groupon_feed_insert_cards;

    public final TabNoticeResponse copy(GrouponFeedInsertCards grouponFeedInsertCards) {
        return new TabNoticeResponse(grouponFeedInsertCards);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TabNoticeResponse) && Intrinsics.areEqual(this.groupon_feed_insert_cards, ((TabNoticeResponse) obj).groupon_feed_insert_cards);
    }

    public int hashCode() {
        GrouponFeedInsertCards grouponFeedInsertCards = this.groupon_feed_insert_cards;
        if (grouponFeedInsertCards == null) {
            return 0;
        }
        return grouponFeedInsertCards.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabNoticeResponse(groupon_feed_insert_cards=");
        sb.append(this.groupon_feed_insert_cards);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GrouponFeedInsertCards getGroupon_feed_insert_cards() {
        return this.groupon_feed_insert_cards;
    }

    public TabNoticeResponse() {
        this(null);
    }

    public TabNoticeResponse(GrouponFeedInsertCards grouponFeedInsertCards) {
        this.groupon_feed_insert_cards = grouponFeedInsertCards;
    }
}
