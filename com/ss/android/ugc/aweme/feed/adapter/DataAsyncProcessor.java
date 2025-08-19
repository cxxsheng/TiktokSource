package com.ss.android.ugc.aweme.feed.adapter;

import X.InterfaceC1673890tYG;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes28.dex */
public final class DataAsyncProcessor {
    public int LIZ;
    public volatile boolean LIZIZ;
    public final ArrayList<InterfaceC1673890tYG> LIZJ = new ArrayList<>();
    public final AnonymousClass1 LIZLLL = new LinkedHashMap<String, Integer>(24) { // from class: com.ss.android.ugc.aweme.feed.adapter.DataAsyncProcessor.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, Integer> entry) {
            if (size() > 24) {
                return true;
            }
            return false;
        }
    };
}
