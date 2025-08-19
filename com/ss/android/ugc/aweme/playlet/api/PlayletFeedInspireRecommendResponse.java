package com.ss.android.ugc.aweme.playlet.api;

import X.InterfaceC408410Ft6;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class PlayletFeedInspireRecommendResponse extends BaseResponse implements Serializable, InterfaceC408410Ft6 {

    @SerializedName("next_cursor")
    public long cursor;

    @SerializedName("series_card_list")
    public ArrayList<PlayletCardStruct> playletCardList;

    @Override // X.InterfaceC408410Ft6
    public long getCursor() {
        return this.cursor;
    }

    @Override // X.InterfaceC408410Ft6
    public ArrayList<PlayletCardStruct> getPlayletCardList() {
        return this.playletCardList;
    }

    public void setCursor(long j) {
        this.cursor = j;
    }

    public void setPlayletCardList(ArrayList<PlayletCardStruct> arrayList) {
        this.playletCardList = arrayList;
    }
}
