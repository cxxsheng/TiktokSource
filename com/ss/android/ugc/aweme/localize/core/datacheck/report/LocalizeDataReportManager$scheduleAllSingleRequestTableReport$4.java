package com.ss.android.ugc.aweme.localize.core.datacheck.report;

import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager$scheduleAllSingleRequestTableReport$4", f = "LocalizeDataReportManager.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeDataReportManager$scheduleAllSingleRequestTableReport$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $reportNowItems;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDataReportManager$scheduleAllSingleRequestTableReport$4(List<String> list, Continuation<? super LocalizeDataReportManager$scheduleAllSingleRequestTableReport$4> continuation) {
        super(2, continuation);
        this.$reportNowItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDataReportManager$scheduleAllSingleRequestTableReport$4(this.$reportNowItems, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            it = this.$reportNowItems.iterator();
        }
        while (it.hasNext()) {
            String str = (String) it.next();
            LocalizeDataReportManager localizeDataReportManager = LocalizeDataReportManager.LIZ;
            this.L$0 = it;
            this.label = 1;
            if (localizeDataReportManager.LJ(str, true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
