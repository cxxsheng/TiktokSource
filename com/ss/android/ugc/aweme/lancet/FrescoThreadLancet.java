package com.ss.android.ugc.aweme.lancet;

import X.C1889070z9K;
import X.C2399681Iq3;
import X.InterfaceC1888230z7y;
import X.InterfaceC1889190z9W;
import android.os.Process;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.ImageDiskEncryptUtils;
import com.facebook.imagepipeline.core.PriorityThreadFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.ss.android.ugc.aweme.ab.ImageThreadAB;
import com.ss.android.ugc.aweme.ab.ImageThreadPoolPriority;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes32.dex */
public class FrescoThreadLancet {
    public static final int CORE_POOL_SIZE;
    public static final int CPU_COUNT;
    public static final int MAXIMUM_BACKGROUND_POOL_SIZE;
    public static ExecutorService sFrescoExecutorService;
    public static final Boolean sIsOptThreadPool;
    public static final Thread sMainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public static final Boolean sIsOptDiskThread = Boolean.valueOf(((Boolean) ImageThreadAB.LIZIZ.getValue()).booleanValue());
    public static final Boolean sIsOptDecodeThread = Boolean.valueOf(((Boolean) ImageThreadAB.LIZJ.getValue()).booleanValue());

    public static class WrapedRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final Runnable runnable;

        @Override // java.lang.Runnable
        public void run() {
            try {
                Process.setThreadPriority(((Number) ImageThreadPoolPriority.LIZ.getValue()).intValue());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fre25", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.runnable.run();
        }

        public WrapedRunnable(Runnable runnable) {
            this.runnable = runnable;
        }
    }

