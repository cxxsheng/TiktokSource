package com.ss.android.ugc.aweme.relation.mate.operate;

import X.C19311510a6;
import X.C194804113f;
import X.InterfaceC19311910aA;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.RemoveMateResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$removeMate$1", f = "MateOperator.kt", i = {}, l = {579, 601, 606}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class MateOperator$removeMate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AddMateExtraParams $addMateExtraParams;
    public final /* synthetic */ InterfaceC19311910aA<RemoveMateResponse> $callback;
    public final /* synthetic */ C194804113f $monitor;
    public final /* synthetic */ C19311510a6 $userParams;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$removeMate$1(C19311510a6 c19311510a6, C194804113f c194804113f, AddMateExtraParams addMateExtraParams, InterfaceC19311910aA<RemoveMateResponse> interfaceC19311910aA, Continuation<? super MateOperator$removeMate$1> continuation) {
        super(2, continuation);
        this.$userParams = c19311510a6;
        this.$monitor = c194804113f;
        this.$addMateExtraParams = addMateExtraParams;
        this.$callback = interfaceC19311910aA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$removeMate$1(this.$userParams, this.$monitor, this.$addMateExtraParams, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$removeMate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
