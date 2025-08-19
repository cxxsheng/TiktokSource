package com.bytedance.oscar.filecache.service;

import X.AbstractC372720Ecd;
import X.InterfaceC372740Ecf;
import X.InterfaceC857810XeC;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class CacheDir implements InterfaceC857810XeC {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC372740Ecf LIZLLL;
    public final AbstractC372720Ecd LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CacheDir) {
            return CheckNpe.checkEqual(((CacheDir) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheDir:%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.InterfaceC857810XeC
    public final String getPath() {
        return this.LIZ;
    }

    @Override // X.InterfaceC857810XeC
    public final File toFile() {
        return new File(this.LIZ);
    }

    @DebugMetadata(c = "com.bytedance.oscar.filecache.service.CacheDir$1", f = "CacheDir.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.bytedance.oscar.filecache.service.CacheDir$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;
        public CoroutineScope p$;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CacheDir.this.new AnonymousClass1(continuation);
            anonymousClass1.p$ = (CoroutineScope) obj;
            return anonymousClass1;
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
                CoroutineScope coroutineScope = this.p$;
                CacheDir cacheDir = CacheDir.this;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (cacheDir.LIZJ(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void LIZ(TriggerType triggerType) {
        AbstractC372720Ecd abstractC372720Ecd = this.LJ;
        TriggerType triggerType2 = abstractC372720Ecd.LIZ;
        if (triggerType2 == TriggerType.BOTH || triggerType2 == triggerType) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            FileCacheService.LJI.getClass();
            CoroutineDispatcher coroutineDispatcher = FileCacheService.LIZLLL;
            if (coroutineDispatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
            }
            BuildersKt__Builders_commonKt.launch$default(globalScope, coroutineDispatcher, null, new CacheDir$clean$$inlined$also$lambda$1(abstractC372720Ecd, null, this, triggerType), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.bytedance.oscar.filecache.service.CacheDir$initObserver$1
            if (r0 == 0) goto L6e
            r6 = r8
            com.bytedance.oscar.filecache.service.CacheDir$initObserver$1 r6 = (com.bytedance.oscar.filecache.service.CacheDir$initObserver$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L2a
            if (r0 != r4) goto L74
            java.lang.Object r0 = r6.L$1
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            r0.getClass()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0Ecd r0 = r7.LJ
            com.bytedance.oscar.filecache.strategy.TriggerType r1 = r0.LIZ
            com.bytedance.oscar.filecache.strategy.TriggerType r0 = com.bytedance.oscar.filecache.strategy.TriggerType.OBSERVE
            if (r1 == r0) goto L3c
            com.bytedance.oscar.filecache.strategy.TriggerType r0 = com.bytedance.oscar.filecache.strategy.TriggerType.BOTH
            if (r1 == r0) goto L3c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            X.0HQK r3 = new X.0HQK
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r7.LIZ
            r1.<init>(r0)
            r3.<init>(r1)
            kotlin.jvm.internal.ALambdaS945S0100000_8 r2 = new kotlin.jvm.internal.ALambdaS945S0100000_8
            r0 = 34
            r2.<init>(r7, r0)
            r6.L$0 = r7
            r6.L$1 = r7
            r6.label = r4
            java.util.ArrayList<kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit>> r1 = r3.LIZ
            monitor-enter(r1)
            java.util.ArrayList<kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit>> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L7c
            r0.add(r2)     // Catch: java.lang.Throwable -> L7c
            java.util.ArrayList<kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit>> r0 = r3.LIZ     // Catch: java.lang.Throwable -> L7c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L7c
            if (r0 != r4) goto L68
            r3.startWatching()     // Catch: java.lang.Throwable -> L7c
        L68:
            monitor-exit(r1)
            if (r3 != r5) goto L6c
            return r5
        L6c:
            r0 = r7
            goto L24
        L6e:
            com.bytedance.oscar.filecache.service.CacheDir$initObserver$1 r6 = new com.bytedance.oscar.filecache.service.CacheDir$initObserver$1
            r6.<init>(r7, r8)
            goto L12
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.filecache.service.CacheDir.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public CacheDir(String str, boolean z, InterfaceC372740Ecf interfaceC372740Ecf, AbstractC372720Ecd abstractC372720Ecd) {
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = interfaceC372740Ecf;
        this.LJ = abstractC372720Ecd;
        this.LIZ = interfaceC372740Ecf.LIZ(str, z);
        GlobalScope globalScope = GlobalScope.INSTANCE;
        FileCacheService.LJI.getClass();
        CoroutineDispatcher coroutineDispatcher = FileCacheService.LIZLLL;
        if (coroutineDispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        }
        BuildersKt__Builders_commonKt.launch$default(globalScope, coroutineDispatcher, null, new AnonymousClass1(null), 2, null);
    }
}
