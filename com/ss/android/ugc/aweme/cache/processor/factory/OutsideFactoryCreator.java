package com.ss.android.ugc.aweme.cache.processor.factory;

import O.O;
import X.C1GE9;
import X.C1GEA;
import X.C2333011GDw;
import X.InterfaceC2333021GDx;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cache.store.FileDataDepository;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class OutsideFactoryCreator {
    public final C1GE9 LIZ;
    public final C1GE9 LIZIZ;
    public final FileDataDepository LIZJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0jI3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0jI3] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1GE9] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1GE9] */
    public OutsideFactoryCreator() {
        ReentrantLock reentrantLock = new ReentrantLock();
        final boolean z = true;
        this.LIZ = new C1GEA(reentrantLock, new C1GEA(z) { // from class: X.0jI3
            public final String LIZ = "outside";
            public final boolean LIZIZ;
            public FileLock LIZJ;
            public FileChannel LIZLLL;

            @Override // X.C1GEA
            public final void unlock() throws IOException {
                try {
                    FileLock fileLock = this.LIZJ;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    FileChannel fileChannel = this.LIZLLL;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ca.pro13.ProcessLock", "unl1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.C1GEA
            public final boolean lock() throws IOException {
                FileLock fileLockLock;
                try {
                    new StringBuilder();
                    File file = new File(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath(), File.separator, this.LIZ));
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file));
                    this.LIZLLL = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                    if (this.LIZIZ) {
                        fileLockLock = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.tryLock();
                    } else {
                        fileLockLock = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.lock();
                    }
                    this.LIZJ = fileLockLock;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ca.pro13.ProcessLock", "lock", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (fileLockLock == null) {
                    return false;
                }
                return true;
            }

            {
                this.LIZIZ = z;
            }
        }) { // from class: X.1GE9
            public final ReentrantLock LIZ;
            public final C1GEA LIZIZ;

            @Override // X.C1GEA
            public final void unlock() {
                this.LIZIZ.unlock();
                this.LIZ.unlock();
            }

            @Override // X.C1GEA
            public final boolean lock() {
                this.LIZ.lock();
                try {
                    boolean zLock = this.LIZIZ.lock();
                    if (!zLock) {
                    }
                    return zLock;
                } finally {
                    this.LIZ.unlock();
                }
            }

            {
                Intrinsics.checkNotNullParameter(reentrantLock, "preLock");
                Intrinsics.checkNotNullParameter(lock, "lock");
                this.LIZ = reentrantLock;
                this.LIZIZ = lock;
            }
        };
        final boolean z2 = false;
        this.LIZIZ = new C1GEA(reentrantLock, new C1GEA(z2) { // from class: X.0jI3
            public final String LIZ = "outside";
            public final boolean LIZIZ;
            public FileLock LIZJ;
            public FileChannel LIZLLL;

            @Override // X.C1GEA
            public final void unlock() throws IOException {
                try {
                    FileLock fileLock = this.LIZJ;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    FileChannel fileChannel = this.LIZLLL;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ca.pro13.ProcessLock", "unl1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.C1GEA
            public final boolean lock() throws IOException {
                FileLock fileLockLock;
                try {
                    new StringBuilder();
                    File file = new File(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath(), File.separator, this.LIZ));
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file));
                    this.LIZLLL = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                    if (this.LIZIZ) {
                        fileLockLock = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.tryLock();
                    } else {
                        fileLockLock = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.lock();
                    }
                    this.LIZJ = fileLockLock;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ca.pro13.ProcessLock", "lock", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (fileLockLock == null) {
                    return false;
                }
                return true;
            }

            {
                this.LIZIZ = z2;
            }
        }) { // from class: X.1GE9
            public final ReentrantLock LIZ;
            public final C1GEA LIZIZ;

            @Override // X.C1GEA
            public final void unlock() {
                this.LIZIZ.unlock();
                this.LIZ.unlock();
            }

            @Override // X.C1GEA
            public final boolean lock() {
                this.LIZ.lock();
                try {
                    boolean zLock = this.LIZIZ.lock();
                    if (!zLock) {
                    }
                    return zLock;
                } finally {
                    this.LIZ.unlock();
                }
            }

            {
                Intrinsics.checkNotNullParameter(reentrantLock, "preLock");
                Intrinsics.checkNotNullParameter(lock, "lock");
                this.LIZ = reentrantLock;
                this.LIZIZ = lock;
            }
        };
        this.LIZJ = new FileDataDepository("outside", null, null, true, true, 10, 12);
    }

    public final List<InterfaceC2333021GDx> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C2333011GDw[]{new C2333011GDw("outside:loadCache", new ALambdaS881S0100000_50(this, 132)), new C2333011GDw("outside:storeCache", new ALambdaS881S0100000_50(this, 133))});
    }
}
