package com.ss.android.ugc.aweme.collect.component;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DitoPoiCollectTabsData implements Serializable {
    public final String defaultTab;
    public final int indexLineStyle;
    public final List<String> stripTitles;

    public final String getDefaultTab() {
        return this.defaultTab;
    }

    public final int getIndexLineStyle() {
        return this.indexLineStyle;
    }

    public final List<String> getStripTitles() {
        return this.stripTitles;
    }

    public DitoPoiCollectTabsData(List<String> stripTitles, String str, int i) {
        Intrinsics.checkNotNullParameter(stripTitles, "stripTitles");
        this.stripTitles = stripTitles;
        this.defaultTab = str;
        this.indexLineStyle = i;
    }
}
