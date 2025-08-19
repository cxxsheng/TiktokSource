package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0KOS;
import X.C0KOT;
import X.C0KOU;
import X.InterfaceC520680KNj;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class LifeCreationUploadMethod extends C0KOT implements StatefulMethod {
    public String d = "";
    public boolean e;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handle$1", f = "LifeCreationUploadMethod.kt", i = {0}, l = {77, 80}, m = "invokeSuspend", n = {"it"}, s = {"L$3"})
    /* renamed from: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handle$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<C0KOU> $callback;
        public final /* synthetic */ C0KOS $params;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public final /* synthetic */ LifeCreationUploadMethod this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0KOS c0kos, LifeCreationUploadMethod lifeCreationUploadMethod, CompletionBlock<C0KOU> completionBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = c0kos;
            this.this$0 = lifeCreationUploadMethod;
            this.$callback = completionBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$params, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0074 -> B:7:0x001e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0088 -> B:7:0x001e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r5 = 0
                r6 = 1
                r4 = 2
                if (r0 == 0) goto L8b
                if (r0 == r6) goto L51
                if (r0 != r4) goto Lc3
                java.lang.Object r3 = r10.L$2
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r2 = r10.L$1
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r2 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) r2
                java.lang.Object r8 = r10.L$0
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod r8 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod) r8
                kotlin.ResultKt.throwOnFailure(r11)
            L1e:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L9d
                java.lang.Object r9 = r3.next()
                X.0KOR r9 = (X.C0KOR) r9
                X.0KNj r0 = r9.getResource()
                java.lang.Number r1 = r0.getFileType()
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L64
                X.0KNj r0 = r9.getResource()
                r10.L$0 = r8
                r10.L$1 = r2
                r10.L$2 = r3
                r10.L$3 = r9
                r10.label = r6
                java.lang.Object r0 = r8.LIZIZ(r0, r10)
                if (r0 != r7) goto L64
                return r7
            L51:
                java.lang.Object r9 = r10.L$3
                X.0KOR r9 = (X.C0KOR) r9
                java.lang.Object r3 = r10.L$2
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r2 = r10.L$1
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r2 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) r2
                java.lang.Object r8 = r10.L$0
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod r8 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod) r8
                kotlin.ResultKt.throwOnFailure(r11)
            L64:
                X.0KNj r0 = r9.getResource()
                java.lang.Number r1 = r0.getFileType()
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L1e
                X.0KNj r0 = r9.getResource()
                r10.L$0 = r8
                r10.L$1 = r2
                r10.L$2 = r3
                r10.L$3 = r5
                r10.label = r4
                java.lang.Object r0 = r8.LIZJ(r0, r2, r10)
                if (r0 != r7) goto L1e
                return r7
            L8b:
                kotlin.ResultKt.throwOnFailure(r11)
                X.0KOS r0 = r10.$params
                java.util.List r0 = r0.getInstances()
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod r8 = r10.this$0
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.0KOU> r2 = r10.$callback
                java.util.Iterator r3 = r0.iterator()
                goto L1e
            L9d:
                com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod r0 = r10.this$0
                boolean r0 = r0.e
                if (r0 != 0) goto Lc0
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.0KOU> r3 = r10.$callback
                java.lang.Class<X.0KOU> r0 = X.C0KOU.class
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r2 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                r1 = r2
                X.0KOU r1 = (X.C0KOU) r1
                r0 = 0
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                r1.setErrorCode(r0)
                java.lang.String r0 = ""
                r1.setErrorMsg(r0)
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r2 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r2
                com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r3, r2, r5, r4, r5)
            Lc0:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lc3:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC520680KNj r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod.LIZIZ(X.0KNj, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C0KOS params = (C0KOS) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = bridgeContext.getContainerID();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(params, this, callback, null), 3, null);
    }

    public final void LIZLLL(InterfaceC520680KNj interfaceC520680KNj, Integer num, String str) {
        int iIntValue;
        Event event = new Event("poiCreationFileUploadFail", System.currentTimeMillis(), null);
        event.setContainerID(this.d);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("fileType", 1);
        pairArr[1] = TuplesKt.to("assetId", interfaceC520680KNj.getAssetId());
        pairArr[2] = TuplesKt.to("containerId", this.d);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        pairArr[3] = TuplesKt.to("errorCode", Integer.valueOf(iIntValue));
        if (str == null) {
            str = "";
        }
        pairArr[4] = TuplesKt.to("errorMsg", str);
        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
        EventCenter.enqueueEvent(event);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.InterfaceC520680KNj r9, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C0KOU> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$1
            if (r0 == 0) goto L91
            r5 = r11
            com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$1 r5 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L91
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r7 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L39
            if (r0 == r2) goto L29
            if (r0 != r6) goto L98
            kotlin.ResultKt.throwOnFailure(r7)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r10 = r5.L$2
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r10 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) r10
            java.lang.Object r9 = r5.L$1
            X.0KNj r9 = (X.InterfaceC520680KNj) r9
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod r2 = (com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Number r1 = r9.getEnableCompress()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L62
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$2 r0 = new com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$2
            r0.<init>(r8, r9, r3)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.L$2 = r10
            r5.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r7 != r4) goto L65
            return r4
        L62:
            r2 = r8
            r7 = r3
            goto L68
        L65:
            r2 = r8
        L66:
            X.0KOX r7 = (X.C0KOX) r7
        L68:
            java.lang.String r0 = r9.getUrl()
            if (r7 == 0) goto L82
            boolean r1 = r7.LIZ
            if (r1 == 0) goto L82
            java.lang.String r1 = r7.LIZLLL
            boolean r1 = X.C041T.LIZ(r1)
            if (r1 == 0) goto L82
            java.lang.String r0 = r7.LIZLLL
            if (r0 != 0) goto L82
            java.lang.String r0 = r9.getUrl()
        L82:
            r5.L$0 = r3
            r5.L$1 = r3
            r5.L$2 = r3
            r5.label = r6
            java.lang.Object r0 = r2.LJ(r9, r0, r10, r5)
            if (r0 != r4) goto L26
            return r4
        L91:
            com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$1 r5 = new com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$1
            r5.<init>(r8, r11)
            goto L12
        L98:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod.LIZJ(X.0KNj, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZ(LifeCreationUploadMethod lifeCreationUploadMethod, CompletionBlock completionBlock, int i, String str) {
        lifeCreationUploadMethod.e = true;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KOU.class));
        C0KOU c0kou = (C0KOU) xBaseModelCreateXModel;
        c0kou.setErrorCode(Integer.valueOf(i));
        c0kou.setErrorMsg(str);
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 1, null, (XBaseResultModel) xBaseModelCreateXModel, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(final X.InterfaceC520680KNj r9, java.lang.String r10, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C0KOU> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod.LJ(X.0KNj, java.lang.String, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
