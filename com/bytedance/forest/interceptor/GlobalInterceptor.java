package com.bytedance.forest.interceptor;

import X.C1530850ppY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class GlobalInterceptor {
    public static final GlobalInterceptor INSTANCE = new GlobalInterceptor();
    public static final List<ForestMonitor> LIZ = new ArrayList();
    public static final List<ForestInterceptor> LIZIZ = new ArrayList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(108));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(107));

    public static void LIZJ(Request request) {
        ReentrantReadWriteLock.ReadLock lock = ((ReentrantReadWriteLock) LIZLLL.getValue()).readLock();
        lock.lock();
        try {
            int size = ((ArrayList) LIZIZ).size();
            while (true) {
                size--;
                if (size >= 0) {
                    try {
                        ((ForestInterceptor) ((ArrayList) LIZIZ).get(size)).onRequestCreated(request);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.for2.int2.GlobalInterceptor", "onRequestCreated$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                        LogUtils.INSTANCE.e("GlobalInterceptor", "intercept onLoadStart error", th);
                    }
                } else {
                    return;
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public static void LIZLLL(ForestMonitor forestMonitor) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) LIZJ.getValue();
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ((ArrayList) LIZ).remove(forestMonitor);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void registerHook(ForestInterceptor forestInterceptor) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) LIZLLL.getValue();
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ((ArrayList) LIZIZ).add(forestInterceptor);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void registerMonitor(ForestMonitor forestMonitor) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) LIZJ.getValue();
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ((ArrayList) LIZ).add(forestMonitor);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static void LIZ(Response response, C1530850ppY c1530850ppY) {
        ((ConcurrentHashMap) response.LIZJ).putAll(c1530850ppY.LIZLLL);
        ReentrantReadWriteLock.ReadLock lock = ((ReentrantReadWriteLock) LIZJ.getValue()).readLock();
        lock.lock();
        try {
            int size = ((ArrayList) LIZ).size();
            while (true) {
                size--;
                if (size >= 0) {
                    try {
                        ((ForestMonitor) ((ArrayList) LIZ).get(size)).onLoadFinished(response);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.for2.int2.GlobalInterceptor", "onFetchFinished$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                        LogUtils.INSTANCE.e("GlobalInterceptor", "monitor onLoadFinished error", th);
                    }
                } else {
                    return;
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public static void LIZIZ(String str, RequestParams requestParams) {
        ReentrantReadWriteLock.ReadLock lock = ((ReentrantReadWriteLock) LIZJ.getValue()).readLock();
        lock.lock();
        try {
            int size = ((ArrayList) LIZ).size();
            while (true) {
                size--;
                if (size >= 0) {
                    try {
                        ((ForestMonitor) ((ArrayList) LIZ).get(size)).onLoadStart(str, requestParams);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.for2.int2.GlobalInterceptor", "onFetchStart$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                        LogUtils.INSTANCE.e("GlobalInterceptor", "monitor onLoadStart error", th);
                    }
                } else {
                    return;
                }
            }
        } finally {
            lock.unlock();
        }
    }
}
