package com.bytedance.timon.network.downgrade.net;

import X.C1243150iLW;
import X.C1243200iLb;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.timon.network.downgrade.net.DowngradeNetService;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class DowngradeNetService {
    public static boolean LIZJ;
    public static int LIZLLL;
    public static Timer LJ;
    public static Timer LJFF;
    public static final DowngradeNetService LJI = new DowngradeNetService();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(310));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(309));

    public interface SensitiveDataApi {
        @GET("/api/privacy_platform/sensitive_data/info")
        Call<C1243200iLb<C1243150iLW>> getSensitiveDataInfo(@Query("aid") int i, @Query("device_id") String str, @Query("timon_rdid") String str2, @Query("timon_sd_key") String str3);
    }

    public static void LIZ(Function1 function1) {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(function1, 102));
    }

    public final synchronized void LIZIZ(long j) {
        if (LJ != null) {
            return;
        }
        PthreadTimer pthreadTimer = new PthreadTimer("DowngradeNetService");
        LJ = pthreadTimer;
        pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0iLc
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    DowngradeNetService.LIZLLL = 0;
                    DowngradeNetService.LJ = null;
                } finally {
                    StackCarrier.restore(this);
                }
            }
        }, j);
    }
}
