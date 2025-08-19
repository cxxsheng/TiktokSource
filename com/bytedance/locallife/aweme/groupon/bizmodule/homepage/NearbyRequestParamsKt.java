package com.bytedance.locallife.aweme.groupon.bizmodule.homepage;

import X.C976600bPb;
import X.C976680bPj;
import X.C976690bPk;
import Y.AFunctionS456S0100000_23;
import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.basic.interceptor.GrouponFeedNetRetryInterceptor;
import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.NearbyGrouponFeedApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.GrouponTabFeedsSettings;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyRequestParamsKt {
    public static final Observable<NearbyFeedItemList> LIZ(C976690bPk c976690bPk) {
        Observable<C976600bPb> observableFetchFeed;
        Intrinsics.checkNotNullParameter(c976690bPk, "<this>");
        ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23(c976690bPk, c976690bPk, 14);
        C976680bPj c976680bPj = new C976680bPj();
        c976680bPj.LIZ(NearbyAppSessionManager.LIZ());
        aLambdaS496S0200000_23.invoke(c976680bPj);
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_FEED);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        GrouponFeedNetRetryInterceptor grouponFeedNetRetryInterceptor = NearbyGrouponFeedApi.LIZ;
        String str = c976690bPk.LIZ.LJIILLIIL;
        GrouponTabFeedsSettings.LIZ.getClass();
        boolean z = !Intrinsics.areEqual(GrouponTabFeedsSettings.LIZ().LJ(), "GET");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchFeedV3...isEnablePost = ");
        sb.append(z);
        log.d("NearbyGrouponFeedApi", StringBuilderCache.release(sb));
        if (z) {
            NearbyGrouponFeedApi.RetrofitApi value = NearbyGrouponFeedApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            observableFetchFeed = value.fetchFeedByPost(c976680bPj.LJJIII(), str, mapLIZ);
        } else {
            NearbyGrouponFeedApi.RetrofitApi value2 = NearbyGrouponFeedApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            observableFetchFeed = value2.fetchFeed(c976680bPj.LJJIII(), mapLIZ);
        }
        Observable map = observableFetchFeed.map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(c976690bPk, 68), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026 A[PHI: r11
      0x0026: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:10:0x0024, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C976700bPl LIZIZ(final com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r21, final int r22, final int r23, final java.lang.String r24, final java.lang.String r25, final int r26, final java.lang.String r27, final java.lang.String r28, final java.lang.String r29, final java.lang.String r30, final java.lang.String r31, final java.lang.String r32, final java.lang.String r33) {
        /*
            java.lang.String r0 = "pageType"
            r10 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = X.C1006140cBF.LJIIL(r10)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L67
            java.lang.String r9 = X.C1006140cBF.LIZLLL(r10)
        L15:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIJ(r10)
            java.lang.String r12 = ""
            if (r0 == 0) goto L23
            java.lang.String r11 = r0.getName()
            if (r11 != 0) goto L26
        L23:
            r11 = r12
            if (r0 == 0) goto L2b
        L26:
            java.lang.String r0 = r0.roamCityCode
            if (r0 == 0) goto L2b
            r12 = r0
        L2b:
            r15 = 0
            X.0bUb r8 = X.C989900bl3.LJIIJJI(r10)
            com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyRequestParamsKt$genCommonRequestParams$1 r3 = new com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyRequestParamsKt$genCommonRequestParams$1
            r21 = r33
            r20 = r32
            r19 = r31
            r18 = r30
            r17 = r29
            r16 = r28
            r6 = r27
            r14 = r26
            r13 = r25
            r7 = r24
            r4 = r23
            r5 = r22
            r3.<init>()
            X.0bPl r2 = new X.0bPl
            r2.<init>()
            boolean r0 = X.C990220blZ.LIZ()
            r2.LIZ = r0
            java.lang.String r1 = com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager.LIZ()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LJIIJJI = r1
            r3.invoke(r2)
            return r2
        L67:
            java.lang.String r9 = X.C1006140cBF.LJIIL(r10)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyRequestParamsKt.LIZIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, int, int, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):X.0bPl");
    }
}
