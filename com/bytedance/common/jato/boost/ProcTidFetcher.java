package com.bytedance.common.jato.boost;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.TimeoutException;

/* loaded from: classes43.dex */
public class ProcTidFetcher {
    public static long sStartTime;

    public interface IFetcher {
        void onError(Throwable th);

        void onFetch(int i);
    }

    public static native int nativeGetRenderThreadTid(int i);

    public static void getTid(IFetcher iFetcher) {
        try {
            sStartTime = System.currentTimeMillis();
            while (System.currentTimeMillis() - sStartTime < 1000) {
                int iNativeGetRenderThreadTid = nativeGetRenderThreadTid(Process.myPid());
                if (iNativeGetRenderThreadTid > 0) {
                    iFetcher.onFetch(iNativeGetRenderThreadTid);
                    return;
                }
                Thread.sleep(100L);
            }
            iFetcher.onError(new TimeoutException("too long to fetch renderthread tid"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.ProcTidFetcher", "getTid", "java/lang/Throwable", ProfileManager.VERSION);
            iFetcher.onError(th);
        }
    }
}
