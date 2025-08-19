package com.ss.android.ugc.aweme.localize.service.storage.read.query;

import X.C377410EkC;
import X.C378090ElI;
import X.InterfaceC377530EkO;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.read.query.MultiTableJoinQueryTask$queryAsync$3$joinRet$1", f = "MultiTableJoinQueryTask.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MultiTableJoinQueryTask$queryAsync$3$joinRet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C378090ElI<? extends List<? extends InterfaceC377530EkO>>>, Object> {
    public final /* synthetic */ List<String> $primaryIds;
    public final /* synthetic */ C377410EkC $tableInfo;
    public int label;
    public final /* synthetic */ MultiTableJoinQueryTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTableJoinQueryTask$queryAsync$3$joinRet$1(C377410EkC c377410EkC, List<String> list, MultiTableJoinQueryTask multiTableJoinQueryTask, Continuation<? super MultiTableJoinQueryTask$queryAsync$3$joinRet$1> continuation) {
        super(2, continuation);
        this.$tableInfo = c377410EkC;
        this.$primaryIds = list;
        this.this$0 = multiTableJoinQueryTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiTableJoinQueryTask$queryAsync$3$joinRet$1(this.$tableInfo, this.$primaryIds, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C378090ElI<? extends List<? extends InterfaceC377530EkO>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[LOOP:1: B:47:0x0169->B:94:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.service.storage.read.query.MultiTableJoinQueryTask$queryAsync$3$joinRet$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
