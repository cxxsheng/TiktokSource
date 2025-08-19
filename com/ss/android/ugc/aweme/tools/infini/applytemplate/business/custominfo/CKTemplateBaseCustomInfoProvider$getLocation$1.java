package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider$getLocation$1", f = "CKTemplateBaseCustomInfoProvider.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateBaseCustomInfoProvider$getLocation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends double[], ? extends Boolean>>, Object> {
    public final /* synthetic */ NPCustomSlotInfo $customSlotInfo;
    public int label;
    public final /* synthetic */ CKTemplateBaseCustomInfoProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateBaseCustomInfoProvider$getLocation$1(CKTemplateBaseCustomInfoProvider cKTemplateBaseCustomInfoProvider, NPCustomSlotInfo nPCustomSlotInfo, Continuation<? super CKTemplateBaseCustomInfoProvider$getLocation$1> continuation) {
        super(2, continuation);
        this.this$0 = cKTemplateBaseCustomInfoProvider;
        this.$customSlotInfo = nPCustomSlotInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKTemplateBaseCustomInfoProvider$getLocation$1(this.this$0, this.$customSlotInfo, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends double[], ? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<double[], Boolean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<double[], Boolean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r9 = 1
            if (r0 == 0) goto Lf
            if (r0 != r9) goto L82
            kotlin.ResultKt.throwOnFailure(r11)
        Le:
            return r11
        Lf:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r0 = X.C0TRM.LJII()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider r1 = r10.this$0
            com.bytedance.creationkit.jni.NPCustomSlotInfo r0 = r10.$customSlotInfo
            kotlin.Pair r1 = r1.LIZLLL(r0)
            java.lang.Object r0 = r1.getFirst()
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = (com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode) r0
            java.lang.Object r2 = r1.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            int[] r1 = X.C430890GoG.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r9) goto L50
            r0 = 2
            if (r1 != r0) goto L5b
            r0 = 23
            double[] r7 = com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager.LJIILIIL(r0, r2)
        L3f:
            if (r7 == 0) goto L5b
            int r6 = r7.length
            r5 = 0
        L43:
            if (r5 >= r6) goto L8a
            r3 = r7[r5]
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L5b
            int r5 = r5 + 1
            goto L43
        L50:
            java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIIIZ(r2)
            if (r0 == 0) goto L5b
            double[] r7 = r0.LJIIIIZZ()
            goto L3f
        L5b:
            r10.label = r9
            kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)
            r2.<init>(r0)
            android.content.Context r1 = X.C765500Tth.LIZIZ()
            X.0KrG r0 = new X.0KrG
            r0.<init>()
            X.C1GAI.LIZJ(r1, r0)
            java.lang.Object r11 = r2.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r11 != r0) goto L7f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)
        L7f:
            if (r11 != r8) goto Le
            return r8
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8a:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider$getLocation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
