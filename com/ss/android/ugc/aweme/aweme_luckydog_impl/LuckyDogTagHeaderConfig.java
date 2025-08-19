package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import android.util.Pair;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogTagHeaderConfig;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;

/* loaded from: classes19.dex */
public final class LuckyDogTagHeaderConfig implements ILuckyDogTagHeaderConfig {
    @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogTagHeaderConfig
    public final Pair<String, String> getRequestTagHeader(final boolean z) {
        return BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogTagHeaderConfig.getRequestTagHeader.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        });
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogTagHeaderConfig
    public final Pair<String, String> getRequestTagHeader(final boolean z, final boolean z2) {
        return BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogTagHeaderConfig.getRequestTagHeader.2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public boolean markAsNewUser() {
                return z2;
            }

            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        });
    }
}
