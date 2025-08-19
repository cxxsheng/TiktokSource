package com.ss.android.ecom.pigeon.imcloudproxy;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class IMProxyRecentLinkConfig {
    public static int fallbackClear = 1;
    public static int recent = 1;
    public int enable;
    public boolean loadNewerOnFetchConversationInfo;
    public boolean migrateAtLeastOneInbox;
    public boolean pullFromNetIfNoIndexV2;
    public boolean pullMoreMsgWhenInit;
    public boolean showOriginalMsgOnScreen;
    public final long LIZ = 1;
    public int fallbackStrategy = 0;
    public int maxPullToOldWhenRepair = 10;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentLinkConfig{enable=");
        sb.append(this.enable);
        sb.append(", baseIndexV2=");
        sb.append(this.LIZ);
        sb.append(", fallbackStrategy=");
        sb.append(this.fallbackStrategy);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
