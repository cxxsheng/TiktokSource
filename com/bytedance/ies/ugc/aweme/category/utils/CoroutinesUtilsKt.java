package com.bytedance.ies.ugc.aweme.category.utils;

import X.C1BGL;
import X.C383520Eu3;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes6.dex */
public final class CoroutinesUtilsKt {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(CoroutinesUtilsKt.class, "disposable", "<v#0>", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
    }

    public static final Job LJIIIIZZ(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return LJIIIZ(Env.IO, block);
    }

    public static final void LJIIJ(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LJIIIZ(Env.UI, block);
    }

    public static final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(Env.UI_IMMEDIATE, null, null, new CoroutinesUtilsKt$ensureUi$1(block, null), 3, null);
    }

    public static final void LJIIJJI(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(Env.UI_IMMEDIATE, null, null, new CoroutinesUtilsKt$postUiImmediate$1(block, null), 3, null);
    }

    public static CoroutineContext LJIILL(CoroutineContext coroutineContext) {
        String name;
        CoroutineName coroutineName = (CoroutineName) coroutineContext.get(CoroutineName.Key);
        if (coroutineName == null || (name = coroutineName.getName()) == null) {
            name = "CategorySerialized";
        }
        final Channel channelChannel$default = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, BufferOverflow.DROP_OLDEST, null, 4, null);
        return LIZ(name, ExecutorsKt.from(new Executor() { // from class: X.0LWI
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Channel<Runnable> channel = channelChannel$default;
                Intrinsics.checkNotNull(runnable);
                channel.mo3514trySendJP2dKIU(runnable);
            }
        }), BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineContext), null, null, new CoroutinesUtilsKt$coerceAtMost$job$1(1, channelChannel$default, null), 3, null));
    }

    public static final void LJ(Object obj, Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LJFF(obj, Env.IO, block);
    }

    public static final Object LIZJ(Continuation continuation, Function1 function1) {
        return BuildersKt.withContext(Env.IO.getCoroutineContext(), new CoroutinesUtilsKt$fetchSuspend$2(function1, null), continuation);
    }

    public static final Object LIZLLL(Continuation continuation, Function1 function1) {
        return BuildersKt.withContext(Env.UI.getCoroutineContext(), new CoroutinesUtilsKt$fetchSuspend$2(function1, null), continuation);
    }

    public static final Job LJIIIZ(Env env, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Env env2 = env;
        if (env2 == null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                env2 = Env.UI;
            } else {
                env2 = Env.BG;
            }
        }
        return BuildersKt__Builders_commonKt.launch$default(env2, null, null, new CoroutinesUtilsKt$postSuspend$1(function2, null), 3, null);
    }

    public static final void LJIILIIL(C1BGL c1bgl, Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LJIIIZ(Env.UI, new CoroutinesUtilsKt$runSuspend$1(block, c1bgl, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJII(kotlin.jvm.functions.Function0<kotlin.Unit> r5, kotlin.coroutines.Continuation<?> r6) {
        /*
            boolean r0 = r6 instanceof com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$onDispose$1
            if (r0 == 0) goto L27
            r4 = r6
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$onDispose$1 r4 = (com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$onDispose$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L32
            if (r0 == r2) goto L2d
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L27:
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$onDispose$1 r4 = new com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$onDispose$1
            r4.<init>(r6)
            goto L12
        L2d:
            java.lang.Object r5 = r4.L$0
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            goto L55
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            r4.L$0 = r5     // Catch: java.lang.Throwable -> L5e
            r4.label = r2     // Catch: java.lang.Throwable -> L5e
            kotlinx.coroutines.CancellableContinuationImpl r1 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> L5e
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)     // Catch: java.lang.Throwable -> L5e
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L5e
            r1.initCancellability()     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r1 = r1.getResult()     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L5e
            if (r1 != r0) goto L52
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)     // Catch: java.lang.Throwable -> L5e
        L52:
            if (r1 != r3) goto L58
            return r3
        L55:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L5e
        L58:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L5e
            r0.<init>()     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L5e:
            r0 = move-exception
            r5.invoke()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJII(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIIL(kotlin.coroutines.Continuation r5, kotlin.jvm.functions.Function1 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$runSuspendCatching$1
            if (r0 == 0) goto L20
            r4 = r5
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$runSuspendCatching$1 r4 = (com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$runSuspendCatching$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2e
            if (r1 != r0) goto L26
            goto L3a
        L20:
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$runSuspendCatching$1 r4 = new com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$runSuspendCatching$1
            r4.<init>(r5)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0     // Catch: java.lang.Throwable -> L41
            java.lang.Object r3 = r6.invoke(r4)     // Catch: java.lang.Throwable -> L41
            if (r3 != r2) goto L3d
            return r2
        L3a:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L41
        L3d:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L41
            goto L54
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cat.ut.cor2"
            java.lang.String r2 = "rususcat2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L54:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r1 == 0) goto L5f
            boolean r0 = r1 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto L5f
            throw r1
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIIL(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJIILJJIL(kotlin.coroutines.Continuation r5, kotlin.jvm.functions.Function1 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$1
            if (r0 == 0) goto L3b
            r4 = r5
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$1 r4 = (com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 != r2) goto L41
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        L28:
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$2 r1 = new com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$2
            r0 = 0
            r1.<init>(r6, r0)
            r4.label = r2
            java.lang.Object r0 = LJIIL(r4, r1)
            if (r0 != r3) goto L28
            return r3
        L3b:
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$1 r4 = new com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$1
            r4.<init>(r5)
            goto L12
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object LJI(io.reactivex.Observable<T> r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends T>> r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$obtain$5
            if (r0 == 0) goto L24
            r6 = r8
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$obtain$5 r6 = (com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$obtain$5) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            if (r0 == 0) goto L3e
            if (r0 != r3) goto L36
            java.lang.Object r5 = r6.L$0
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5
            goto L2a
        L24:
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$obtain$5 r6 = new com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$obtain$5
            r6.<init>(r8)
            goto L12
        L2a:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.util.concurrent.CancellationException -> L34
            kotlin.Result r1 = (kotlin.Result) r1     // Catch: java.util.concurrent.CancellationException -> L34
            java.lang.Object r0 = r1.m1875unboximpl()     // Catch: java.util.concurrent.CancellationException -> L34
            return r0
        L34:
            r4 = move-exception
            goto L62
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            io.reactivex.Observable r0 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJJIFFI(r7)
            io.reactivex.Observable r2 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJIJ(r0)
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r5.<init>()
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8     // Catch: java.util.concurrent.CancellationException -> L61
            r0 = 40
            r1.<init>(r2, r5, r0)     // Catch: java.util.concurrent.CancellationException -> L61
            r6.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> L61
            r6.label = r3     // Catch: java.util.concurrent.CancellationException -> L61
            java.lang.Object r0 = LJIILJJIL(r6, r1)     // Catch: java.util.concurrent.CancellationException -> L61
            if (r0 != r4) goto L60
            return r4
        L60:
            return r0
        L61:
            r4 = move-exception
        L62:
            java.lang.String r3 = "java/util/concurrent/CancellationException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.cat.ut.cor2"
            java.lang.String r0 = "obt"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LIZ
            r0 = 0
            r1 = r1[r0]
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "property"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.Object r0 = r5.get()
            io.reactivex.disposables.Disposable r0 = (io.reactivex.disposables.Disposable) r0
            if (r0 == 0) goto L87
            r0.dispose()
        L87:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJI(io.reactivex.Observable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> Job LJFF(T t2, Env env, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return LJIIIZ(env, new CoroutinesUtilsKt$letSuspend$1(function2, t2, null));
    }

    public static final CoroutineContext LIZ(String name, CoroutineDispatcher dispatcher, Job job) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(job, "job");
        return dispatcher.plus(job).plus(new CoroutineName(name)).plus(new C383520Eu3(CoroutineExceptionHandler.Key, name));
    }
}
