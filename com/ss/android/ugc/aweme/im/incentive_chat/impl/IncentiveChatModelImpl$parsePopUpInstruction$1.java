package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$parsePopUpInstruction$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {2063}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class IncentiveChatModelImpl$parsePopUpInstruction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $data;
    public final /* synthetic */ IncentiveChatModelImpl.InstructionFrom $enterFrom;
    public Object L$0;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$parsePopUpInstruction$1(IncentiveChatModelImpl.InstructionFrom instructionFrom, String str, IncentiveChatModelImpl incentiveChatModelImpl, Continuation<? super IncentiveChatModelImpl$parsePopUpInstruction$1> continuation) {
        super(2, continuation);
        this.$enterFrom = instructionFrom;
        this.$data = str;
        this.this$0 = incentiveChatModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$parsePopUpInstruction$1(this.$enterFrom, this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0096 -> B:6:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 12
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L3e
            if (r0 != r3) goto L99
            java.lang.Object r7 = r8.L$0
            java.util.Iterator r7 = (java.util.Iterator) r7
            kotlin.ResultKt.throwOnFailure(r9)
        L15:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L7c
            int r0 = r9.length()
            if (r0 <= 0) goto L7c
            X.16ET r0 = X.C1849460y7R.LIZ(r9)
            r0.LIZIZ()
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.INCENTIVE_SHARE_TASK
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "open schema="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1749990vX0.LIZ(r2, r0, r4, r4, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.INCENTIVE_CHAT
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseRedPacketInstruction,enterFrom="
            r1.append(r0)
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$InstructionFrom r0 = r8.$enterFrom
            r1.append(r0)
            java.lang.String r0 = ",data="
            r1.append(r0)
            java.lang.String r0 = r8.$data
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1749990vX0.LIZ(r2, r0, r4, r4, r5)
            java.lang.String r1 = r8.$data
            X.0yGp r0 = new X.0yGp
            r0.<init>()
            java.lang.reflect.Type r0 = r0.getType()
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIIIZZ(r1, r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L78
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L78:
            java.util.Iterator r7 = r0.iterator()
        L7c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r2 = r7.next()
            X.0Fs6 r2 = (X.C407790Fs6) r2
            if (r2 == 0) goto L7c
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl r1 = r8.this$0
            com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$InstructionFrom r0 = r8.$enterFrom
            r8.L$0 = r7
            r8.label = r3
            java.lang.Object r9 = r1.LJJJLL(r0, r2, r8)
            if (r9 != r6) goto L15
            return r6
        L99:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$parsePopUpInstruction$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
