package com.ss.android.ugc.dynamic.cklynx.nle;

import X.AbstractC1388270m7a;
import X.C1388340m7h;
import X.C1388430m7q;
import android.os.CancellationSignal;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer$synthesize$2", f = "TemplateVideoSynthesizer.kt", i = {0, 0, 1}, l = {109, 119}, m = "invokeSuspend", n = {"fetchTemplateWeight", "compileWeight", "result"}, s = {"F$0", "F$1", "L$0"})
/* loaded from: classes24.dex */
public final class TemplateVideoSynthesizer$synthesize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC1388270m7a<C1388340m7h>>, Object> {
    public final /* synthetic */ CancellationSignal $cancellationSignal;
    public final /* synthetic */ C1388430m7q $params;
    public final /* synthetic */ Function1<Float, Unit> $progressCallback;
    public float F$0;
    public float F$1;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateVideoSynthesizer$synthesize$2(C1388430m7q c1388430m7q, CancellationSignal cancellationSignal, Function1<? super Float, Unit> function1, Continuation<? super TemplateVideoSynthesizer$synthesize$2> continuation) {
        super(2, continuation);
        this.$params = c1388430m7q;
        this.$cancellationSignal = cancellationSignal;
        this.$progressCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoSynthesizer$synthesize$2(this.$params, this.$cancellationSignal, this.$progressCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC1388270m7a<C1388340m7h>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer$synthesize$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
