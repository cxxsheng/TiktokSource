package com.bytedance.helios.consumer;

import X.C1247580iSf;
import X.C1247720iSt;
import X.C1247770iSy;
import X.C1248410iU0;
import X.C284850AzI;
import X.HandlerThreadC435700Gw1;
import X.InterfaceC1247890iTA;
import X.InterfaceC1248070iTS;
import X.RunnableC1247680iSp;
import com.bytedance.helios.consumer.LogUploader;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LogUploader implements InterfaceC1248070iTS {
    public static long LIZIZ;
    public static RunnableC1247680iSp LIZJ;
    public static boolean LIZLLL;
    public static long LJ;
    public static final LogUploader LJFF = new LogUploader();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(19));

    public static InterfaceC1247890iTA LIZJ() {
        return (InterfaceC1247890iTA) LIZ.getValue();
    }

    static {
        long j;
        InterfaceC1247890iTA interfaceC1247890iTALIZJ = LIZJ();
        if (interfaceC1247890iTALIZJ != null) {
            j = interfaceC1247890iTALIZJ.getLong("alog_last_upload_time");
        } else {
            j = 0;
        }
        LIZIZ = j;
    }

    public static void LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestUpload: ");
        sb.append(jCurrentTimeMillis);
        C1247770iSy.LIZIZ("ALogUploader", StringBuilderCache.release(sb));
        LJ(j, jCurrentTimeMillis, 5000L);
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        long j;
        LIZLLL = c1248410iU0.LIZJ();
        LJ = c1248410iU0.LIZIZ();
        InterfaceC1247890iTA interfaceC1247890iTALIZJ = LIZJ();
        long j2 = 0;
        if (interfaceC1247890iTALIZJ != null) {
            j = interfaceC1247890iTALIZJ.getLong("alog_last_request_start_time");
        } else {
            j = 0;
        }
        InterfaceC1247890iTA interfaceC1247890iTALIZJ2 = LIZJ();
        if (interfaceC1247890iTALIZJ2 != null) {
            j2 = interfaceC1247890iTALIZJ2.getLong("alog_last_request_end_time");
        }
        if (1 <= j && j2 > j) {
            LJ(j, j2, 0L);
        }
    }

    public static C1247720iSt LIZ(String str, String str2) {
        C1247720iSt c1247720iSt = new C1247720iSt("helios_upload_alog");
        c1247720iSt.LIZ(str, "code");
        c1247720iSt.d.put("message", str2);
        return c1247720iSt;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0iSp] */
    public static void LJ(final long j, final long j2, long j3) {
        if (!LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFirstStart=");
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            sb.append(heliosEnvImpl.LJ);
            C1247580iSf.LIZIZ(LIZ("-102", StringBuilderCache.release(sb)));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestUpload ");
        sb2.append(C284850AzI.LIZ(j));
        sb2.append("--");
        sb2.append(C284850AzI.LIZ(j2));
        C1247770iSy.LIZIZ("ALogUploader", StringBuilderCache.release(sb2));
        RunnableC1247680iSp runnableC1247680iSp = LIZJ;
        if (runnableC1247680iSp != null) {
            QmiHandler.removeCallbacks2(HandlerThreadC435700Gw1.LJ(), runnableC1247680iSp);
        }
        LIZJ = new Runnable() { // from class: X.0iSp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = LogUploader.LIZ;
                long j4 = j;
                long j5 = j2;
                Lazy lazy2 = LogUploader.LIZ;
                HandlerThreadC435700Gw1.LJ().post(new RunnableC1247670iSo(j4, j5));
            }
        };
        TransmitHandler transmitHandlerLJ = HandlerThreadC435700Gw1.LJ();
        RunnableC1247680iSp runnableC1247680iSp2 = LIZJ;
        if (runnableC1247680iSp2 == null) {
            Intrinsics.throwNpe();
        }
        transmitHandlerLJ.postDelayed(runnableC1247680iSp2, j3);
    }
}
