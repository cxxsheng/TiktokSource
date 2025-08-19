package com.bytedance.kmp.live.ug.livetab.skylight.operation.vm;

import X.C384960EwN;
import X.C808090VgC;
import com.bytedance.kmp.live.service.ILiveCommonServiceApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel$enterLandingPage$1", f = "KMPSkyLightOperationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ICommonOperationViewModel$enterLandingPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C384960EwN $info;
    public int label;
    public final /* synthetic */ ICommonOperationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICommonOperationViewModel$enterLandingPage$1(C384960EwN c384960EwN, ICommonOperationViewModel iCommonOperationViewModel, Continuation<? super ICommonOperationViewModel$enterLandingPage$1> continuation) {
        super(2, continuation);
        this.$info = c384960EwN;
        this.this$0 = iCommonOperationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ICommonOperationViewModel$enterLandingPage$1(this.$info, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ILiveCommonServiceApi iLiveCommonServiceApi;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$info.LJ;
            if (str.length() > 0 && (iLiveCommonServiceApi = (ILiveCommonServiceApi) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ILiveCommonServiceApi.class))) != null) {
                iLiveCommonServiceApi.LJIJJ(str, true);
            }
            Function0<Unit> function0U2 = this.this$0.u2();
            if (function0U2 != null) {
                function0U2.invoke();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
