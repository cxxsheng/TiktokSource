package com.ss.android.ugc.aweme.teen.discovery.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public final class AlbumFeedResponse {

    @SerializedName("card_cursor")
    public final long cardCursor;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("feed_cards")
    public final List<GeneralCard> feedCards = new ArrayList();

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("next_page_token")
    public final String nextPageToken;

    @SerializedName("resource_sets")
    public final List<BallBlock> resourceSets;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final long getCardCursor() {
        return this.cardCursor;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final List<GeneralCard> getFeedCards() {
        return this.feedCards;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public final List<BallBlock> getResourceSets() {
        return this.resourceSets;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }
}
