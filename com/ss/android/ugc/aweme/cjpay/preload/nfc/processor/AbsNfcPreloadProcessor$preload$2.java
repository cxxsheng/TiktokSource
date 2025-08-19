package com.ss.android.ugc.aweme.cjpay.preload.nfc.processor;

import X.InterfaceC546690LPk;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState;
import com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadRequester;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.processor.AbsNfcPreloadProcessor$preload$2", f = "AbsNfcPreloadProcessor.kt", i = {}, l = {48, 49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AbsNfcPreloadProcessor$preload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC546690LPk $preloadReqBean;
    public final /* synthetic */ Function2<NfcPreloadState, Continuation<? super Unit>, Object> $sendState;
    public int label;
    public final /* synthetic */ AbsNfcPreloadProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsNfcPreloadProcessor$preload$2(AbsNfcPreloadProcessor absNfcPreloadProcessor, InterfaceC546690LPk interfaceC546690LPk, Function2<? super NfcPreloadState, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AbsNfcPreloadProcessor$preload$2> continuation) {
        super(2, continuation);
        this.this$0 = absNfcPreloadProcessor;
        this.$preloadReqBean = interfaceC546690LPk;
        this.$sendState = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsNfcPreloadProcessor$preload$2(this.this$0, this.$preloadReqBean, this.$sendState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZ();
            NfcPreloadRequester nfcPreloadRequester = new NfcPreloadRequester(this.$preloadReqBean, this.this$0.LIZIZ);
            this.label = 1;
            obj = nfcPreloadRequester.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Function2<NfcPreloadState, Continuation<? super Unit>, Object> function2 = this.$sendState;
        this.label = 2;
        if (function2.invoke(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
