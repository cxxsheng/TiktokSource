package com.ss.android.ugc.aweme.social.infini;

import X.C0L7S;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$downloadImagesIfNeed$2$1$1", f = "InfiniModelImagesParser.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniModelImagesParser$downloadImagesIfNeed$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0L7S $it;
    public int label;
    public final /* synthetic */ InfiniModelImagesParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniModelImagesParser$downloadImagesIfNeed$2$1$1(InfiniModelImagesParser infiniModelImagesParser, C0L7S c0l7s, Continuation<? super InfiniModelImagesParser$downloadImagesIfNeed$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniModelImagesParser;
        this.$it = c0l7s;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniModelImagesParser$downloadImagesIfNeed$2$1$1(this.this$0, this.$it, continuation);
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
            InfiniModelImagesParser infiniModelImagesParser = this.this$0;
            C0L7S c0l7s = this.$it;
            this.label = 1;
            infiniModelImagesParser.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new InfiniModelImagesParser$prepareImageSource$2(c0l7s, infiniModelImagesParser, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
