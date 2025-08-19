package com.ss.android.ugc.aweme.setting.search.registry.player;

import X.C034G;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes12.dex */
public final class FeedSharePipRegistry extends C034G {
    public static volatile FeedSharePipRegistry LIZLLL;
    public final String LIZJ = "feed_share_pip";

    public static FeedSharePipRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (FeedSharePipRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedSharePipRegistry();
                }
            }
        }
        return LIZLLL;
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
            callScope.getCallResult().value = C03BS.LIZ(R.string.__res_0x7f117ca2);
        }
        return (String) callScope.getCallResult().value;
    }
}
