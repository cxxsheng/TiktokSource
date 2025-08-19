package com.ss.android.ugc.aweme.ug;

import X.C14YE;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FlowerMemoryService implements IFlowerMemoryService {
    public static volatile FlowerMemoryService LIZ;

    public static FlowerMemoryService LIZJ() {
        if (LIZ == null) {
            synchronized (FlowerMemoryService.class) {
                if (LIZ == null) {
                    LIZ = new FlowerMemoryService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    @Override // com.ss.android.ugc.aweme.ug.IFlowerMemoryService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "memoryLevel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$StrategyConfig r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy.LIZJ()
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$CommonSceneList r0 = r0.getCommonSceneList()
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$SceneConfig r0 = r0.getJsCall()
            if (r0 == 0) goto L3f
            int r1 = r0.getReleaseStrategy()
            r3 = 1
            if (r1 == r3) goto L27
            r0 = 2
            if (r1 != r0) goto L3f
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZ
            boolean r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZLLL(r5)
            if (r0 != 0) goto L3f
        L27:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "detect memory level caused by js. ret:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FlowerMemoryService"
            r2.d(r0, r1)
            return r3
        L3f:
            r3 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ug.FlowerMemoryService.LIZIZ(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ug.IFlowerMemoryService
    public final void LIZ(String memoryLevel, String enterFrom) {
        int releaseStrategy;
        CampaignPageReleaseStrategy.SceneConfig jsCall;
        Intrinsics.checkNotNullParameter(memoryLevel, "memoryLevel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CampaignPageReleaseStrategy.CommonSceneList commonSceneList = CampaignPageReleaseStrategy.LIZJ().getCommonSceneList();
        if (commonSceneList != null && (jsCall = commonSceneList.getJsCall()) != null) {
            releaseStrategy = jsCall.getReleaseStrategy();
        } else {
            releaseStrategy = 0;
        }
        C14YE.LIZ(releaseStrategy, "js_call", memoryLevel, enterFrom);
    }
}
