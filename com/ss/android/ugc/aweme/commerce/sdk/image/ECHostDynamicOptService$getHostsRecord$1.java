package com.ss.android.ugc.aweme.commerce.sdk.image;

import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptService", f = "ECHostDynamicOptService.kt", i = {0}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "getHostsRecord", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class ECHostDynamicOptService$getHostsRecord$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ECHostDynamicOptService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECHostDynamicOptService$getHostsRecord$1(ECHostDynamicOptService eCHostDynamicOptService, Continuation<? super ECHostDynamicOptService$getHostsRecord$1> continuation) {
        super(continuation);
        this.this$0 = eCHostDynamicOptService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
