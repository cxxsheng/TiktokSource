package com.ss.android.ugc.aweme.im.search.provider;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.provider.ServerSearchProvider", f = "ServerSearchProvider.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "search", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ServerSearchProvider$search$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ServerSearchProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerSearchProvider$search$1(ServerSearchProvider serverSearchProvider, Continuation<? super ServerSearchProvider$search$1> continuation) {
        super(continuation);
        this.this$0 = serverSearchProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, this);
    }
}
