package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import X.C0LR1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$realPreload$2", f = "NfcPreloadHelper.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NfcPreloadHelper$realPreload$2 extends SuspendLambda implements Function2<NfcPreloadState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public NfcPreloadHelper$realPreload$2(Continuation<? super NfcPreloadHelper$realPreload$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NfcPreloadHelper$realPreload$2 nfcPreloadHelper$realPreload$2 = new NfcPreloadHelper$realPreload$2(continuation);
        nfcPreloadHelper$realPreload$2.L$0 = obj;
        return nfcPreloadHelper$realPreload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NfcPreloadState nfcPreloadState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(nfcPreloadState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEmit;
        FlowCollector flowCollector;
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
            Object obj2 = this.L$0;
            C0LR1 c0lr1 = NfcPreloadHelper.LIZ;
            this.label = 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendState: ");
            sb.append(obj2);
            NfcPreloadHelper.LIZ(StringBuilderCache.release(sb));
            C0LR1 c0lr12 = NfcPreloadHelper.LIZ;
            if (c0lr12 == null || (flowCollector = c0lr12.LIZIZ) == null || (objEmit = flowCollector.emit(obj2, this)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objEmit = Unit.INSTANCE;
            }
            if (objEmit == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
