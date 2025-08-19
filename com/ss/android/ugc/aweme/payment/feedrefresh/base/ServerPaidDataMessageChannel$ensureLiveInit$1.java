package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel", f = "ServerPaidDataMessageChannel.kt", i = {0}, l = {181, 186}, m = "ensureLiveInit", n = {"liveOuterService"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class ServerPaidDataMessageChannel$ensureLiveInit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ServerPaidDataMessageChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerPaidDataMessageChannel$ensureLiveInit$1(ServerPaidDataMessageChannel serverPaidDataMessageChannel, Continuation<? super ServerPaidDataMessageChannel$ensureLiveInit$1> continuation) {
        super(continuation);
        this.this$0 = serverPaidDataMessageChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
