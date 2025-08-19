package com.ss.android.ugc.aweme.discover.alading;

import X.C887840YlX;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSpot implements Serializable {

    @SerializedName("hotspot_items")
    public List<? extends Aweme> awemeCards;

    @SerializedName("related_info")
    public List<C887840YlX> relatedInfoList;

    @SerializedName("hotspot")
    public final SearchSpotInfo searchSpotInfo;
    public boolean isCompleted = true;
    public int deduplicationCardHelperId = -1;

    public final List<Aweme> getAwemeCards() {
        return this.awemeCards;
    }

    public final int getDeduplicationCardHelperId() {
        return this.deduplicationCardHelperId;
    }

    public final List<C887840YlX> getRelatedInfoList() {
        return this.relatedInfoList;
    }

    public final SearchSpotInfo getSearchSpotInfo() {
        return this.searchSpotInfo;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public int hashCode() {
        SearchSpotInfo searchSpotInfo = this.searchSpotInfo;
        if (searchSpotInfo != null) {
            return searchSpotInfo.hashCode();
        }
        return 0;
    }

    public final void setAwemeCards(List<? extends Aweme> list) {
        this.awemeCards = list;
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }

    public final void setDeduplicationCardHelperId(int i) {
        this.deduplicationCardHelperId = i;
    }

    public final void setRelatedInfoList(List<C887840YlX> list) {
        this.relatedInfoList = list;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(SearchSpot.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.SearchSpot");
        return Intrinsics.areEqual(this.searchSpotInfo, ((SearchSpot) obj).searchSpotInfo);
    }
}
