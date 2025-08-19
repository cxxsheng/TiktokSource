package com.ss.android.ugc.aweme.tools.infini.debugtool;

import X.C2274291DtI;
import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onComplete$1", f = "InfiniSaveDraftComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ Function1 $onSuccess$inlined;
    public int label;
    public final /* synthetic */ InfiniSaveDraftComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, DraftSaveFrom draftSaveFrom, InfiniSaveDraftComponent infiniSaveDraftComponent, Function1 function1) {
        super(2, continuation);
        this.$it = obj;
        this.$draftSaveFrom$inlined = draftSaveFrom;
        this.this$0 = infiniSaveDraftComponent;
        this.$onSuccess$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSaveDraftComponent$saveDraftAsync$1$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$draftSaveFrom$inlined, this.this$0, this.$onSuccess$inlined);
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
            Object obj2 = this.$it;
            if (this.$draftSaveFrom$inlined != DraftSaveFrom.AI_CREATION_QUEUE) {
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this.this$0), C817760Vvn.LJFF(R.string.__res_0x7f114e45));
            }
            this.this$0.s0(this.$draftSaveFrom$inlined);
            this.$onSuccess$inlined.invoke(obj2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
