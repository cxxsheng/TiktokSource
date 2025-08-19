package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C931750aFG;
import X.C932910aH8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LivePasterComponent$observeData$2", f = "LivePasterComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LivePasterComponent$observeData$2 extends SuspendLambda implements Function2<C932910aH8, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C931750aFG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePasterComponent$observeData$2(C931750aFG c931750aFG, Continuation<? super LivePasterComponent$observeData$2> continuation) {
        super(2, continuation);
        this.this$0 = c931750aFG;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LivePasterComponent$observeData$2 livePasterComponent$observeData$2 = new LivePasterComponent$observeData$2(this.this$0, continuation);
        livePasterComponent$observeData$2.L$0 = obj;
        return livePasterComponent$observeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C932910aH8 c932910aH8, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c932910aH8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.component.LivePasterComponent$observeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
