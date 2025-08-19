package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2", f = "AigcAbilityServiceImpl.kt", i = {0}, l = {418}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$downloadUrls$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Boolean>>, Object> {
    public final /* synthetic */ C0GFD $config;
    public final /* synthetic */ List<String> $fileNames;
    public final /* synthetic */ int $retryCount;
    public final /* synthetic */ String $savePath;
    public final /* synthetic */ List<String> $urls;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AigcAbilityServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$downloadUrls$2(List<String> list, List<String> list2, C0GFD c0gfd, AigcAbilityServiceImpl aigcAbilityServiceImpl, String str, int i, Continuation<? super AigcAbilityServiceImpl$downloadUrls$2> continuation) {
        super(2, continuation);
        this.$urls = list;
        this.$fileNames = list2;
        this.$config = c0gfd;
        this.this$0 = aigcAbilityServiceImpl;
        this.$savePath = str;
        this.$retryCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AigcAbilityServiceImpl$downloadUrls$2 aigcAbilityServiceImpl$downloadUrls$2 = new AigcAbilityServiceImpl$downloadUrls$2(this.$urls, this.$fileNames, this.$config, this.this$0, this.$savePath, this.$retryCount, continuation);
        aigcAbilityServiceImpl$downloadUrls$2.L$0 = obj;
        return aigcAbilityServiceImpl$downloadUrls$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Boolean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Boolean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004a -> B:6:0x0020). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r7 = r21
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r4 = r20
            int r1 = r4.label
            java.lang.String r2 = "aigc_core"
            r0 = 1
            if (r1 == 0) goto L4c
            if (r1 != r0) goto Lc3
            java.lang.Object r6 = r4.L$2
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r5 = r4.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r1 = r4.L$0
            java.util.Collection r1 = (java.util.Collection) r1
            kotlin.ResultKt.throwOnFailure(r7)
        L20:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r6.add(r0)
            r6 = r1
        L2e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r1 = r5.next()
            kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
            r4.L$0 = r6
            r4.L$1 = r5
            r4.L$2 = r6
            r0 = 1
            r4.label = r0
            java.lang.Object r7 = r1.await(r4)
            if (r7 != r3) goto L4a
            return r3
        L4a:
            r1 = r6
            goto L20
        L4c:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r14 = r4.L$0
            kotlinx.coroutines.CoroutineScope r14 = (kotlinx.coroutines.CoroutineScope) r14
            bytekn.foundation.logger.Log r1 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.String r0 = "aigc_unify: downloadUrls start"
            r1.d(r2, r0)
            java.util.List<java.lang.String> r1 = r4.$urls
            java.util.List<java.lang.String> r0 = r4.$fileNames
            java.util.List r5 = kotlin.collections.CollectionsKt.zip(r1, r0)
            X.0GFD r7 = r4.$config
            com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl r10 = r4.this$0
            java.lang.String r11 = r4.$savePath
            int r12 = r4.$retryCount
            java.util.ArrayList r1 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r1.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L79:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r5.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r8 = r0.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.getSecond()
            java.lang.String r9 = (java.lang.String) r9
            r13 = 0
            com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$results$1$1 r6 = new com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$results$1$1
            r11 = r11
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r18 = 3
            r15 = r13
            r16 = r13
            r17 = r6
            r19 = r13
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r14, r15, r16, r17, r18, r19)
            r1.add(r0)
            r11 = r11
            goto L79
        Laa:
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r1.iterator()
            goto L2e
        Lbb:
            bytekn.foundation.logger.Log r1 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.String r0 = "aigc_unify: downloadUrls end"
            r1.d(r2, r0)
            return r6
        Lc3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final Object invokeSuspend$syncDownloadUrl(AigcAbilityServiceImpl aigcAbilityServiceImpl, C0GFD c0gfd, String str, int i, String str2, String str3, Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_unify: syncDownloadUrl ");
        sb.append(str2);
        log.d("aigc_core", StringBuilderCache.release(sb));
        aigcAbilityServiceImpl.LJIIIZ(c0gfd, str2, str3, str, CollectionsKt__CollectionsKt.emptyList(), i, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$syncDownloadUrl$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Continuation<Boolean> continuation2 = safeContinuation;
                Boolean bool = Boolean.TRUE;
                Result.m1866constructorimpl(bool);
                continuation2.resumeWith(bool);
                return Unit.INSTANCE;
            }
        }, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$downloadUrls$2$syncDownloadUrl$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str4) {
                String it = str4;
                Intrinsics.checkNotNullParameter(it, "it");
                Continuation<Boolean> continuation2 = safeContinuation;
                Boolean bool = Boolean.FALSE;
                Result.m1866constructorimpl(bool);
                continuation2.resumeWith(bool);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
