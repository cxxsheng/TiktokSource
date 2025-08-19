package com.bytedance.android.window.shop.innerflow.repo;

import X.C0CW0;
import X.C337620D5h;
import X.C357750Dta;
import com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowCartInfoDTO;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getShopCartInfo$2", f = "ECWindowInnerFlowRepo.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class ECWindowInnerFlowRepo$getShopCartInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C357750Dta>, Object> {
    public int label;
    public final /* synthetic */ ECWindowInnerFlowRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowRepo$getShopCartInfo$2(ECWindowInnerFlowRepo eCWindowInnerFlowRepo, Continuation<? super ECWindowInnerFlowRepo$getShopCartInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = eCWindowInnerFlowRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECWindowInnerFlowRepo$getShopCartInfo$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C357750Dta> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0CW0 shopCartInfoDTO;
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
            ECWindowInnerFlowRemoteDataSource eCWindowInnerFlowRemoteDataSource = this.this$0.LIZLLL;
            this.label = 1;
            obj = eCWindowInnerFlowRemoteDataSource.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ECShopInnerFlowCartInfoDTO eCShopInnerFlowCartInfoDTO = (ECShopInnerFlowCartInfoDTO) obj;
        if (eCShopInnerFlowCartInfoDTO != null && (shopCartInfoDTO = eCShopInnerFlowCartInfoDTO.getShopCartInfoDTO()) != null) {
            String strLIZIZ = shopCartInfoDTO.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            return new C357750Dta(strLIZIZ, C337620D5h.LJIILJJIL(shopCartInfoDTO.LIZ(), 0));
        }
        return null;
    }
}
