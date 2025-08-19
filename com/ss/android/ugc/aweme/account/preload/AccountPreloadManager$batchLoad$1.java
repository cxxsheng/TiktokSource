package com.ss.android.ugc.aweme.account.preload;

import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.preload.AccountPreloadManager$batchLoad$1", f = "AccountPreloadManager.kt", i = {0, 0, 0}, l = {40}, m = "invokeSuspend", n = {"result", "$this$forEach$iv", "type"}, s = {"L$0", "L$1", "I$2"})
/* loaded from: classes13.dex */
public final class AccountPreloadManager$batchLoad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Map<Integer, ? extends Object>, Unit> $completeCallback;
    public final /* synthetic */ int[] $loaders;
    public final /* synthetic */ LifecycleOwner $owner;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AccountPreloadManager$batchLoad$1(int[] iArr, LifecycleOwner lifecycleOwner, Function1<? super Map<Integer, ? extends Object>, Unit> function1, Continuation<? super AccountPreloadManager$batchLoad$1> continuation) {
        super(2, continuation);
        this.$loaders = iArr;
        this.$owner = lifecycleOwner;
        this.$completeCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountPreloadManager$batchLoad$1(this.$loaders, this.$owner, this.$completeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0067 -> B:8:0x0025). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0079 -> B:6:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r9 = 1
            if (r0 == 0) goto L7c
            if (r0 != r9) goto Lb6
            int r8 = r11.I$2
            int r7 = r11.I$1
            int r6 = r11.I$0
            java.lang.Object r4 = r11.L$1
            int[] r4 = (int[]) r4
            java.lang.Object r5 = r11.L$0
            java.util.Map r5 = (java.util.Map) r5
            kotlin.ResultKt.throwOnFailure(r12)
        L1c:
            if (r12 == 0) goto L25
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            r5.put(r0, r12)
        L25:
            int r6 = r6 + 1
        L27:
            if (r6 >= r7) goto L8f
            r8 = r4[r6]
            java.util.Map r2 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZJ()
            monitor-enter(r2)
            java.util.Map r1 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZJ()     // Catch: java.lang.Throwable -> L8c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r3 = r1.get(r0)     // Catch: java.lang.Throwable -> L8c
            com.ss.android.ugc.aweme.account.preload.Preloader r3 = (com.ss.android.ugc.aweme.account.preload.Preloader) r3     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r2)
            if (r3 != 0) goto L67
            if (r8 == r9) goto L55
            r0 = 2
            if (r8 == r0) goto L4f
            r3 = 0
        L47:
            if (r3 == 0) goto L67
            java.util.Map r2 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZJ()
            monitor-enter(r2)
            goto L5b
        L4f:
            com.ss.android.ugc.aweme.account.preload.ChainLoginInfoLoader r3 = new com.ss.android.ugc.aweme.account.preload.ChainLoginInfoLoader
            r3.<init>()
            goto L47
        L55:
            X.0VDp r3 = new X.0VDp
            r3.<init>()
            goto L47
        L5b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L89
            java.util.Map r0 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZJ()     // Catch: java.lang.Throwable -> L89
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L89
            monitor-exit(r2)
        L67:
            if (r3 == 0) goto L25
            r11.L$0 = r5
            r11.L$1 = r4
            r11.I$0 = r6
            r11.I$1 = r7
            r11.I$2 = r8
            r11.label = r9
            java.lang.Object r12 = r3.LIZJ(r11)
            if (r12 != r10) goto L1c
            return r10
        L7c:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            int[] r4 = r11.$loaders
            int r7 = r4.length
            r6 = 0
            goto L27
        L89:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L8c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L8f:
            androidx.lifecycle.LifecycleOwner r0 = r11.$owner
            if (r0 != 0) goto La0
            X.01U4 r1 = new X.01U4
            kotlin.jvm.functions.Function1<java.util.Map<java.lang.Integer, ? extends java.lang.Object>, kotlin.Unit> r0 = r11.$completeCallback
            r1.<init>()
            X.C0VO9.LIZJ(r1)
        L9d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La0:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.preload.AccountPreloadManager.LIZ
            java.lang.Object r4 = r0.getValue()
            X.0V6E r4 = (X.C0V6E) r4
            kotlin.jvm.internal.ALambdaS293S0300000_19 r3 = new kotlin.jvm.internal.ALambdaS293S0300000_19
            androidx.lifecycle.LifecycleOwner r2 = r11.$owner
            kotlin.jvm.functions.Function1<java.util.Map<java.lang.Integer, ? extends java.lang.Object>, kotlin.Unit> r1 = r11.$completeCallback
            r0 = 6
            r3.<init>(r2, r1, r5, r0)
            r4.LIZ(r3)
            goto L9d
        Lb6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.preload.AccountPreloadManager$batchLoad$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
