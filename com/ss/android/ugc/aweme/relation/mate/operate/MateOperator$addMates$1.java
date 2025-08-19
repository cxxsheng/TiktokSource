package com.ss.android.ugc.aweme.relation.mate.operate;

import X.C19311510a6;
import X.C194804113f;
import X.InterfaceC19311910aA;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.BatchAddMateResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addMates$1", f = "MateOperator.kt", i = {1}, l = {347, 381, 398}, m = "invokeSuspend", n = {"it"}, s = {"L$2"})
/* loaded from: classes33.dex */
public final class MateOperator$addMates$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AddMateExtraParams $addMateExtraParams;
    public final /* synthetic */ InterfaceC19311910aA<BatchAddMateResponse> $callback;
    public final /* synthetic */ C194804113f $monitor;
    public final /* synthetic */ List<C19311510a6> $userParams;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$addMates$1(List<C19311510a6> list, AddMateExtraParams addMateExtraParams, C194804113f c194804113f, InterfaceC19311910aA<BatchAddMateResponse> interfaceC19311910aA, Continuation<? super MateOperator$addMates$1> continuation) {
        super(2, continuation);
        this.$userParams = list;
        this.$addMateExtraParams = addMateExtraParams;
        this.$monitor = c194804113f;
        this.$callback = interfaceC19311910aA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$addMates$1(this.$userParams, this.$addMateExtraParams, this.$monitor, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021a  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.ss.android.ugc.aweme.base.api.BaseResponse] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addMates$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