    public Executor forBackgroundTasks() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Executor) Origin.call();
        }
        if (sIsOptThreadPool.booleanValue()) {
            return sFrescoExecutorService;
        }
        return (Executor) Origin.call();
    }

    public Executor forDecode() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Executor) Origin.call();
        }
        if (sIsOptThreadPool.booleanValue()) {
            return sFrescoExecutorService;
        }
        return (Executor) Origin.call();
    }

    public Executor forLightweightBackgroundTasks() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Executor) Origin.call();
        }
        if (sIsOptThreadPool.booleanValue()) {
            return sFrescoExecutorService;
        }
        return (Executor) Origin.call();
    }

    public Executor forLocalStorageRead() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Executor) Origin.call();
        }
        if (sIsOptThreadPool.booleanValue()) {
            return sFrescoExecutorService;
        }
        return (Executor) Origin.call();
    }

    public Executor forLocalStorageWrite() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Executor) Origin.call();
        }
        if (sIsOptThreadPool.booleanValue()) {
            return sFrescoExecutorService;
        }
        return (Executor) Origin.call();
    }

    public void submitJob() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
        } else if (!sIsOptDecodeThread.booleanValue()) {
            Origin.callVoid();
        } else {
            ((Runnable) This.getField("mDoJobRunnable")).run();
        }
    }

    static {
        Boolean boolValueOf = Boolean.valueOf(((Boolean) ImageThreadAB.LIZLLL.getValue()).booleanValue());
        sIsOptThreadPool = boolValueOf;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        int iMin = Math.min(3, iAvailableProcessors / 2);
        CORE_POOL_SIZE = iMin;
        MAXIMUM_BACKGROUND_POOL_SIZE = iAvailableProcessors;
        sFrescoExecutorService = null;
        if (boolValueOf.booleanValue()) {
            sFrescoExecutorService = new TransmitThreadPoolExecutor(iMin, iAvailableProcessors, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new PriorityThreadFactory(((Number) ImageThreadPoolPriority.LIZ.getValue()).intValue(), "FrescoCommonPool", true));
        }
    }

    public static class EncodedImageCallable implements Callable<EncodedImage> {
        public final AtomicBoolean isCancelled;
        public final CacheKey key;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public EncodedImage call() {
            PooledByteBuffer fromDiskCache;
            try {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.beginSection("BufferedDiskCache#getAsync");
                }
                if (!this.isCancelled.get()) {
                    C1889070z9K c1889070z9K = (C1889070z9K) This.getField("mStagingArea");
                    InterfaceC1889190z9W interfaceC1889190z9W = (InterfaceC1889190z9W) This.getField("mImageCacheStatsTracker");
                    EncodedImage encodedImage = c1889070z9K.get(this.key);
                    if (encodedImage == null) {
                        FLog.v("FrescoThreadLancet", "Did not find image for %s in staging area", this.key.getUriString());
                        interfaceC1889190z9W.onStagingAreaMiss();
                        try {
                            FileCache fileCache = (FileCache) This.getField("mFileCache");
                            Map<String, String> resourceConfig = fileCache.getResourceConfig(this.key);
                            if (((Boolean) This.getField("mNeedMD5")).booleanValue()) {
                                fromDiskCache = FrescoThreadLancet.readFromDiskCacheAndCompareMD5(this.key, resourceConfig.get(this.key.getUriString()), fileCache, interfaceC1889190z9W, (InterfaceC1888230z7y) This.getField("mPooledByteBufferFactory"));
                            } else {
                                fromDiskCache = FrescoThreadLancet.readFromDiskCache(this.key, ((Boolean) This.getField("mNeedEncrypt")).booleanValue(), fileCache, interfaceC1889190z9W, (InterfaceC1888230z7y) This.getField("mPooledByteBufferFactory"));
                            }
                            if (fromDiskCache == null) {
                                if (C2399681Iq3.isTracing()) {
                                    C2399681Iq3.endSection();
                                }
                                return null;
                            }
                            CloseableReference closeableReferenceOf = CloseableReference.of(fromDiskCache);
                            try {
                                encodedImage = new EncodedImage((CloseableReference<PooledByteBuffer>) closeableReferenceOf);
                                encodedImage.setExtraInfo(resourceConfig);
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                            } catch (Throwable th) {
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                                throw th;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre20", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            if (C2399681Iq3.isTracing()) {
                                C2399681Iq3.endSection();
                            }
                            return null;
                        }
                    } else {
                        FLog.v("FrescoThreadLancet", "Found image for %s in staging area", this.key.getUriString());
                        interfaceC1889190z9W.onStagingAreaHit(this.key);
                    }
                    if (!Thread.interrupted()) {
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                        }
                        return encodedImage;
                    }
                    FLog.v("FrescoThreadLancet", "Host thread was interrupted, decreasing reference count");
                    encodedImage.close();
                    throw new InterruptedException();
                }
                throw new CancellationException();
            } catch (Throwable th2) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                throw th2;
            }
        }

        public EncodedImageCallable(AtomicBoolean atomicBoolean, CacheKey cacheKey) {
            this.isCancelled = atomicBoolean;
            this.key = cacheKey;
        }
    }

    public Thread newThread(Runnable runnable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Thread) Origin.call();
        }
        if (!((Boolean) ImageThreadAB.LJ.getValue()).booleanValue()) {
            return (Thread) Origin.call();
        }
        WrapedRunnable wrapedRunnable = new WrapedRunnable(runnable);
        boolean zBooleanValue = ((Boolean) This.getField("mAddThreadNumber")).booleanValue();
        String strRelease = (String) This.getField("mPrefix");
        if (zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(((AtomicInteger) This.getField("mThreadNumber")).getAndIncrement());
            strRelease = StringBuilderCache.release(sb);
        }
        return new TransmitThread(wrapedRunnable, strRelease);
    }

    public Task<EncodedImage> getAsync(CacheKey cacheKey, AtomicBoolean atomicBoolean) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (Task) Origin.call();
        }
        if (!sIsOptDiskThread.booleanValue()) {
            return (Task) Origin.call();
        }
        try {
            return Task.call(new EncodedImageCallable(atomicBoolean, cacheKey));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre5", "gas", "java/lang/Exception", ProfileManager.VERSION);
            FLog.w("FrescoThreadLancet", e, "Failed to schedule disk-cache read for %s", cacheKey.getUriString());
            return Task.forError(e);
        }
    }

    public static PooledByteBuffer readFromDiskCacheAndCompareMD5(CacheKey cacheKey, String str, FileCache fileCache, InterfaceC1889190z9W interfaceC1889190z9W, InterfaceC1888230z7y interfaceC1888230z7y) throws IOException {
        try {
            FLog.v("FrescoThreadLancet", "Disk cache read for %s, compare to md5:%s", cacheKey.getUriString(), str);
            BinaryResource resource = fileCache.getResource(cacheKey);
            if (resource == null) {
                FLog.v("FrescoThreadLancet", "Disk cache miss for %s", cacheKey.getUriString());
                interfaceC1889190z9W.onDiskCacheMiss();
                return null;
            }
            FLog.v("FrescoThreadLancet", "Found entry in disk cache for %s", cacheKey.getUriString());
            interfaceC1889190z9W.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                PooledByteBuffer pooledByteBufferNewByteBuffer = interfaceC1888230z7y.newByteBuffer(inputStreamOpenStream, (int) resource.size(), str);
                if (pooledByteBufferNewByteBuffer == null) {
                    FLog.v("FrescoThreadLancet", "Failed read from disk cache or MD5 did not match for %s", cacheKey.getUriString());
                    interfaceC1889190z9W.onDiskCacheMiss();
                    return pooledByteBufferNewByteBuffer;
                }
                FLog.v("FrescoThreadLancet", "Successful read from disk cache for %s", cacheKey.getUriString());
                interfaceC1889190z9W.onDiskCacheHit(cacheKey);
                return pooledByteBufferNewByteBuffer;
            } finally {
                inputStreamOpenStream.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre5", "reafdis3caandcom13md5", "java/io/IOException", ProfileManager.VERSION);
            FLog.w("FrescoThreadLancet", e, "Exception reading from cache for %s", cacheKey.getUriString());
            interfaceC1889190z9W.onDiskCacheGetFail();
            throw e;
        }
    }

    public static PooledByteBuffer readFromDiskCache(CacheKey cacheKey, boolean z, FileCache fileCache, InterfaceC1889190z9W interfaceC1889190z9W, InterfaceC1888230z7y interfaceC1888230z7y) throws Exception {
        try {
            FLog.v("FrescoThreadLancet", "Disk cache read for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(z));
            BinaryResource resource = fileCache.getResource(cacheKey);
            PooledByteBuffer pooledByteBufferNewByteBuffer = null;
            if (resource == null) {
                FLog.v("FrescoThreadLancet", "Disk cache miss for %s", cacheKey.getUriString());
                interfaceC1889190z9W.onDiskCacheMiss();
                return null;
            }
            FLog.v("FrescoThreadLancet", "Found entry in disk cache for %s", cacheKey.getUriString());
            interfaceC1889190z9W.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                if (z) {
                    byte[] bArrDecryptBytes = ImageDiskEncryptUtils.decryptBytes(inputStreamOpenStream);
                    if (bArrDecryptBytes != null) {
                        pooledByteBufferNewByteBuffer = interfaceC1888230z7y.newByteBuffer(bArrDecryptBytes);
                    }
                } else {
                    pooledByteBufferNewByteBuffer = interfaceC1888230z7y.newByteBuffer(inputStreamOpenStream, (int) resource.size());
                }
                inputStreamOpenStream.close();
                FLog.v("FrescoThreadLancet", "Successful read from disk cache for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(z));
                return pooledByteBufferNewByteBuffer;
            } catch (Throwable th) {
                inputStreamOpenStream.close();
                throw th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre5", "reafdis3ca", "java/lang/Exception", ProfileManager.VERSION);
            FLog.w("FrescoThreadLancet", e, "Exception reading from cache for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(z));
            interfaceC1889190z9W.onDiskCacheGetFail();
            throw e;
        }
    }
}
