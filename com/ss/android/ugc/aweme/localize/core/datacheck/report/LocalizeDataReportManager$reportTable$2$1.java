package com.ss.android.ugc.aweme.localize.core.datacheck.report;

import X.C376860EjJ;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager$reportTable$2$1", f = "LocalizeDataReportManager.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeDataReportManager$reportTable$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C376860EjJ>, Object> {
    public final /* synthetic */ List<JsonObject> $rows;
    public final /* synthetic */ String $table;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDataReportManager$reportTable$2$1(String str, List<JsonObject> list, Continuation<? super LocalizeDataReportManager$reportTable$2$1> continuation) {
        super(2, continuation);
        this.$table = str;
        this.$rows = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDataReportManager$reportTable$2$1(this.$table, this.$rows, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C376860EjJ> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LocalizeNetRepo localizeNetRepo = LocalizeNetRepo.LIZ;
            String str = this.$table;
            List<JsonObject> list = this.$rows;
            this.label = 1;
            obj = localizeNetRepo.LIZLLL(str, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
