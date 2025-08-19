package com.ss.android.ugc.aweme.feed.experiment;

import X.C1022890ccG;
import java.util.List;
import java.util.Map;

/* loaded from: classes17.dex */
public final class FeedCacheReviseConfig {
    public static final C1022890ccG Companion = new Object() { // from class: X.0ccG
    };
    public List<FeedCacheReviseItemConfig> configItems;
    public boolean enable;
    public int loadingType;
    public Map<Integer, Integer> mapping;

    public final List<FeedCacheReviseItemConfig> getConfigItems() {
        return this.configItems;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getLoadingType() {
        return this.loadingType;
    }

    public final Map<Integer, Integer> getMapping() {
        return this.mapping;
    }

    public final void setConfigItems(List<FeedCacheReviseItemConfig> list) {
        this.configItems = list;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setLoadingType(int i) {
        this.loadingType = i;
    }

    public final void setMapping(Map<Integer, Integer> map) {
        this.mapping = map;
    }
}
