package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GMF;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AIGCEffectDownloadTask$processEffect$2", f = "AIGCEffectDownloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCEffectDownloadTask$processEffect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public int label;
    public final /* synthetic */ C0GMF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectDownloadTask$processEffect$2(C0GMF c0gmf, Effect effect, Continuation<? super AIGCEffectDownloadTask$processEffect$2> continuation) {
        super(2, continuation);
        this.this$0 = c0gmf;
        this.$effect = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCEffectDownloadTask$processEffect$2(this.this$0, this.$effect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r3 = r20
            int r0 = r3.label
            if (r0 != 0) goto Le3
            kotlin.ResultKt.throwOnFailure(r21)
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = r3.$effect
            java.util.Map r1 = kotlin.collections.MapsKt.createMapBuilder()
            java.lang.String r0 = r2.getEffectId()
            r1.put(r0, r2)
            java.util.Map r1 = kotlin.collections.MapsKt.build(r1)
            X.0GMF r0 = r3.this$0
            X.0GL0 r0 = r0.LIZ
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            java.lang.String r0 = r0.getEffectList()
            java.lang.Object r6 = r1.get(r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r6
            if (r6 == 0) goto Ldb
            X.0GMF r0 = r3.this$0
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto L3f
            java.util.List r11 = r0.getRefImageResources()
            if (r11 != 0) goto L9c
        L3f:
            X.0GMF r0 = r3.this$0
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            java.lang.String r1 = r0.getReferenceImageInfoString()
            r2 = 0
            if (r1 == 0) goto L6c
            X.0GMF r0 = r3.this$0
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto Ld9
            java.util.List r0 = r0.getCovers()
            if (r0 == 0) goto Ld9
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.effectmanager.common.model.UrlModel r0 = (com.ss.android.ugc.effectmanager.common.model.UrlModel) r0
            if (r0 == 0) goto Ld9
            java.util.List r0 = r0.getUrl_list()
        L66:
            java.util.List r11 = X.C0GHQ.LJ(r1, r0)
            if (r11 != 0) goto L9c
        L6c:
            X.0GMF r0 = r3.this$0
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto Ld7
            java.lang.String r1 = X.C418540GMn.LJJIFFI(r0)
            if (r1 == 0) goto Ld7
            X.0GMF r0 = r3.this$0
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L98
            java.util.List r0 = r0.getCovers()
            if (r0 == 0) goto L98
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.effectmanager.common.model.UrlModel r0 = (com.ss.android.ugc.effectmanager.common.model.UrlModel) r0
            if (r0 == 0) goto L98
            java.util.List r2 = r0.getUrl_list()
        L98:
            java.util.List r11 = X.C0GHQ.LJ(r1, r2)
        L9c:
            com.ss.android.ugc.gamora.recorder.aicreation.AIGCRecordServiceJumper r2 = new com.ss.android.ugc.gamora.recorder.aicreation.AIGCRecordServiceJumper
            X.0GMF r0 = r3.this$0
            X.0GL0 r4 = r0.LIZ
            r5 = 0
            java.lang.String r8 = X.C418540GMn.LJIIJ(r6)
            X.0GMF r0 = r3.this$0
            X.0GL0 r0 = r0.LIZ
            com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r0 = r0.LIZJ
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r15 = r0.getFusionToolsData()
            if (r15 != 0) goto Lb7
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r15 = X.C0GMH.LIZ(r6, r11)
        Lb7:
            r16 = 0
            r18 = -262289(0xfffffffffffbff6f, float:NaN)
            r19 = 27
            r7 = r5
            r9 = r5
            r10 = r5
            r12 = r5
            r13 = r5
            r14 = r5
            r17 = r5
            X.0GL0 r1 = X.C0GL0.LIZJ(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            X.0GMF r0 = r3.this$0
            X.0GMG r0 = r0.LIZIZ
            r2.<init>(r1, r0)
            r2.LIZ()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld7:
            r11 = r2
            goto L9c
        Ld9:
            r0 = r2
            goto L66
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid effect ID"
            r1.<init>(r0)
            throw r1
        Le3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aicreation.AIGCEffectDownloadTask$processEffect$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
