package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$sendPetTickle$2", f = "TickleServiceLogic.kt", i = {0}, l = {173}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
/* loaded from: classes54.dex */
public final class TickleServiceLogic$sendPetTickle$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $botUid;
    public final /* synthetic */ long $convShortId;
    public final /* synthetic */ String $source;
    public long J$0;
    public int label;
    public final /* synthetic */ TickleServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleServiceLogic$sendPetTickle$2(TickleServiceLogic tickleServiceLogic, long j, String str, long j2, Continuation<? super TickleServiceLogic$sendPetTickle$2> continuation) {
        super(2, continuation);
        this.this$0 = tickleServiceLogic;
        this.$convShortId = j;
        this.$source = str;
        this.$botUid = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleServiceLogic$sendPetTickle$2(this.this$0, this.$convShortId, this.$source, this.$botUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0150  */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.0FOj] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$sendPetTickle$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
