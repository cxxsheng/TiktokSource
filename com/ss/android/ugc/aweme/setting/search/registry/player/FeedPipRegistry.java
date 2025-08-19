package com.ss.android.ugc.aweme.setting.search.registry.player;

import X.C034G;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes12.dex */
public final class FeedPipRegistry extends C034G {
    public static volatile FeedPipRegistry LJ;
    public final String LIZJ = "feed_pip";
    public final String LIZLLL = "pip";

    public static FeedPipRegistry LJI() {
        if (LJ == null) {
            synchronized (FeedPipRegistry.class) {
                if (LJ == null) {
                    LJ = new FeedPipRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.C034G, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = C03BS.LIZ(R.string.__res_0x7f117c9a);
        }
        return (String) callScope.getCallResult().value;
    }
}
