package com.ss.android.ugc.aweme.relation.mate.operate;

import X.C19311510a6;
import X.C194804113f;
import X.InterfaceC19311910aA;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addOrAcceptMate$1", f = "MateOperator.kt", i = {0, 0, 1, 1}, l = {120, 179, 222}, m = "invokeSuspend", n = {"formerFollowerRequestStatus", "hasFollowBeforeAdd", "it", "hasFollowBeforeAdd"}, s = {"L$0", "I$0", "L$3", "I$0"})
/* loaded from: classes33.dex */
public final class MateOperator$addOrAcceptMate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC19311910aA<AddMateResponse> $callback;
    public final /* synthetic */ AddMateExtraParams $extraParams;
    public final /* synthetic */ C194804113f $monitor;
    public final /* synthetic */ C19311510a6 $userParams;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$addOrAcceptMate$1(C19311510a6 c19311510a6, AddMateExtraParams addMateExtraParams, C194804113f c194804113f, InterfaceC19311910aA<AddMateResponse> interfaceC19311910aA, Continuation<? super MateOperator$addOrAcceptMate$1> continuation) {
        super(2, continuation);
        this.$userParams = c19311510a6;
        this.$extraParams = addMateExtraParams;
        this.$monitor = c194804113f;
        this.$callback = interfaceC19311910aA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$addOrAcceptMate$1(this.$userParams, this.$extraParams, this.$monitor, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb A[Catch: all -> 0x011d, TryCatch #4 {all -> 0x011d, blocks: (B:60:0x00e3, B:62:0x00eb, B:63:0x00f1), top: B:202:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0151  */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 1061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addOrAcceptMate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
