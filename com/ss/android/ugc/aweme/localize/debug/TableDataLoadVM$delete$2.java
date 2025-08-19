package com.ss.android.ugc.aweme.localize.debug;

import X.C374500EfV;
import X.C374520EfX;
import X.C376620Eiv;
import X.C376670Ej0;
import X.C377360Ek7;
import X.InterfaceC376920EjP;
import X.InterfaceC377620EkX;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM$delete$2", f = "OneTableDebugVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TableDataLoadVM$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C374520EfX $row;
    public int label;
    public final /* synthetic */ TableDataLoadVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableDataLoadVM$delete$2(TableDataLoadVM tableDataLoadVM, C374520EfX c374520EfX, Continuation<? super TableDataLoadVM$delete$2> continuation) {
        super(2, continuation);
        this.this$0 = tableDataLoadVM;
        this.$row = c374520EfX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableDataLoadVM$delete$2(this.this$0, this.$row, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C374520EfX> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TableDataLoadVM tableDataLoadVM = this.this$0;
            tableDataLoadVM.getClass();
            InterfaceC376920EjP interfaceC376920EjPLIZ = C376620Eiv.LIZ(tableDataLoadVM.LIZIZ, OutAbilityKt.LIZ().LIZ());
            if (interfaceC376920EjPLIZ == null) {
                return Unit.INSTANCE;
            }
            InterfaceC377620EkX interfaceC377620EkXLJ = interfaceC376920EjPLIZ.LJ();
            C376670Ej0 c376670Ej0 = new C376670Ej0(CollectionsKt__CollectionsJVMKt.listOf(this.$row.LIZ));
            Lazy<Set<String>> lazy = StorageOperateParam.LIZLLL;
            if (interfaceC377620EkXLJ.LIZLLL(c376670Ej0, C377360Ek7.LIZIZ(null, "debug")).LIZJ()) {
                C374500EfV c374500EfV = this.this$0.LIZLLL;
                if (c374500EfV == null || (listEmptyList = c374500EfV.LIZJ) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<C374520EfX> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
                if (CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS892S0100000_8(this.$row, 304))) {
                    this.this$0.LJFF(mutableList);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
