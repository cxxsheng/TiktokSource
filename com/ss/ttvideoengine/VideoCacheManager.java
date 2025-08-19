package com.ss.ttvideoengine;

import X.C434990Gus;
import X.C436920Gxz;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttvideoengine.VideoCacheManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public class VideoCacheManager {
    public final LinkedHashMap<String, File> LIZ = new LinkedHashMap<>(0, 0.75f, true);
    public final LinkedHashMap<String, Object> LIZIZ = new LinkedHashMap<>(0, 0.75f, true);
    public final ReentrantReadWriteLock.WriteLock LIZJ;
    public volatile long LIZLLL;
    public volatile float LJ;
    public final C434990Gus LJFF;

    public static VideoCacheManager getInstance() {
        return C436920Gxz.LIZ;
    }

    public final void LIZIZ() {
        TTVideoEngineLog.i("VideoCacheManager", "start init videocachemanager");
        this.LIZJ.lock();
        this.LIZJ.unlock();
        TTVideoEngineLog.d("VideoCacheManager", "end init videocachemanager");
    }

    public VideoCacheManager() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        reentrantReadWriteLock.readLock();
        this.LIZJ = reentrantReadWriteLock.writeLock();
        this.LIZLLL = 209715200L;
        this.LJ = 0.3f;
        this.LJFF = new C434990Gus();
        new Object() { // from class: X.0Guq
            public final PthreadHandlerThreadV2 LIZ;

            {
                try {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("clearCacheThread");
                    this.LIZ = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    final Looper looper = pthreadHandlerThreadV2.getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0Gur
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public static void LJI(Message message) {
                            try {
                                VideoCacheManager videoCacheManager = (VideoCacheManager) message.obj;
                                int i = message.what;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i == 2) {
                                            videoCacheManager.LIZ();
                                            return;
                                        }
                                        return;
                                    } else {
                                        videoCacheManager.getClass();
                                        TTVideoEngineLog.d("VideoCacheManager", "start clear all cache");
                                        videoCacheManager.LIZJ(0L);
                                        TTVideoEngineLog.d("VideoCacheManager", "end clear all cache");
                                        return;
                                    }
                                }
                                videoCacheManager.LIZIZ();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.tt.VideoCacheManager$ClearTask$1", "com_ss_ttvideoengine_VideoCacheManager$ClearTask$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "VideoCacheManager$ClearTask_<init>_mHandler");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.tt.vid255", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    this.LIZ.quit();
                    this.LIZ = null;
                }
            }
        };
    }

    public final void LIZ() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start clean file maxSize: ");
            sb.append(this.LIZLLL);
            TTVideoEngineLog.d("VideoCacheManager", StringBuilderCache.release(sb));
        }
        LIZJ(this.LIZLLL);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("end clean file maxSize: ");
            sb2.append(this.LIZLLL);
            TTVideoEngineLog.d("VideoCacheManager", StringBuilderCache.release(sb2));
        }
    }

    public void setMaxSize(long j) {
        this.LIZLLL = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0185  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(long r16) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.VideoCacheManager.LIZJ(long):void");
    }
}
