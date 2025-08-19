package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPlatformConfig;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager$onFetchConfig$2", f = "ResourceManager.kt", i = {0, 0, 1, 2, 2, 2, 3}, l = {ReportExperiment.MASK_REPORT, 78, 103, 111}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withContext", "$this$withLock_u24default$iv", "remoteResourceSet", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes5.dex */
public final class ResourceManager$onFetchConfig$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DanmakuPlatformConfig $platformConfig;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$onFetchConfig$2(DanmakuPlatformConfig danmakuPlatformConfig, Continuation<? super ResourceManager$onFetchConfig$2> continuation) {
        super(2, continuation);
        this.$platformConfig = danmakuPlatformConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResourceManager$onFetchConfig$2 resourceManager$onFetchConfig$2 = new ResourceManager$onFetchConfig$2(this.$platformConfig, continuation);
        resourceManager$onFetchConfig$2.L$0 = obj;
        return resourceManager$onFetchConfig$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b6 A[Catch: all -> 0x01c3, TryCatch #1 {all -> 0x01c3, blocks: (B:58:0x015a, B:59:0x015d, B:61:0x01b6), top: B:72:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ba A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Set] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager$onFetchConfig$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
