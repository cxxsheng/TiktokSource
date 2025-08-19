package com.bytedance.oscar.filecache.service;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.oscar.filecache.service.CacheDir", f = "CacheDir.kt", i = {0}, l = {100}, m = "initObserver", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class CacheDir$initObserver$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CacheDir this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDir$initObserver$1(CacheDir cacheDir, Continuation continuation) {
        super(continuation);
        this.this$0 = cacheDir;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
