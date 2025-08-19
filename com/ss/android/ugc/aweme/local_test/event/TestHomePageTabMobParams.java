package com.ss.android.ugc.aweme.local_test.event;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TestHomePageTabMobParams {
    public final Map<String, String> extraMobParams;
    public final String tabId;

    public final TestHomePageTabMobParams copy(String tabId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return new TestHomePageTabMobParams(tabId, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TestHomePageTabMobParams)) {
            return false;
        }
        TestHomePageTabMobParams testHomePageTabMobParams = (TestHomePageTabMobParams) obj;
        return Intrinsics.areEqual(this.tabId, testHomePageTabMobParams.tabId) && Intrinsics.areEqual(this.extraMobParams, testHomePageTabMobParams.extraMobParams);
    }

    public int hashCode() {
        int iHashCode = this.tabId.hashCode() * 31;
        Map<String, String> map = this.extraMobParams;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TestHomePageTabMobParams(tabId=");
        sb.append(this.tabId);
        sb.append(", extraMobParams=");
        sb.append(this.extraMobParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getExtraMobParams() {
        return this.extraMobParams;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public TestHomePageTabMobParams(String tabId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.tabId = tabId;
        this.extraMobParams = map;
    }
}
