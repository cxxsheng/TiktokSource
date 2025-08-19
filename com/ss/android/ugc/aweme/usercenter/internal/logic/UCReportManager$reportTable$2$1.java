package com.ss.android.ugc.aweme.usercenter.internal.logic;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportResponse;
import com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager$reportTable$2$1", f = "UCReportManager.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCReportManager$reportTable$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReportResponse>, Object> {
    public final /* synthetic */ List<UCRowStruct> $rows;
    public final /* synthetic */ UCTable $table;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCReportManager$reportTable$2$1(UCTable uCTable, List<UCRowStruct> list, Continuation<? super UCReportManager$reportTable$2$1> continuation) {
        super(2, continuation);
        this.$table = uCTable;
        this.$rows = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UCReportManager$reportTable$2$1(this.$table, this.$rows, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReportResponse> continuation) {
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
            UserCenterNetRepo userCenterNetRepo = UserCenterNetRepo.LIZ;
            UCTable uCTable = this.$table;
            List<UCRowStruct> list = this.$rows;
            this.label = 1;
            obj = userCenterNetRepo.LJFF(uCTable, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
