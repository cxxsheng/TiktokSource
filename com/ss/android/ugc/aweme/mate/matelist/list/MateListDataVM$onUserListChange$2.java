package com.ss.android.ugc.aweme.mate.matelist.list;

import X.C375100EgT;
import X.InterfaceC375090EgS;
import com.ss.android.ugc.aweme.mate.matelist.experiment.EnableSimpleMateListStyle;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM$onUserListChange$2", f = "MateListDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListDataVM$onUserListChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C375100EgT $resp;
    public int label;
    public final /* synthetic */ MateListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataVM$onUserListChange$2(MateListDataVM mateListDataVM, C375100EgT c375100EgT, Continuation<? super MateListDataVM$onUserListChange$2> continuation) {
        super(2, continuation);
        this.this$0 = mateListDataVM;
        this.$resp = c375100EgT;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListDataVM$onUserListChange$2(this.this$0, this.$resp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC375090EgS interfaceC375090EgS;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (EnableSimpleMateListStyle.LIZ() && (interfaceC375090EgS = this.this$0.f) != null) {
                Intrinsics.checkNotNull(interfaceC375090EgS);
                interfaceC375090EgS.wy0();
            }
            this.this$0.getData().LIZIZ(null, this.$resp.LIZ, false, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
