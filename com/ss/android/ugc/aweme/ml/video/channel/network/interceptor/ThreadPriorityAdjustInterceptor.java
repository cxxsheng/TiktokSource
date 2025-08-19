package com.ss.android.ugc.aweme.ml.video.channel.network.interceptor;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedPerfOpt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ThreadPriorityAdjustInterceptor implements Interceptor {
    public final boolean a = MLChannelFeedPerfOpt.LIZ().LIZLLL();
    public final int b = MLChannelFeedPerfOpt.LIZ().LIZJ();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        int i = this.b;
        int i2 = 0;
        if (this.a) {
            try {
                int threadPriority = Process.getThreadPriority(Process.myTid());
                if (i != 0 && i != threadPriority) {
                    Process.setThreadPriority(i);
                }
                i2 = threadPriority;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.n.int2.thr5", "imp9thpri2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        int i3 = this.b;
        if (this.a && i3 != 0 && i3 != i2) {
            try {
                Process.setThreadPriority(i2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.n.int2.thr5", "rec20thpri2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
