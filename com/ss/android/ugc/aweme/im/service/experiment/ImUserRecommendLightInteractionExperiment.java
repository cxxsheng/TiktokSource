package com.ss.android.ugc.aweme.im.service.experiment;

import X.C20861516dW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;

@ABKey("im_user_recommend_light_interaction")
/* loaded from: classes38.dex */
public final class ImUserRecommendLightInteractionExperiment {
    public static final ImUserRecommendLightInteractionExperiment LIZ = new ImUserRecommendLightInteractionExperiment();

    @Group(isDefault = true, value = "线上默认")
    public static final C20861516dW LIZIZ = new C20861516dW(true, "user_recommend_v2", "", 1);
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    static {
        /*
            com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment r0 = new com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment
            r0.<init>()
            com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment.LIZ = r0
            X.16dW r5 = new X.16dW
            r4 = 1
            r3 = 1
            java.lang.String r2 = "user_recommend_v2"
            java.lang.String r1 = ""
            r0 = 1
            r5.<init>(r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment.LIZIZ = r5
            r0 = 178(0xb2, float:2.5E-43)
            kotlin.jvm.internal.AFLambdaS340S0000000_42 r0 = kotlin.jvm.internal.AFLambdaS340S0000000_42.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS340S0000000_42 r0 = (kotlin.jvm.internal.AFLambdaS340S0000000_42) r0
            kotlin.Lazy r1 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment.LIZJ = r1
            java.lang.Object r0 = r1.getValue()
            X.16dW r0 = (X.C20861516dW) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r1.getValue()
            r0.getClass()
        L36:
            java.lang.Object r0 = r1.getValue()
            X.16dW r0 = (X.C20861516dW) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r1.getValue()
            X.16dW r0 = (X.C20861516dW) r0
            int r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r4) goto L52
        L4f:
            com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment.LIZLLL = r0
            return
        L52:
            r0 = 0
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.service.experiment.ImUserRecommendLightInteractionExperiment.<clinit>():void");
    }
}
