package com.ss.android.ugc.aweme.follow.util;

import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public final class FollowNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1 extends BDNetworkTagContextProviderAdapter {
    public final HashMap<String, Object> LIZ = new HashMap<>();
    public final /* synthetic */ FollowNoticeHandler LIZIZ;
    public final /* synthetic */ int LIZJ;

    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public final Map<String, Object> extra() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
    public final int triggerType() {
        FollowNoticeHandler followNoticeHandler = this.LIZIZ;
        int i = this.LIZJ;
        followNoticeHandler.getClass();
        if (i != 1 && i != 5) {
            return 1;
        }
        return 0;
    }

    public FollowNoticeHandler$onWsMessageAfterHandleUnreadOld$adapter$1(FollowNoticeHandler followNoticeHandler, int i) {
        this.LIZIZ = followNoticeHandler;
        this.LIZJ = i;
    }
}
