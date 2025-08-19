package com.ss.android.ugc.aweme.challenge.ui.utils;

import X.InterfaceC1331040kdH;
import android.app.Activity;
import com.ss.android.ugc.aweme.discover.model.Challenge;

/* loaded from: classes22.dex */
public final class CommerceChallengeUtils$Companion$gotoRecord$result$3 implements InterfaceC1331040kdH {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ Challenge LIZIZ;
    public final /* synthetic */ String LIZJ;

    public CommerceChallengeUtils$Companion$gotoRecord$result$3(Activity activity, Challenge challenge, String str) {
        this.LIZ = activity;
        this.LIZIZ = challenge;
        this.LIZJ = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.content.Context] */
    @Override // X.InterfaceC1331040kdH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1331140kdR r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1
            if (r0 == 0) goto Ldc
            r5 = r13
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1 r5 = (com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ldc
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 2
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L68
            if (r0 != r7) goto Le3
            java.lang.Object r8 = r5.L$2
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder r8 = (com.ss.android.ugc.aweme.services.external.ui.RecordConfig.Builder) r8
            java.lang.Object r9 = r5.L$1
            com.ss.android.ugc.aweme.discover.model.Challenge r9 = (com.ss.android.ugc.aweme.discover.model.Challenge) r9
            java.lang.Object r2 = r5.L$0
            android.content.Context r2 = (android.content.Context) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L32:
            com.ss.android.ugc.aweme.services.AsyncAVService r1 = (com.ss.android.ugc.aweme.services.AsyncAVService) r1
            if (r1 == 0) goto L45
            com.ss.android.ugc.aweme.services.external.IUIService r0 = r1.uiService()
            com.ss.android.ugc.aweme.services.external.ui.IRecordService r1 = r0.recordService()
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig r0 = r8.build()
            r1.startRecord(r2, r0, r9)
        L45:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L4a:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r0 = 0
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r1.asyncSpi(r0)
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 158(0x9e, float:2.21E-43)
            r1.<init>(r2, r0)
            r5.L$0 = r11
            r5.label = r3
            java.lang.Object r9 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r5, r1)
            if (r9 != r6) goto L66
            return r6
        L66:
            r8 = r11
            goto L75
        L68:
            java.lang.Object r8 = r5.L$0
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3 r8 = (com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3) r8
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r9 = r1.m1875unboximpl()
        L75:
            java.lang.Throwable r10 = kotlin.Result.m1869exceptionOrNullimpl(r9)
            if (r10 == 0) goto La8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AsyncService "
            r1.append(r0)
            java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getQualifiedName()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "CategoryServices: "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r10, r0)
        La8:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
            if (r0 != 0) goto Laf
            r4 = r9
        Laf:
            com.ss.android.ugc.aweme.services.IExternalService r4 = (com.ss.android.ugc.aweme.services.IExternalService) r4
            if (r4 == 0) goto L45
            android.app.Activity r2 = r8.LIZ
            com.ss.android.ugc.aweme.discover.model.Challenge r9 = r8.LIZIZ
            java.lang.String r1 = r8.LIZJ
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r0 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder r8 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LIZIZ(r4, r2, r9, r1)
            boolean r0 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LJIIIIZZ(r9)
            if (r0 == 0) goto Lcb
            r8.isDynamicRecord(r3)
        Lcb:
            r5.L$0 = r2
            r5.L$1 = r9
            r5.L$2 = r8
            r5.label = r7
            java.lang.String r0 = "ChallengeDetail"
            java.lang.Object r1 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r4, r0, r5)
            if (r1 != r6) goto L32
            return r6
        Ldc:
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1 r5 = new com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3$tryAction$1
            r5.<init>(r11, r13)
            goto L12
        Le3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$3.LIZ(X.0kdR, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
