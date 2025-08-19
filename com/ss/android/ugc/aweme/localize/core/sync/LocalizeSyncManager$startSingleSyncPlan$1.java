package com.ss.android.ugc.aweme.localize.core.sync;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager", f = "LocalizeSyncManager.kt", i = {}, l = {40}, m = "startSingleSyncPlan", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeSyncManager$startSingleSyncPlan$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeSyncManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeSyncManager$startSingleSyncPlan$1(LocalizeSyncManager localizeSyncManager, Continuation<? super LocalizeSyncManager$startSingleSyncPlan$1> continuation) {
        super(continuation);
        this.this$0 = localizeSyncManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
