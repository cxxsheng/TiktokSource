package com.ss.android.ugc.aweme.task.tribute.api;

import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* loaded from: classes19.dex */
public final class PayTributeApi$getRequestTag$buildBDNetworkTag$1 extends BDNetworkTagContextProviderAdapter {
    public final /* synthetic */ boolean LIZ;

    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public final int triggerType() {
        return !this.LIZ ? 1 : 0;
    }

    public PayTributeApi$getRequestTag$buildBDNetworkTag$1(boolean z) {
        this.LIZ = z;
    }
}
