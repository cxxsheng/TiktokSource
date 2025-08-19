package com.ss.android.ugc.aweme.c2page.impl.digg.api;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.digg.api.C2DiggApi", f = "C2DiggApi.kt", i = {}, l = {18}, m = "diggItem", n = {}, s = {})
/* loaded from: classes13.dex */
public final class C2DiggApi$diggItem$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C2DiggApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2DiggApi$diggItem$1(C2DiggApi c2DiggApi, Continuation<? super C2DiggApi$diggItem$1> continuation) {
        super(continuation);
        this.this$0 = c2DiggApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
