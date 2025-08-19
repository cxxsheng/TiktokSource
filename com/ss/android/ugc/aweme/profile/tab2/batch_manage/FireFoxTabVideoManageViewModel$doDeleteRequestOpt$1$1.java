package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C0LRZ;
import X.C546830LPy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $data;
    public final /* synthetic */ Throwable $throwable;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C546830LPy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1(C546830LPy c546830LPy, List<? extends Aweme> list, Throwable th, Continuation<? super FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c546830LPy;
        this.$data = list;
        this.$throwable = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1 fireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1 = new FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1(this.this$0, this.$data, this.$throwable, continuation);
        fireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1.L$0 = obj;
        return fireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1;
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
            Object obj2 = this.L$0;
            this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_FAILED, null, "", this.$data));
            PandaLog.LIZIZ(FunctoolsKt.LIZIZ(obj2), this.$throwable.getMessage());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
