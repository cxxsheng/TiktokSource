package com.ss.android.ugc.aweme.search.optimize;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchOptimizeAsyncPending implements Serializable {

    @SerializedName("card_list")
    public final List<String> cardList;

    @SerializedName("card_list_mode")
    public final int cardListMode;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_trigger_list")
    public final List<String> enableTriggerList;

    public final List<String> getCardList() {
        return this.cardList;
    }

    public final int getCardListMode() {
        return this.cardListMode;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getEnableTriggerList() {
        return this.enableTriggerList;
    }
}
