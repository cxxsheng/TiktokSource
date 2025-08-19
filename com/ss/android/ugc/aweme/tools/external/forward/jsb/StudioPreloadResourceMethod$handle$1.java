package com.ss.android.ugc.aweme.tools.external.forward.jsb;

import X.C534160KqR;
import X.InterfaceC534170KqS;
import X.InterfaceC534180KqT;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.forward.jsb.StudioPreloadResourceMethod$handle$1", f = "StudioPreloadResourceMethod.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {"downloadParams"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class StudioPreloadResourceMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC534180KqT> $callback;
    public final /* synthetic */ InterfaceC534170KqS $params;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C534160KqR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudioPreloadResourceMethod$handle$1(InterfaceC534170KqS interfaceC534170KqS, CompletionBlock<InterfaceC534180KqT> completionBlock, C534160KqR c534160KqR, Continuation<? super StudioPreloadResourceMethod$handle$1> continuation) {
        super(2, continuation);
        this.$params = interfaceC534170KqS;
        this.$callback = completionBlock;
        this.this$0 = c534160KqR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudioPreloadResourceMethod$handle$1(this.$params, this.$callback, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(1:(3:5|66|6)(2:9|10))(4:11|62|12|(9:21|64|22|28|(1:30)(1:61)|31|(9:33|(1:35)(1:49)|36|(1:38)(1:48)|39|(1:41)|42|(1:44)|45)(7:50|(1:52)(1:60)|53|(1:55)|56|(1:58)|59)|46|47)(2:16|(1:18)(1:19)))|20|64|22|28|(0)(0)|31|(0)(0)|46|47|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.forward.jsb.StudioPreloadResourceMethod$handle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
