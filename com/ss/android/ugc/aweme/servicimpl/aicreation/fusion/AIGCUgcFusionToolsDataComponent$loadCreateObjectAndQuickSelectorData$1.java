package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1", f = "AIGCUgcFusionToolsDataComponent.kt", i = {}, l = {477, 478, 478, 479, 480, 481}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, Continuation<? super AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r5 = 1
            switch(r0) {
                case 0: goto L13;
                case 1: goto Lbb;
                case 2: goto L4c;
                case 3: goto Lbb;
                case 4: goto Lbb;
                case 5: goto Lbb;
                case 6: goto Lbb;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L13:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r0 = r6.this$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r3 = r0.b
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r1 = r3.LIZ
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData.DataType.EMPTY
            if (r1 != r0) goto L33
            java.lang.String r0 = r3.LJFF
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r0 = r6.this$0
            r6.label = r5
            java.lang.Object r0 = r0.u0(r6)
            if (r0 != r2) goto Lbe
            return r2
        L33:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r3 = r6.this$0
            r0 = 2
            r6.label = r0
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2 r1 = new com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$shouldVerifyCacheAlbumImage$2
            r1.<init>(r4)
            r0 = 472(0x1d8, float:6.61E-43)
            kotlin.jvm.internal.AFLambdaS305S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS305S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS305S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS305S0000000_9) r0
            java.lang.Object r7 = r3.T0(r1, r0, r6)
            if (r7 != r2) goto L4f
            return r2
        L4c:
            kotlin.ResultKt.throwOnFailure(r7)
        L4f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            if (r0 != 0) goto Laf
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r0 = r6.this$0
            boolean r0 = r0.U0()
            if (r0 != 0) goto Laf
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r0 = r6.this$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r1 = r0.b
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r0 = r1.LIZ
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r3 = com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData.DataType.SHOOT_SAME
            if (r0 != r3) goto L83
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r0 = r1.LJIIIIZZ
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType r1 = r0.getCreateObjectType()
        L71:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType.Portrait
            if (r1 != r0) goto L83
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r1 = r6.this$0
            r0 = 4
            r6.label = r0
            java.lang.Object r0 = r1.B0(r6)
            if (r0 != r2) goto Lbe
            return r2
        L81:
            r1 = r4
            goto L71
        L83:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r0 = r6.this$0
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData r1 = r0.b
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData$DataType r0 = r1.LIZ
            if (r0 != r3) goto La3
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r0 = r1.LJIIIIZZ
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType r4 = r0.getCreateObjectType()
        L93:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType.Medias
            if (r4 != r0) goto La3
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r1 = r6.this$0
            r0 = 5
            r6.label = r0
            java.lang.Object r0 = r1.A0(r6)
            if (r0 != r2) goto Lbe
            return r2
        La3:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r1 = r6.this$0
            r0 = 6
            r6.label = r0
            java.lang.Object r0 = r1.x0(r6)
            if (r0 != r2) goto Lbe
            return r2
        Laf:
            com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent r1 = r6.this$0
            r0 = 3
            r6.label = r0
            java.lang.Object r0 = r1.t0(r6)
            if (r0 != r2) goto Lbe
            return r2
        Lbb:
            kotlin.ResultKt.throwOnFailure(r7)
        Lbe:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent$loadCreateObjectAndQuickSelectorData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
