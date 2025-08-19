package com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class GetNativeFeaturesApiHandler extends AbsAsyncApiHandler {
    public final CoroutineScope LIZ;

    @DebugMetadata(c = "com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus.GetNativeFeaturesApiHandler$handleApi$1", f = "GetNativeFeaturesApiHandler.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus.GetNativeFeaturesApiHandler$handleApi$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<JSONArray> $features;
        public final /* synthetic */ String $mpId;
        public final /* synthetic */ String $pageUrl;
        public int label;
        public final /* synthetic */ GetNativeFeaturesApiHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<JSONArray> objectRef, GetNativeFeaturesApiHandler getNativeFeaturesApiHandler, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$features = objectRef;
            this.this$0 = getNativeFeaturesApiHandler;
            this.$mpId = str;
            this.$pageUrl = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$features, this.this$0, this.$mpId, this.$pageUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
        
            r7.add(r1);
            r10 = r10 + 1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r12.label
                r4 = 1
                if (r0 == 0) goto L1d
                if (r0 != r4) goto L7c
                kotlin.ResultKt.throwOnFailure(r13)
            Le:
                org.json.JSONObject r13 = (org.json.JSONObject) r13
                com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus.GetNativeFeaturesApiHandler r1 = r12.this$0
                com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r0 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
                r0.<init>(r13)
                r1.callbackOk(r0)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L1d:
                kotlin.ResultKt.throwOnFailure(r13)
                com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
                java.lang.Class<com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService> r0 = com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService.class
                com.bytedance.bdp.bdpbase.service.IBdpService r9 = r1.getService(r0)
                com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService r9 = (com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService) r9
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                kotlin.jvm.internal.Ref$ObjectRef<org.json.JSONArray> r0 = r12.$features
                T r0 = r0.element
                org.json.JSONArray r0 = (org.json.JSONArray) r0
                int r11 = r0.length()
                r10 = 0
            L3c:
                if (r10 >= r11) goto L6f
                kotlin.jvm.internal.Ref$ObjectRef<org.json.JSONArray> r0 = r12.$features
                T r0 = r0.element
                org.json.JSONArray r0 = (org.json.JSONArray) r0
                java.lang.String r6 = r0.optString(r10)
                X.0wNw r1 = com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService.RegulusFeature.Companion
                java.lang.String r0 = "featureName"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                r1.getClass()
                com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService$RegulusFeature[] r5 = com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService.RegulusFeature.values()
                int r3 = r5.length
                r2 = 0
            L58:
                if (r2 >= r3) goto L84
                r1 = r5[r2]
                java.lang.String r0 = r1.getDisplayName()
                boolean r0 = kotlin.text.StringsKt.equals(r0, r6, r4)
                if (r0 == 0) goto L6c
                r7.add(r1)
                int r10 = r10 + 1
                goto L3c
            L6c:
                int r2 = r2 + 1
                goto L58
            L6f:
                java.lang.String r1 = r12.$mpId
                java.lang.String r0 = r12.$pageUrl
                r12.label = r4
                java.lang.Object r13 = r9.getNativeFeatures(r1, r0, r7, r12)
                if (r13 != r8) goto Le
                return r8
            L7c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L84:
                com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus.GetNativeFeaturesApiHandler r3 = r12.this$0
                r3.getClass()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "invalid param "
                r1.append(r0)
                java.lang.String r0 = "features"
                r1.append(r0)
                r0 = 32
                r1.append(r0)
                r1.append(r6)
                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r1 = "D"
                r0 = 21100(0x526c, float:2.9567E-41)
                r3.callbackFail(r2, r0, r4, r1)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.cpapi.impl.miniapp.handler.regulus.GetNativeFeaturesApiHandler.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object] */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object param = apiInvokeInfo.getParam("mpId", String.class);
        String str2 = "";
        if (!(param instanceof String)) {
            str = "";
        } else {
            str = (String) param;
        }
        Object param2 = apiInvokeInfo.getParam("pageUrl", String.class);
        if (param2 instanceof String) {
            str2 = (String) param2;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONArray();
        ?? param3 = apiInvokeInfo.getParam("features", JSONArray.class);
        if (param3 instanceof JSONArray) {
            objectRef.element = param3;
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new AnonymousClass1(objectRef, this, str, str2, null), 3, null);
            return;
        }
        if (param3 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("param ");
            sb.append("features");
            sb.append(" is required");
            callbackFail(StringBuilderCache.release(sb), 20000, 99, "D");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("param ");
        sb2.append("features");
        sb2.append(" type is not ");
        sb2.append("JSONArray");
        sb2.append(" type");
        callbackFail(StringBuilderCache.release(sb2), 20000, 99, "D");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetNativeFeaturesApiHandler(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }
}
