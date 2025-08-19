package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes22.dex */
public final class YellowBarUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[PHI: r3
      0x002c: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:11:0x001a, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, com.ss.android.ugc.aweme.feed.model.VideoItemParams r7, java.lang.String r8) {
        /*
            if (r7 == 0) goto L8
            java.lang.String r1 = r7.getEventType()
            if (r1 != 0) goto La
        L8:
            java.lang.String r1 = ""
        La:
            com.ss.android.ugc.aweme.constants.BottomBarName r0 = com.ss.android.ugc.aweme.constants.BottomBarName.TRENDING_PAGE
            java.lang.String r2 = r0.getNameValue()
            if (r6 == 0) goto L18
            java.lang.String r3 = r6.getAid()
            if (r3 != 0) goto L2c
        L18:
            java.lang.String r3 = "-1"
            if (r6 != 0) goto L2c
            r0 = 0
        L1d:
            java.lang.String r4 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.ALambdaS153S1100000_28 r6 = new kotlin.jvm.internal.ALambdaS153S1100000_28
            r0 = 6
            r6.<init>(r7, r8, r0)
            r5 = 0
            X.C1320800kMl.LIZJ(r1, r2, r3, r4, r5, r6)
            return
        L2c:
            java.lang.Long r0 = r6.authorUserId
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils.YellowBarUtil.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[PHI: r3
      0x003c: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:14:0x0029, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r6, com.ss.android.ugc.aweme.feed.model.VideoItemParams r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            java.lang.String r0 = "isEllipsized"
            r5 = r6
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.lang.String r6 = X.C16EO.LJJIIZ(r0, r8)
            java.lang.String r1 = ""
            if (r6 != 0) goto L10
            r6 = r1
        L10:
            if (r7 == 0) goto L19
            java.lang.String r0 = r7.getEventType()
            if (r0 == 0) goto L19
            r1 = r0
        L19:
            com.ss.android.ugc.aweme.constants.BottomBarName r0 = com.ss.android.ugc.aweme.constants.BottomBarName.TRENDING_PAGE
            java.lang.String r2 = r0.getNameValue()
            if (r8 == 0) goto L27
            java.lang.String r3 = r8.getAid()
            if (r3 != 0) goto L3c
        L27:
            java.lang.String r3 = "-1"
            if (r8 != 0) goto L3c
            r0 = 0
        L2c:
            java.lang.String r4 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.ALambdaS885S0100000_1 r8 = new kotlin.jvm.internal.ALambdaS885S0100000_1
            r0 = 183(0xb7, float:2.56E-43)
            r8.<init>(r7, r0)
            r7 = 0
            X.C1320800kMl.LJ(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L3c:
            java.lang.Long r0 = r8.authorUserId
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils.YellowBarUtil.LIZIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LIZJ(boolean z, VideoItemParams videoItemParams, HotListStruct hotListStruct, Map map) {
        Intrinsics.checkNotNullParameter(hotListStruct, "hotListStruct");
        if (videoItemParams == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new YellowBarUtil$mobTrendingShowOrClick$1(videoItemParams, hotListStruct, z, map, null), 3, null);
    }
}
