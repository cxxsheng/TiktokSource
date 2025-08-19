package com.ss.android.ugc.aweme.playlet.api;

import X.InterfaceC408410Ft6;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class PlayletFeedRecommendResponse extends BaseResponse implements Serializable, InterfaceC408410Ft6 {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("series_card_list")
    public ArrayList<PlayletCardStruct> playletCardList;

    @Override // X.InterfaceC408410Ft6
    public long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC408410Ft6
    public ArrayList<PlayletCardStruct> getPlayletCardList() {
        return this.playletCardList;
    }

    public void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setPlayletCardList(ArrayList<PlayletCardStruct> arrayList) {
        this.playletCardList = arrayList;
    }
}
