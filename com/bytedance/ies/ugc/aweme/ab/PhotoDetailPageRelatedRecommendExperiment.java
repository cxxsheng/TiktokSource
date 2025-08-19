package com.bytedance.ies.ugc.aweme.ab;

import X.C964050b5M;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("AWEFullPageEnableRelatedRecommend")
/* loaded from: classes18.dex */
public final class PhotoDetailPageRelatedRecommendExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C964050b5M LIZ = new C964050b5M(false, CollectionsKt__CollectionsKt.emptyList(), "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(12));

    /* JADX WARN: Removed duplicated region for block: B:31:0x005f A[PHI: r2
      0x005f: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String), (r2v3 java.lang.String) binds: [B:29:0x005c, B:11:0x001d, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C1068860doP r6) {
        /*
            kotlin.Lazy r5 = com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment.LIZIZ
            java.lang.Object r0 = r5.getValue()
            X.0b5M r0 = (X.C964050b5M) r0
            boolean r0 = r0.LIZ()
            r4 = 0
            if (r0 != 0) goto L10
            return r4
        L10:
            r3 = 0
            if (r6 == 0) goto L5b
            com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams r0 = r6.LIZ
            if (r0 == 0) goto L5b
            java.lang.String r2 = r0.getEventType()
        L1b:
            com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams r0 = r6.LIZ
            if (r0 == 0) goto L5f
            android.os.Bundle r1 = r0.getExtraBundle()
            if (r1 == 0) goto L5f
            java.lang.String r0 = "nested_photo_page"
            boolean r1 = r1.getBoolean(r0)
        L2b:
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.businessService()
            boolean r0 = r0.isPersonalRecommendOn()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r5.getValue()
            X.0b5M r0 = (X.C964050b5M) r0
            java.util.List r0 = r0.LIZJ()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            if (r0 == 0) goto L5a
            if (r1 != 0) goto L5a
            if (r6 == 0) goto L4b
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r6.LIZIZ
        L4b:
            boolean r0 = X.C1660490tCe.LJIIJJI(r3)
            if (r0 != 0) goto L5a
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            boolean r0 = r0.LJJJI()
            if (r0 != 0) goto L5a
            r4 = 1
        L5a:
            return r4
        L5b:
            r2 = r3
            if (r6 == 0) goto L5f
            goto L1b
        L5f:
            r1 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment.LIZ(X.0doP):boolean");
    }
}
