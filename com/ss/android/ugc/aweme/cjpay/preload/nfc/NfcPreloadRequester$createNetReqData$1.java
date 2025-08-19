package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadRequester", f = "NfcPreloadRequester.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {56, 57, 58}, m = "createNetReqData", n = {"this", "headerMapDeferred", "bizDataDeferred", "this", "bizDataDeferred", "queryMap", "this", "queryMap", "headerMap"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class NfcPreloadRequester$createNetReqData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NfcPreloadRequester this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcPreloadRequester$createNetReqData$1(NfcPreloadRequester nfcPreloadRequester, Continuation<? super NfcPreloadRequester$createNetReqData$1> continuation) {
        super(continuation);
        this.this$0 = nfcPreloadRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
