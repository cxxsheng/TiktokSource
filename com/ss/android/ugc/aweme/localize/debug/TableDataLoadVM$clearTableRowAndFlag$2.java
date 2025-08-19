package com.ss.android.ugc.aweme.localize.debug;

import X.C376590Eis;
import X.C376620Eiv;
import X.C376790EjC;
import X.C377360Ek7;
import X.InterfaceC376920EjP;
import X.InterfaceC377620EkX;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$clearTableRowAndFlag$2", f = "OneTableDebugVM.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TableDataLoadVM$clearTableRowAndFlag$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TableDataLoadVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableDataLoadVM$clearTableRowAndFlag$2(TableDataLoadVM tableDataLoadVM, Continuation<? super TableDataLoadVM$clearTableRowAndFlag$2> continuation) {
        super(2, continuation);
        this.this$0 = tableDataLoadVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableDataLoadVM$clearTableRowAndFlag$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            String table = this.this$0.LIZIZ;
            Intrinsics.checkNotNullParameter(table, "table");
            C376590Eis.LIZ(table);
            C376790EjC.LJIIIZ(0L, table);
            C376790EjC.LJI(0L, table);
            C376790EjC.LJIIIIZZ(0, table);
            TableDataLoadVM tableDataLoadVM = this.this$0;
            tableDataLoadVM.getClass();
            InterfaceC376920EjP interfaceC376920EjPLIZ = C376620Eiv.LIZ(tableDataLoadVM.LIZIZ, OutAbilityKt.LIZ().LIZ());
            if (interfaceC376920EjPLIZ != null) {
                InterfaceC377620EkX interfaceC377620EkXLJ = interfaceC376920EjPLIZ.LJ();
                Lazy<Set<String>> lazy = StorageOperateParam.LIZLLL;
                interfaceC377620EkXLJ.LJI(C377360Ek7.LIZIZ(null, "debug"));
            }
            TableDataLoadVM tableDataLoadVM2 = this.this$0;
            this.label = 1;
            if (tableDataLoadVM2.LIZLLL(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
