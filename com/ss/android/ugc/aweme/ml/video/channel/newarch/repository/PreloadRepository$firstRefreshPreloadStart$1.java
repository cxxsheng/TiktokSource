package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository$firstRefreshPreloadStart$1", f = "PreloadRepository.kt", i = {0, 0}, l = {210}, m = "invokeSuspend", n = {"params", "maxTry"}, s = {"L$0", "I$0"})
/* loaded from: classes42.dex */
public final class PreloadRepository$firstRefreshPreloadStart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isNotUgPreload;
    public int I$0;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadRepository$firstRefreshPreloadStart$1(boolean z, Continuation<? super PreloadRepository$firstRefreshPreloadStart$1> continuation) {
        super(2, continuation);
        this.$isNotUgPreload = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadRepository$firstRefreshPreloadStart$1(this.$isNotUgPreload, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ff A[Catch: all -> 0x019d, TryCatch #1 {all -> 0x019d, blocks: (B:6:0x0017, B:28:0x00e8, B:21:0x00c6, B:25:0x00d5, B:30:0x00ec, B:32:0x00ff, B:33:0x0107, B:34:0x010a, B:36:0x0112, B:37:0x0123, B:39:0x012f, B:42:0x016c, B:44:0x0172, B:45:0x017b, B:47:0x0181, B:50:0x018e, B:40:0x014d, B:49:0x0189, B:10:0x0029, B:12:0x003d, B:20:0x0092, B:13:0x0059, B:15:0x007c, B:17:0x008d, B:19:0x0090), top: B:57:0x000d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112 A[Catch: Exception -> 0x0188, all -> 0x019d, TryCatch #0 {Exception -> 0x0188, blocks: (B:34:0x010a, B:36:0x0112, B:37:0x0123, B:39:0x012f, B:42:0x016c, B:44:0x0172, B:45:0x017b, B:47:0x0181, B:40:0x014d), top: B:55:0x010a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012f A[Catch: Exception -> 0x0188, all -> 0x019d, TryCatch #0 {Exception -> 0x0188, blocks: (B:34:0x010a, B:36:0x0112, B:37:0x0123, B:39:0x012f, B:42:0x016c, B:44:0x0172, B:45:0x017b, B:47:0x0181, B:40:0x014d), top: B:55:0x010a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014d A[Catch: Exception -> 0x0188, all -> 0x019d, TryCatch #0 {Exception -> 0x0188, blocks: (B:34:0x010a, B:36:0x0112, B:37:0x0123, B:39:0x012f, B:42:0x016c, B:44:0x0172, B:45:0x017b, B:47:0x0181, B:40:0x014d), top: B:55:0x010a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016c A[Catch: Exception -> 0x0188, all -> 0x019d, TryCatch #0 {Exception -> 0x0188, blocks: (B:34:0x010a, B:36:0x0112, B:37:0x0123, B:39:0x012f, B:42:0x016c, B:44:0x0172, B:45:0x017b, B:47:0x0181, B:40:0x014d), top: B:55:0x010a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0181 A[Catch: Exception -> 0x0188, all -> 0x019d, TRY_LEAVE, TryCatch #0 {Exception -> 0x0188, blocks: (B:34:0x010a, B:36:0x0112, B:37:0x0123, B:39:0x012f, B:42:0x016c, B:44:0x0172, B:45:0x017b, B:47:0x0181, B:40:0x014d), top: B:55:0x010a, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e5 -> B:28:0x00e8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository$firstRefreshPreloadStart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
