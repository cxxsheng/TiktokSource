package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct;
import com.ss.android.ugc.aweme.property.AIGCUgcFusionToolsPageInspirationRecommendCnt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class AIGCInspirationRecommendDataRepo {
    public static final int LJFF = ((Number) AIGCUgcFusionToolsPageInspirationRecommendCnt.LIZ.getValue()).intValue();
    public final String LIZ;
    public final InspirationRecommendRequest LIZIZ;
    public final Mutex LIZJ;
    public final Map<InspirationRecommendRequest, Pair<Boolean, Integer>> LIZLLL;
    public final Map<InspirationRecommendRequest, List<AigcInspirationStruct>> LJ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6 A[Catch: all -> 0x0186, TryCatch #0 {all -> 0x0186, blocks: (B:36:0x00da, B:37:0x00dd, B:39:0x00e6, B:40:0x00f2, B:42:0x00f8, B:44:0x00fe, B:45:0x0102, B:47:0x0111, B:49:0x0117, B:56:0x0125, B:58:0x0133, B:59:0x0137, B:61:0x014f, B:63:0x0157, B:64:0x0159, B:65:0x0164, B:66:0x0167, B:68:0x0177, B:69:0x017b), top: B:81:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0125 A[Catch: all -> 0x0186, TryCatch #0 {all -> 0x0186, blocks: (B:36:0x00da, B:37:0x00dd, B:39:0x00e6, B:40:0x00f2, B:42:0x00f8, B:44:0x00fe, B:45:0x0102, B:47:0x0111, B:49:0x0117, B:56:0x0125, B:58:0x0133, B:59:0x0137, B:61:0x014f, B:63:0x0157, B:64:0x0159, B:65:0x0164, B:66:0x0167, B:68:0x0177, B:69:0x017b), top: B:81:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167 A[Catch: all -> 0x0186, TryCatch #0 {all -> 0x0186, blocks: (B:36:0x00da, B:37:0x00dd, B:39:0x00e6, B:40:0x00f2, B:42:0x00f8, B:44:0x00fe, B:45:0x0102, B:47:0x0111, B:49:0x0117, B:56:0x0125, B:58:0x0133, B:59:0x0137, B:61:0x014f, B:63:0x0157, B:64:0x0159, B:65:0x0164, B:66:0x0167, B:68:0x0177, B:69:0x017b), top: B:81:0x00da }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Pair<? extends com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus, ? extends java.util.List<com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct>>> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCInspirationRecommendDataRepo.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AIGCInspirationRecommendDataRepo(String creationId, InspirationRecommendRequest request) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = creationId;
        this.LIZIZ = request;
        this.LIZJ = MutexKt.Mutex$default(false, 1, null);
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
    }
}
