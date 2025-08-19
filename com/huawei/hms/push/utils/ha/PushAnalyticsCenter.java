package com.huawei.hms.push.utils.ha;

/* loaded from: classes3.dex */
public class PushAnalyticsCenter {
    public PushBaseAnalytics a;

    public static class a {
        public static PushAnalyticsCenter a = new PushAnalyticsCenter();
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.a;
    }

    public static PushAnalyticsCenter getInstance() {
        return a.a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.a = pushBaseAnalytics;
    }
}
