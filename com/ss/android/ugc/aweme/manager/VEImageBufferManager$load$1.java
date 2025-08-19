package com.ss.android.ugc.aweme.manager;

import X.C0SDB;
import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.manager.VEImageBufferManager$load$1", f = "VEImageBufferManager.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class VEImageBufferManager$load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $creationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEImageBufferManager$load$1(String str, Continuation<? super VEImageBufferManager$load$1> continuation) {
        super(2, continuation);
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VEImageBufferManager$load$1(this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$creationId, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Map<? extends String, ? extends C0SDB> map = (Map) obj;
        if (map != null) {
            VEImageBufferManager.LIZIZ.putAll(map);
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.manager.VEImageBufferManager$load$1$1", f = "VEImageBufferManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.manager.VEImageBufferManager$load$1$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends C0SDB>>, Object> {
        public final /* synthetic */ String $creationId;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$creationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$creationId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends C0SDB>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, C0SDB>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, C0SDB>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.String r6 = "1"
                java.lang.String r5 = "java/lang/Throwable"
                java.lang.String r4 = "invokeSuspend"
                java.lang.String r3 = "c.s.a.u.aw.man.VEImageBufferManager$load$1$1"
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                if (r0 != 0) goto Ld9
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.String r8 = r10.$creationId
                r2 = 0
                java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> Lc6
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc6
                X.0SDR r0 = X.C0SDR.LIZ     // Catch: java.lang.Throwable -> Lc6
                java.lang.String r0 = X.C0SDR.LIZ(r8)     // Catch: java.lang.Throwable -> Lc6
                r1.append(r0)     // Catch: java.lang.Throwable -> Lc6
                java.lang.String r0 = "/buffer_meta.json"
                r1.append(r0)     // Catch: java.lang.Throwable -> Lc6
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc6
                r7.<init>(r0)     // Catch: java.lang.Throwable -> Lc6
                boolean r0 = r7.exists()     // Catch: java.lang.Throwable -> Lc6
                if (r0 != 0) goto L37
                r7 = r2
            L37:
                if (r7 == 0) goto Lb8
                java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> Lc6
                java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lc6
                java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lc6
                r0.<init>(r7)     // Catch: java.lang.Throwable -> Lc6
                r8.<init>(r0, r1)     // Catch: java.lang.Throwable -> Lc6
                boolean r0 = r8 instanceof java.io.BufferedReader     // Catch: java.lang.Throwable -> Lc6
                if (r0 == 0) goto L4c
                java.io.BufferedReader r8 = (java.io.BufferedReader) r8     // Catch: java.lang.Throwable -> Lc6
                goto L54
            L4c:
                java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lc6
                r0 = 8192(0x2000, float:1.14794E-41)
                r1.<init>(r8, r0)     // Catch: java.lang.Throwable -> Lc6
                r8 = r1
            L54:
                java.lang.String r7 = kotlin.io.TextStreamsKt.readText(r8)     // Catch: java.lang.Throwable -> Lab
                kotlin.io.CloseableKt.closeFinally(r8, r2)     // Catch: java.lang.Throwable -> Lc6
                if (r7 == 0) goto Lb8
                com.google.gson.Gson r1 = com.ss.android.ugc.aweme.manager.VEImageBufferManager.LJ     // Catch: java.lang.Throwable -> Lc6
                X.0IIN r0 = new X.0IIN     // Catch: java.lang.Throwable -> Lc6
                r0.<init>()     // Catch: java.lang.Throwable -> Lc6
                java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> Lc6
                java.lang.Object r1 = r1.fromJson(r7, r0)     // Catch: java.lang.Throwable -> Lc6
                java.lang.String r0 = "fromJson(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lc6
                java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> Lc6
                java.util.LinkedHashMap r7 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lc6
                r7.<init>()     // Catch: java.lang.Throwable -> Lc6
                java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> Lc6
                java.util.Iterator r9 = r0.iterator()     // Catch: java.lang.Throwable -> Lc6
            L80:
                boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> Lc6
                if (r0 == 0) goto Lba
                java.lang.Object r8 = r9.next()     // Catch: java.lang.Throwable -> Lc6
                java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch: java.lang.Throwable -> Lc6
                java.lang.Object r0 = r8.getValue()     // Catch: java.lang.Throwable -> Lc6
                X.0SDB r0 = (X.C0SDB) r0     // Catch: java.lang.Throwable -> Lc6
                java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lc6
                java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> Lc6
                r1.<init>(r0)     // Catch: java.lang.Throwable -> Lc6
                boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> Lc6
                if (r0 == 0) goto L80
                java.lang.Object r1 = r8.getKey()     // Catch: java.lang.Throwable -> Lc6
                java.lang.Object r0 = r8.getValue()     // Catch: java.lang.Throwable -> Lc6
                r7.put(r1, r0)     // Catch: java.lang.Throwable -> Lc6
                goto L80
            Lab:
                r1 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb2
                throw r1     // Catch: java.lang.Throwable -> Lb0
            Lb0:
                r0 = move-exception
                goto Lb4
            Lb2:
                r0 = move-exception
                r1 = r2
            Lb4:
                kotlin.io.CloseableKt.closeFinally(r8, r1)     // Catch: java.lang.Throwable -> Lc6
                throw r0     // Catch: java.lang.Throwable -> Lc6
            Lb8:
                r7 = r2
                goto Lc2
            Lba:
                boolean r0 = r7.isEmpty()     // Catch: java.lang.Throwable -> Lc6
                r0 = r0 ^ 1
                if (r0 == 0) goto Lb8
            Lc2:
                kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> Lc6
                goto Ld1
            Lc6:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
                java.lang.Object r7 = kotlin.ResultKt.createFailure(r0)
                kotlin.Result.m1866constructorimpl(r7)
            Ld1:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
                if (r0 != 0) goto Ld8
                return r7
            Ld8:
                return r2
            Ld9:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.manager.VEImageBufferManager$load$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
