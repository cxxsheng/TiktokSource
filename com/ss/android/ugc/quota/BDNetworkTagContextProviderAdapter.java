package com.ss.android.ugc.quota;

import java.util.Map;

/* loaded from: classes3.dex */
public class BDNetworkTagContextProviderAdapter implements IBDNetworkTagContextProvider {
    @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public Map<String, Object> extra() {
        return null;
    }

    @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public int triggerType() {
        return 1;
    }

    @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public boolean markAsNewUser() {
        BDNetworkTagManager bDNetworkTagManager = BDNetworkTagManager.getInstance();
        if (!bDNetworkTagManager.LIZ()) {
            return false;
        }
        return bDNetworkTagManager.LIZLLL;
    }

    @Override // com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public int launchType() {
        BDNetworkTagManager bDNetworkTagManager = BDNetworkTagManager.getInstance();
        if (!bDNetworkTagManager.LIZ()) {
            return -999;
        }
        int i = bDNetworkTagManager.LJFF;
        if (i == -999 || i == -1 || i == 0 || i == 1 || i == 2) {
            return i;
        }
        throw new IllegalStateException("BDNetworkTagManager#updateLaunchType should be called while launch type changed");
    }
}
