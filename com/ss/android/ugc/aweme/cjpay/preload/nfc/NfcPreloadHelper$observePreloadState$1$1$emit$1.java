package com.ss.android.ugc.aweme.cjpay.preload.nfc;

import com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.cjpay.preload.nfc.NfcPreloadHelper$observePreloadState$1$1", f = "NfcPreloadHelper.kt", i = {}, l = {80}, m = "emit", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NfcPreloadHelper$observePreloadState$1$1$emit$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NfcPreloadHelper$observePreloadState$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NfcPreloadHelper$observePreloadState$1$1$emit$1(NfcPreloadHelper$observePreloadState$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super NfcPreloadHelper$observePreloadState$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
