package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public final class SearchCommodityLynxViewAsyncConfig implements Serializable {

    @SerializedName("async_card_blacklist")
    public ArrayList<String> asyncCardBlacklist;

    public final ArrayList<String> getAsyncCardBlacklist() {
        return this.asyncCardBlacklist;
    }

    public final void setAsyncCardBlacklist(ArrayList<String> arrayList) {
        this.asyncCardBlacklist = arrayList;
    }
}
