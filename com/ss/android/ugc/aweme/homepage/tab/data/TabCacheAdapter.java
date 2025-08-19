package com.ss.android.ugc.aweme.homepage.tab.data;

import X.C14YP;

/* loaded from: classes37.dex */
public abstract class TabCacheAdapter<T> implements C14YP<T> {
    public T cache;

    @Override // X.C14YP
    public void clearCache() {
        this.cache = null;
    }

    public abstract T realConvert();

    public final boolean useCache() {
        return true;
    }

    @Override // X.C14YP
    public T convert() {
        if (this.cache != null && useCache()) {
            return this.cache;
        }
        T tRealConvert = realConvert();
        this.cache = tRealConvert;
        return tRealConvert;
    }
}
