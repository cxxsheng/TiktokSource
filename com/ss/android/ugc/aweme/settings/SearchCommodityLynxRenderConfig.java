package com.ss.android.ugc.aweme.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchCommodityLynxRenderConfig implements Serializable {

    @SerializedName("card_render_list")
    public Map<String, Integer> cardRenderList;

    @SerializedName("open")
    public boolean open;

    public final Map<String, Integer> getCardRenderList() {
        return this.cardRenderList;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final void setCardRenderList(Map<String, Integer> map) {
        this.cardRenderList = map;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }
}
