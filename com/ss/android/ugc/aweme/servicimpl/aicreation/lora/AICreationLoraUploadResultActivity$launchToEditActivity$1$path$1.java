package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1", f = "AICreationLoraUploadResultActivity.kt", i = {}, l = {610}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ List<AICreationLoraImageCheckResult> $validResults;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1(List<AICreationLoraImageCheckResult> list, Continuation<? super AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1> continuation) {
        super(2, continuation);
        this.$validResults = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1(this.$validResults, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r3 = 1
            if (r0 == 0) goto L1e
            if (r0 != r3) goto L99
            kotlin.ResultKt.throwOnFailure(r12)
        Le:
            X.0GLw r12 = (X.C418370GLw) r12
            java.lang.String r0 = r12.LIZ
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L8d
            java.lang.String r0 = r12.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L1e:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r0 = r11.$validResults
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult r0 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult) r0
            if (r0 == 0) goto L89
            int r0 = r0.e
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            if (r1 == 0) goto L89
            int r0 = r1.intValue()
            if (r0 != r3) goto L7e
            r4 = 2131231594(0x7f08036a, float:1.8079273E38)
        L3c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "res://"
            r1.append(r0)
            android.content.Context r0 = X.C765500Tth.LIZIZ()
            java.lang.String r0 = r0.getPackageName()
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r4 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            r7 = 0
            java.lang.String r8 = "fusion"
            r11.label = r3
            r6 = 1
            r9 = 1
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2 r10 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2
            r10.<init>(r4)
            java.lang.Object r12 = r4.LJII(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r2) goto Le
            return r2
        L7e:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L89
            r4 = 2131231595(0x7f08036b, float:1.8079275E38)
            goto L3c
        L89:
            r4 = 2131231596(0x7f08036c, float:1.8079277E38)
            goto L3c
        L8d:
            java.util.List<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult> r1 = r11.$validResults
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult r0 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult) r0
            java.lang.String r0 = r0.d
            return r0
        L99:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity$launchToEditActivity$1$path$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
