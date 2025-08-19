package com.facebook.imagepipeline.cache;

import X.C1888500z8P;
import X.C1888940z97;
import X.C1889070z9K;
import X.C1889150z9S;
import X.C2399681Iq3;
import X.InterfaceC1888230z7y;
import X.InterfaceC1889190z9W;
import X.InterfaceC1891090zCa;
import Y.ACallableS130S0200000_37;
import Y.ACallableS424S0100000_37;
import Y.ACallableS66S0300000_37;
import bolts.Task;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.image.EncodedImage;
import com.ss.android.ugc.aweme.experiment.ImageFileCacheOpt;
import com.ss.android.ugc.aweme.lancet.FrescoThreadLancet;
import com.ss.android.ugc.aweme.lancet.ImageCacheLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes32.dex */
public class BufferedDiskCache {
    public static final Class<?> TAG = BufferedDiskCache.class;
    public final InterfaceC1888230z7y LIZ;
    public final Executor LIZIZ;
    public final Executor LIZJ;
    public final FileCache mFileCache;
    public final InterfaceC1889190z9W mImageCacheStatsTracker;
    public boolean mNeedEncrypt;
    public boolean mNeedMD5;
    public final C1888940z97 mPooledByteStreams;
    public final C1889070z9K mStagingArea = C1889070z9K.getInstance();

    public void put(CacheKey cacheKey, EncodedImage encodedImage) {
        com_facebook_imagepipeline_cache_BufferedDiskCache_com_ss_android_ugc_aweme_lancet_ImageCacheLancet_put(this, cacheKey, encodedImage);
    }

    public boolean getNeedMD5() {
        return this.mNeedMD5;
    }

    public C1889070z9K getStagingArea() {
        return this.mStagingArea;
    }

    public Task<Void> clearAll() {
        this.mStagingArea.clearAll();
        try {
            return Task.call(new ACallableS424S0100000_37(this, 3), this.LIZJ);
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache clear", new Object[0]);
            return Task.forError(e);
        }
    }

    public void setNeedEncrypt(boolean z) {
        this.mNeedEncrypt = z;
    }

    public void setNeedMD5(boolean z) {
        this.mNeedMD5 = z;
    }

    public boolean diskCheckSync(CacheKey cacheKey) {
        if (containsSync(cacheKey)) {
            return true;
        }
        return checkInStagingAreaAndFileCache(cacheKey);
    }

    public Task<Void> clearByPercentage(Double d) {
        try {
            return Task.call(new ACallableS130S0200000_37(this, d, 4), this.LIZJ);
        } catch (Exception e) {
            FLog.w(TAG, e, "clearByPercentage, Failed to schedule disk-cache clear", new Object[0]);
            return Task.forError(e);
        }
    }

    public Task<Void> clearByTimestamp(final long j) {
        try {
            return Task.call(new Callable<Void>() { // from class: X.0z9a
                @Override // java.util.concurrent.Callable
                public Void call() {
                    this.b.mFileCache.clearByTimestamp(j);
                    return null;
                }
            }, this.LIZJ);
        } catch (Exception e) {
            FLog.w(TAG, e, "clearByTimestamp, Failed to schedule disk-cache clear", new Object[0]);
            return Task.forError(e);
        }
    }

    public boolean containsSync(CacheKey cacheKey) {
        if (!this.mStagingArea.containsKey(cacheKey) && !this.mFileCache.hasKeySync(cacheKey)) {
            return false;
        }
        return true;
    }

    public boolean checkInStagingAreaAndFileCache(CacheKey cacheKey) {
        EncodedImage encodedImage = this.mStagingArea.get(cacheKey);
        if (encodedImage != null) {
            encodedImage.close();
            FLog.v(TAG, "Found image for %s in staging area", cacheKey.getUriString());
            this.mImageCacheStatsTracker.onStagingAreaHit(cacheKey);
            return true;
        }
        FLog.v(TAG, "Did not find image for %s in staging area", cacheKey.getUriString());
        this.mImageCacheStatsTracker.onStagingAreaMiss();
        try {
            return this.mFileCache.hasKey(cacheKey);
        } catch (Exception unused) {
            return false;
        }
    }

