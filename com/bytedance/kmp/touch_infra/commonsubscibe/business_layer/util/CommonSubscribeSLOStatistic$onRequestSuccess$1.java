package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.util;

import X.C389660F9l;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.util.CommonSubscribeSLOStatistic$onRequestSuccess$1", f = "CommonSubscribeSLOStatistic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommonSubscribeSLOStatistic$onRequestSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $api;
    public final /* synthetic */ Function2<C389660F9l, Long, Unit> $callback;
    public final /* synthetic */ BaseResponse $response;
    public final /* synthetic */ long $verifyTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonSubscribeSLOStatistic$onRequestSuccess$1(String str, BaseResponse baseResponse, long j, Function2<? super C389660F9l, ? super Long, Unit> function2, Continuation<? super CommonSubscribeSLOStatistic$onRequestSuccess$1> continuation) {
        super(2, continuation);
        this.$api = str;
        this.$response = baseResponse;
        this.$verifyTime = j;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribeSLOStatistic$onRequestSuccess$1(this.$api, this.$response, this.$verifyTime, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a5, code lost:
    
        if (r4.intValue() == 2) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0221, code lost:
    
        if (r4.intValue() == 1) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0152, code lost:
    
        if (r5 != null) goto L76;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.util.CommonSubscribeSLOStatistic$onRequestSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
