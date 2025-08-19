package com.ss.android.ugc.aweme.ecommerce.album.validator;

import X.C568020M9l;
import X.InterfaceC568000M9j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator$checkVideoLegal$2", f = "CheckVideoLegalPreValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CheckVideoLegalPreValidator$checkVideoLegal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ InterfaceC568000M9j $mediaModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckVideoLegalPreValidator$checkVideoLegal$2(InterfaceC568000M9j interfaceC568000M9j, Continuation<? super CheckVideoLegalPreValidator$checkVideoLegal$2> continuation) {
        super(2, continuation);
        this.$mediaModel = interfaceC568000M9j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckVideoLegalPreValidator$checkVideoLegal$2(this.$mediaModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(C568020M9l.LIZJ(this.$mediaModel));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