    public Task<Boolean> contains(CacheKey cacheKey) {
        if (containsSync(cacheKey)) {
            return Task.forResult(Boolean.TRUE);
        }
        try {
            return Task.call(new ACallableS130S0200000_37(this, cacheKey, 5), this.LIZIZ);
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache read for %s", cacheKey.getUriString());
            return Task.forError(e);
        }
    }

    public Task<Void> remove(CacheKey cacheKey) {
        Preconditions.checkNotNull(cacheKey);
        this.mStagingArea.remove(cacheKey);
        try {
            return Task.call(new ACallableS130S0200000_37(this, cacheKey, 3), this.LIZJ);
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache remove for %s", cacheKey.getUriString());
            return Task.forError(e);
        }
    }

    public PooledByteBuffer readFromMainDiskCache(CacheKey cacheKey) throws Exception {
        try {
            Class<?> cls = TAG;
            FLog.v(cls, "fall back main Disk cache read for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(this.mNeedEncrypt));
            FileCache mainFileCache = C1889150z9S.getMainFileCache();
            PooledByteBuffer pooledByteBufferNewByteBuffer = null;
            if (mainFileCache == null) {
                return null;
            }
            BinaryResource resource = mainFileCache.getResource(cacheKey);
            if (resource == null) {
                FLog.v(cls, "Disk cache miss for %s", cacheKey.getUriString());
                this.mImageCacheStatsTracker.onDiskCacheMiss();
                return null;
            }
            FLog.v(cls, "Found entry in disk cache for %s", cacheKey.getUriString());
            this.mImageCacheStatsTracker.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                if (this.mNeedEncrypt) {
                    byte[] bArrDecryptBytes = ImageDiskEncryptUtils.decryptBytes(inputStreamOpenStream);
                    if (bArrDecryptBytes != null) {
                        pooledByteBufferNewByteBuffer = this.LIZ.newByteBuffer(bArrDecryptBytes);
                    }
                } else {
                    pooledByteBufferNewByteBuffer = this.LIZ.newByteBuffer(inputStreamOpenStream, (int) resource.size());
                }
                inputStreamOpenStream.close();
                FLog.v(cls, "Successful read from disk cache for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(this.mNeedEncrypt));
                return pooledByteBufferNewByteBuffer;
            } catch (Throwable th) {
                inputStreamOpenStream.close();
                throw th;
            }
        } catch (Exception e) {
            FLog.w(TAG, e, "Exception reading from cache for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(this.mNeedEncrypt));
            this.mImageCacheStatsTracker.onDiskCacheGetFail();
            throw e;
        }
    }

    public Task<EncodedImage> com_facebook_imagepipeline_cache_BufferedDiskCache__getAsync$___twin___(CacheKey cacheKey, AtomicBoolean atomicBoolean) {
        try {
            return Task.call(new ACallableS66S0300000_37(this, cacheKey, atomicBoolean, 0), this.LIZIZ);
        } catch (Exception e) {
            FLog.w(TAG, e, "Failed to schedule disk-cache read for %s", cacheKey.getUriString());
            return Task.forError(e);
        }
    }

    public void writeToDiskCache(CacheKey cacheKey, final EncodedImage encodedImage) {
        Class<?> cls = TAG;
        FLog.v(cls, "About to write to disk-cache for key %s", cacheKey.getUriString());
        try {
            this.mFileCache.insert(new C1888500z8P(cacheKey, encodedImage.getExtraInfo()), new InterfaceC1891090zCa() { // from class: X.0z9N
                @Override // X.InterfaceC1891090zCa
                public void write(OutputStream outputStream) {
                    this.LIZIZ.mPooledByteStreams.LIZIZ(encodedImage.getInputStream(), outputStream);
                }
            });
            FLog.v(cls, "Successful disk-cache write for key %s", cacheKey.getUriString());
        } catch (IOException e) {
            FLog.w(TAG, e, "Failed to write to disk-cache for key %s", cacheKey.getUriString());
        }
    }

    public void com_facebook_imagepipeline_cache_BufferedDiskCache__put$___twin___(final CacheKey cacheKey, EncodedImage encodedImage) {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("BufferedDiskCache#put");
            }
            Preconditions.checkNotNull(cacheKey);
            Preconditions.checkArgument(EncodedImage.isValid(encodedImage));
            this.mStagingArea.put(cacheKey, encodedImage);
            final EncodedImage encodedImageCloneOrNull = EncodedImage.cloneOrNull(encodedImage);
            try {
                if (C1889150z9S.isDelayWriteDisk() && C1889150z9S.getNewIoBoundExecutor() != null) {
                    C1889150z9S.getNewIoBoundExecutor().schedule(new Runnable() { // from class: X.0z9T
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (C2399681Iq3.isTracing()) {
                                    C2399681Iq3.beginSection("BufferedDiskCache#putAsync");
                                }
                                BufferedDiskCache bufferedDiskCache = this.c;
                                if (bufferedDiskCache.mNeedEncrypt) {
                                    bufferedDiskCache.writeToDiskCacheEncrypt(cacheKey, encodedImageCloneOrNull);
                                } else {
                                    bufferedDiskCache.writeToDiskCache(cacheKey, encodedImageCloneOrNull);
                                }
                            } finally {
                                this.c.mStagingArea.remove(cacheKey, encodedImageCloneOrNull);
                                EncodedImage.closeSafely(encodedImageCloneOrNull);
                                if (C2399681Iq3.isTracing()) {
                                    C2399681Iq3.endSection();
                                }
                            }
                        }
                    }, C1889150z9S.getDelayTime(), TimeUnit.MILLISECONDS);
                } else {
                    this.LIZJ.execute(new Runnable() { // from class: X.0z9U
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (C2399681Iq3.isTracing()) {
                                    C2399681Iq3.beginSection("BufferedDiskCache#putAsync");
                                }
                                BufferedDiskCache bufferedDiskCache = this.c;
                                if (bufferedDiskCache.mNeedEncrypt) {
                                    bufferedDiskCache.writeToDiskCacheEncrypt(cacheKey, encodedImageCloneOrNull);
                                } else {
                                    bufferedDiskCache.writeToDiskCache(cacheKey, encodedImageCloneOrNull);
                                }
                            } finally {
                                this.c.mStagingArea.remove(cacheKey, encodedImageCloneOrNull);
                                EncodedImage.closeSafely(encodedImageCloneOrNull);
                                if (C2399681Iq3.isTracing()) {
                                    C2399681Iq3.endSection();
                                }
                            }
                        }
                    });
                }
            } catch (Exception e) {
                FLog.w(TAG, e, "Failed to schedule disk-cache write for %s", cacheKey.getUriString());
                this.mStagingArea.remove(cacheKey, encodedImage);
                EncodedImage.closeSafely(encodedImageCloneOrNull);
            }
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public Task<EncodedImage> get(CacheKey cacheKey, AtomicBoolean atomicBoolean) {
        C1889070z9K mainStagingArea;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("BufferedDiskCache#get");
            }
            EncodedImage encodedImage = this.mStagingArea.get(cacheKey);
            if (encodedImage == null && C1889150z9S.isFallBackMainDisk() && C1889150z9S.getMainStagingArea() != this.mStagingArea && (mainStagingArea = C1889150z9S.getMainStagingArea()) != null) {
                encodedImage = mainStagingArea.get(cacheKey);
            }
            if (encodedImage != null) {
                FLog.v(TAG, "Found image for %s in staging area", cacheKey.getUriString());
                this.mImageCacheStatsTracker.onStagingAreaHit(cacheKey);
                return Task.forResult(encodedImage);
            }
            Task<EncodedImage> taskCom_facebook_imagepipeline_cache_BufferedDiskCache_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_getAsync = com_facebook_imagepipeline_cache_BufferedDiskCache_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_getAsync(this, cacheKey, atomicBoolean);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            return taskCom_facebook_imagepipeline_cache_BufferedDiskCache_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_getAsync;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public PooledByteBuffer readFromDiskCacheAndCompareMD5(CacheKey cacheKey, String str) throws IOException {
        try {
            Class<?> cls = TAG;
            FLog.v(cls, "Disk cache read for %s, compare to md5:%s", cacheKey.getUriString(), str);
            BinaryResource resource = this.mFileCache.getResource(cacheKey);
            if (resource == null) {
                FLog.v(cls, "Disk cache miss for %s", cacheKey.getUriString());
                this.mImageCacheStatsTracker.onDiskCacheMiss();
                return null;
            }
            FLog.v(cls, "Found entry in disk cache for %s", cacheKey.getUriString());
            this.mImageCacheStatsTracker.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                PooledByteBuffer pooledByteBufferNewByteBuffer = this.LIZ.newByteBuffer(inputStreamOpenStream, (int) resource.size(), str);
                if (pooledByteBufferNewByteBuffer == null) {
                    FLog.v(cls, "Failed read from disk cache or MD5 did not match for %s", cacheKey.getUriString());
                    this.mImageCacheStatsTracker.onDiskCacheMiss();
                    return pooledByteBufferNewByteBuffer;
                }
                FLog.v(cls, "Successful read from disk cache for %s", cacheKey.getUriString());
                this.mImageCacheStatsTracker.onDiskCacheHit(cacheKey);
                return pooledByteBufferNewByteBuffer;
            } finally {
                inputStreamOpenStream.close();
            }
        } catch (IOException e) {
            FLog.w(TAG, e, "Exception reading from cache for %s", cacheKey.getUriString());
            this.mImageCacheStatsTracker.onDiskCacheGetFail();
            throw e;
        }
    }

    public void writeToDiskCacheEncrypt(CacheKey cacheKey, EncodedImage encodedImage) throws Throwable {
        FLog.v(TAG, "About to write to disk-cache encrypt for key %s", cacheKey.getUriString());
        EncodedImage encodedImage2 = null;
        try {
            try {
                byte[] bArrEncryptByte = ImageDiskEncryptUtils.encryptByte(encodedImage.getInputStream());
                if (bArrEncryptByte != null) {
                    EncodedImage encodedImage3 = new EncodedImage((CloseableReference<PooledByteBuffer>) CloseableReference.of(this.LIZ.newByteBuffer(bArrEncryptByte)));
                    try {
                        encodedImage3.copyMetaDataFrom(encodedImage);
                        writeToDiskCache(cacheKey, encodedImage3);
                        encodedImage2 = encodedImage3;
                    } catch (Exception e) {
                        e = e;
                        encodedImage2 = encodedImage3;
                        FLog.w(TAG, e, "Failed to write to disk-cache encrypt for key %s", cacheKey.getUriString());
                        EncodedImage.closeSafely(encodedImage2);
                    } catch (Throwable th) {
                        th = th;
                        encodedImage2 = encodedImage3;
                        EncodedImage.closeSafely(encodedImage2);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            EncodedImage.closeSafely(encodedImage2);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static PooledByteBuffer LIZ(BufferedDiskCache bufferedDiskCache, CacheKey cacheKey) throws Exception {
        bufferedDiskCache.getClass();
        try {
            Class<?> cls = TAG;
            FLog.v(cls, "Disk cache read for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(bufferedDiskCache.mNeedEncrypt));
            BinaryResource resource = bufferedDiskCache.mFileCache.getResource(cacheKey);
            PooledByteBuffer pooledByteBufferNewByteBuffer = null;
            if (resource == null) {
                FLog.v(cls, "Disk cache miss for %s", cacheKey.getUriString());
                bufferedDiskCache.mImageCacheStatsTracker.onDiskCacheMiss();
                return null;
            }
            FLog.v(cls, "Found entry in disk cache for %s", cacheKey.getUriString());
            bufferedDiskCache.mImageCacheStatsTracker.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                if (bufferedDiskCache.mNeedEncrypt) {
                    byte[] bArrDecryptBytes = ImageDiskEncryptUtils.decryptBytes(inputStreamOpenStream);
                    if (bArrDecryptBytes != null) {
                        pooledByteBufferNewByteBuffer = bufferedDiskCache.LIZ.newByteBuffer(bArrDecryptBytes);
                    }
                } else {
                    pooledByteBufferNewByteBuffer = bufferedDiskCache.LIZ.newByteBuffer(inputStreamOpenStream, (int) resource.size());
                }
                inputStreamOpenStream.close();
                FLog.v(cls, "Successful read from disk cache for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(bufferedDiskCache.mNeedEncrypt));
                return pooledByteBufferNewByteBuffer;
            } catch (Throwable th) {
                inputStreamOpenStream.close();
                throw th;
            }
        } catch (Exception e) {
            FLog.w(TAG, e, "Exception reading from cache for %s needEncrypt = %s", cacheKey.getUriString(), Boolean.valueOf(bufferedDiskCache.mNeedEncrypt));
            bufferedDiskCache.mImageCacheStatsTracker.onDiskCacheGetFail();
            throw e;
        }
    }

    public PooledByteBuffer readFromMainDiskCacheAndCompareMD5(CacheKey cacheKey, String str) throws IOException {
        try {
            Class<?> cls = TAG;
            FLog.v(cls, "fall back main Disk cache read for %s, compare to md5:%s", cacheKey.getUriString(), str);
            FileCache mainFileCache = C1889150z9S.getMainFileCache();
            if (mainFileCache == null) {
                return null;
            }
            BinaryResource resource = mainFileCache.getResource(cacheKey);
            if (resource == null) {
                FLog.v(cls, "Disk cache miss for %s", cacheKey.getUriString());
                this.mImageCacheStatsTracker.onDiskCacheMiss();
                return null;
            }
            FLog.v(cls, "Found entry in disk cache for %s", cacheKey.getUriString());
            this.mImageCacheStatsTracker.onDiskCacheHit(cacheKey);
            InputStream inputStreamOpenStream = resource.openStream();
            try {
                PooledByteBuffer pooledByteBufferNewByteBuffer = this.LIZ.newByteBuffer(inputStreamOpenStream, (int) resource.size(), str);
                if (pooledByteBufferNewByteBuffer == null) {
                    FLog.v(cls, "Failed read from disk cache or MD5 did not match for %s", cacheKey.getUriString());
                    this.mImageCacheStatsTracker.onDiskCacheMiss();
                    return pooledByteBufferNewByteBuffer;
                }
                FLog.v(cls, "Successful read from disk cache for %s", cacheKey.getUriString());
                this.mImageCacheStatsTracker.onDiskCacheHit(cacheKey);
                return pooledByteBufferNewByteBuffer;
            } finally {
                inputStreamOpenStream.close();
            }
        } catch (IOException e) {
            FLog.w(TAG, e, "Exception reading from cache for %s", cacheKey.getUriString());
            this.mImageCacheStatsTracker.onDiskCacheGetFail();
            throw e;
        }
    }

    public static Task com_facebook_imagepipeline_cache_BufferedDiskCache_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_getAsync(BufferedDiskCache bufferedDiskCache, CacheKey cacheKey, AtomicBoolean atomicBoolean) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return bufferedDiskCache.com_facebook_imagepipeline_cache_BufferedDiskCache__getAsync$___twin___(cacheKey, atomicBoolean);
        }
        if (!FrescoThreadLancet.sIsOptDiskThread.booleanValue()) {
            return bufferedDiskCache.com_facebook_imagepipeline_cache_BufferedDiskCache__getAsync$___twin___(cacheKey, atomicBoolean);
        }
        try {
            return Task.call(new FrescoThreadLancet.EncodedImageCallable(atomicBoolean, cacheKey));
        } catch (Exception e) {
            FLog.w("FrescoThreadLancet", e, "Failed to schedule disk-cache read for %s", cacheKey.getUriString());
            return Task.forError(e);
        }
    }

    public static void com_facebook_imagepipeline_cache_BufferedDiskCache_com_ss_android_ugc_aweme_lancet_ImageCacheLancet_put(BufferedDiskCache bufferedDiskCache, CacheKey cacheKey, EncodedImage encodedImage) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            bufferedDiskCache.com_facebook_imagepipeline_cache_BufferedDiskCache__put$___twin___(cacheKey, encodedImage);
        } else {
            if (((Boolean) ImageFileCacheOpt.LIZ.getValue()).booleanValue() && !Lego.INSTANCE.isBootFinish() && ImageCacheLancet.cacheMap.get(cacheKey.getUriString()) != Boolean.TRUE) {
                return;
            }
            bufferedDiskCache.com_facebook_imagepipeline_cache_BufferedDiskCache__put$___twin___(cacheKey, encodedImage);
        }
    }

    public BufferedDiskCache(FileCache fileCache, InterfaceC1888230z7y interfaceC1888230z7y, C1888940z97 c1888940z97, Executor executor, Executor executor2, InterfaceC1889190z9W interfaceC1889190z9W) {
        this.mFileCache = fileCache;
        this.LIZ = interfaceC1888230z7y;
        this.mPooledByteStreams = c1888940z97;
        this.LIZIZ = executor;
        this.LIZJ = executor2;
        this.mImageCacheStatsTracker = interfaceC1889190z9W;
    }
}
