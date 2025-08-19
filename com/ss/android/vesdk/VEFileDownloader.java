package com.ss.android.vesdk;

import X.C1765120vvP;
import X.C730820Ser;
import X.InterfaceC730810Seq;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TENativeFileDownloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEFileDownloader;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public class VEFileDownloader {
    public long mNativeHandle;
    public AtomicBoolean mIsDestroying = new AtomicBoolean(false);
    public Lock mDestroyLock = new ReentrantLock();
    public final TENativeFileDownloader mNativeDownloader = new TENativeFileDownloader();

    public static int checkTTNetAvailable() {
        return TENativeFileDownloader.nativeCheckTTNetAvailable();
    }

    public synchronized void destroyFileDownload() {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEFileDownloader", "destroyFileDownload is already been called.");
        } else if (this.mNativeHandle == 0) {
            C1765120vvP.LJIIIIZZ("VEFileDownloader", "destroyFileDownload downloadHandle = 0, may have been auto-destroyed 1");
        } else {
            this.mIsDestroying.set(true);
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0Ses
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.mDestroyLock.lock();
                    C1765120vvP.LJI("VEFileDownloader", "destroyFileDownload in.");
                    VEFileDownloader vEFileDownloader = this.a;
                    vEFileDownloader.mNativeDownloader.destroyFileDownload(vEFileDownloader.mNativeHandle);
                    VEFileDownloader vEFileDownloader2 = this.a;
                    vEFileDownloader2.mNativeHandle = 0L;
                    vEFileDownloader2.mDestroyLock.unlock();
                }
            }));
        }
    }

    public int getBufferTimeWithTimestamp(int i) {
        if (i < 0) {
            return -2;
        }
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEFileDownloader", "destroyFileDownload is already been called and getBufferTimeWithTimestamp is invalided");
            return -1;
        }
        if (this.mDestroyLock.tryLock()) {
            long j = this.mNativeHandle;
            if (j == 0) {
                C1765120vvP.LJIIIIZZ("VEFileDownloader", "mNativeHandle is nullptr");
                this.mDestroyLock.unlock();
                return -1;
            }
            int bufferTimeWithTimestamp = this.mNativeDownloader.getBufferTimeWithTimestamp(j, i);
            this.mDestroyLock.unlock();
            return bufferTimeWithTimestamp;
        }
        C1765120vvP.LJIIIIZZ("VEFileDownloader", "mDestroyLock is already been called and getBufferTimeWithTimestamp is invalided");
        return -1;
    }

    public synchronized boolean createFileDownload(VEDownloaderConfig vEDownloaderConfig, InterfaceC730810Seq interfaceC730810Seq) {
        boolean z;
        C1765120vvP.LJI("VEFileDownloader", "createFileDownload in.");
        if (!TextUtils.isEmpty(vEDownloaderConfig.url) && !TextUtils.isEmpty(vEDownloaderConfig.cacheDir)) {
            long jCreateFileDownload = this.mNativeDownloader.createFileDownload(vEDownloaderConfig.urlKey, vEDownloaderConfig.url, vEDownloaderConfig.cacheDir, vEDownloaderConfig.externalPath, vEDownloaderConfig.externalFirstSegOffset, vEDownloaderConfig.externalMediaSize, vEDownloaderConfig.maxDownloadCount, vEDownloaderConfig.maxCacheFileCount, vEDownloaderConfig.maxNetworkTimeout, vEDownloaderConfig.needSaveFile, vEDownloaderConfig.headerParams, vEDownloaderConfig.businessTag, new C730820Ser(this, interfaceC730810Seq));
            this.mNativeHandle = jCreateFileDownload;
            if (jCreateFileDownload != 0) {
                z = true;
            } else {
                z = false;
            }
            return z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFileDownload param error! url = ");
        sb.append(vEDownloaderConfig.url);
        sb.append(", cacheDir = ");
        sb.append(vEDownloaderConfig.cacheDir);
        C1765120vvP.LIZJ("VEFileDownloader", StringBuilderCache.release(sb));
        return false;
    }

    public static String getFilePathWithUrl(String str, String str2, String str3) {
        String fileName;
        if (str3 == null) {
            fileName = VEUtils.getMD5FileName(str, str2);
        } else {
            fileName = VEUtils.getFileName(str, str3);
        }
        if (fileName != null && new File(fileName).exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileName);
            sb.append(".vesf");
            if (new File(StringBuilderCache.release(sb)).exists()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(fileName);
                sb2.append(".vesf");
                sb2.append(".meta");
                if (new File(StringBuilderCache.release(sb2)).exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getFilePathWithUrl found, url = ");
                    sb3.append(str2);
                    sb3.append(" , urlKey = ");
                    sb3.append(str3);
                    C1765120vvP.LJI("VEFileDownloader", StringBuilderCache.release(sb3));
                    return fileName;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
