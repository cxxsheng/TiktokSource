package com.bytedance.im.core.utils;

import X.InterfaceC788040Uox;
import android.content.Context;
import android.os.Looper;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public interface IHostUtils {

    public static final class Companion {
        static {
            new Companion();
        }
    }

    public static final class DefaultImpls {
        public static void checkSecurityVerify(IHostUtils iHostUtils, String decisionConf, Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(decisionConf, "decisionConf");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static void monitorMainThreadOp(IHostUtils iHostUtils, String taskName, String str) {
            Intrinsics.checkNotNullParameter(taskName, "taskName");
        }

        public static boolean needCheckSecurityVerify(IHostUtils iHostUtils, long j) {
            return false;
        }
    }

    void checkSecurityVerify(String str, Function1<? super Boolean, Unit> function1);

    String getBizTag();

    long getColdBootTs();

    String getCurrentActivity();

    InterfaceC788040Uox getExceptionMonitor();

    long getFirstInstallAppTime();

    Gson getGson();

    IImHandler getHandler(Looper looper, IHandle iHandle, boolean z);

    ExecutorService getImCoroutineExecutorService();

    ThreadPoolExecutor getImThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory);

    int getMemorySize(Serializable serializable);

    int getNetWorkType(Context context);

    long getPageTime();

    String getSceneTag();

    boolean isNetMonitorOpen();

    boolean isNetPageMonitorOpen();

    void logD(IIMModuleTag iIMModuleTag, String str, Map<String, ? extends Object> map);

    void logE(IIMModuleTag iIMModuleTag, String str, Throwable th);

    void logI(IIMModuleTag iIMModuleTag, String str, Map<String, ? extends Object> map);

    void monitorMainThreadOp(String str, String str2);

    <T> T monitorTask(String str, Function0<? extends T> function0);

    boolean needCheckSecurityVerify(long j);

    void postTaskAfterBootFinish(String str, Function0<?> function0);

    String stampToDate(long j);
}
