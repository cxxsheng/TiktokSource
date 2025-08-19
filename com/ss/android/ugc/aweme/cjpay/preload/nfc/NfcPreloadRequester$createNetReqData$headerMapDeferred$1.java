package com.ss.android.ugc.aweme.cjpay.preload.nfc;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadRequester$createNetReqData$headerMapDeferred$1", f = "NfcPreloadRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NfcPreloadRequester$createNetReqData$headerMapDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
    public int label;
    public final /* synthetic */ NfcPreloadRequester this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcPreloadRequester$createNetReqData$headerMapDeferred$1(NfcPreloadRequester nfcPreloadRequester, Continuation<? super NfcPreloadRequester$createNetReqData$headerMapDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = nfcPreloadRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NfcPreloadRequester$createNetReqData$headerMapDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.LIZ.LIZIZ();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
