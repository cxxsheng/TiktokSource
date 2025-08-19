package com.ss.android.ugc.aweme.search.model.contentfilter;

import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ContentFilterResultParam implements Serializable, Cloneable {
    public String mSortParams;

    public final String getSortParams() {
        return this.mSortParams;
    }

    public Object clone() {
        return super.clone();
    }

    public final ContentFilterResultParam copy() {
        ContentFilterResultParam contentFilterResultParam = new ContentFilterResultParam();
        contentFilterResultParam.mSortParams = this.mSortParams;
        return contentFilterResultParam;
    }

    public final ContentFilterResultParam setSortParams(String str) {
        this.mSortParams = str;
        return this;
    }
}
