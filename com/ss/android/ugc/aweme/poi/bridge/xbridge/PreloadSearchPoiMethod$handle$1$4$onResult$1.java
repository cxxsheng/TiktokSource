package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C13IK;
import X.InterfaceC1504100p8P;
import android.app.Activity;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadSearchPoiMethod$handle$1$4$onResult$1", f = "PreloadSearchPoiMethod.kt", i = {0, 0, 0}, l = {153}, m = "invokeSuspend", n = {"pitayaResult", "poiId", "preloadInfo"}, s = {"L$4", "L$5", "L$6"})
/* loaded from: classes36.dex */
public final class PreloadSearchPoiMethod$handle$1$4$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $it;
    public final /* synthetic */ PTYTaskData $outputDataPTY;
    public final /* synthetic */ InterfaceC1504100p8P $params;
    public final /* synthetic */ PitayaViewModel $pitayaVM;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ C13IK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadSearchPoiMethod$handle$1$4$onResult$1(PTYTaskData pTYTaskData, PitayaViewModel pitayaViewModel, Activity activity, InterfaceC1504100p8P interfaceC1504100p8P, C13IK c13ik, Continuation<? super PreloadSearchPoiMethod$handle$1$4$onResult$1> continuation) {
        super(2, continuation);
        this.$outputDataPTY = pTYTaskData;
        this.$pitayaVM = pitayaViewModel;
        this.$it = activity;
        this.$params = interfaceC1504100p8P;
        this.this$0 = c13ik;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadSearchPoiMethod$handle$1$4$onResult$1(this.$outputDataPTY, this.$pitayaVM, this.$it, this.$params, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:(1:5)(2:42|43))(4:14|(2:18|(4:20|(2:21|(2:23|(1:52)(1:53))(2:51|29))|25|(2:e2|(1:34)(2:37|(2:39|(1:41))))(1:31)))|35|36)|6|(1:8)|9|49|10|13|35|36) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0064, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.p.br.xb.PreloadSearchPoiMethod$handle$1$4$onResult$1", "invokeSuspend", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.PreloadSearchPoiMethod$handle$1$4$onResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
