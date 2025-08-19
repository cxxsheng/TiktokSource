package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage;

import X.C1201600hGV;
import androidx.core.view.MotionEventCompat;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.SearchAiFeedMiddleViewModel$fetRS$1", f = "SearchAiFeedMiddleViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchAiFeedMiddleViewModel$fetRS$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1201600hGV this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiFeedMiddleViewModel$fetRS$1(C1201600hGV c1201600hGV, Continuation<? super SearchAiFeedMiddleViewModel$fetRS$1> continuation) {
        super(2, continuation);
        this.this$0 = c1201600hGV;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiFeedMiddleViewModel$fetRS$1(this.this$0, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            SearchAiFeedMiddleViewModel$fetRS$1$data$1 searchAiFeedMiddleViewModel$fetRS$1$data$1 = new SearchAiFeedMiddleViewModel$fetRS$1$data$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, searchAiFeedMiddleViewModel$fetRS$1$data$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            this.this$0.b.postValue(obj);
        }
        return Unit.INSTANCE;
    }
}
