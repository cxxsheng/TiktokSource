package com.bytedance.ies.ugc.aweme.dito.view;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public final class DitoViewPagerData implements Serializable {
    public final DitoViewPagerConfig config;
    public final List<DitoPagerData> pageData;

    public final DitoViewPagerConfig getConfig() {
        return this.config;
    }

    public final List<DitoPagerData> getPageData() {
        return this.pageData;
    }

    public DitoViewPagerData(DitoViewPagerConfig ditoViewPagerConfig, List<DitoPagerData> list) {
        this.config = ditoViewPagerConfig;
        this.pageData = list;
    }
}
