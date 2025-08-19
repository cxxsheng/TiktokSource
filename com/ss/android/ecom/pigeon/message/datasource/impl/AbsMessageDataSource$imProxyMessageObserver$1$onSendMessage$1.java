package com.ss.android.ecom.pigeon.message.datasource.impl;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1", f = "AbsMessageDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMProxyMessage $message;
    public final /* synthetic */ IMProxySendMetrics $proxyMetrics;
    public int label;
    public final /* synthetic */ AbsMessageDataSource<CONV_TYPE, MSG_TYPE> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1(AbsMessageDataSource<CONV_TYPE, MSG_TYPE> absMessageDataSource, IMProxyMessage iMProxyMessage, IMProxySendMetrics iMProxySendMetrics, Continuation<? super AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = absMessageDataSource;
        this.$message = iMProxyMessage;
        this.$proxyMetrics = iMProxySendMetrics;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1(this.this$0, this.$message, this.$proxyMetrics, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            if (r0 != 0) goto Lba
            kotlin.ResultKt.throwOnFailure(r13)
            com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource<CONV_TYPE, MSG_TYPE> r9 = r12.this$0
            com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage r7 = r12.$message
            com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics r0 = r12.$proxyMetrics
            boolean r11 = r0.isWs()
            r9.getClass()
            int r0 = r7.getMsgStatus()
            java.lang.String r3 = "1"
            java.lang.String r10 = "0"
            r6 = 3
            if (r0 != r6) goto L45
            java.util.Map r1 = r7.getLocalExt()
            java.lang.String r0 = "s:send_response_check_code"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L43
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L43
            r4 = 3
            long r1 = r0.longValue()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto L43
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            r4 = r10
            goto L4d
        L45:
            int r1 = r7.getMsgStatus()
            r0 = 2
            if (r1 != r0) goto L40
            r4 = r3
        L4d:
            java.util.Map r1 = r7.getLocalExt()
            java.lang.String r0 = "s:send_response_extra_code"
            java.lang.Object r5 = r1.get(r0)
            if (r5 != 0) goto L67
            java.util.Map r1 = r7.getLocalExt()
            java.lang.String r0 = "s:err_code"
            java.lang.Object r5 = r1.get(r0)
            if (r5 != 0) goto L67
            java.lang.String r5 = ""
        L67:
            X.0edi r2 = new X.0edi
            com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel r0 = r9.LJ()
            X.0ecn r8 = r0.getDepContext()
            com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel r0 = r9.LJ()
            boolean r1 = r0.isForCMode()
            r0 = 1
            if (r1 != r0) goto Lb4
            r0 = 1011010290001(0xeb64e8c151, double:4.995054518815E-312)
        L81:
            r2.<init>(r8, r0)
            com.ss.android.ecom.pigeon.conv.model.IConversationModel r1 = r9.LJFF()
            com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel r0 = r9.LJ()
            com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions r0 = r0.getPigeonOptions()
            int r0 = r0.LJIIJ
            if (r11 == 0) goto L95
            r6 = 0
        L95:
            r2.LIZLLL(r1, r0, r7, r6)
            java.lang.String r1 = "error_code"
            org.json.JSONObject r0 = r2.LJII
            r0.put(r1, r5)
            java.lang.String r1 = "success"
            org.json.JSONObject r0 = r2.LJII
            r0.put(r1, r4)
            if (r11 != 0) goto La9
            r3 = r10
        La9:
            java.lang.String r1 = "is_ws"
            org.json.JSONObject r0 = r2.LJII
            r0.put(r1, r3)
            r2.LIZJ()
            goto L40
        Lb4:
            r0 = 1011010151007(0xeb64e6a25f, double:4.995053832093E-312)
            goto L81
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource$imProxyMessageObserver$1$onSendMessage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
