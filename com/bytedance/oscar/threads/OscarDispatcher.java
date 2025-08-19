package com.bytedance.oscar.threads;

import X.C0WNU;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.android.HandlerDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* loaded from: classes14.dex */
public final class OscarDispatcher {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final HandlerDispatcher LIZIZ;
    public static final ExecutorCoroutineDispatcher LIZJ;
    public static final ExecutorCoroutineDispatcher LIZLLL;
    public static final ExecutorCoroutineDispatcher LJ;
    public static final Lazy LJFF;
    public static final OscarDispatcher LJI;

    public static ScheduledThreadPoolExecutor LIZ() {
        Lazy lazy = LJFF;
        KProperty[] kPropertyArr = LIZ;
        return (ScheduledThreadPoolExecutor) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(OscarDispatcher.class), "singleThread", "getSingleThread()Ljava/util/concurrent/ScheduledThreadPoolExecutor;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJI = new OscarDispatcher();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
        QmiHandler.setName2(c0wnu, "OscarDispatcherKt_asHandler");
        LIZIZ = HandlerDispatcherKt.from(c0wnu, "fast-main");
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkExpressionValueIsNotNull(iOExecutor, "ThreadPoolHelper.getIOExecutor()");
        LIZJ = ExecutorsKt.from(iOExecutor);
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkExpressionValueIsNotNull(defaultExecutor, "ThreadPoolHelper.getDefaultExecutor()");
        LIZLLL = ExecutorsKt.from(defaultExecutor);
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkExpressionValueIsNotNull(serialExecutor, "ThreadPoolHelper.getSerialExecutor()");
        LJ = ExecutorsKt.from(serialExecutor);
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(217));
    }
}
