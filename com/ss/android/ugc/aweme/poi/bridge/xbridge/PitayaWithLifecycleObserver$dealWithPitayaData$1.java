package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import com.bytedance.pitaya.api.bean.PTYTaskData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaWithLifecycleObserver$dealWithPitayaData$1", f = "PreloadSearchPoiMethod.kt", i = {0, 0, 0}, l = {273}, m = "invokeSuspend", n = {"pitayaResult", "poiId", "preloadInfo"}, s = {"L$1", "L$2", "L$3"})
/* loaded from: classes36.dex */
public final class PitayaWithLifecycleObserver$dealWithPitayaData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PTYTaskData $outputDataPTY;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ PitayaWithLifecycleObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PitayaWithLifecycleObserver$dealWithPitayaData$1(PTYTaskData pTYTaskData, PitayaWithLifecycleObserver pitayaWithLifecycleObserver, Continuation<? super PitayaWithLifecycleObserver$dealWithPitayaData$1> continuation) {
        super(2, continuation);
        this.$outputDataPTY = pTYTaskData;
        this.this$0 = pitayaWithLifecycleObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PitayaWithLifecycleObserver$dealWithPitayaData$1(this.$outputDataPTY, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:(1:5)(2:42|43))(4:14|(2:18|(4:20|(2:21|(2:23|(1:52)(1:53))(2:51|29))|25|(2:cb|(1:34)(2:37|(2:39|(1:41))))(1:31)))|35|36)|6|(1:8)|9|49|10|13|35|36) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.p.br.xb.PitayaWithLifecycleObserver$dealWithPitayaData$1", "invokeSuspend", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r3));
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.PitayaWithLifecycleObserver$dealWithPitayaData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
