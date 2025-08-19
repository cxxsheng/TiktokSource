package com.ss.android.ugc.aweme.rewarded_ad;

import com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend;

/* loaded from: classes40.dex */
public final class RewardedAdDependParams {
    public IMiniAppProcessDepend miniAppProcessDepend;

    public static final class Builder {
        public final RewardedAdDependParams inst = new RewardedAdDependParams();

        public final RewardedAdDependParams build() {
            return this.inst;
        }

        public final Builder miniAppProcessDepend(IMiniAppProcessDepend iMiniAppProcessDepend) {
            this.inst.miniAppProcessDepend = iMiniAppProcessDepend;
            return this;
        }
    }

    public final IMiniAppProcessDepend getMiniAppProcessDepend() {
        return this.miniAppProcessDepend;
    }
}
