package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.C355020DpB;
import X.C355750DqM;
import X.C355810DqS;
import X.InterfaceC355460Dpt;
import X.InterfaceC356160Dr1;
import com.bytedance.android.shopping.abscontainer.commonbiz.data.remote.CheckOrderRepository;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.module.CheckPayStatusModule$check$1$response$1", f = "CheckPayStatusModule.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class CheckPayStatusModule$check$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C355750DqM>, Object> {
    public final /* synthetic */ Map<String, String> $jsomFormParams;
    public final /* synthetic */ String $url;
    public int label;
    public final /* synthetic */ C355020DpB<InterfaceC355460Dpt, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPayStatusModule$check$1$response$1(String str, Map<String, String> map, C355020DpB<InterfaceC355460Dpt, C355810DqS> c355020DpB, Continuation<? super CheckPayStatusModule$check$1$response$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$jsomFormParams = map;
        this.this$0 = c355020DpB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckPayStatusModule$check$1$response$1(this.$url, this.$jsomFormParams, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C355750DqM> continuation) {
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
            CheckOrderRepository checkOrderRepository = CheckOrderRepository.LIZ;
            String str = this.$url;
            Map<String, String> map = this.$jsomFormParams;
            Map<String, Object> apiParams = ((InterfaceC356160Dr1) this.this$0.LIZ.LIZJ).getApiParams();
            this.label = 1;
            obj = checkOrderRepository.LIZ(str, map, apiParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
