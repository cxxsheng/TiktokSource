package com.ss.android.ugc.aweme.tools.infini.datadiff;

import X.C0SJ4;
import X.C0SJM;
import X.C0SJN;
import X.C1G59;
import X.C725290SQi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.ArrayList;
import java.util.Iterator;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.datadiff.InfiniDataDiffServiceImpl$storeEditState$2", f = "InfiniDataDiffService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniDataDiffServiceImpl$storeEditState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InfiniPackData $pack;
    public final /* synthetic */ DataDiff$Stage $stage;
    public int label;
    public final /* synthetic */ InfiniDataDiffServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniDataDiffServiceImpl$storeEditState$2(InfiniDataDiffServiceImpl infiniDataDiffServiceImpl, InfiniPackData infiniPackData, DataDiff$Stage dataDiff$Stage, Continuation<? super InfiniDataDiffServiceImpl$storeEditState$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniDataDiffServiceImpl;
        this.$pack = infiniPackData;
        this.$stage = dataDiff$Stage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniDataDiffServiceImpl$storeEditState$2(this.this$0, this.$pack, this.$stage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1G59.LJIILIIL(C0SJN.LIZIZ, "[storeEditState] start");
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<C0SJM<?, ?>> listLIZ = ((C0SJ4) this.this$0.LIZIZ.getValue()).LIZ(C725290SQi.LIZIZ);
            InfiniDataDiffServiceImpl infiniDataDiffServiceImpl = this.this$0;
            InfiniPackData infiniPackData = this.$pack;
            DataDiff$Stage dataDiff$Stage = this.$stage;
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                ((C0SJM) it.next()).LIZIZ(infiniDataDiffServiceImpl.LIZ, infiniPackData, dataDiff$Stage);
            }
            C0SJN c0sjn = C0SJN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[storeEditState] end,cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1G59.LJIILIIL(c0sjn, StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
