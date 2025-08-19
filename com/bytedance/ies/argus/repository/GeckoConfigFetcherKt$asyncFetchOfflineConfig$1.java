package com.bytedance.ies.argus.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.repository.GeckoConfigFetcherKt$asyncFetchOfflineConfig$1", f = "GeckoConfigFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class GeckoConfigFetcherKt$asyncFetchOfflineConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArgusConfigType $configType;
    public final /* synthetic */ ArgusConfigManager $this_asyncFetchOfflineConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeckoConfigFetcherKt$asyncFetchOfflineConfig$1(ArgusConfigType argusConfigType, ArgusConfigManager argusConfigManager, Continuation<? super GeckoConfigFetcherKt$asyncFetchOfflineConfig$1> continuation) {
        super(2, continuation);
        this.$configType = argusConfigType;
        this.$this_asyncFetchOfflineConfig = argusConfigManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeckoConfigFetcherKt$asyncFetchOfflineConfig$1(this.$configType, this.$this_asyncFetchOfflineConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3 A[Catch: Exception -> 0x00b9, TryCatch #1 {Exception -> 0x00b9, blocks: (B:32:0x00a3, B:35:0x00a9, B:36:0x00ac, B:38:0x00b2, B:39:0x00b6, B:29:0x0098, B:17:0x0045, B:19:0x0051), top: B:54:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac A[Catch: Exception -> 0x00b9, TryCatch #1 {Exception -> 0x00b9, blocks: (B:32:0x00a3, B:35:0x00a9, B:36:0x00ac, B:38:0x00b2, B:39:0x00b6, B:29:0x0098, B:17:0x0045, B:19:0x0051), top: B:54:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0058 A[EXC_TOP_SPLITTER, PHI: r1
      0x0058: PHI (r1v5 android.app.Application) = (r1v4 android.app.Application), (r1v16 android.app.Application) binds: [B:13:0x003d, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.argus.repository.GeckoConfigFetcherKt$asyncFetchOfflineConfig$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
