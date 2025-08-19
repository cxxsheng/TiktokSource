package com.ss.android.mannor.component;

import X.C0G91;
import X.C0G92;
import X.C21509918zu;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.mannor.component.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1", f = "MannorLokiComponent.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0G92 $callback;
    public final /* synthetic */ int $renderType;
    public final /* synthetic */ C0G91 $ugenResHandler;
    public final /* synthetic */ String $url;
    public int label;
    public final /* synthetic */ C21509918zu this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1(String str, int i, C21509918zu c21509918zu, C0G92 c0g92, C0G91 c0g91, Continuation<? super MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$renderType = i;
        this.this$0 = c21509918zu;
        this.$callback = c0g92;
        this.$ugenResHandler = c0g91;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1(this.$url, this.$renderType, this.this$0, this.$callback, this.$ugenResHandler, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L74
            if (r0 != r5) goto Lae
            kotlin.ResultKt.throwOnFailure(r8)
        Le:
            java.lang.String r8 = (java.lang.String) r8
            java.util.HashMap<java.lang.String, java.lang.String> r1 = X.C21509918zu.LJIIJJI
            java.lang.String r0 = r7.$url
            r1.put(r0, r8)
        L17:
            int r1 = r7.$renderType
            r0 = 5
            java.lang.String r5 = ""
            if (r1 != r0) goto L36
            X.18zu r0 = r7.this$0
            com.ss.android.mannor_data.model.ComponentData r0 = r0.LIZIZ
            java.lang.String r0 = r0.getData()
            if (r0 == 0) goto L29
            r5 = r0
        L29:
            X.0G92 r1 = r7.$callback
            com.bytedance.ies.android.loki_api.host.TemplateResource r0 = new com.bytedance.ies.android.loki_api.host.TemplateResource
            r0.<init>(r8, r5)
            r1.LIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L36:
            X.18zu r0 = r7.this$0
            com.ss.android.mannor_data.model.ComponentData r0 = r0.LIZIZ
            java.lang.String r2 = r0.getData()
            if (r2 == 0) goto L29
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5d
            r1.<init>()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "data"
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "JSONObject().apply {\n   …             }.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L5d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5a
            r5 = r1
            goto L70
        L5a:
            r4 = move-exception
            r5 = r1
            goto L5e
        L5d:
            r4 = move-exception
        L5e:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.man1.com3.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L70:
            kotlin.Result.m1865boximpl(r0)
            goto L29
        L74:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = X.C21509918zu.LJIIJJI
            java.lang.String r0 = r7.$url
            java.lang.Object r0 = r1.get(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L95
            int r0 = r0.length()
            if (r0 == 0) goto L95
            r0 = 0
        L8a:
            if (r0 != 0) goto L97
            java.lang.String r0 = r7.$url
            java.lang.Object r8 = r1.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            goto L17
        L95:
            r0 = 1
            goto L8a
        L97:
            kotlinx.coroutines.CoroutineDispatcher r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.mannor.component.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1 r3 = new com.ss.android.mannor.component.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1$template$newTemplate$1
            X.0G91 r2 = r7.$ugenResHandler
            java.lang.String r1 = r7.$url
            r0 = 0
            r3.<init>(r2, r1, r0)
            r7.label = r5
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r7)
            if (r8 != r6) goto Le
            return r6
        Lae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.mannor.component.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
