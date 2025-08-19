package com.ss.android.ugc.aweme.commercialize.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes15.dex */
public final class SearchAdLoadMoreInfo implements Serializable {

    @SerializedName("interactive_informations")
    public final CopyOnWriteArrayList<InteractiveInformation> interactiveInformations = new CopyOnWriteArrayList<>();

    @SerializedName("loadmore_type")
    public int loadMoreType;

    public final CopyOnWriteArrayList<InteractiveInformation> getInteractiveInformations() {
        return this.interactiveInformations;
    }

    public final int getLoadMoreType() {
        return this.loadMoreType;
    }

    public final void setLoadMoreType(int i) {
        this.loadMoreType = i;
    }
}
