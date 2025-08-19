package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.C972460bIv;
import X.C973460bKX;
import X.C973590bKk;
import X.C973600bKl;
import X.C975700bO9;
import X.C976460bPN;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$struct$1", f = "NearbyC2RefreshComponent.kt", i = {}, l = {822, 842, 847, 851}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshComponent$refreshNew$struct$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C973460bKX>, Object> {
    public final /* synthetic */ C973600bKl $event;
    public final /* synthetic */ HomepageRefreshParams $homepageRefreshParams;
    public final /* synthetic */ C973590bKk<C975700bO9> $params;
    public final /* synthetic */ Ref.IntRef $prerenderType;
    public final /* synthetic */ C976460bPN $requestMonitorEvent;
    public final /* synthetic */ C972460bIv $traceLog;
    public int label;
    public final /* synthetic */ NearbyC2RefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshComponent$refreshNew$struct$1(C972460bIv c972460bIv, HomepageRefreshParams homepageRefreshParams, NearbyC2RefreshComponent nearbyC2RefreshComponent, C973600bKl c973600bKl, C973590bKk<C975700bO9> c973590bKk, Ref.IntRef intRef, C976460bPN c976460bPN, Continuation<? super NearbyC2RefreshComponent$refreshNew$struct$1> continuation) {
        super(2, continuation);
        this.$traceLog = c972460bIv;
        this.$homepageRefreshParams = homepageRefreshParams;
        this.this$0 = nearbyC2RefreshComponent;
        this.$event = c973600bKl;
        this.$params = c973590bKk;
        this.$prerenderType = intRef;
        this.$requestMonitorEvent = c976460bPN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshComponent$refreshNew$struct$1(this.$traceLog, this.$homepageRefreshParams, this.this$0, this.$event, this.$params, this.$prerenderType, this.$requestMonitorEvent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C973460bKX> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2RefreshComponent$refreshNew$struct$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
