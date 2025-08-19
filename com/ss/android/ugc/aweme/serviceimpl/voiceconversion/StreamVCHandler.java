package com.ss.android.ugc.aweme.serviceimpl.voiceconversion;

import X.C1I1C;
import X.C1I1D;
import X.C1I1E;
import Y.ACallableS438S0100000_52;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCLifecycle;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEUtils;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class StreamVCHandler {
    public C1I1D LIZIZ;
    public StreamVCLifecycle LIZJ;
    public long LIZ = -1;
    public final ScheduledExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
    public final C1I1C LJ = new C1I1C(this);

    public final void LIZ() {
        long j = this.LIZ;
        if (j == -1) {
            ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyStream-->stopStreamVCConnet failed. handler:");
            sb.append(this.LIZ);
            ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
            return;
        }
        int iStopStreamVCConnet = VEUtils.stopStreamVCConnet(j, true);
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion2 = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("destroyStream-->stopStreamVCConnet result:");
        sb2.append(iStopStreamVCConnet);
        sb2.append(" handler:");
        sb2.append(this.LIZ);
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb2));
        ToolsLogUtil.d(streamVoiceConversion2, "destroyStream-->realDestroyStream");
        int iDestroyStreamVCHandle = VEUtils.destroyStreamVCHandle(this.LIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("destroyStream-->destroyStreamVCHandle result:");
        sb3.append(iDestroyStreamVCHandle);
        sb3.append(" handler:");
        sb3.append(this.LIZ);
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb3));
        this.LIZ = -1L;
        StreamVCLifecycle streamVCLifecycle = this.LIZJ;
        if (streamVCLifecycle != null) {
            streamVCLifecycle.LIZ(StreamVCLifecycle.StreamVCStatus.DESTROY);
        }
    }

    public final void LIZIZ(C1I1E task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle--> task type:");
        sb.append(task.LIZ);
        sb.append(" thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        int i = task.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        LIZ();
                        return;
                    }
                    return;
                }
                Task.callInBackground(new ACallableS438S0100000_52(this, 4));
                return;
            }
            LIZJ(task, false);
            return;
        }
        StreamVCLifecycle streamVCLifecycle = this.LIZJ;
        if (streamVCLifecycle != null) {
            streamVCLifecycle.LIZ(StreamVCLifecycle.StreamVCStatus.INIT);
        }
        this.LIZ = VEUtils.createStreamVCHandle(task.LIZLLL, task.LIZIZ, task.LIZJ, "", this.LJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initSDK--> handler:");
        sb2.append(this.LIZ);
        sb2.append(" task:");
        sb2.append(task);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb2));
    }

    public final void LIZJ(C1I1E c1i1e, boolean z) {
        String str;
        long jLongValue;
        long jLongValue2;
        if (!z) {
            StreamVCLifecycle streamVCLifecycle = this.LIZJ;
            if (streamVCLifecycle != null) {
                streamVCLifecycle.LIZ(StreamVCLifecycle.StreamVCStatus.START);
            }
            ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startStream--> handler:");
            sb.append(this.LIZ);
            sb.append(" task:");
            sb.append(c1i1e);
            ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
            long j = this.LIZ;
            if (j == -1) {
                C1I1D c1i1d = this.LIZIZ;
                if (c1i1d != null) {
                    c1i1d.LIZ(3, "", "handler == -1", 0L, 0L, -1);
                }
                LIZ();
                return;
            }
            int iInitStreamVCTotalFile = VEUtils.initStreamVCTotalFile(j, (String[]) c1i1e.LJIIIIZZ.toArray(new String[0]), CollectionsKt___CollectionsKt.toLongArray(c1i1e.LJIIJ), CollectionsKt___CollectionsKt.toLongArray(c1i1e.LJIIJJI), c1i1e.LJIIL);
            if (iInitStreamVCTotalFile != 0) {
                C1I1D c1i1d2 = this.LIZIZ;
                if (c1i1d2 != null) {
                    c1i1d2.LIZ(3, "", "initStreamVCTotalFile error", 0L, 0L, iInitStreamVCTotalFile);
                }
                LIZ();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startStream-->initStreamVCTotalFile result:");
            sb2.append(iInitStreamVCTotalFile);
            ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb2));
        }
        int iStartStreamVCConnet = VEUtils.startStreamVCConnet(this.LIZ, c1i1e.LJIILIIL);
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion2 = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startStream-->startStreamVCConnet result:");
        sb3.append(iStartStreamVCConnet);
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb3));
        if (iStartStreamVCConnet != 0) {
            C1I1D c1i1d3 = this.LIZIZ;
            if (c1i1d3 != null) {
                c1i1d3.LIZ(3, "", "startStreamVCConnet error", 0L, 0L, iStartStreamVCConnet);
            }
            LIZ();
            return;
        }
        C1I1C c1i1c = this.LJ;
        ALambdaS524S0200000_52 aLambdaS524S0200000_52 = new ALambdaS524S0200000_52(this, c1i1e, 39);
        c1i1c.getClass();
        c1i1c.LIZ = aLambdaS524S0200000_52;
        String str2 = "";
        if (c1i1e.LJ >= c1i1e.LJIIIIZZ.size() || c1i1e.LJIIIIZZ.get(c1i1e.LJ) == null) {
            str = "";
        } else {
            str = c1i1e.LJIIIIZZ.get(c1i1e.LJ);
            c1i1e.LJ++;
        }
        if (c1i1e.LJFF < c1i1e.LJIIIZ.size() && c1i1e.LJIIIZ.get(c1i1e.LJFF) != null) {
            str2 = c1i1e.LJIIIZ.get(c1i1e.LJFF);
            c1i1e.LJFF++;
        }
        if (c1i1e.LJI < c1i1e.LJIIJ.size() && c1i1e.LJIIJ.get(c1i1e.LJI) != null) {
            jLongValue = c1i1e.LJIIJ.get(c1i1e.LJI).longValue();
            c1i1e.LJI++;
        } else {
            jLongValue = 0;
        }
        if (c1i1e.LJII < c1i1e.LJIIJJI.size() && c1i1e.LJIIJJI.get(c1i1e.LJII) != null) {
            jLongValue2 = c1i1e.LJIIJJI.get(c1i1e.LJII).longValue();
            c1i1e.LJII++;
        } else {
            jLongValue2 = 0;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("startStream-->startStreamVCProcess begin, thread:");
        sb4.append(ThreadMethodProxy.currentThread().getName());
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("startStream-->nextInputAudio:");
        sb5.append(str);
        sb5.append(" nextOutputAudio:");
        sb5.append(str2);
        sb5.append(" nextTrimInMSTime:");
        sb5.append(jLongValue);
        sb5.append(" nextTrimOutMSTime:");
        sb5.append(jLongValue2);
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb5));
        int iStartStreamVCProcess = VEUtils.startStreamVCProcess(this.LIZ, str, str2, jLongValue, jLongValue2);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("startStream-->startStreamVCProcess result:");
        sb6.append(iStartStreamVCProcess);
        sb6.append(" thread:");
        sb6.append(ThreadMethodProxy.currentThread().getName());
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb6));
        if (iStartStreamVCProcess != 0) {
            C1I1D c1i1d4 = this.LIZIZ;
            if (c1i1d4 != null) {
                c1i1d4.LIZ(3, "", "startStreamVCProcess error", 0L, 0L, iStartStreamVCProcess);
            }
            LIZ();
        }
    }
}
