package com.ss.android.ugc.aweme.openplatform.manager;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager", f = "OpenIdToUidManager.kt", i = {0, 0}, l = {101}, m = "fetchUidFromNet", n = {"result", "openIdMap"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class OpenIdToUidManager$fetchUidFromNet$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ OpenIdToUidManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIdToUidManager$fetchUidFromNet$1(OpenIdToUidManager openIdToUidManager, Continuation<? super OpenIdToUidManager$fetchUidFromNet$1> continuation) {
        super(continuation);
        this.this$0 = openIdToUidManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
