package com.ss.android.socialbase.downloader.utils;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public class LruCache<K, T> extends LinkedHashMap<K, T> {
    public int mMaxSize;

    public LruCache() {
        this(4, 4);
    }

    public void setMaxSize(int i) {
        this.mMaxSize = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, T> entry) {
        if (size() > this.mMaxSize) {
            return true;
        }
        return false;
    }

    public LruCache(int i, int i2) {
        this(i, i2, true);
    }

    public LruCache(int i, int i2, boolean z) {
        super(i, 0.75f, z);
        setMaxSize(i2);
    }
}
