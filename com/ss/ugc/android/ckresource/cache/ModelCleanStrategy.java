package com.ss.ugc.android.ckresource.cache;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes47.dex */
public enum ModelCleanStrategy {
    STRICT_MODE,
    LENIENT_MODE,
    DEFAULT_MODE;

    public List<String> matchModelNameList = CollectionsKt__CollectionsKt.emptyList();
    public long expDuration = -1;

    public final long getExpDuration() {
        return this.expDuration;
    }

    public final List<String> getMatchModelNameList() {
        return this.matchModelNameList;
    }

    public final ModelCleanStrategy setParams(List<String> list, long j) {
        this.matchModelNameList = list;
        this.expDuration = j;
        return this;
    }

    ModelCleanStrategy() {
    }
}
