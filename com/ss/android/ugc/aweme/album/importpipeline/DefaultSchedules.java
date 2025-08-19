package com.ss.android.ugc.aweme.album.importpipeline;

import bolts.Task;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes9.dex */
public final class DefaultSchedules {
    public static final int LIZ = RangesKt___RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors(), 4);
    public static final Executor LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;

    public static Executor LIZ() {
        Object value = LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    public static Executor LIZIZ() {
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    public static Executor LIZJ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    public static Executor LIZLLL() {
        Object value = LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    public static Executor LJ() {
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    static {
        Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
        LIZIZ = UI_THREAD_EXECUTOR;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(85));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(86));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(84));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(83));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(82));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(425));
    }
}
