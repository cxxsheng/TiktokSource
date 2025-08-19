package com.bytedance.caijing.sdk.infra.base.api.container.webMonitor;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TimeoutRecords {
    public int loadTime;
    public final ArrayList<Long> loadTimestampList;
    public final String url;

    public final int getLoadTime() {
        return this.loadTime;
    }

    public final List<Long> getLoadTimestampList() {
        return this.loadTimestampList;
    }

    public final void load() {
        this.loadTime++;
        this.loadTimestampList.add(Long.valueOf(System.currentTimeMillis()));
    }

    public TimeoutRecords(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.loadTimestampList = new ArrayList<>();
    }
}
