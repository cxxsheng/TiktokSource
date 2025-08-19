package com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean;

import X.C19M4;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class ToutiaoReadingBarExtra extends C19M4 {

    @SerializedName("hide_search_result_bar")
    public boolean hideSearchResultBar;

    public final boolean getHideSearchResultBar() {
        return this.hideSearchResultBar;
    }

    public ToutiaoReadingBarExtra() {
        super(null, false, false, 0, null, false, null);
    }

    public final void setHideSearchResultBar(boolean z) {
        this.hideSearchResultBar = z;
    }
}
