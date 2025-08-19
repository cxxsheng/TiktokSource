package com.ss.android.ugc.aweme.search.api.spv.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;

/* loaded from: classes28.dex */
public final class SlidesPhotosModel {
    public final Aweme aweme;
    public Integer pageType;
    public String previousPage;
    public boolean reset;
    public HashMap<String, String> searchParams;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Integer getPageType() {
        return this.pageType;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final boolean getReset() {
        return this.reset;
    }

    public final HashMap<String, String> getSearchParams() {
        return this.searchParams;
    }

    public SlidesPhotosModel() {
        this(null);
    }

    public final void setPageType(Integer num) {
        this.pageType = num;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setReset(boolean z) {
        this.reset = z;
    }

    public final void setSearchParams(HashMap<String, String> map) {
        this.searchParams = map;
    }

    public SlidesPhotosModel(Aweme aweme) {
        this.aweme = aweme;
        this.reset = true;
    }
}
