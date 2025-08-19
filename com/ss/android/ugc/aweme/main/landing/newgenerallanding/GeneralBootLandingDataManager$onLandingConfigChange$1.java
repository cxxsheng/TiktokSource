package com.ss.android.ugc.aweme.main.landing.newgenerallanding;

import X.C1DEZ;
import X.InterfaceC23449090q;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.main.landing.newgenerallanding.GeneralBootLandingDataManager$onLandingConfigChange$1", f = "GeneralBootLandingDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class GeneralBootLandingDataManager$onLandingConfigChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<InterfaceC23449090q> $list;
    public final /* synthetic */ List<C1DEZ> $strategyList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralBootLandingDataManager$onLandingConfigChange$1(List<InterfaceC23449090q> list, List<C1DEZ> list2, Continuation<? super GeneralBootLandingDataManager$onLandingConfigChange$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.$strategyList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeneralBootLandingDataManager$onLandingConfigChange$1(this.$list, this.$strategyList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C1DEZ> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<InterfaceC23449090q> list = this.$list;
            List<C1DEZ> list2 = this.$strategyList;
            for (InterfaceC23449090q interfaceC23449090q : list) {
                if (list2 == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                interfaceC23449090q.LIZ(listEmptyList);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
