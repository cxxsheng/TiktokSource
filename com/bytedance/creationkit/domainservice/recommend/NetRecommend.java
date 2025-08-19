package com.bytedance.creationkit.domainservice.recommend;

import X.C1874860ymP;
import X.C1875180ymv;
import X.C1875260yn3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetRecommend {
    public final C1875180ymv LIZ;
    public final C1875260yn3 LIZIZ;
    public final Lazy LIZJ;

    public static final class RecommendResultNullException extends RuntimeException {
        public final int code;
        public final String logId;
        public final String msg;

        public final int getCode() {
            return this.code;
        }

        public final String getLogId() {
            return this.logId;
        }

        public final String getMsg() {
            return this.msg;
        }

        public RecommendResultNullException(int i, String msg, String logId) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(logId, "logId");
            this.code = i;
            this.msg = msg;
            this.logId = logId;
        }
    }

    public NetRecommend(C1875180ymv recommendConfig, C1875260yn3 requestModel) {
        Intrinsics.checkNotNullParameter(recommendConfig, "recommendConfig");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        this.LIZ = recommendConfig;
        this.LIZIZ = requestModel;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 72));
        C1874860ymP.LIZJ("feature_extract_creator ", "init NetRecommend");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d9 A[PHI: r14
      0x01d9: PHI (r14v5 int) = (r14v2 int), (r14v7 int) binds: [B:91:0x01d5, B:24:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.bytedance.creationkit.domainservice.model.MaterialFeatureBean> r22, final kotlin.jvm.functions.Function2<? super com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData, ? super com.bytedance.creationkit.domainservice.recommend.NetRecommend.RecommendResultNullException, kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creationkit.domainservice.recommend.NetRecommend.LIZ(java.util.List, kotlin.jvm.functions.Function2):void");
    }
}
