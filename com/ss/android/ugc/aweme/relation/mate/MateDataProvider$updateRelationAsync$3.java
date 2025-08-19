package com.ss.android.ugc.aweme.relation.mate;

import X.C103M;
import X.C2396831IlS;
import X.C382040Erf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.MateDataProvider$updateRelationAsync$3", f = "MateDataProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class MateDataProvider$updateRelationAsync$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $callback;
    public final /* synthetic */ List<C103M> $items;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateDataProvider$updateRelationAsync$3(List<C103M> list, Function0<Unit> function0, Continuation<? super MateDataProvider$updateRelationAsync$3> continuation) {
        super(2, continuation);
        this.$items = list;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateDataProvider$updateRelationAsync$3(this.$items, this.$callback, continuation);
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
            RelationLog.i("Social_Relation_MateDataProvider", "updateRelationAsync launched in IO dispatcher");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C103M c103m : this.$items) {
                Integer num = c103m.LIZLLL;
                if (num == null) {
                    if (c103m.LIZIZ) {
                        arrayList.add(c103m);
                    } else {
                        arrayList2.add(c103m.LIZ);
                    }
                } else if (num.intValue() != 0 || !C382040Erf.LIZJ()) {
                    arrayList.add(c103m);
                } else {
                    arrayList2.add(c103m.LIZ);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRelationAsync updateItems: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(468), 31, null));
            sb.append(", deleteIds: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(256), 31, null));
            RelationLog.i("Social_Relation_MateDataProvider", StringBuilderCache.release(sb));
            List listLIZJ = MateDataProvider.LIZJ(arrayList);
            C2396831IlS c2396831IlS = C2396831IlS.LIZIZ;
            c2396831IlS.LIZ().LIZ(listLIZJ);
            c2396831IlS.LIZ().delete(arrayList2);
            RelationLog.i("Social_Relation_MateDataProvider", "updateRelationAsync database operations finished");
            Function0<Unit> function0 = this.$callback;
            if (function0 != null) {
                function0.invoke();
            }
            RelationLog.i("Social_Relation_MateDataProvider", "updateRelationAsync callback invoked");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
