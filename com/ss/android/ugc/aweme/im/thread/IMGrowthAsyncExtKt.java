package com.ss.android.ugc.aweme.im.thread;

import X.C0FQB;
import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class IMGrowthAsyncExtKt {
    public static final ConcurrentHashMap<String, CoroutineScope> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(244));

    public static final C0FQB LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new C0FQB(CoroutineExceptionHandler.Key, key);
    }

    public static final void LIZLLL(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZ(EmptyCoroutineContext.INSTANCE, new IMGrowthAsyncExtKt$runOnWorkThread$1(block, null));
        } else {
            block.invoke();
        }
    }

    public static final <T> void LJ(CancellableContinuation<? super T> cancellableContinuation, T t2) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            Result.m1866constructorimpl(t2);
            cancellableContinuation.resumeWith(t2);
        }
    }

    public static final Job LIZ(CoroutineContext context, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZIZ.getValue(), ImThreadManager.LJ().plus(context), null, block, 2, null);
    }

    public static Job LIZJ(String key, Function2 block, int i) {
        EmptyCoroutineContext context;
        if ((i & 1) != 0) {
            key = "default";
        }
        if ((i & 2) != 0) {
            context = EmptyCoroutineContext.INSTANCE;
        } else {
            context = null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        ConcurrentHashMap<String, CoroutineScope> concurrentHashMap = LIZ;
        CoroutineScope CoroutineScope = concurrentHashMap.get(key);
        if (CoroutineScope == null) {
            CoroutineScope = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((ExecutorService) ImThreadManager.LJI()).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(LJFF(key)));
        }
        concurrentHashMap.put(key, CoroutineScope);
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScope, context, null, block, 2, null);
    }
}
