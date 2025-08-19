package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.C1528710pm6;
import X.C1528730pm8;
import com.bytedance.forest.model.RequestParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$2", f = "PoiEvilResLoaderNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class PoiEvilResLoaderNew$internalLoad$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1528710pm6>, Object> {
    public final /* synthetic */ C1528730pm8 $geckoInfo;
    public final /* synthetic */ RequestParams $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEvilResLoaderNew$internalLoad$2(C1528730pm8 c1528730pm8, RequestParams requestParams, Continuation<? super PoiEvilResLoaderNew$internalLoad$2> continuation) {
        super(2, continuation);
        this.$geckoInfo = c1528730pm8;
        this.$params = requestParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiEvilResLoaderNew$internalLoad$2(this.$geckoInfo, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1528710pm6> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            if (r0 != 0) goto L2e
            kotlin.ResultKt.throwOnFailure(r6)
            com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew r4 = com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LIZ
            X.0pm8 r0 = r5.$geckoInfo
            java.lang.String r3 = r0.LIZ
            com.bytedance.forest.Forest r2 = com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LIZLLL
            if (r2 == 0) goto L2c
            com.bytedance.forest.model.RequestParams r1 = r5.$params
            r0 = 0
            r1.setDisableCdn(r0)
            com.bytedance.forest.model.RequestOperation r0 = r2.createSyncRequest(r3, r1)
            if (r0 == 0) goto L2c
            com.bytedance.forest.model.Response r0 = r0.execute()
        L24:
            r4.getClass()
            X.0pm6 r0 = com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew.LJFF(r0, r3)
            return r0
        L2c:
            r0 = 0
            goto L24
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$internalLoad$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
