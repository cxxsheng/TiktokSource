package com.ss.android.ugc.aweme.update;

import android.util.Pair;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes31.dex */
public final class AwemeOuterTestRequestTagProvider {
    public final Map<String, String> LIZ(final boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.update.AwemeOuterTestRequestTagProvider$getRequestTagHeader$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        });
        if (pairBuildBDNetworkTag != null) {
            linkedHashMap.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
        }
        return linkedHashMap;
    }
}
