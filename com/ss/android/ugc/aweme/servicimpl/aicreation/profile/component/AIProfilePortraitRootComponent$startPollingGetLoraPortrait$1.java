package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1", f = "AIProfilePortraitRootComponent.kt", i = {0}, l = {441}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $queryConfig;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1(long j, AIProfilePortraitRootComponent aIProfilePortraitRootComponent, Continuation<? super AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1> continuation) {
        super(2, continuation);
        this.$queryConfig = j;
        this.this$0 = aIProfilePortraitRootComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1 aIProfilePortraitRootComponent$startPollingGetLoraPortrait$1 = new AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1(this.$queryConfig, this.this$0, continuation);
        aIProfilePortraitRootComponent$startPollingGetLoraPortrait$1.L$0 = obj;
        return aIProfilePortraitRootComponent$startPollingGetLoraPortrait$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002b -> B:6:0x0012). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L2e
            if (r0 != r4) goto L36
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.ResultKt.throwOnFailure(r7)
        L12:
            com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent r3 = r6.this$0
            r3.getClass()
            com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene r2 = com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene.AIProfilePortraitHomepage
            X.0GIr r1 = new X.0GIr
            r1.<init>(r3, r0)
            com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt.LIZIZ(r2, r1)
        L21:
            long r1 = r6.$queryConfig
            r6.L$0 = r0
            r6.label = r4
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r1, r6)
            if (r1 != r5) goto L12
            return r5
        L2e:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            goto L21
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$startPollingGetLoraPortrait$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
