package com.ss.android.ugc.aweme;

import X.AbstractC1373880lkN;
import X.C1373860lkL;
import X.C700880RUl;
import X.InterfaceC1373870lkM;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.CKBeautyEffectManager$dispatchChangedData$11", f = "CKBeautyEffectManager.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class CKBeautyEffectManager$dispatchChangedData$11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1373880lkN<C700880RUl> $changedData;
    public int label;
    public final /* synthetic */ CKBeautyEffectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKBeautyEffectManager$dispatchChangedData$11(CKBeautyEffectManager cKBeautyEffectManager, AbstractC1373880lkN<C700880RUl> abstractC1373880lkN, Continuation<? super CKBeautyEffectManager$dispatchChangedData$11> continuation) {
        super(2, continuation);
        this.this$0 = cKBeautyEffectManager;
        this.$changedData = abstractC1373880lkN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CKBeautyEffectManager$dispatchChangedData$11(this.this$0, this.$changedData, continuation);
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
            InterfaceC1373870lkM interfaceC1373870lkM = this.this$0.LIZJ;
            List<T> list = ((C1373860lkL) this.$changedData).LIZ;
            this.label = 1;
            obj = interfaceC1373870lkM.LIZIZ(list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LJ.LIZLLL(new ALambdaS913S0100000_29((Map) obj, (Map<String, Boolean>) 59));
        this.this$0.LJ.LIZLLL(AFLambdaS387S0000000_29.get$arr$(22));
        return Unit.INSTANCE;
    }
}
