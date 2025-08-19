package com.ss.android.ugc.gamora.recorder.inspire;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent$updateUnreadRecordInfo$job$1", f = "InspireUIStateComponent.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireUIComponent$updateUnreadRecordInfo$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $processingCount;
    public final /* synthetic */ String $tipText;
    public final /* synthetic */ List<String> $unreadCompleteList;
    public int label;
    public final /* synthetic */ InspireUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireUIComponent$updateUnreadRecordInfo$job$1(InspireUIComponent inspireUIComponent, List<String> list, String str, int i, Continuation<? super InspireUIComponent$updateUnreadRecordInfo$job$1> continuation) {
        super(2, continuation);
        this.this$0 = inspireUIComponent;
        this.$unreadCompleteList = list;
        this.$tipText = str;
        this.$processingCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireUIComponent$updateUnreadRecordInfo$job$1(this.this$0, this.$unreadCompleteList, this.$tipText, this.$processingCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 1
            if (r0 == 0) goto L68
            if (r0 != r6) goto L8e
            kotlin.ResultKt.throwOnFailure(r9)
        Le:
            com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent r1 = r8.this$0
            java.util.List<java.lang.String> r0 = r8.$unreadCompleteList
            int r4 = r0.size()
            X.0GTq r0 = r1.s0()
            androidx.lifecycle.LiveData r0 = r0.gO0()
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse) r0
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r3 = X.C0GHO.LIZIZ(r0)
        L2a:
            r2 = 0
            if (r3 == 0) goto L5f
            int r1 = r3.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFinished
            int r0 = r0.getValue()
            if (r1 != r0) goto L4c
            com.ss.android.ugc.gamora.recorder.inspire.InspireAIArchivesBannerType r0 = com.ss.android.ugc.gamora.recorder.inspire.InspireAIArchivesBannerType.AiPortraitFinished
            int r0 = r0.getValue()
        L3f:
            if (r4 > 0) goto L42
            r6 = 0
        L42:
            com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils.LJIJI(r0, r4, r6)
            com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent r0 = r8.this$0
            r0.j = r2
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            int r1 = r3.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitRunning
            int r0 = r0.getValue()
            if (r1 != r0) goto L5f
            com.ss.android.ugc.gamora.recorder.inspire.InspireAIArchivesBannerType r0 = com.ss.android.ugc.gamora.recorder.inspire.InspireAIArchivesBannerType.AiPortraitRunning
            int r0 = r0.getValue()
            goto L3f
        L5f:
            com.ss.android.ugc.gamora.recorder.inspire.InspireAIArchivesBannerType r0 = com.ss.android.ugc.gamora.recorder.inspire.InspireAIArchivesBannerType.NoAiPortraitNoHistory
            int r0 = r0.getValue()
            goto L3f
        L66:
            r3 = 0
            goto L2a
        L68:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent r5 = r8.this$0
            kotlin.jvm.internal.ALambdaS15S1101000_9 r4 = new kotlin.jvm.internal.ALambdaS15S1101000_9
            java.lang.String r3 = r8.$tipText
            java.util.List<java.lang.String> r2 = r8.$unreadCompleteList
            int r1 = r8.$processingCount
            r0 = 12
            r4.<init>(r3, r2, r1, r0)
            r5.setState(r4)
            com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent r0 = r8.this$0
            boolean r0 = r0.j
            if (r0 == 0) goto L49
            r8.label = r6
            r0 = 200(0xc8, double:9.9E-322)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
            if (r0 != r7) goto Le
            return r7
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent$updateUnreadRecordInfo$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
