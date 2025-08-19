package com.ss.android.ugc.aweme.mix.flow;

import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$2$1", f = "CompilationCollectionListFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CompilationCollectionListFlow$insertCompilation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MixStruct $mixInfo;
    public int label;
    public final /* synthetic */ CompilationCollectionListFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationCollectionListFlow$insertCompilation$2$1(CompilationCollectionListFlow compilationCollectionListFlow, MixStruct mixStruct, Continuation<? super CompilationCollectionListFlow$insertCompilation$2$1> continuation) {
        super(2, continuation);
        this.this$0 = compilationCollectionListFlow;
        this.$mixInfo = mixStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompilationCollectionListFlow$insertCompilation$2$1(this.this$0, this.$mixInfo, continuation);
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
            List<MixStruct> listNl1 = this.this$0.nl1();
            if (!(listNl1 instanceof List) || listNl1 == null) {
                listNl1 = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.$mixInfo);
            arrayList.addAll(listNl1);
            CompilationCollectionListFlow compilationCollectionListFlow = this.this$0;
            BaseDataFlowViewModel<T, K> baseDataFlowViewModel = BaseDataFlowViewModel.this;
            compilationCollectionListFlow.Dl1(arrayList, baseDataFlowViewModel.q, baseDataFlowViewModel.r);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
