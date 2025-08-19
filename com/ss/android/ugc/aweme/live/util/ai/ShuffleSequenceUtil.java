package com.ss.android.ugc.aweme.live.util.ai;

import X.C03WZ;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class ShuffleSequenceUtil implements C03WZ {
    public static final ShuffleSequenceUtil LIZ = new ShuffleSequenceUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(648));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(647));
    public static final boolean LIZLLL;
    public static final Map<String, String> LJ;

    static {
        LiveShuffleSequenceConfig liveShuffleSequenceConfig;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveShuffleSequenceConfig = (LiveShuffleSequenceConfig) liveService.getLiveSettingValue("live_shuffle_sequence_config", new LiveShuffleSequenceConfig())) == null) {
            liveShuffleSequenceConfig = new LiveShuffleSequenceConfig();
        }
        LIZLLL = liveShuffleSequenceConfig.getEnable();
        Map<String, String> featureManagerFeaturesMap = liveShuffleSequenceConfig.getFeatureManagerFeaturesMap();
        if (featureManagerFeaturesMap == null) {
            featureManagerFeaturesMap = MapsKt__MapsKt.emptyMap();
        }
        LJ = featureManagerFeaturesMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // X.C03WZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.Object, java.lang.Object> LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L46
            boolean r1 = r6.isLive()
            r0 = 1
            if (r1 != r0) goto L46
        L9:
            r4 = 0
            if (r0 == 0) goto L48
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.live.util.ai.ShuffleSequenceUtil.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.HashSet r0 = (java.util.HashSet) r0
            java.util.Iterator r3 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L1d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r3.next()
            X.03k5 r2 = (X.InterfaceC970603k5) r2
            if (r2 == 0) goto L1d
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.getLiveRoom()
            if (r0 == 0) goto L44
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L39:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.util.Map r0 = r2.LIZIZ(r0)
            if (r0 == 0) goto L1d
            return r0
        L44:
            r0 = r4
            goto L39
        L46:
            r0 = 0
            goto L9
        L48:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.util.ai.ShuffleSequenceUtil.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }
}
