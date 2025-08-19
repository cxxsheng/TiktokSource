package com.ss.android.ugc.aweme.feed.controller.refactor.impl;

import X.C19891112lO;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* loaded from: classes36.dex */
public final class AwemeShowStatsReporter {
    public final C19891112lO LIZ;
    public final IBaseListFragmentPanel LIZIZ;
    public int LIZJ;

    /* loaded from: classes16.dex */
    public static class PlayStateNetworkTagContextProvider extends BDNetworkTagContextProviderAdapter {
        public final int LIZ;

        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final int triggerType() {
            if (this.LIZ == 0) {
                return 0;
            }
            return 1;
        }

        public PlayStateNetworkTagContextProvider(int i) {
            this.LIZ = i;
        }
    }

    public AwemeShowStatsReporter(C19891112lO c19891112lO, IBaseListFragmentPanel iBaseListFragmentPanel) {
        this.LIZ = c19891112lO;
        this.LIZIZ = iBaseListFragmentPanel;
    }
}
