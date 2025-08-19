package com.ss.android.ugc.campaign.coin.awardpendant.service;

import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* loaded from: classes19.dex */
public final class TaskRemoteService$getRequestTag$buildBDNetworkTag$1 extends BDNetworkTagContextProviderAdapter {
    public final /* synthetic */ boolean LIZ;

    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public final int triggerType() {
        return !this.LIZ ? 1 : 0;
    }

    public TaskRemoteService$getRequestTag$buildBDNetworkTag$1(boolean z) {
        this.LIZ = z;
    }
}
